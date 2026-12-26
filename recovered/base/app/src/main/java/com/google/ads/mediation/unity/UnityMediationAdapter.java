package com.google.ads.mediation.unity;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import c8.u;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.internal.ads.pq;
import com.google.android.gms.internal.ads.wy0;
import com.unity3d.ads.AdFormat;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAds;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p7.r;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class UnityMediationAdapter extends RtbAdapter {
    public static final String ADAPTER_ERROR_DOMAIN = "com.google.ads.mediation.unity";
    public static final int AD_TECHNOLOGY_PROVIDER_ID = 3234;
    static final int ERROR_AD_NOT_READY = 106;
    static final int ERROR_BANNER_SIZE_MISMATCH = 110;
    static final int ERROR_FINISH = 109;
    static final int ERROR_INITIALIZATION_FAILURE = 111;
    static final int ERROR_INVALID_SERVER_PARAMETERS = 101;
    static final String ERROR_MSG_INITIALIZATION_FAILURE = "Unity Ads initialization failed: [%s] %s";
    static final String ERROR_MSG_MISSING_PARAMETERS = "Missing or invalid server parameters.";
    static final int ERROR_NULL_CONTEXT = 104;
    static final int ERROR_PLACEMENT_STATE_DISABLED = 103;
    static final int ERROR_PLACEMENT_STATE_NO_FILL = 102;
    static final int ERROR_TOKEN_GENERATION_FAILED = 112;
    static final int ERROR_UNITY_ADS_NOT_SUPPORTED = 107;
    static final String KEY_GAME_ID = "gameId";
    static final String KEY_PLACEMENT_ID = "zoneId";
    static final String KEY_WATERMARK = "watermark";
    public static final String SDK_ERROR_DOMAIN = "com.unity3d.ads";
    static final String TAG = "UnityMediationAdapter";
    private UnityMediationBannerAd bannerAd;
    private UnityMediationBannerAd bannerRtbAd;
    private j interstitialAd;
    private j interstitialRtbAd;
    private a mediationUtils;
    private p rewardedAd;
    private p rewardedRtbAd;
    private final d unityAdsLoader;
    private final e unityAdsWrapper;
    private final f unityBannerViewFactory;
    private final h unityInitializer;

    public UnityMediationAdapter() {
        h hVar;
        synchronized (h.class) {
            try {
                if (h.f5855a == null) {
                    h.f5855a = new h();
                }
                hVar = h.f5855a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.unityInitializer = hVar;
        this.unityAdsWrapper = new e();
        this.unityBannerViewFactory = new f();
        this.unityAdsLoader = new d();
        this.mediationUtils = new a();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(e8.a aVar, e8.b bVar) {
        Iterator it = aVar.f20761a.iterator();
        AdFormat adFormat = null;
        p7.a aVar2 = it.hasNext() ? ((c8.m) it.next()).f3073a : null;
        if (aVar2 == p7.a.BANNER) {
            adFormat = AdFormat.BANNER;
        } else if (aVar2 == p7.a.REWARDED || aVar2 == p7.a.REWARDED_INTERSTITIAL) {
            adFormat = AdFormat.REWARDED;
        } else if (aVar2 == p7.a.INTERSTITIAL) {
            adFormat = AdFormat.INTERSTITIAL;
        } else {
            Log.w(TAG, "Unsupported ad format for Unity Ads: " + aVar2);
        }
        r8.i iVar = new r8.i(bVar);
        if (adFormat == null) {
            this.unityAdsWrapper.getClass();
            UnityAds.getToken(iVar);
        } else {
            TokenConfiguration tokenConfiguration = new TokenConfiguration(adFormat);
            this.unityAdsWrapper.getClass();
            UnityAds.getToken(tokenConfiguration, iVar);
        }
    }

    @Override // c8.a
    public r getSDKVersionInfo() {
        String version = UnityAds.getVersion();
        String[] strArrSplit = version.split("\\.");
        if (strArrSplit.length >= 3) {
            return new r(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        }
        Log.w(TAG, f0.o("Unexpected SDK version format: ", version, ". Returning 0.0.0 for SDK version."));
        return new r(0, 0, 0);
    }

    @Override // c8.a
    public r getVersionInfo() {
        String[] strArrSplit = "4.21.0.0".split("\\.");
        if (strArrSplit.length < 4) {
            Log.w(TAG, "Unexpected adapter version format: 4.21.0.0. Returning 0.0.0 for adapter version.");
            return new r(0, 0, 0);
        }
        return new r(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[3]) + (Integer.parseInt(strArrSplit[2]) * 100));
    }

    @Override // c8.a
    public void initialize(Context context, c8.b bVar, List<c8.m> list) {
        String str;
        String string;
        HashSet hashSet = new HashSet();
        Iterator<c8.m> it = list.iterator();
        while (it.hasNext()) {
            String string2 = it.next().f3074b.getString("gameId");
            if (!TextUtils.isEmpty(string2)) {
                hashSet.add(string2);
            }
        }
        int size = hashSet.size();
        if (size > 0) {
            str = (String) hashSet.iterator().next();
            if (size > 1) {
                Log.w(TAG, String.format("Multiple '%s' entries found: %s. Using '%s' to initialize the UnityAds SDK", "gameId", hashSet, str));
            }
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            this.unityInitializer.a(context, str, new k(bVar));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Code", ERROR_INVALID_SERVER_PARAMETERS);
            jSONObject.put("Message", "Missing or invalid Game ID.");
            jSONObject.put("Domain", ADAPTER_ERROR_DOMAIN);
            jSONObject.put("Cause", "null");
            string = jSONObject.toString(2);
        } catch (JSONException unused) {
            string = "Error forming toString output.";
        }
        wy0 wy0Var = (wy0) bVar;
        wy0Var.getClass();
        try {
            ((pq) wy0Var.f14356b).R2(string);
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
    }

    @Override // c8.a
    public void loadBannerAd(c8.k kVar, c8.e eVar) {
        UnityMediationBannerAd unityMediationBannerAd = new UnityMediationBannerAd(eVar, this.unityInitializer, this.unityBannerViewFactory, this.unityAdsLoader);
        this.bannerAd = unityMediationBannerAd;
        unityMediationBannerAd.loadAd(kVar, this.mediationUtils);
    }

    @Override // c8.a
    public void loadInterstitialAd(c8.p pVar, c8.e eVar) {
        j jVar = new j(pVar, eVar, this.unityInitializer, this.unityAdsLoader);
        this.interstitialAd = jVar;
        jVar.a(pVar);
    }

    @Override // c8.a
    public void loadRewardedAd(u uVar, c8.e eVar) {
        p pVar = new p(uVar, eVar, this.unityInitializer, this.unityAdsLoader);
        this.rewardedAd = pVar;
        pVar.a(uVar);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbBannerAd(c8.k kVar, c8.e eVar) {
        UnityMediationBannerAd unityMediationBannerAd = new UnityMediationBannerAd(eVar, this.unityInitializer, this.unityBannerViewFactory, this.unityAdsLoader);
        this.bannerRtbAd = unityMediationBannerAd;
        unityMediationBannerAd.loadAd(kVar, this.mediationUtils);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public final void loadRtbInterstitialAd(c8.p pVar, c8.e eVar) {
        j jVar = new j(pVar, eVar, this.unityInitializer, this.unityAdsLoader);
        this.interstitialRtbAd = jVar;
        jVar.a(pVar);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(u uVar, c8.e eVar) {
        p pVar = new p(uVar, eVar, this.unityInitializer, this.unityAdsLoader);
        this.rewardedRtbAd = pVar;
        pVar.a(uVar);
    }
}
