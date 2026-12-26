package com.unity3d.ads.core.data.model;

import com.unity3d.ads.UnityAds;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface Listeners {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class DefaultImpls {
        public static void onClick(Listeners listeners, String placementId) {
            m.f(placementId, "placementId");
        }

        public static void onComplete(Listeners listeners, String placementId, UnityAds.UnityAdsShowCompletionState state) {
            m.f(placementId, "placementId");
            m.f(state, "state");
        }

        public static void onError(Listeners listeners, String placementId, UnityAds.UnityAdsShowError error, String message) {
            m.f(placementId, "placementId");
            m.f(error, "error");
            m.f(message, "message");
        }

        public static void onLeftApplication(Listeners listeners, String placementId) {
            m.f(placementId, "placementId");
        }

        public static void onRewarded(Listeners listeners, String placementId) {
            m.f(placementId, "placementId");
        }

        public static void onStart(Listeners listeners, String placementId) {
            m.f(placementId, "placementId");
        }
    }

    void onClick(String str);

    void onComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState);

    void onError(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2);

    void onLeftApplication(String str);

    void onRewarded(String str);

    void onStart(String str);
}
