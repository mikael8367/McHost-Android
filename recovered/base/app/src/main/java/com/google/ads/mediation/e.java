package com.google.ads.mediation;

import a8.m;
import android.os.RemoteException;
import c8.s;
import com.google.android.gms.internal.ads.ps;
import com.google.android.gms.internal.ads.ry0;
import com.google.android.gms.internal.ads.zq0;
import p7.k;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractAdViewAdapter f5848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f5849b;

    public e(AbstractAdViewAdapter abstractAdViewAdapter, s sVar) {
        this.f5848a = abstractAdViewAdapter;
        this.f5849b = sVar;
    }

    @Override // p7.b
    public final void b() {
        zq0 zq0Var = (zq0) this.f5849b;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        m.a("Adapter called onAdClosed.");
        try {
            ((ps) zq0Var.f15752b).zzf();
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p7.b
    public final void e(k kVar) {
        ((zq0) this.f5849b).l(kVar);
    }

    @Override // p7.b
    public final void f() {
        zq0 zq0Var = (zq0) this.f5849b;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        a aVar = (a) zq0Var.f15753c;
        if (((ry0) zq0Var.f15754d) == null) {
            if (aVar == null) {
                m.i("#007 Could not call remote method.", null);
                return;
            } else if (!aVar.f5842m) {
                m.a("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
                return;
            }
        }
        m.a("Adapter called onAdImpression.");
        try {
            ((ps) zq0Var.f15752b).zzk();
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p7.b
    public final void h() {
        zq0 zq0Var = (zq0) this.f5849b;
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
        zq0 zq0Var = (zq0) this.f5849b;
        zq0Var.getClass();
        z.d("#008 Must be called on the main UI thread.");
        a aVar = (a) zq0Var.f15753c;
        if (((ry0) zq0Var.f15754d) == null) {
            if (aVar == null) {
                m.i("#007 Could not call remote method.", null);
                return;
            } else if (!aVar.f5843n) {
                m.a("Could not call onAdClicked since setOverrideClickHandling is not set to true");
                return;
            }
        }
        m.a("Adapter called onAdClicked.");
        try {
            ((ps) zq0Var.f15752b).zze();
        } catch (RemoteException e10) {
            m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // p7.b
    public final void g() {
    }
}
