package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Looper;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o02 extends ez1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zi1 f11082i;
    public final sq0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final bc1 f11083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f11084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f11086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public wt1 f11090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x4 f11091s;

    public /* synthetic */ o02(x4 x4Var, zi1 zi1Var, sq0 sq0Var, bc1 bc1Var, int i4) {
        bc1 bc1Var2 = bc1.C;
        this.f11091s = x4Var;
        this.f11082i = zi1Var;
        this.j = sq0Var;
        this.f11083k = bc1Var2;
        this.f11084l = i4;
        this.f11085m = true;
        this.f11086n = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final synchronized void a(x4 x4Var) {
        this.f11091s = x4Var;
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void b(uz1 uz1Var) {
        m02 m02Var = (m02) uz1Var;
        if (m02Var.T) {
            for (r02 r02Var : m02Var.Q) {
                r02Var.g();
                if (r02Var.f12225g != null) {
                    r02Var.f12225g = null;
                    r02Var.f12224f = null;
                }
            }
        }
        zq0 zq0Var = m02Var.F;
        e0 e0Var = (e0) zq0Var.f15753c;
        if (e0Var != null) {
            e0Var.a(true);
        }
        j0 j0Var = (j0) zq0Var.f15752b;
        j0Var.execute(new g(m02Var, 1));
        ((ExecutorService) ((Executor) j0Var.f9232b)).shutdown();
        m02Var.K.removeCallbacksAndMessages(null);
        m02Var.N = null;
        m02Var.f10422d0 = true;
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final uz1 c(vz1 vz1Var, w wVar, long j) {
        yj1 yj1VarMo47zza = this.f11082i.mo47zza();
        wt1 wt1Var = this.f11090r;
        if (wt1Var != null) {
            yj1VarMo47zza.m(wt1Var);
        }
        i2 i2Var = f().f14424b;
        i2Var.getClass();
        Uri uri = i2Var.f8879a;
        this.f7813g.getClass();
        return new m02(uri, yj1VarMo47zza, new ju0((s2) this.j.f12909b), this.f11083k, new bc0(23, (CopyOnWriteArrayList) this.f7810d.f6536c, vz1Var, false), new u50(29, (CopyOnWriteArrayList) this.f7809c.f13492c, vz1Var), this, wVar, this.f11084l, zr0.u(-9223372036854775807L));
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final synchronized x4 f() {
        return this.f11091s;
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void h(wt1 wt1Var) {
        this.f11090r = wt1Var;
        Looper.myLooper().getClass();
        this.f7813g.getClass();
        t();
    }

    public final void s(long j, c3 c3Var, boolean z2) {
        if (this.f11089q && c3Var.zzm()) {
            return;
        }
        this.f11089q = !c3Var.zzm();
        if (j == -9223372036854775807L) {
            j = this.f11086n;
        }
        boolean zZzb = c3Var.zzb();
        if (!this.f11085m && this.f11086n == j && this.f11087o == zZzb && this.f11088p == z2) {
            return;
        }
        this.f11086n = j;
        this.f11087o = zZzb;
        this.f11088p = z2;
        this.f11085m = false;
        t();
    }

    public final void t() {
        long j = this.f11086n;
        boolean z2 = this.f11087o;
        boolean z8 = this.f11088p;
        x4 x4VarF = f();
        oh v02Var = new v02(j, j, z2, x4VarF, z8 ? x4VarF.f14425c : null);
        if (this.f11085m) {
            v02Var = new n02(v02Var);
        }
        k(v02Var);
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void j() {
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void r() {
    }
}
