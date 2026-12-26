package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b7 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c7 f6486a;

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        c7 c7Var = this.f6486a;
        BigInteger bigIntegerValueOf = BigInteger.valueOf((((long) c7Var.f6818d.f9306i) * j) / 1000000);
        long j10 = c7Var.f6817c;
        long j11 = c7Var.f6816b;
        long jLongValue = bigIntegerValueOf.multiply(BigInteger.valueOf(j10 - j11)).divide(BigInteger.valueOf(c7Var.f6820f)).longValue() + j11;
        String str = zr0.f15760a;
        d3 d3Var = new d3(j, Math.max(j11, Math.min(jLongValue - 30000, j10 - 1)));
        return new b3(d3Var, d3Var);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        c7 c7Var = this.f6486a;
        j7 j7Var = c7Var.f6818d;
        return (c7Var.f6820f * 1000000) / ((long) j7Var.f9306i);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return true;
    }
}
