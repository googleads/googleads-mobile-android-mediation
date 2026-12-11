// Copyright 2020 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.ads.mediation.inmobi;

import static com.google.ads.mediation.inmobi.InMobiConstants.ERROR_INMOBI_FAILED_INITIALIZATION;
import static com.google.ads.mediation.inmobi.InMobiMediationAdapter.TAG;

import android.content.Context;
import android.util.Log;
import androidx.annotation.IntDef;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import com.inmobi.sdk.SdkInitializationListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

public class InMobiInitializer implements SdkInitializationListener {

  private static InMobiInitializer instance;

  @Retention(RetentionPolicy.SOURCE)
  @IntDef(value = {
      UNINITIALIZED,
      INITIALIZING,
      INITIALIZED
  })

  public @interface InitializationStatus {

  }

  /**
   * UNINITIALIZED.
   */
  public static final int UNINITIALIZED = 0;
  /**
   * INITIALIZING.
   */
  public static final int INITIALIZING = 1;
  /**
   * INITIALIZED.
   */
  public static final int INITIALIZED = 2;

  /**
   * Init state swapped with {@link AtomicReference#compareAndSet}. No thread blocks on a monitor.
   * {@code generation} identifies one SDK init attempt so a late callback does not complete the
   * next attempt.
   */
  @VisibleForTesting
  final AtomicReference<PendingInit> pendingInit =
      new AtomicReference<>(
          new PendingInit(UNINITIALIZED, 0, new CopyOnWriteArrayList<Listener>()));

  private final InMobiSdkWrapper inMobiSdkWrapper;

  private InMobiInitializer() {
    this.inMobiSdkWrapper = new InMobiSdkWrapper();
  }

  public static InMobiInitializer getInstance() {
    if (instance == null) {
      instance = new InMobiInitializer();
    }
    return instance;
  }

  @VisibleForTesting
  InMobiInitializer(InMobiSdkWrapper inMobiSdkWrapper) {
    this.inMobiSdkWrapper = inMobiSdkWrapper;
  }

  public void init(@NonNull final Context context,
      @NonNull @Size(min = 32, max = 36) String accountID, @NonNull final Listener listener) {
    while (true) {
      PendingInit current = pendingInit.get();
      if (current.status == INITIALIZED) {
        listener.onInitializeSuccess();
        return;
      }
      boolean startInit = current.status == UNINITIALIZED;
      PendingInit next = current.withAddedListener(listener, startInit);
      if (pendingInit.compareAndSet(current, next)) {
        if (startInit) {
          inMobiSdkWrapper.init(context, accountID, InMobiConsent.getConsentObj(), this);
        }
        return;
      }
    }
  }

  @Override
  public void onInitializationComplete(@Nullable Error error) {
    while (true) {
      PendingInit current = pendingInit.get();
      if (error != null && current.status != INITIALIZING) {
        return;
      }
      if (error == null && current.status == INITIALIZED) {
        return;
      }
      int generation = current.generation;
      PendingInit next =
          new PendingInit(
              error == null ? INITIALIZED : UNINITIALIZED,
              generation,
              new CopyOnWriteArrayList<Listener>());
      if (pendingInit.compareAndSet(current, next)) {
        notifyListeners(current.listeners, error);
        return;
      }
      if (pendingInit.get().generation != generation) {
        return;
      }
    }
  }

  private void notifyListeners(CopyOnWriteArrayList<Listener> listenersToNotify,
      @Nullable Error error) {
    if (error == null) {
      Log.d(TAG, "InMobi SDK initialized.");
      for (Listener initListener : listenersToNotify) {
        if (initListener != null) {
          initListener.onInitializeSuccess();
        }
      }
      return;
    }

    AdError initializationError =
        InMobiConstants.createAdapterError(
            ERROR_INMOBI_FAILED_INITIALIZATION, error.getLocalizedMessage());
    for (Listener initListener : listenersToNotify) {
      if (initListener != null) {
        initListener.onInitializeError(initializationError);
      }
    }
  }

  /** One published init attempt. Replaced wholesale so readers never block. */
  static final class PendingInit {

    @InitializationStatus final int status;
    final int generation;
    final CopyOnWriteArrayList<Listener> listeners;

    PendingInit(
        @InitializationStatus int status,
        int generation,
        CopyOnWriteArrayList<Listener> listeners) {
      this.status = status;
      this.generation = generation;
      this.listeners = listeners;
    }

    PendingInit withAddedListener(Listener listener, boolean startInit) {
      CopyOnWriteArrayList<Listener> copy = new CopyOnWriteArrayList<>(listeners);
      copy.add(listener);
      return new PendingInit(INITIALIZING, startInit ? generation + 1 : generation, copy);
    }
  }

  public interface Listener {

    /**
     * Called when the InMobi SDK initializes successfully.
     */
    void onInitializeSuccess();

    /**
     * Called when the InMobi SDK fails to initialize.
     *
     * @param error the initialization error.
     */
    void onInitializeError(@NonNull AdError error);
  }
}
