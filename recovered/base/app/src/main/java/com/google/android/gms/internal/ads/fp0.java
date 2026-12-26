package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fp0 extends v7.j0 implements y7.k, ui {
    public final a8.a C;
    public final se0 D;
    public r40 F;
    public t40 G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q20 f8061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8062b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final cp0 f8065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bp0 f8066f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AtomicBoolean f8063c = new AtomicBoolean();
    public long E = -1;

    public fp0(q20 q20Var, Context context, String str, cp0 cp0Var, bp0 bp0Var, a8.a aVar, se0 se0Var) {
        this.f8061a = q20Var;
        this.f8062b = context;
        this.f8064d = str;
        this.f8065e = cp0Var;
        this.f8066f = bp0Var;
        this.C = aVar;
        this.D = se0Var;
        bp0Var.f6646f.set(this);
    }

    @Override // v7.k0
    public final synchronized v7.a2 B() {
        return null;
    }

    @Override // v7.k0
    public final synchronized void D1(v7.y2 y2Var) {
    }

    @Override // v7.k0
    public final synchronized void G0(v7.e3 e3Var) {
        w8.z.d("setAdSize must be called on the main UI thread.");
    }

    @Override // v7.k0
    public final long N() {
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    @Override // v7.k0
    public final synchronized boolean P1(v7.b3 b3Var) {
        boolean z2;
        try {
            if (!b3Var.f()) {
                if (((Boolean) an.f6281d.o()).booleanValue()) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (this.C.f276c < ((Integer) v7.r.f34166e.f34169c.a(yl.Yc)).intValue() || !z2) {
                    w8.z.d("loadAd must be called on the main UI thread.");
                }
            }
            z7.d0 d0Var = u7.k.C.f33309c;
            if (z7.d0.h(this.f8062b) && b3Var.O == null) {
                int i4 = z7.z.f37050b;
                a8.m.c("Failed to load the ad because app ID is missing.");
                this.f8066f.m(s80.M(4, null, null));
                return false;
            }
            if (s()) {
                return false;
            }
            this.f8063c = new AtomicBoolean();
            return this.f8065e.a(b3Var, this.f8064d, new dp0(), new fl0(this, 2));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // v7.k0
    public final void R1(v7.h3 h3Var) {
        this.f8065e.f6962i.f12133i = h3Var;
    }

    @Override // v7.k0
    public final synchronized void W2(fm fmVar) {
    }

    @Override // v7.k0
    public final synchronized String a() {
        return null;
    }

    @Override // v7.k0
    public final synchronized boolean d() {
        return false;
    }

    @Override // v7.k0
    public final v7.v0 g() {
        return null;
    }

    @Override // y7.k
    public final synchronized void g1() {
        t40 t40Var = this.G;
        if (t40Var != null) {
            u7.k.C.f33316k.getClass();
            t40Var.e(1, SystemClock.elapsedRealtime() - this.E);
        }
    }

    @Override // v7.k0
    public final void g2(bj bjVar) {
        this.f8066f.f6642b.set(bjVar);
    }

    @Override // v7.k0
    public final synchronized void h() {
        w8.z.d("destroy must be called on the main UI thread.");
        t40 t40Var = this.G;
        if (t40Var != null) {
            t40Var.d();
        }
    }

    @Override // v7.k0
    public final synchronized void h2(boolean z2) {
    }

    @Override // v7.k0
    public final synchronized String i() {
        return this.f8064d;
    }

    public final synchronized void i4(int i4) {
        try {
            if (this.f8063c.compareAndSet(false, true)) {
                this.f8066f.g();
                r40 r40Var = this.F;
                if (r40Var != null) {
                    u7.k.C.f33313g.j(r40Var);
                }
                if (this.G != null) {
                    long jElapsedRealtime = -1;
                    if (this.E != -1) {
                        u7.k.C.f33316k.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime() - this.E;
                    }
                    this.G.e(i4, jElapsedRealtime);
                }
                h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // v7.k0
    public final synchronized void o3(v7.y0 y0Var) {
    }

    @Override // v7.k0
    public final v7.x p() {
        return null;
    }

    @Override // v7.k0
    public final synchronized boolean s() {
        ListenableFuture listenableFuture;
        listenableFuture = this.f8065e.j;
        return (listenableFuture == null || listenableFuture.isDone()) ? false : true;
    }

    @Override // y7.k
    public final void t2(int i4) {
        if (i4 == 0) {
            throw null;
        }
        int i10 = i4 - 1;
        if (i10 == 0) {
            i4(2);
            return;
        }
        if (i10 == 1) {
            i4(4);
        } else if (i10 != 2) {
            i4(6);
        } else {
            i4(3);
        }
    }

    @Override // v7.k0
    public final e9.a zza() {
        return null;
    }

    @Override // v7.k0
    public final boolean zzc() {
        return false;
    }

    @Override // v7.k0
    public final synchronized void zze() {
        w8.z.d("pause must be called on the main UI thread.");
    }

    @Override // v7.k0
    public final synchronized void zzf() {
        w8.z.d("resume must be called on the main UI thread.");
    }

    @Override // y7.k
    public final synchronized void zzh() {
        if (this.G != null) {
            u7.k kVar = u7.k.C;
            kVar.f33316k.getClass();
            this.E = SystemClock.elapsedRealtime();
            int i4 = this.G.f13099m;
            if (i4 > 0) {
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f8061a.f11841d.zzb();
                b9.a aVar = kVar.f33316k;
                r40 r40Var = new r40(scheduledExecutorService, aVar);
                this.F = r40Var;
                ep0 ep0Var = new ep0(this, 0);
                synchronized (r40Var) {
                    r40Var.f12311f = ep0Var;
                    aVar.getClass();
                    long j = i4;
                    r40Var.f12309d = SystemClock.elapsedRealtime() + j;
                    r40Var.f12308c = scheduledExecutorService.schedule(ep0Var, j, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    @Override // v7.k0
    public final Bundle zzj() {
        return new Bundle();
    }

    @Override // v7.k0
    public final synchronized void zzk() {
    }

    @Override // v7.k0
    public final synchronized void zzl() {
    }

    @Override // v7.k0
    public final synchronized v7.e3 zzm() {
        return null;
    }

    @Override // v7.k0
    public final synchronized String zzr() {
        return null;
    }

    @Override // v7.k0
    public final synchronized v7.w1 zzs() {
        return null;
    }

    @Override // v7.k0
    public final void I0() {
    }

    @Override // y7.k
    public final void J0() {
    }

    @Override // y7.k
    public final void M1() {
    }

    @Override // y7.k
    public final void O3() {
    }

    @Override // y7.k
    public final void Z() {
    }

    @Override // y7.k
    public final void i0() {
    }

    @Override // v7.k0
    public final void k2() {
    }

    @Override // y7.k
    public final void m0() {
    }

    @Override // v7.k0
    public final void q() {
    }

    @Override // y7.k
    public final void u0() {
    }

    @Override // y7.k
    public final void z1() {
    }

    @Override // v7.k0
    public final void zzo() {
    }

    @Override // v7.k0
    public final void zzp() {
    }

    @Override // v7.k0
    public final void L1(v7.r1 r1Var) {
    }

    @Override // v7.k0
    public final void M2(yv yvVar) {
    }

    @Override // v7.k0
    public final void U2(String str) {
    }

    @Override // v7.k0
    public final void V(boolean z2) {
    }

    @Override // v7.k0
    public final void Z1(v7.a1 a1Var) {
    }

    @Override // v7.k0
    public final void b4(v7.x xVar) {
    }

    @Override // v7.k0
    public final void c0(long j) {
    }

    @Override // v7.k0
    public final void e3(v7.v0 v0Var) {
    }

    @Override // v7.k0
    public final void h0(e9.a aVar) {
    }

    @Override // v7.k0
    public final void k0(v7.u uVar) {
    }

    @Override // v7.k0
    public final void R3(v7.b3 b3Var, v7.a0 a0Var) {
    }
}
