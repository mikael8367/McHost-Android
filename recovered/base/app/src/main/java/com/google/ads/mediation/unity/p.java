package com.google.ads.mediation.unity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import c8.t;
import c8.u;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c8.e f5880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f5881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f5883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f5887h = new m(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f5888i = new n(this);

    public p(u uVar, c8.e eVar, h hVar, d dVar) {
        this.f5886g = uVar.f3071d;
        this.f5880a = eVar;
        this.f5881b = hVar;
        this.f5882c = dVar;
    }

    public final void a(u uVar) {
        Context context = uVar.f3070c;
        Bundle bundle = uVar.f3069b;
        String string = bundle.getString(AndroidGetAdPlayerContext.KEY_GAME_ID);
        String string2 = bundle.getString("zoneId");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            this.f5881b.a(context, string, new o(this, context, string, string2, uVar.f3068a));
            return;
        }
        u8.m mVar = new u8.m(101, "Missing or invalid server parameters.", UnityMediationAdapter.ADAPTER_ERROR_DOMAIN, null, 4);
        Log.w(UnityMediationAdapter.TAG, mVar.toString());
        this.f5880a.h(mVar);
    }

    public final void b(Context context) {
        if (this.f5884e == null) {
            Log.w(UnityMediationAdapter.TAG, "Unity Ads received call to show before successfully loading an ad.");
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String str = this.f5885f;
        this.f5882c.getClass();
        UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
        unityAdsShowOptions.setObjectId(str);
        unityAdsShowOptions.set("watermark", this.f5886g);
        UnityAds.show(activity, this.f5884e, unityAdsShowOptions, this.f5888i);
    }
}
