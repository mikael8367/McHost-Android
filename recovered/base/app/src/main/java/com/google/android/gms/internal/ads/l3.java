package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface l3 {
    default void a(int i4, bn0 bn0Var) {
        f(bn0Var, i4, 0);
    }

    void b(jy1 jy1Var);

    int c(zt1 zt1Var, int i4, boolean z2);

    default int d(zt1 zt1Var, int i4, boolean z2) {
        return c(zt1Var, i4, z2);
    }

    void e(long j, int i4, int i10, int i11, j3 j3Var);

    void f(bn0 bn0Var, int i4, int i10);
}
