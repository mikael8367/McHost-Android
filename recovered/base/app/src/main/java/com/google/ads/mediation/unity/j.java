package com.google.ads.mediation.unity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements c8.n, IUnityAdsLoadListener, IUnityAdsShowListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c8.e f5861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f5862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f5863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c8.o f5864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5866g;

    public j(c8.p pVar, c8.e eVar, h hVar, d dVar) {
        this.f5866g = pVar.f3071d;
        this.f5861b = eVar;
        this.f5862c = hVar;
        this.f5863d = dVar;
    }

    public final void a(c8.p pVar) {
        Context context = pVar.f3070c;
        Bundle bundle = pVar.f3069b;
        String string = bundle.getString(AndroidGetAdPlayerContext.KEY_GAME_ID);
        String string2 = bundle.getString("zoneId");
        this.f5865f = string2;
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            this.f5862c.a(context, string, new i(this, string, context, pVar.f3068a));
            return;
        }
        this.f5861b.h(new u8.m(101, "Missing or invalid server parameters.", UnityMediationAdapter.ADAPTER_ERROR_DOMAIN, null, 4));
    }

    public final void b(Context context) {
        if (this.f5865f == null) {
            Log.w(UnityMediationAdapter.TAG, "Unity Ads received call to show before successfully loading an ad.");
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String str = this.f5860a;
        this.f5863d.getClass();
        UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
        unityAdsShowOptions.setObjectId(str);
        unityAdsShowOptions.set("watermark", this.f5866g);
        UnityAds.show(activity, this.f5865f, unityAdsShowOptions, this);
    }

    @Override // com.unity3d.ads.IUnityAdsLoadListener
    public final void onUnityAdsAdLoaded(String str) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads interstitial ad successfully loaded for placement ID: ", str));
        this.f5865f = str;
        this.f5864e = (c8.o) this.f5861b.onSuccess(this);
    }

    @Override // com.unity3d.ads.IUnityAdsLoadListener
    public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
        this.f5865f = str;
        u8.m mVarB = c.b(unityAdsLoadError, str2);
        Log.w(UnityMediationAdapter.TAG, mVarB.toString());
        this.f5861b.h(mVarB);
    }

    @Override // com.unity3d.ads.IUnityAdsShowListener
    public final void onUnityAdsShowClick(String str) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads interstitial ad was clicked for placement ID: ", str));
        c8.o oVar = this.f5864e;
        if (oVar == null) {
            return;
        }
        oVar.i();
        this.f5864e.a();
    }

    @Override // com.unity3d.ads.IUnityAdsShowListener
    public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads interstitial ad finished playing for placement ID: ", str));
        c8.o oVar = this.f5864e;
        if (oVar != null) {
            oVar.g();
        }
    }

    @Override // com.unity3d.ads.IUnityAdsShowListener
    public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
        u8.m mVarC = c.c(unityAdsShowError, str2);
        Log.w(UnityMediationAdapter.TAG, mVarC.toString());
        c8.o oVar = this.f5864e;
        if (oVar != null) {
            oVar.b(mVarC);
        }
    }

    @Override // com.unity3d.ads.IUnityAdsShowListener
    public final void onUnityAdsShowStart(String str) {
        Log.d(UnityMediationAdapter.TAG, l.c.h("Unity Ads interstitial ad started for placement ID: ", str));
        c8.o oVar = this.f5864e;
        if (oVar != null) {
            oVar.e();
            this.f5864e.h();
        }
    }
}
