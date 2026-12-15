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
import android.widget.FrameLayout

/**
 * Bounds a FiveAd banner to the publisher-requested ad size.
 *
 * When FiveAd loads a banner with an initial width of 0, it fits the creative within its parent's
 * measure constraints while preserving the creative's aspect ratio. This container passes at most
 * the requested width and height to the banner and adopts the banner's measured dimensions so that
 * aspect-ratio-fitted creatives (such as anchored adaptive banners in landscape) stay within the
 * requested bounds without cropping and inline adaptive sizes do not leave empty vertical space.
 */
internal class LineBannerContainer(
  context: Context,
  private val maxWidthPx: Int,
  private val maxHeightPx: Int,
) : FrameLayout(context) {

  override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
    val bannerView = getChildAt(0)
    if (bannerView == null) {
      super.onMeasure(widthMeasureSpec, heightMeasureSpec)
      return
    }
    val bannerWidthSpec =
      if (maxWidthPx > 0) {
        MeasureSpec.makeMeasureSpec(maxWidthPx, MeasureSpec.AT_MOST)
      } else {
        widthMeasureSpec
      }
    val bannerHeightSpec =
      if (maxHeightPx > 0) {
        MeasureSpec.makeMeasureSpec(maxHeightPx, MeasureSpec.AT_MOST)
      } else {
        MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
      }
    bannerView.measure(bannerWidthSpec, bannerHeightSpec)
    setMeasuredDimension(bannerView.measuredWidth, bannerView.measuredHeight)
  }
}
