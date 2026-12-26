package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s81 implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s81 f12725c = new s81(new int[0], 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f12726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12727b;

    public s81(int[] iArr, int i4) {
        this.f12726a = iArr;
        this.f12727b = i4;
    }

    public final int a(int i4) {
        iz.U(i4, this.f12727b);
        return this.f12726a[i4];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s81)) {
            return false;
        }
        s81 s81Var = (s81) obj;
        int i4 = s81Var.f12727b;
        int i10 = this.f12727b;
        if (i10 != i4) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (a(i11) != s81Var.a(i11)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (int i4 = 0; i4 < this.f12727b; i4++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.f12726a[i4]);
        }
        return iHashCode;
    }

    public final String toString() {
        int i4 = this.f12727b;
        if (i4 == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(i4 * 5);
        sb2.append('[');
        int[] iArr = this.f12726a;
        sb2.append(iArr[0]);
        for (int i10 = 1; i10 < i4; i10++) {
            sb2.append(", ");
            sb2.append(iArr[i10]);
        }
        sb2.append(']');
        return sb2.toString();
    }
}
