package com.google.ads.mediation;

import a8.m;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import c8.l;
import c8.q;
import c8.v;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.ct;
import com.google.android.gms.internal.ads.gp;
import com.google.android.gms.internal.ads.hp;
import com.google.android.gms.internal.ads.ip;
import com.google.android.gms.internal.ads.xn;
import com.google.android.gms.internal.ads.zq;
import com.google.android.gms.internal.ads.zq0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p7.f;
import p7.g;
import p7.h;
import p7.s;
import p7.t;
import v7.a2;
import v7.d2;
import v7.g0;
import v7.k0;
import v7.p;
import v7.y2;
import v7.z2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private p7.d adLoader;
    protected h mAdView;
    protected b8.a mInterstitialAd;

    public f buildAdRequest(Context context, c8.f fVar, Bundle bundle, Bundle bundle2) {
        p7.e eVar = new p7.e(2);
        d2 d2Var = (d2) eVar.f20791a;
        Set setD = fVar.d();
        if (setD != null) {
            Iterator it = setD.iterator();
            while (it.hasNext()) {
                d2Var.f34036a.add((String) it.next());
            }
        }
        if (fVar.c()) {
            a8.f fVar2 = p.f34156g.f34157a;
            d2Var.f34039d.add(a8.f.c(context));
        }
        if (fVar.a() != -1) {
            d2Var.f34045k = fVar.a() != 1 ? 0 : 1;
        }
        d2Var.f34046l = fVar.b();
        eVar.k(buildExtrasBundle(bundle, bundle2));
        return new f(eVar);
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    public b8.a getInterstitialAd() {
        return this.mInterstitialAd;
    }

    public a2 getVideoController() {
        a2 a2Var;
        h hVar = this.mAdView;
        if (hVar == null) {
            return null;
        }
        s sVar = hVar.f29753a.f34075c;
        synchronized (sVar.f29764a) {
            a2Var = sVar.f29765b;
        }
        return a2Var;
    }

    public p7.c newAdLoader(Context context, String str) {
        return new p7.c(context, str);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, c8.g, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onDestroy() {
        h hVar = this.mAdView;
        if (hVar != null) {
            hVar.a();
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    public void onImmersiveModeUpdated(boolean z2) {
        b8.a aVar = this.mInterstitialAd;
        if (aVar != null) {
            try {
                k0 k0Var = ((zq) aVar).f15747c;
                if (k0Var != null) {
                    k0Var.V(z2);
                }
            } catch (RemoteException e10) {
                m.i("#007 Could not call remote method.", e10);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, c8.g, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        h hVar = this.mAdView;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, c8.g, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        h hVar = this.mAdView;
        if (hVar != null) {
            hVar.d();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, l lVar, Bundle bundle, g gVar, c8.f fVar, Bundle bundle2) {
        h hVar = new h(context);
        this.mAdView = hVar;
        hVar.setAdSize(new g(gVar.f29742a, gVar.f29743b));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new b(this, lVar));
        this.mAdView.b(buildAdRequest(context, fVar, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, q qVar, Bundle bundle, c8.f fVar, Bundle bundle2) {
        b8.a.a(context, getAdUnitId(bundle), buildAdRequest(context, fVar, bundle2, bundle), new c(this, qVar));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, c8.s sVar, Bundle bundle, v vVar, Bundle bundle2) {
        s7.c cVar;
        f8.c cVar2;
        e eVar = new e(this, sVar);
        p7.c cVarNewAdLoader = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER));
        cVarNewAdLoader.getClass();
        g0 g0Var = cVarNewAdLoader.f29735b;
        try {
            g0Var.u3(new z2(eVar));
        } catch (RemoteException e10) {
            m.g("Failed to set AdListener.", e10);
        }
        ct ctVar = (ct) vVar;
        ctVar.getClass();
        s7.c cVar3 = new s7.c();
        xn xnVar = ctVar.f6993d;
        int i4 = 3;
        if (xnVar == null) {
            cVar = new s7.c(cVar3);
        } else {
            int i10 = xnVar.f14598a;
            if (i10 == 2) {
                cVar3.f32068e = xnVar.f14602e;
            } else {
                if (i10 != 3) {
                    if (i10 == 4) {
                        cVar3.f32070g = xnVar.C;
                        cVar3.f32066c = xnVar.D;
                    }
                }
                y2 y2Var = xnVar.f14603f;
                if (y2Var != null) {
                    cVar3.f32069f = new t(y2Var);
                }
                cVar3.f32068e = xnVar.f14602e;
            }
            cVar3.f32064a = xnVar.f14599b;
            cVar3.f32065b = xnVar.f14600c;
            cVar3.f32067d = xnVar.f14601d;
            cVar = new s7.c(cVar3);
        }
        try {
            g0Var.q2(new xn(cVar));
        } catch (RemoteException e11) {
            m.g("Failed to specify native ad options", e11);
        }
        HashMap map = ctVar.f6996g;
        ArrayList arrayList = ctVar.f6994e;
        xn xnVar2 = ctVar.f6993d;
        f8.c cVar4 = new f8.c();
        if (xnVar2 == null) {
            cVar2 = new f8.c(cVar4);
        } else {
            int i11 = xnVar2.f14598a;
            if (i11 == 2) {
                cVar4.f21663d = xnVar2.f14602e;
            } else {
                if (i11 != 3) {
                    if (i11 == 4) {
                        cVar4.f21665f = xnVar2.C;
                        cVar4.f21661b = xnVar2.D;
                        int i12 = xnVar2.E;
                        cVar4.f21666g = xnVar2.F;
                        cVar4.f21667h = i12;
                        int i13 = xnVar2.G;
                        if (i13 == 0) {
                            i4 = 1;
                        } else if (i13 != 2) {
                            if (i13 == 1) {
                                i4 = 2;
                            } else {
                                i4 = 1;
                            }
                        }
                        cVar4.f21668i = i4;
                    }
                }
                y2 y2Var2 = xnVar2.f14603f;
                if (y2Var2 != null) {
                    cVar4.f21664e = new t(y2Var2);
                }
                cVar4.f21663d = xnVar2.f14602e;
            }
            cVar4.f21660a = xnVar2.f14599b;
            cVar4.f21662c = xnVar2.f14601d;
            cVar2 = new f8.c(cVar4);
        }
        cVarNewAdLoader.b(cVar2);
        if (arrayList.contains("6")) {
            try {
                g0Var.y1(new ip(eVar, 0));
            } catch (RemoteException e12) {
                m.g("Failed to add google native ad listener", e12);
            }
        }
        if (arrayList.contains("3")) {
            for (String str : map.keySet()) {
                gp gpVar = null;
                e eVar2 = true != ((Boolean) map.get(str)).booleanValue() ? null : eVar;
                zq0 zq0Var = new zq0(8, eVar, eVar2);
                try {
                    hp hpVar = new hp(zq0Var);
                    if (eVar2 != null) {
                        gpVar = new gp(zq0Var);
                    }
                    g0Var.S1(str, hpVar, gpVar);
                } catch (RemoteException e13) {
                    m.g("Failed to add custom template ad listener", e13);
                }
            }
        }
        p7.d dVarA = cVarNewAdLoader.a();
        this.adLoader = dVarA;
        dVarA.a(buildAdRequest(context, vVar, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        b8.a aVar = this.mInterstitialAd;
        if (aVar != null) {
            aVar.b(null);
        }
    }
}
