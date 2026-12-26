package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m6 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f10478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f10479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10482e;

    public /* synthetic */ m6(SparseArray sparseArray, SparseArray sparseArray2, long j, long j10, int i4) {
        this.f10478a = sparseArray;
        this.f10479b = sparseArray2;
        this.f10480c = j;
        this.f10481d = j10;
        this.f10482e = i4;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        SparseArray sparseArray = this.f10478a;
        int i4 = this.f10482e;
        long[] jArr = (long[]) sparseArray.get(i4);
        SparseArray sparseArray2 = this.f10479b;
        long[] jArr2 = (long[]) sparseArray2.get(i4);
        if (jArr == null || jArr2 == null) {
            jArr = (long[]) sparseArray.get(i4);
            jArr2 = (long[]) sparseArray2.get(i4);
            if (jArr == null || jArr2 == null) {
                jArr = (long[]) sparseArray.valueAt(0);
                jArr2 = (long[]) sparseArray2.valueAt(0);
            }
        }
        if (jArr.length == 0 || j < jArr[0]) {
            d3 d3Var = new d3(0L, this.f10481d);
            return new b3(d3Var, d3Var);
        }
        int iS = zr0.s(jArr, j, true);
        d3 d3Var2 = new d3(jArr[iS], jArr2[iS]);
        return new b3(d3Var2, d3Var2);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f10480c;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return true;
    }
}
