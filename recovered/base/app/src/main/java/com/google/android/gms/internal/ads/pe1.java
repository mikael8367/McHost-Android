package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pe1 extends oe1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f11635d;

    /* JADX WARN: Illegal instructions before constructor call */
    public pe1(u50 u50Var) {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        super(jArr, jArr2, jArr4);
        this.f11635d = jArr3;
        ju0 ju0Var = (ju0) u50Var.f13491b;
        bp1.s(jArr, (long[]) ju0Var.f9495c, (long[]) ju0Var.f9494b);
        bp1.A(jArr2, (long[]) ju0Var.f9495c, (long[]) ju0Var.f9494b);
        System.arraycopy((long[]) ju0Var.f9496d, 0, jArr3, 0, 10);
        bp1.P(jArr4, (long[]) u50Var.f13492c, re1.f12405b);
    }

    @Override // com.google.android.gms.internal.ads.oe1
    public final void a(long[] jArr, long[] jArr2) {
        bp1.P(jArr, jArr2, this.f11635d);
    }
}
