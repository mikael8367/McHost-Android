package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z2 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mh0 f15520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mh0 f15521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f15522c;

    public z2(long j, long[] jArr, long[] jArr2) {
        int length = jArr.length;
        int length2 = jArr2.length;
        iz.l(length == length2);
        if (length2 <= 0 || jArr2[0] <= 0) {
            this.f15520a = new mh0(length2);
            this.f15521b = new mh0(length2);
        } else {
            int i4 = length2 + 1;
            mh0 mh0Var = new mh0(i4);
            this.f15520a = mh0Var;
            mh0 mh0Var2 = new mh0(i4);
            this.f15521b = mh0Var2;
            mh0Var.c();
            mh0Var2.c();
        }
        this.f15520a.d(jArr);
        this.f15521b.d(jArr2);
        this.f15522c = j;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        mh0 mh0Var = this.f15521b;
        int i4 = mh0Var.f10610a;
        if (i4 == 0) {
            d3 d3Var = d3.f7118c;
            return new b3(d3Var, d3Var);
        }
        String str = zr0.f15760a;
        int i10 = i4 - 1;
        int i11 = 0;
        int i12 = 0;
        while (i12 <= i10) {
            int i13 = (i12 + i10) >>> 1;
            if (mh0Var.e(i13) < j) {
                i12 = i13 + 1;
            } else {
                i10 = i13 - 1;
            }
        }
        int i14 = i10 + 1;
        if (i14 < mh0Var.f10610a && mh0Var.e(i14) == j) {
            i11 = i14;
        } else if (i10 != -1) {
            i11 = i10;
        }
        long jE = mh0Var.e(i11);
        mh0 mh0Var2 = this.f15520a;
        d3 d3Var2 = new d3(jE, mh0Var2.e(i11));
        if (jE == j || i11 == mh0Var.f10610a - 1) {
            return new b3(d3Var2, d3Var2);
        }
        int i15 = i11 + 1;
        return new b3(d3Var2, new d3(mh0Var.e(i15), mh0Var2.e(i15)));
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f15522c;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return this.f15521b.f10610a > 0;
    }
}
