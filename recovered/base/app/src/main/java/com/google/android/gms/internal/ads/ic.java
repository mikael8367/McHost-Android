package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ab.g f9006a = new ab.g(5);

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = {16, 17, 18, 21, 22, 23, 28, 30};
        for (int i4 = 0; i4 < 8; i4++) {
            int i10 = iArr[i4];
            iz.N(!false);
            sparseBooleanArray.append(i10, true);
        }
        iz.N(!false);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        int[] iArr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32};
        for (int i11 = 0; i11 < 27; i11++) {
            int i12 = iArr2[i11];
            iz.N(!false);
            sparseBooleanArray2.append(i12, true);
        }
        iz.N(!false);
    }

    public final void a(int i4, boolean z2) {
        if (z2) {
            this.f9006a.j(i4);
        }
    }
}
