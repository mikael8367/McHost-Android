package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c6 implements a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f6800g;

    public c6(long j, int i4, long j10, long j11, long[] jArr) {
        this.f6794a = j;
        this.f6795b = i4;
        this.f6796c = j10;
        this.f6797d = iz.d(j11 - ((long) i4), j10);
        this.f6798e = j11;
        this.f6800g = jArr;
        this.f6799f = j11 != -1 ? j + j11 : -1L;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        double d10;
        double d11;
        boolean zZzb = zzb();
        int i4 = this.f6795b;
        long j10 = this.f6794a;
        if (!zZzb) {
            d3 d3Var = new d3(0L, j10 + ((long) i4));
            return new b3(d3Var, d3Var);
        }
        String str = zr0.f15760a;
        long j11 = this.f6796c;
        long jMax = Math.max(0L, Math.min(j, j11));
        double d12 = (jMax * 100.0d) / j11;
        double d13 = 0.0d;
        if (d12 <= 0.0d) {
            d10 = 256.0d;
        } else if (d12 >= 100.0d) {
            d10 = 256.0d;
            d13 = 256.0d;
        } else {
            int i10 = (int) d12;
            long[] jArr = this.f6800g;
            jArr.getClass();
            double d14 = jArr[i10];
            if (i10 == 99) {
                d10 = 256.0d;
                d11 = 256.0d;
            } else {
                d10 = 256.0d;
                d11 = jArr[i10 + 1];
            }
            d13 = ((d11 - d14) * (d12 - ((double) i10))) + d14;
        }
        long j12 = this.f6798e;
        d3 d3Var2 = new d3(jMax, j10 + Math.max(i4, Math.min(Math.round((d13 / d10) * j12), j12 - 1)));
        return new b3(d3Var2, d3Var2);
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final long b(long j) {
        if (!zzb()) {
            return 0L;
        }
        long j10 = j - this.f6794a;
        if (j10 <= this.f6795b) {
            return 0L;
        }
        long[] jArr = this.f6800g;
        jArr.getClass();
        double d10 = (j10 * 256.0d) / this.f6798e;
        int iS = zr0.s(jArr, (long) d10, true);
        long j11 = this.f6796c;
        long j12 = (((long) iS) * j11) / 100;
        long j13 = jArr[iS];
        int i4 = iS + 1;
        long j14 = (j11 * ((long) i4)) / 100;
        long j15 = iS == 99 ? 256L : jArr[i4];
        return Math.round((j13 == j15 ? 0.0d : (d10 - j13) / (j15 - j13)) * (j14 - j12)) + j12;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f6796c;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return this.f6800g != null;
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final long zzj() {
        return this.f6799f;
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final int zzk() {
        return this.f6797d;
    }
}
