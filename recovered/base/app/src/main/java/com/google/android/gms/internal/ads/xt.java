package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xt implements y7.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzbyy f14638a;

    public xt(zzbyy zzbyyVar) {
        this.f14638a = zzbyyVar;
    }

    @Override // y7.k
    public final void J0() {
        a8.m.a("AdMobCustomTabsAdapter overlay is stopped.");
    }

    @Override // y7.k
    public final void M1() {
        a8.m.a("AdMobCustomTabsAdapter overlay is paused.");
    }

    @Override // y7.k
    public final void O3() {
        a8.m.a("AdMobCustomTabsAdapter overlay is destroyed.");
    }

    @Override // y7.k
    public final void Z() {
        a8.m.a("AdMobCustomTabsAdapter overlay is started.");
    }

    @Override // y7.k
    public final void i0() {
        a8.m.a("Delay close AdMobCustomTabsAdapter overlay.");
    }

    @Override // y7.k
    public final void m0() {
        a8.m.a("AdMobCustomTabsAdapter overlay is resumed.");
    }

    @Override // y7.k
    public final void t2(int i4) {
        a8.m.a("AdMobCustomTabsAdapter overlay is closed.");
        zq0 zq0Var = (zq0) this.f14638a.f15876b;
        zq0Var.getClass();
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdClosed.");
        try {
            ((ps) zq0Var.f15752b).zzf();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // y7.k
    public final void u0() {
        a8.m.a("AdMobCustomTabsAdapter overlay is restarted.");
    }

    @Override // y7.k
    public final void z1() {
        a8.m.a("AdMobCustomTabsAdapter overlay is created.");
    }

    @Override // y7.k
    public final void zzh() {
        a8.m.a("Opening AdMobCustomTabsAdapter overlay.");
        zq0 zq0Var = (zq0) this.f14638a.f15876b;
        zq0Var.getClass();
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdOpened.");
        try {
            ((ps) zq0Var.f15752b).zzi();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // y7.k
    public final void g1() {
    }
}
