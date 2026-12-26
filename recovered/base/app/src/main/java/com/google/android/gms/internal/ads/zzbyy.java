package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzbyy implements MediationInterstitialAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f15875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c8.q f15876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f15877c;

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onDestroy() {
        a8.m.a("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onPause() {
        a8.m.a("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onResume() {
        a8.m.a("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, c8.q qVar, Bundle bundle, c8.f fVar, Bundle bundle2) {
        this.f15876b = qVar;
        if (qVar == null) {
            a8.m.f("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            a8.m.f("AdMobCustomTabs can only work with Activity context. Bailing out.");
            ((zq0) this.f15876b).g();
            return;
        }
        if (!im.a(context)) {
            a8.m.f("Default browser does not support custom tabs. Bailing out.");
            ((zq0) this.f15876b).g();
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            a8.m.f("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            ((zq0) this.f15876b).g();
            return;
        }
        this.f15875a = (Activity) context;
        this.f15877c = Uri.parse(string);
        zq0 zq0Var = (zq0) this.f15876b;
        zq0Var.getClass();
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdLoaded.");
        try {
            ((ps) zq0Var.f15752b).zzj();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        com.google.android.gms.internal.p000firebaseauthapi.f fVarA = new com.google.android.gms.common.api.internal.z(11).a();
        ((Intent) fVarA.f16406b).setData(this.f15877c);
        z7.d0.f36977l.post(new ka1(9, this, new AdOverlayInfoParcel(new y7.e((Intent) fVarA.f16406b, null), null, new xt(this), null, new a8.a(0, 0, false), null, null, ""), false));
        u7.k kVar = u7.k.C;
        dy dyVar = kVar.f33314h.f7775m;
        dyVar.getClass();
        kVar.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (dyVar.f7456a) {
            try {
                if (dyVar.f7458c == 3) {
                    if (dyVar.f7457b + ((Long) v7.r.f34166e.f34169c.a(yl.h7)).longValue() <= jCurrentTimeMillis) {
                        dyVar.f7458c = 1;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        kVar.f33316k.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (dyVar.f7456a) {
            try {
                if (dyVar.f7458c != 2) {
                    return;
                }
                dyVar.f7458c = 3;
                if (dyVar.f7458c == 3) {
                    dyVar.f7457b = jCurrentTimeMillis2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
