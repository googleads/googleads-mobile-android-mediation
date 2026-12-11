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
import java.util.ArrayList;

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
   * Guarded by {@link #listeners}. {@code init()} runs on the thread that requests initialization,
   * and {@code onInitializationComplete()} runs on the thread the InMobi SDK uses for the callback.
   */
  @VisibleForTesting
  @InitializationStatus
  int initializationStatus;

  /** Pending listeners. Also the lock for {@link #initializationStatus}. */
  @VisibleForTesting
  final ArrayList<Listener> listeners = new ArrayList<>();

  private final InMobiSdkWrapper inMobiSdkWrapper;

  private InMobiInitializer() {
    this.initializationStatus = UNINITIALIZED;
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
    this.initializationStatus = UNINITIALIZED;
    this.inMobiSdkWrapper = inMobiSdkWrapper;
  }

  public void init(@NonNull final Context context,
      @NonNull @Size(min = 32, max = 36) String accountID, @NonNull final Listener listener) {
    boolean invokeSuccessImmediately = false;
    boolean startSdkInitialization = false;
    synchronized (listeners) {
      if (initializationStatus == INITIALIZED) {
        invokeSuccessImmediately = true;
      } else {
        listeners.add(listener);
        if (initializationStatus != INITIALIZING) {
          initializationStatus = INITIALIZING;
          startSdkInitialization = true;
        }
      }
    }

    // Callbacks and the SDK call run outside the lock. A listener can call init() again.
    if (invokeSuccessImmediately) {
      listener.onInitializeSuccess();
      return;
    }
    if (startSdkInitialization) {
      inMobiSdkWrapper.init(context, accountID, InMobiConsent.getConsentObj(), this);
    }
  }

  @Override
  public void onInitializationComplete(@Nullable Error error) {
    // Snapshot under the lock. ArrayList's iterator throws ConcurrentModificationException if
    // init() adds a listener during this walk, and clear() nulls slots that a racing iterator
    // can return, which NPEs on the listener.
    final ArrayList<Listener> listenersToNotify;
    synchronized (listeners) {
      initializationStatus = error == null ? INITIALIZED : UNINITIALIZED;
      listenersToNotify = new ArrayList<>(listeners);
      listeners.clear();
    }

    if (error == null) {
      Log.d(TAG, "InMobi SDK initialized.");
      for (Listener initListener : listenersToNotify) {
        initListener.onInitializeSuccess();
      }
      return;
    }

    AdError initializationError =
        InMobiConstants.createAdapterError(
            ERROR_INMOBI_FAILED_INITIALIZATION, error.getLocalizedMessage());
    for (Listener initListener : listenersToNotify) {
      initListener.onInitializeError(initializationError);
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
