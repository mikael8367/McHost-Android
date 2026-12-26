package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class oe1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f11299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f11300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f11301c;

    public oe1(long[] jArr, long[] jArr2, long[] jArr3) {
        this.f11299a = jArr;
        this.f11300b = jArr2;
        this.f11301c = jArr3;
    }

    public void a(long[] jArr, long[] jArr2) {
        System.arraycopy(jArr2, 0, jArr, 0, 10);
    }

    public final void b(oe1 oe1Var, int i4) {
        s80.q(this.f11299a, oe1Var.f11299a, i4);
        s80.q(this.f11300b, oe1Var.f11300b, i4);
        s80.q(this.f11301c, oe1Var.f11301c, i4);
    }

    public oe1() {
        oe1 oe1Var = hf1.K;
        this.f11299a = Arrays.copyOf(oe1Var.f11299a, 10);
        this.f11300b = Arrays.copyOf(oe1Var.f11300b, 10);
        this.f11301c = Arrays.copyOf(oe1Var.f11301c, 10);
    }
}
