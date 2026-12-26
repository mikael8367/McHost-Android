package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9260d;

    public j3(int i4, byte[] bArr, int i10, int i11) {
        this.f9257a = i4;
        this.f9258b = bArr;
        this.f9259c = i10;
        this.f9260d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j3.class == obj.getClass()) {
            j3 j3Var = (j3) obj;
            if (this.f9257a == j3Var.f9257a && this.f9259c == j3Var.f9259c && this.f9260d == j3Var.f9260d && Arrays.equals(this.f9258b, j3Var.f9258b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f9258b) + (this.f9257a * 31)) * 31) + this.f9259c) * 31) + this.f9260d;
    }
}
