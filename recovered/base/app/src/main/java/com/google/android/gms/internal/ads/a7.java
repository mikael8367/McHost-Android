package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x6 f6151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f6153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f6154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f6156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f6157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f6158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f6159i;
    public final boolean j;

    public a7(x6 x6Var, long[] jArr, int[] iArr, int i4, long[] jArr2, int[] iArr2, int[] iArr3, boolean z2, long j, int i10) {
        int length = iArr.length;
        int length2 = jArr2.length;
        iz.l(length == length2);
        iz.l(jArr.length == length2);
        int length3 = iArr2.length;
        iz.l(length3 == length2);
        this.f6151a = x6Var;
        this.f6153c = jArr;
        this.f6154d = iArr;
        this.f6155e = i4;
        this.f6156f = jArr2;
        this.f6157g = iArr2;
        this.f6158h = iArr3;
        this.j = z2;
        this.f6159i = j;
        this.f6152b = i10;
        if (length3 > 0) {
            int i11 = length3 - 1;
            iArr2[i11] = iArr2[i11] | 536870912;
        }
    }

    public final int a(long j) {
        long[] jArr = this.f6156f;
        if (jArr.length > 0) {
            int i4 = 0;
            if (this.j) {
                return zr0.s(jArr, j, false);
            }
            int[] iArr = this.f6158h;
            int length = iArr.length - 1;
            int i10 = -1;
            while (i4 <= length) {
                int i11 = ((length - i4) / 2) + i4;
                if (jArr[iArr[i11]] <= j) {
                    i4 = i11 + 1;
                    i10 = i11;
                } else {
                    length = i11 - 1;
                }
            }
            if (i10 != -1) {
                long j10 = jArr[iArr[i10]];
                if (j10 == j) {
                    while (i10 > 0) {
                        int i12 = i10 - 1;
                        if (jArr[iArr[i12]] != j10) {
                            break;
                        }
                        i10 = i12;
                    }
                }
                return iArr[i10];
            }
        }
        return -1;
    }

    public final int b(long j) {
        long[] jArr = this.f6156f;
        if (jArr.length > 0) {
            if (this.j) {
                String str = zr0.f15760a;
                int iBinarySearch = Arrays.binarySearch(jArr, j);
                if (iBinarySearch < 0) {
                    return ~iBinarySearch;
                }
                while (true) {
                    int i4 = iBinarySearch + 1;
                    if (i4 >= jArr.length || jArr[i4] != j) {
                        break;
                    }
                    iBinarySearch = i4;
                }
                return iBinarySearch;
            }
            int[] iArr = this.f6158h;
            int length = iArr.length - 1;
            int i10 = 0;
            int i11 = -1;
            while (i10 <= length) {
                int i12 = ((length - i10) / 2) + i10;
                if (jArr[iArr[i12]] >= j) {
                    length = i12 - 1;
                    i11 = i12;
                } else {
                    i10 = i12 + 1;
                }
            }
            if (i11 != -1) {
                long j10 = jArr[iArr[i11]];
                if (j10 == j) {
                    while (i11 < iArr.length - 1) {
                        int i13 = i11 + 1;
                        if (jArr[iArr[i13]] != j10) {
                            break;
                        }
                        i11 = i13;
                    }
                }
                return iArr[i11];
            }
        }
        return -1;
    }
}
