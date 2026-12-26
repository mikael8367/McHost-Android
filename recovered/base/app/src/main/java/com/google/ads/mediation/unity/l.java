package com.google.ads.mediation.unity;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.MobileAds;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements IUnityAdsInitializationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f5868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnityBannerSize f5869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c8.k f5870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f5871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ UnityMediationBannerAd f5872e;

    public l(UnityMediationBannerAd unityMediationBannerAd, Context context, UnityBannerSize unityBannerSize, c8.k kVar, String str) {
        this.f5872e = unityMediationBannerAd;
        this.f5868a = context;
        this.f5869b = unityBannerSize;
        this.f5870c = kVar;
        this.f5871d = str;
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationComplete() {
        UnityMediationBannerAd unityMediationBannerAd = this.f5872e;
        Log.d(UnityMediationAdapter.TAG, com.google.android.recaptcha.internal.a.l("Unity Ads is initialized for game ID '", unityMediationBannerAd.gameId, "' and can now load banner ad with placement ID: ", unityMediationBannerAd.bannerPlacementId));
        p7.p requestConfiguration = MobileAds.getRequestConfiguration();
        Context context = this.f5868a;
        c.d(requestConfiguration, new MetaData(context));
        if (unityMediationBannerAd.unityBannerViewWrapper == null) {
            f fVar = unityMediationBannerAd.unityBannerViewFactory;
            String str = unityMediationBannerAd.bannerPlacementId;
            fVar.getClass();
            unityMediationBannerAd.unityBannerViewWrapper = new g(new BannerView(context, str, this.f5869b));
        }
        unityMediationBannerAd.unityBannerViewWrapper.f5854a.setListener(unityMediationBannerAd);
        String string = UUID.randomUUID().toString();
        unityMediationBannerAd.unityAdsLoader.getClass();
        UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
        unityAdsLoadOptions.setObjectId(string);
        unityAdsLoadOptions.set("watermark", this.f5870c.f3071d);
        String str2 = this.f5871d;
        if (str2 != null) {
            unityAdsLoadOptions.setAdMarkup(str2);
        }
        unityMediationBannerAd.unityBannerViewWrapper.f5854a.load(unityAdsLoadOptions);
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        UnityMediationBannerAd unityMediationBannerAd = this.f5872e;
        u8.m mVarA = c.a(unityAdsInitializationError, "Unity Ads initialization failed for game ID '" + unityMediationBannerAd.gameId + "' with error message: " + str);
        Log.w(UnityMediationAdapter.TAG, mVarA.toString());
        unityMediationBannerAd.mediationBannerAdLoadCallback.h(mVarA);
    }
}
