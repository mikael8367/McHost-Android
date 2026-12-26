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
public final class o implements IUnityAdsInitializationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f5879e;

    public o(p pVar, Context context, String str, String str2, String str3) {
        this.f5879e = pVar;
        this.f5875a = context;
        this.f5876b = str;
        this.f5877c = str2;
        this.f5878d = str3;
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationComplete() {
        String str = this.f5876b;
        String str2 = this.f5877c;
        Log.d(UnityMediationAdapter.TAG, com.google.android.recaptcha.internal.a.l("Unity Ads is initialized for game ID '", str, "' and can now load rewarded ad with placement ID: ", str2));
        c.d(MobileAds.getRequestConfiguration(), new MetaData(this.f5875a));
        String string = UUID.randomUUID().toString();
        p pVar = this.f5879e;
        pVar.f5885f = string;
        d dVar = pVar.f5882c;
        dVar.getClass();
        UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
        unityAdsLoadOptions.setObjectId(string);
        String str3 = this.f5878d;
        if (str3 != null) {
            unityAdsLoadOptions.setAdMarkup(str3);
        }
        m mVar = pVar.f5887h;
        dVar.getClass();
        UnityAds.load(str2, unityAdsLoadOptions, mVar);
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        u8.m mVarA = c.a(unityAdsInitializationError, "Unity Ads initialization failed for game ID '" + this.f5876b + "' with error message: " + str);
        Log.w(UnityMediationAdapter.TAG, mVarA.toString());
        this.f5879e.f5880a.h(mVarA);
    }
}
