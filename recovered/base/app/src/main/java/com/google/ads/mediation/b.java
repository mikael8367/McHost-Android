package com.google.ads.mediation;

import a8.m;
import android.os.RemoteException;
import c8.l;
import com.google.android.gms.internal.ads.ps;
import com.google.android.gms.internal.ads.zq0;
import p7.k;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p7.b implements q7.d, v7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f5844a;

    public b(AbstractAdViewAdapter abstractAdViewAdapter, l lVar) {
        this.f5844a = lVar;
    }

    @Override // p7.b
    public final void b() {
        zq0 zq0Var = (zq0) this.f5844a;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        m.a("Adapter called onAdClosed.");
        try {
            ((ps) zq0Var.f15752b).zzf();
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // q7.d
    public final void c(String str, String str2) {
        zq0 zq0Var = (zq0) this.f5844a;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        m.a("Adapter called onAppEvent.");
        try {
            ((ps) zq0Var.f15752b).z3(str, str2);
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p7.b
    public final void e(k kVar) {
        ((zq0) this.f5844a).j(kVar);
    }

    @Override // p7.b
    public final void g() {
        zq0 zq0Var = (zq0) this.f5844a;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        m.a("Adapter called onAdLoaded.");
        try {
            ((ps) zq0Var.f15752b).zzj();
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p7.b
    public final void h() {
        zq0 zq0Var = (zq0) this.f5844a;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        m.a("Adapter called onAdOpened.");
        try {
            ((ps) zq0Var.f15752b).zzi();
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p7.b, v7.a
    public final void u() {
        zq0 zq0Var = (zq0) this.f5844a;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        m.a("Adapter called onAdClicked.");
        try {
            ((ps) zq0Var.f15752b).zze();
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }
}
