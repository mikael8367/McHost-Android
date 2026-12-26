package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pl0 extends v7.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zq0 f11675a;

    public pl0(Context context, q20 q20Var, qq0 qq0Var, mb0 mb0Var, v7.x xVar) {
        zq0 zq0Var = new zq0(mb0Var, (se0) q20Var.f11856m.zzb());
        ((rl0) zq0Var.f15753c).f12434a.set(xVar);
        fj fjVar = new fj();
        fjVar.f8022b = q20Var;
        fjVar.f8025e = context;
        fjVar.f8023c = zq0Var;
        fjVar.f8021a = qq0Var;
        fjVar.f8024d = q20Var.c();
        qq0Var.f12141r = (rl0) zq0Var.f15753c;
        this.f11675a = new zq0(26, fjVar, qq0Var.f12127c);
    }

    @Override // v7.d0
    public final void m1(v7.b3 b3Var) {
        this.f11675a.s(b3Var, 1);
    }

    @Override // v7.d0
    public final synchronized void u1(v7.b3 b3Var, int i4) {
        this.f11675a.s(b3Var, i4);
    }

    @Override // v7.d0
    public final synchronized String zzf() {
        String str;
        zq0 zq0Var = this.f11675a;
        synchronized (zq0Var) {
            str = null;
            try {
                h70 h70Var = (h70) zq0Var.f15754d;
                str = h70Var != null ? h70Var.f8581a : null;
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            }
        }
        return str;
    }

    @Override // v7.d0
    public final synchronized boolean zzg() {
        boolean z2;
        zq0 zq0Var = this.f11675a;
        synchronized (zq0Var) {
            try {
                x50 x50Var = (x50) ((fj) zq0Var.f15752b).f8026f;
                z2 = x50Var != null && x50Var.f14445c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z2;
    }

    @Override // v7.d0
    public final synchronized String zzh() {
        String str;
        zq0 zq0Var = this.f11675a;
        synchronized (zq0Var) {
            str = null;
            try {
                h70 h70Var = (h70) zq0Var.f15754d;
                str = h70Var != null ? h70Var.f8581a : null;
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            }
        }
        return str;
    }
}
