package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t3 f13439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l3 f13440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13447i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13448k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13449l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f13450m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long[] f13451n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f13452o;

    public u3(int i4, t3 t3Var, l3 l3Var, boolean z2) {
        int i10 = t3Var.f13082d;
        this.f13439a = t3Var;
        this.f13444f = z2;
        int iA = t3Var.a();
        boolean z8 = true;
        if (iA != 1) {
            if (iA == 2) {
                iA = 2;
            } else {
                z8 = false;
            }
        }
        iz.l(z8);
        int i11 = ((i4 / 10) + 48) | (((i4 % 10) + 48) << 8);
        this.f13441c = (iA == 2 ? 1667497984 : 1651965952) | i11;
        this.f13443e = zr0.w(i10, ((long) t3Var.f13080b) * 1000000, t3Var.f13081c, RoundingMode.DOWN);
        this.f13440b = l3Var;
        this.f13442d = iA == 2 ? 1650720768 | i11 : -1;
        this.f13450m = -1L;
        this.f13451n = new long[512];
        this.f13452o = new int[512];
        this.f13445g = i10;
    }

    public final b3 a(long j) {
        if (this.f13449l == 0) {
            d3 d3Var = new d3(0L, this.f13450m);
            return new b3(d3Var, d3Var);
        }
        int i4 = (int) (j / ((this.f13443e * ((long) 1)) / ((long) this.f13445g)));
        int iR = zr0.r(this.f13452o, i4, true, true);
        if (this.f13452o[iR] == i4) {
            d3 d3VarB = b(iR);
            return new b3(d3VarB, d3VarB);
        }
        d3 d3VarB2 = b(iR);
        int i10 = iR + 1;
        return i10 < this.f13451n.length ? new b3(d3VarB2, b(i10)) : new b3(d3VarB2, d3VarB2);
    }

    public final d3 b(int i4) {
        return new d3(((this.f13443e * ((long) 1)) / ((long) this.f13445g)) * ((long) this.f13452o[i4]), this.f13451n[i4]);
    }
}
