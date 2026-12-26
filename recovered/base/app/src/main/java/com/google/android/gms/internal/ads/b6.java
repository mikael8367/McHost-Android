package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b6 implements a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f6478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f6479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6482e;

    public b6(long[] jArr, long[] jArr2, long j, long j10, long j11) {
        this.f6478a = jArr;
        this.f6479b = jArr2;
        this.f6480c = j;
        this.f6481d = j11;
        this.f6482e = iz.d(j11 - j10, j);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        long[] jArr = this.f6478a;
        int iS = zr0.s(jArr, j, true);
        long j10 = jArr[iS];
        long[] jArr2 = this.f6479b;
        d3 d3Var = new d3(j10, jArr2[iS]);
        if (j10 >= j || iS == jArr.length - 1) {
            return new b3(d3Var, d3Var);
        }
        int i4 = iS + 1;
        return new b3(d3Var, new d3(jArr[i4], jArr2[i4]));
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final long b(long j) {
        return this.f6478a[zr0.s(this.f6479b, j, true)];
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f6480c;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final long zzj() {
        return this.f6481d;
    }

    @Override // com.google.android.gms.internal.ads.a6
    public final int zzk() {
        return this.f6482e;
    }
}
