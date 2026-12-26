package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f11821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j1 f11822b = new j1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bi.b f11823c = new bi.b(5, (byte) 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bi.b f11824d = new bi.b(5, (byte) 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f11825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l1 f11826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u0 f11827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11829i;
    public long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public sr f11830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final oa0 f11832m;

    public q1(oa0 oa0Var, k1 k1Var, l1 l1Var, u0 u0Var) {
        this.f11832m = oa0Var;
        this.f11821a = k1Var;
        this.f11826f = l1Var;
        this.f11827g = u0Var;
        b2 b2Var = new b2();
        int i4 = 16;
        if (Integer.bitCount(16) != 1) {
            int iHighestOneBit = Integer.highestOneBit(15);
            i4 = iHighestOneBit + iHighestOneBit;
        }
        b2Var.f6412b = 0;
        b2Var.f6413c = -1;
        b2Var.f6414d = 0;
        b2Var.f6416f = new long[i4];
        b2Var.f6415e = i4 - 1;
        this.f11825e = b2Var;
        this.f11828h = -9223372036854775807L;
        this.f11830k = sr.f12910d;
        this.f11829i = -9223372036854775807L;
        this.j = -9223372036854775807L;
    }

    public final void a(long j, long j10) {
        oa0 oa0Var = this.f11832m;
        r0 r0Var = (r0) oa0Var.f11259c;
        while (true) {
            b2 b2Var = this.f11825e;
            int i4 = b2Var.f6414d;
            if (i4 == 0) {
                return;
            }
            if (i4 == 0) {
                throw new NoSuchElementException();
            }
            long j11 = ((long[]) b2Var.f6416f)[b2Var.f6412b];
            Long l10 = (Long) this.f11824d.p(j11);
            if (l10 != null && l10.longValue() != this.f11831l) {
                this.f11831l = l10.longValue();
                this.f11821a.a(2);
            }
            u0 u0Var = this.f11827g;
            u0Var.a(1000 * j11);
            long j12 = this.f11831l;
            long jB = u0Var.b();
            long j13 = u0Var.f13394h;
            k1 k1Var = this.f11821a;
            j1 j1Var = this.f11822b;
            int iE = k1Var.e(j11, j, j10, j12, false, false, jB, j13, j1Var);
            if (iE != 5 && iE != 4) {
                this.f11826f.a(j11, j1Var.f9240a);
            }
            if (iE == 0 || iE == 1) {
                this.f11829i = j11;
                long jK = b2Var.k();
                sr srVar = (sr) this.f11823c.p(jK);
                if (srVar != null && !srVar.equals(sr.f12910d) && !srVar.equals(this.f11830k)) {
                    this.f11830k = srVar;
                    nx1 nx1Var = new nx1();
                    nx1Var.f11044u = srVar.f12911a;
                    nx1Var.f11045v = srVar.f12912b;
                    nx1Var.e("video/raw");
                    oa0Var.f11258b = new jy1(nx1Var);
                    r0Var.j.execute(new q0(oa0Var, srVar));
                }
                long jNanoTime = iE == 0 ? System.nanoTime() : j1Var.f9241b;
                int i10 = k1Var.f9600d;
                k1Var.f9600d = 3;
                k1Var.f9604h.getClass();
                k1Var.f9602f = zr0.u(SystemClock.elapsedRealtime());
                if ((i10 != 3) && r0Var.f12207f != null) {
                    r0Var.j.execute(new q0(oa0Var, 0));
                }
                jy1 jy1Var = (jy1) oa0Var.f11258b;
                long j14 = jNanoTime;
                r0Var.f12211k.a(jK, j14, jy1Var == null ? new jy1(new nx1()) : jy1Var, null);
                x0 x0Var = (x0) r0Var.f12205d.remove();
                x0Var.f14372c.w0(x0Var.f14370a, x0Var.f14371b, j14);
            } else if (iE == 2 || iE == 3) {
                this.f11829i = j11;
                b2Var.k();
                r0Var.j.execute(new q0(oa0Var, 1));
                ((x0) r0Var.f12205d.remove()).a();
            } else if (iE != 4) {
                return;
            } else {
                this.f11829i = j11;
            }
        }
    }
}
