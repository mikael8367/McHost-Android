package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u5 implements a6, c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f13483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f13487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f13488i;

    public u5(long j, long j10, int i4, int i10, boolean z2, long j11) {
        long jMax;
        this.f13480a = j;
        this.f13481b = j10;
        this.f13482c = i10 == -1 ? 1 : i10;
        this.f13484e = i4;
        this.f13486g = z2;
        if (j == -1) {
            this.f13483d = -1L;
            jMax = -9223372036854775807L;
        } else {
            long j12 = j - j10;
            this.f13483d = j12;
            jMax = (Math.max(0L, j12) * 8000000) / ((long) i4);
        }
        this.f13485f = jMax;
        this.f13487h = j11;
        this.f13488i = j == -1 ? -1L : j;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        long j10 = this.f13487h;
        int i4 = this.f13484e;
        int i10 = this.f13482c;
        long j11 = this.f13481b;
        if (j10 != -9223372036854775807L && j >= j10) {
            long j12 = this.f13488i;
            if (j12 != -1) {
                long j13 = i10;
                d3 d3Var = new d3(Math.max(0L, j10 - ((Math.max(0L, (j13 + j11) - j11) * 8000000) / ((long) i4))), Math.max(j11, j12 - j13));
                return new b3(d3Var, d3Var);
            }
        }
        long j14 = this.f13483d;
        if (j14 == -1) {
            d3 d3Var2 = new d3(0L, j11);
            return new b3(d3Var2, d3Var2);
        }
        long j15 = i10;
        long jMin = (((((long) i4) * j) / 8000000) / j15) * j15;
        if (j14 != -1) {
            jMin = Math.min(jMin, j14 - j15);
        }
        long jMax = Math.max(jMin, 0L) + j11;
        long jMax2 = (Math.max(0L, jMax - j11) * 8000000) / ((long) i4);
        d3 d3Var3 = new d3(jMax2, jMax);
        if (j14 != -1 && jMax2 < j) {
            long j16 = jMax + j15;
            if (j16 < this.f13480a) {
                return new b3(d3Var3, new d3((Math.max(0L, j16 - j11) * 8000000) / ((long) i4), j16));
            }
        }
        return new b3(d3Var3, d3Var3);
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final long b(long j) {
        return (Math.max(0L, j - this.f13481b) * 8000000) / ((long) this.f13484e);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        long j = this.f13487h;
        return j != -9223372036854775807L ? j : this.f13485f;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return this.f13483d != -1;
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final long zzj() {
        return this.f13488i;
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final int zzk() {
        return this.f13484e;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzm() {
        return this.f13486g;
    }
}
