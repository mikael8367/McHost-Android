package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class na implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ma f10820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10824e;

    public na(ma maVar, int i4, long j, long j10) {
        this.f10820a = maVar;
        this.f10821b = i4;
        this.f10822c = j;
        long j11 = (j10 - j) / ((long) maVar.f10522c);
        this.f10823d = j11;
        this.f10824e = c(j11);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        long j10 = this.f10821b;
        ma maVar = this.f10820a;
        long j11 = (((long) maVar.f10521b) * j) / (j10 * 1000000);
        String str = zr0.f15760a;
        long j12 = this.f10823d - 1;
        long jMax = Math.max(0L, Math.min(j11, j12));
        long j13 = maVar.f10522c;
        long jC = c(jMax);
        long j14 = this.f10822c;
        d3 d3Var = new d3(jC, (jMax * j13) + j14);
        if (jC >= j || jMax == j12) {
            return new b3(d3Var, d3Var);
        }
        long j15 = jMax + 1;
        return new b3(d3Var, new d3(c(j15), (j13 * j15) + j14));
    }

    public final long c(long j) {
        return zr0.w(j * ((long) this.f10821b), 1000000L, this.f10820a.f10521b, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f10824e;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return true;
    }
}
