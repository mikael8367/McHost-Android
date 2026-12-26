package com.google.ads.mediation.unity;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.MobileAds;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.metadata.MetaData;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements IUnityAdsInitializationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f5857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f5859d;

    public i(j jVar, String str, Context context, String str2) {
        this.f5859d = jVar;
        this.f5856a = str;
        this.f5857b = context;
        this.f5858c = str2;
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationComplete() {
        j jVar = this.f5859d;
        Log.d(UnityMediationAdapter.TAG, com.google.android.recaptcha.internal.a.l("Unity Ads is initialized for game ID '", this.f5856a, "' and can now load interstitial ad with placement ID: ", jVar.f5865f));
        c.d(MobileAds.getRequestConfiguration(), new MetaData(this.f5857b));
        String string = UUID.randomUUID().toString();
        jVar.f5860a = string;
        d dVar = jVar.f5863d;
        dVar.getClass();
        UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
        unityAdsLoadOptions.setObjectId(string);
        String str = this.f5858c;
        if (str != null) {
            unityAdsLoadOptions.setAdMarkup(str);
        }
        String str2 = jVar.f5865f;
        dVar.getClass();
        UnityAds.load(str2, unityAdsLoadOptions, jVar);
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        u8.m mVarA = c.a(unityAdsInitializationError, "Unity Ads initialization failed for game ID '" + this.f5856a + "' with error message: " + str);
        Log.w(UnityMediationAdapter.TAG, mVarA.toString());
        this.f5859d.f5861b.h(mVarA);
    }
}
