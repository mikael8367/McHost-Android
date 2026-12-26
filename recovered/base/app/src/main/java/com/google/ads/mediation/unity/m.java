package com.google.ads.mediation.unity;

import android.util.Log;
import c8.t;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements IUnityAdsLoadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f5873a;

    public m(p pVar) {
        this.f5873a = pVar;
    }

    @Override // com.unity3d.ads.IUnityAdsLoadListener
    public final void onUnityAdsAdLoaded(String str) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads rewarded ad successfully loaded placement ID: ", str));
        p pVar = this.f5873a;
        pVar.f5884e = str;
        pVar.f5883d = (t) pVar.f5880a.onSuccess(pVar);
    }

    @Override // com.unity3d.ads.IUnityAdsLoadListener
    public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
        p pVar = this.f5873a;
        pVar.f5884e = str;
        u8.m mVarB = c.b(unityAdsLoadError, str2);
        Log.w(UnityMediationAdapter.TAG, mVarB.toString());
        pVar.f5880a.h(mVarB);
    }
}
