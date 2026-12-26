package com.google.ads.mediation;

import a8.m;
import android.os.RemoteException;
import c8.q;
import com.google.android.gms.internal.ads.ps;
import com.google.android.gms.internal.ads.zq;
import com.google.android.gms.internal.ads.zq0;
import p7.k;
import v7.k0;
import v7.s;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b8.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractAdViewAdapter f5845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f5846e;

    public c(AbstractAdViewAdapter abstractAdViewAdapter, q qVar) {
        this.f5845d = abstractAdViewAdapter;
        this.f5846e = qVar;
    }

    @Override // p7.u
    public final void a(k kVar) {
        ((zq0) this.f5846e).k(kVar);
    }

    @Override // p7.u
    public final void b(Object obj) {
        b8.a aVar = (b8.a) obj;
        AbstractAdViewAdapter abstractAdViewAdapter = this.f5845d;
        abstractAdViewAdapter.mInterstitialAd = aVar;
        q qVar = this.f5846e;
        d dVar = new d(abstractAdViewAdapter, qVar);
        zq zqVar = (zq) aVar;
        zqVar.getClass();
        try {
            k0 k0Var = zqVar.f15747c;
            if (k0Var != null) {
                k0Var.Z1(new s(dVar));
            }
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
        zq0 zq0Var = (zq0) qVar;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        m.a("Adapter called onAdLoaded.");
        try {
            ((ps) zq0Var.f15752b).zzj();
        } catch (RemoteException e11) {
            m.i("#007 Could not call remote method.", e11);
        }
    }
}
