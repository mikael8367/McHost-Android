package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v5 implements a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f13795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f13796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13797c;

    public v5(long j, long[] jArr, long[] jArr2) {
        this.f13795a = jArr;
        this.f13796b = jArr2;
        this.f13797c = j == -9223372036854775807L ? zr0.u(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair c(long j, long[] jArr, long[] jArr2) {
        int iS = zr0.s(jArr, j, true);
        long j10 = jArr[iS];
        long j11 = jArr2[iS];
        int i4 = iS + 1;
        if (i4 == jArr.length) {
            return Pair.create(Long.valueOf(j10), Long.valueOf(j11));
        }
        long j12 = jArr[i4];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j12 == j10 ? 0.0d : (j - j10) / (j12 - j10)) * (jArr2[i4] - j11))) + j11));
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        String str = zr0.f15760a;
        Pair pairC = c(zr0.t(Math.max(0L, Math.min(j, this.f13797c))), this.f13796b, this.f13795a);
        d3 d3Var = new d3(zr0.u(((Long) pairC.first).longValue()), ((Long) pairC.second).longValue());
        return new b3(d3Var, d3Var);
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final long b(long j) {
        return zr0.u(((Long) c(j, this.f13795a, this.f13796b).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f13797c;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final long zzj() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final int zzk() {
        return -2147483647;
    }
}
