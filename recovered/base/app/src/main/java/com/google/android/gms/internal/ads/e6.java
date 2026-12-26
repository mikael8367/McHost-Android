package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e6 implements h7, f0.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f7563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f7566d;

    public e6(String str, byte[] bArr, long j, long j10) {
        this.f7565c = str;
        this.f7566d = bArr;
        this.f7563a = j;
        this.f7564b = j10;
    }

    public static e6 a(ab.g gVar, byte[] bArr, boolean z2) {
        gVar.i();
        ((hd) gVar.f348c).f8615c.f14160b = rc.e(bArr);
        List list = (List) gVar.p(Optional.empty());
        long jLongValue = ((Long) list.get(0)).longValue();
        long jLongValue2 = ((Long) list.get(1)).longValue();
        long jLongValue3 = ((Long) list.get(2)).longValue();
        gVar.q(jLongValue, Optional.empty());
        byte[] bArrS = s80.s();
        String strG = j81.f9320d.g(bArrS.length, bArrS);
        int length = strG.length();
        String str = true != z2 ? "" : "-s";
        String strJ = a4.a.j(new StringBuilder(str.length() + length + 12), "3.960507516.", strG, str);
        e6 e6Var = new e6();
        e6Var.f7566d = gVar;
        e6Var.f7563a = jLongValue2;
        e6Var.f7564b = jLongValue3;
        e6Var.f7565c = strJ;
        return e6Var;
    }

    @Override // f0.m
    public boolean b(long j, f0.t tVar) {
        q1.r rVar = (q1.r) ((e0.g) this.f7565c).invoke();
        if (rVar == null) {
            return false;
        }
        f0.b1 b1Var = (f0.b1) this.f7566d;
        long j10 = this.f7564b;
        if (!rVar.i()) {
            return false;
        }
        f0.d1 d1Var = (f0.d1) b1Var;
        bf.e3 e3Var = d1Var.f21286f;
        if (e3Var != null) {
            e3Var.f(Boolean.FALSE, rVar, new c1.c(j), tVar);
        }
        this.f7563a = j;
        return f0.e1.a(d1Var, j10);
    }

    @Override // com.google.android.gms.internal.ads.h7
    public long c(q2 q2Var) {
        long j = this.f7564b;
        if (j < 0) {
            return -1L;
        }
        this.f7564b = -1L;
        return -(j + 2);
    }

    @Override // com.google.android.gms.internal.ads.h7
    public void d(long j) {
        long[] jArr = (long[]) ((zu) this.f7566d).f15778a;
        this.f7564b = jArr[zr0.s(jArr, j, true)];
    }

    public boolean e(long j, boolean z2, boolean z8) {
        x9.k3 k3Var = (x9.k3) this.f7566d;
        k3Var.x();
        k3Var.y();
        x9.j1 j1Var = (x9.j1) k3Var.f20791a;
        boolean zA = j1Var.a();
        x9.t0 t0Var = j1Var.f35599f;
        if (zA) {
            x9.a1 a1Var = j1Var.f35598e;
            x9.j1.j(a1Var);
            x9.z0 z0Var = a1Var.L;
            j1Var.G.getClass();
            z0Var.b(System.currentTimeMillis());
        }
        long j10 = j - this.f7563a;
        if (!z2 && j10 < 1000) {
            x9.j1.l(t0Var);
            t0Var.J.f(Long.valueOf(j10), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z8) {
            j10 = j - this.f7564b;
            this.f7564b = j;
        }
        x9.j1.l(t0Var);
        t0Var.J.f(Long.valueOf(j10), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j10);
        boolean z10 = !j1Var.f35597d.O();
        x9.u2 u2Var = j1Var.H;
        x9.j1.k(u2Var);
        x9.e4.u0(u2Var.B(z10), bundle, true);
        if (!z8) {
            x9.k2 k2Var = j1Var.I;
            x9.j1.k(k2Var);
            k2Var.F("auto", bundle, "_e");
        }
        this.f7563a = j;
        x9.j3 j3Var = (x9.j3) this.f7565c;
        j3Var.c();
        j3Var.b(((Long) x9.e0.f35487p0.a(null)).longValue());
        return true;
    }

    @Override // f0.m
    public void h() {
        f0.z zVar = ((f0.d1) ((f0.b1) this.f7566d)).f21288h;
        if (zVar != null) {
            zVar.invoke();
        }
    }

    @Override // f0.m
    public boolean i(long j, f0.t tVar) {
        q1.r rVar = (q1.r) ((e0.g) this.f7565c).invoke();
        if (rVar == null) {
            return true;
        }
        f0.b1 b1Var = (f0.b1) this.f7566d;
        long j10 = this.f7564b;
        if (!rVar.i() || !f0.e1.a(b1Var, j10)) {
            return false;
        }
        if (!((f0.d1) b1Var).b(rVar, j, this.f7563a, tVar, false)) {
            return true;
        }
        this.f7563a = j;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.h7
    public c3 zzc() {
        iz.N(this.f7563a != -1);
        return new t2((u2) this.f7565c, 0, this.f7563a);
    }

    public e6(long j) {
        iz.N(((v) this.f7565c) == null);
        this.f7563a = j;
        this.f7564b = j + 65536;
    }
}
