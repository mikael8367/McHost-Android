package com.google.android.gms.internal.p000firebaseauthapi;

import a4.a;
import com.google.android.gms.internal.ads.hc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i7 f16636a;

    public static int n(int i4, f1 f1Var) {
        int iR = r(i4 << 3);
        int iB = f1Var.b();
        return hc.x(iB, iB, iR);
    }

    public static int o(long j) {
        return a.d(9, j, 640) >>> 6;
    }

    public static int r(int i4) {
        return a.a(i4, 9, 352) >>> 6;
    }

    public static long s(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int u(int i4) {
        return (i4 >> 31) ^ (i4 << 1);
    }

    public abstract void a(byte b10);

    public abstract void b(int i4);

    public abstract void c(int i4, int i10);

    public abstract void d(int i4, long j);

    public abstract void e(int i4, f1 f1Var);

    public abstract void f(int i4, String str);

    public abstract void g(int i4, boolean z2);

    public abstract void h(long j);

    public abstract void i(byte[] bArr, int i4, int i10);

    public abstract void j(int i4);

    public abstract void k(int i4, int i10);

    public abstract void l(int i4, long j);

    public abstract void m(long j);

    public abstract void p(int i4);

    public abstract void q(int i4, int i10);

    public abstract void t(int i4, int i10);
}
