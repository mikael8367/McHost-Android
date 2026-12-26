package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class uo1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13654c;

    public static ro1 j(byte[] bArr, int i4, int i10) {
        ro1 ro1Var = new ro1(bArr, i4, i10);
        try {
            ro1Var.a(i10);
            return ro1Var;
        } catch (qp1 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static uo1 n(InputStream inputStream, int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException("bufferSize must be > 0");
        }
        if (inputStream != null) {
            return new com.google.android.gms.internal.measurement.t0(inputStream, i4);
        }
        com.google.android.gms.internal.measurement.s0 s0Var = new com.google.android.gms.internal.measurement.s0(com.google.android.gms.internal.measurement.n1.f17471a);
        try {
            s0Var.d(0);
            return s0Var;
        } catch (com.google.android.gms.internal.measurement.r1 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int q(int i4) {
        return (i4 >>> 1) ^ (-(i4 & 1));
    }

    public static long r(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public static long u(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static com.google.android.gms.internal.p000firebaseauthapi.j1 v(byte[] bArr, int i4, int i10) {
        com.google.android.gms.internal.p000firebaseauthapi.j1 j1Var = new com.google.android.gms.internal.p000firebaseauthapi.j1(bArr, i4, i10);
        try {
            j1Var.x(i10);
            return j1Var;
        } catch (com.google.android.gms.internal.p000firebaseauthapi.z1 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract void A(int i4);

    public abstract boolean B(int i4);

    public abstract double C();

    public abstract int D();

    public abstract void E(int i4);

    public abstract float F();

    public abstract int G();

    public abstract int H();

    public abstract long I();

    public abstract int J();

    public abstract long K();

    public abstract int L();

    public abstract int M();

    public abstract long N();

    public abstract int O();

    public abstract long P();

    public abstract boolean Q();

    public abstract long R();

    public abstract String S();

    public abstract String T();

    public abstract long U();

    public abstract oo1 V();

    public abstract com.google.android.gms.internal.measurement.q0 W();

    public abstract int X();

    public abstract long Y();

    public abstract byte[] Z();

    public abstract int a(int i4);

    public abstract int a0();

    public abstract void b(int i4);

    public abstract long b0();

    public abstract int c();

    public abstract int c0();

    public abstract int d(int i4);

    public abstract com.google.android.gms.internal.p000firebaseauthapi.i1 d0();

    public abstract void e(int i4);

    public abstract int e0();

    public abstract boolean f();

    public abstract long f0();

    public abstract int g();

    public abstract String g0();

    public abstract boolean h();

    public abstract int h0();

    public abstract int i();

    public abstract long i0();

    public abstract String j0();

    public abstract int k(byte[] bArr, int i4, int i10);

    public abstract int k0();

    public void l() throws qp1 {
        if (this.f13652a + this.f13653b >= 100) {
            throw new qp1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    public abstract long l0();

    public abstract void m(int i4);

    public abstract long m0();

    public abstract int n0();

    public void o() {
        boolean zB;
        do {
            int iT = t();
            if (iT == 0) {
                return;
            }
            l();
            this.f13653b++;
            zB = B(iT);
            this.f13653b--;
        } while (zB);
    }

    public abstract boolean o0();

    public void p() throws com.google.android.gms.internal.measurement.r1 {
        boolean zB;
        do {
            int iT = t();
            if (iT == 0) {
                return;
            }
            int i4 = this.f13652a;
            int i10 = this.f13653b;
            if (i4 + i10 >= 100) {
                throw new com.google.android.gms.internal.measurement.r1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f13653b = i10 + 1;
            zB = B(iT);
            this.f13653b--;
        } while (zB);
    }

    public abstract int p0();

    public abstract boolean q0();

    public abstract long r0();

    public abstract double s();

    public abstract int t();

    public abstract float w();

    public abstract int x(int i4);

    public abstract void y(int i4);

    public abstract int z();
}
