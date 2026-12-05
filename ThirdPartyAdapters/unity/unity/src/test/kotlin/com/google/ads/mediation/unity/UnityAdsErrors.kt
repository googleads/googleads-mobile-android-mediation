package com.google.ads.mediation.unity

import com.unity3d.ads.UnityAdsError
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock

/** Returns a [UnityAdsError] with the given code and message. */
fun unityAdsError(code: Int, message: String): UnityAdsError = mock {
  on { this.code } doReturn code
  on { this.message } doReturn message
}
