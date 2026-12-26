package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s60 implements k70, l90, x80, r70, ei {
    public ScheduledFuture C;
    public final String E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s70 f12691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l80 f12692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hq0 f12693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f12694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f12695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final za1 f12696f = new za1();
    public final AtomicBoolean D = new AtomicBoolean();

    public s60(s70 s70Var, hq0 hq0Var, ScheduledExecutorService scheduledExecutorService, jy jyVar, String str, l80 l80Var) {
        this.f12691a = s70Var;
        this.f12693c = hq0Var;
        this.f12694d = scheduledExecutorService;
        this.f12695e = jyVar;
        this.E = str;
        this.f12692b = l80Var;
    }

    @Override // com.google.android.gms.internal.ads.r70
    public final synchronized void e(v7.z1 z1Var) {
        try {
            za1 za1Var = this.f12696f;
            if (za1Var.isDone()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.C;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            za1Var.f(new Exception());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void j() {
        hq0 hq0Var = this.f12693c;
        if (hq0Var.f8737e == 3) {
            return;
        }
        int i4 = hq0Var.Y;
        if (i4 == 0 || i4 == 1) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.pd)).booleanValue() && this.E.equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                return;
            }
            this.f12691a.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final void s(di diVar) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.pd)).booleanValue() && this.E.equals("com.google.ads.mediation.admob.AdMobAdapter") && diVar.j && this.D.compareAndSet(false, true) && this.f12693c.f8737e != 3) {
            z7.z.k("Full screen 1px impression occurred");
            this.f12691a.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.x80
    public final synchronized void w() {
        if (this.f12693c.f8737e == 4) {
            this.f12691a.c();
            return;
        }
        za1 za1Var = this.f12696f;
        if (za1Var.isDone()) {
            return;
        }
        ScheduledFuture scheduledFuture = this.C;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        za1Var.d(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.l90
    public final void zzg() {
        hq0 hq0Var = this.f12693c;
        int i4 = hq0Var.f8737e;
        if (i4 == 3) {
            return;
        }
        if (i4 == 4) {
            this.f12692b.c();
            return;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15145p2)).booleanValue() && hq0Var.Y == 2) {
            int i10 = hq0Var.f8758q;
            if (i10 == 0) {
                this.f12691a.c();
                return;
            }
            ry0 ry0Var = new ry0(this, 15);
            za1 za1Var = this.f12696f;
            za1Var.a(new ka1(0, za1Var, ry0Var), this.f12695e);
            this.C = this.f12694d.schedule(new g40(this, 5), i10, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void i() {
    }

    @Override // com.google.android.gms.internal.ads.x80
    public final void k() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void t() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.l90
    public final void zzh() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void y(vv vvVar, String str, String str2) {
    }
}
