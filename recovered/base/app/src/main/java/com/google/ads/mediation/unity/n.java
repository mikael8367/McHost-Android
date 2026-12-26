package com.google.ads.mediation.unity;

import c8.t;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements IUnityAdsShowListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f5874a;

    public n(p pVar) {
        this.f5874a = pVar;
    }

    @Override // com.unity3d.ads.IUnityAdsShowListener
    public final void onUnityAdsShowClick(String str) {
        t tVar = this.f5874a.f5883d;
        if (tVar != null) {
            tVar.i();
        }
    }

    @Override // com.unity3d.ads.IUnityAdsShowListener
    public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
        p pVar = this.f5874a;
        t tVar = pVar.f5883d;
        if (tVar == null) {
            return;
        }
        if (unityAdsShowCompletionState == UnityAds.UnityAdsShowCompletionState.COMPLETED) {
            tVar.c();
            pVar.f5883d.d();
        }
        pVar.f5883d.g();
    }

    @Override // com.unity3d.ads.IUnityAdsShowListener
    public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
        p pVar = this.f5874a;
        if (pVar.f5883d != null) {
            pVar.f5883d.b(c.c(unityAdsShowError, str2));
        }
    }

    @Override // com.unity3d.ads.IUnityAdsShowListener
    public final void onUnityAdsShowStart(String str) {
        p pVar = this.f5874a;
        t tVar = pVar.f5883d;
        if (tVar == null) {
            return;
        }
        tVar.e();
        pVar.f5883d.h();
        pVar.f5883d.f();
    }
}
