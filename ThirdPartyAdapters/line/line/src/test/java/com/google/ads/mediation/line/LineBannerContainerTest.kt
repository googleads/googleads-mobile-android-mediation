// Copyright 2026 Google LLC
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

package com.google.ads.mediation.line

import android.content.Context
import android.view.View
import android.view.View.MeasureSpec
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LineBannerContainerTest {

  private val context = ApplicationProvider.getApplicationContext<Context>()

  @Test
  fun onMeasure_withHeightConstrainedBanner_fitsWithinMaxHeightAndAdoptsMeasuredSize() {
    val banner = FakeAspectRatioBannerView(context, aspectWidth = 640, aspectHeight = 100)
    val container = LineBannerContainer(context, maxWidthPx = 914, maxHeightPx = 62)
    container.addView(banner)

    container.measure(UNSPECIFIED_SPEC, UNSPECIFIED_SPEC)

    assertThat(MeasureSpec.getMode(banner.widthSpec)).isEqualTo(MeasureSpec.AT_MOST)
    assertThat(MeasureSpec.getSize(banner.widthSpec)).isEqualTo(914)
    assertThat(MeasureSpec.getMode(banner.heightSpec)).isEqualTo(MeasureSpec.AT_MOST)
    assertThat(MeasureSpec.getSize(banner.heightSpec)).isEqualTo(62)
    assertThat(container.measuredWidth).isEqualTo(396)
    assertThat(container.measuredHeight).isEqualTo(62)
  }

  @Test
  fun onMeasure_withWidthConstrainedInlineBanner_takesBannerNaturalHeight() {
    val banner = FakeAspectRatioBannerView(context, aspectWidth = 640, aspectHeight = 100)
    val container = LineBannerContainer(context, maxWidthPx = 914, maxHeightPx = 411)
    container.addView(banner)

    container.measure(UNSPECIFIED_SPEC, UNSPECIFIED_SPEC)

    assertThat(MeasureSpec.getMode(banner.widthSpec)).isEqualTo(MeasureSpec.AT_MOST)
    assertThat(MeasureSpec.getSize(banner.widthSpec)).isEqualTo(914)
    assertThat(MeasureSpec.getMode(banner.heightSpec)).isEqualTo(MeasureSpec.AT_MOST)
    assertThat(MeasureSpec.getSize(banner.heightSpec)).isEqualTo(411)
    assertThat(container.measuredWidth).isEqualTo(914)
    assertThat(container.measuredHeight).isEqualTo(142)
  }

  @Test
  fun onMeasure_withoutMaxHeight_measuresBannerWithUnspecifiedHeight() {
    val banner = FakeAspectRatioBannerView(context, aspectWidth = 640, aspectHeight = 100)
    val container = LineBannerContainer(context, maxWidthPx = 914, maxHeightPx = 0)
    container.addView(banner)

    container.measure(UNSPECIFIED_SPEC, UNSPECIFIED_SPEC)

    assertThat(MeasureSpec.getMode(banner.widthSpec)).isEqualTo(MeasureSpec.AT_MOST)
    assertThat(MeasureSpec.getSize(banner.widthSpec)).isEqualTo(914)
    assertThat(MeasureSpec.getMode(banner.heightSpec)).isEqualTo(MeasureSpec.UNSPECIFIED)
    assertThat(container.measuredWidth).isEqualTo(914)
    assertThat(container.measuredHeight).isEqualTo(142)
  }

  @Test
  fun onMeasure_withoutMaxWidth_forwardsParentWidthMeasureSpec() {
    val banner = FakeAspectRatioBannerView(context, aspectWidth = 640, aspectHeight = 100)
    val container = LineBannerContainer(context, maxWidthPx = -1, maxHeightPx = 100)
    container.addView(banner)
    val parentWidthSpec = MeasureSpec.makeMeasureSpec(320, MeasureSpec.AT_MOST)

    container.measure(parentWidthSpec, UNSPECIFIED_SPEC)

    assertThat(banner.widthSpec).isEqualTo(parentWidthSpec)
    assertThat(container.measuredWidth).isEqualTo(320)
    assertThat(container.measuredHeight).isEqualTo(50)
  }

  @Test
  fun onMeasure_withMismatchedAspectRatioBanner_adoptsActualFittedWidth() {
    val banner = FakeAspectRatioBannerView(context, aspectWidth = 300, aspectHeight = 250)
    val container = LineBannerContainer(context, maxWidthPx = 320, maxHeightPx = 50)
    container.addView(banner)

    container.measure(UNSPECIFIED_SPEC, UNSPECIFIED_SPEC)

    assertThat(container.measuredWidth).isEqualTo(60)
    assertThat(container.measuredHeight).isEqualTo(50)
  }

  @Test
  fun onMeasure_withoutChildView_measuresZero() {
    val container = LineBannerContainer(context, maxWidthPx = 320, maxHeightPx = 50)

    container.measure(UNSPECIFIED_SPEC, UNSPECIFIED_SPEC)

    assertThat(container.measuredWidth).isEqualTo(0)
    assertThat(container.measuredHeight).isEqualTo(0)
  }

  /**
   * Simulates FiveAdCustomLayout's aspect-ratio-preserving measurement when loaded with width 0.
   */
  private class FakeAspectRatioBannerView(
    context: Context,
    private val aspectWidth: Int,
    private val aspectHeight: Int,
  ) : View(context) {
    var widthSpec = 0
    var heightSpec = 0

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
      widthSpec = widthMeasureSpec
      heightSpec = heightMeasureSpec
      val maxWidth = MeasureSpec.getSize(widthMeasureSpec)
      val heightMode = MeasureSpec.getMode(heightMeasureSpec)
      val maxHeight = MeasureSpec.getSize(heightMeasureSpec)
      val measuredWidth: Int
      val measuredHeight: Int
      if (heightMode == MeasureSpec.UNSPECIFIED) {
        measuredWidth = maxWidth
        measuredHeight = maxWidth * aspectHeight / aspectWidth
      } else if (aspectWidth * maxHeight < aspectHeight * maxWidth) {
        measuredWidth = maxHeight * aspectWidth / aspectHeight
        measuredHeight = maxHeight
      } else {
        measuredWidth = maxWidth
        measuredHeight = maxWidth * aspectHeight / aspectWidth
      }
      setMeasuredDimension(measuredWidth, measuredHeight)
    }
  }

  private companion object {
    val UNSPECIFIED_SPEC = MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
  }
}
