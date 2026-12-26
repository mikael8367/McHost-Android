package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t81 implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t81 f13163c = new t81(new long[0], 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f13164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13165b;

    public t81(long[] jArr, int i4) {
        this.f13164a = jArr;
        this.f13165b = i4;
    }

    public final long a(int i4) {
        iz.U(i4, this.f13165b);
        return this.f13164a[i4];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t81)) {
            return false;
        }
        t81 t81Var = (t81) obj;
        int i4 = t81Var.f13165b;
        int i10 = this.f13165b;
        if (i10 != i4) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (a(i11) != t81Var.a(i11)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (int i4 = 0; i4 < this.f13165b; i4++) {
            iHashCode = (iHashCode * 31) + Long.hashCode(this.f13164a[i4]);
        }
        return iHashCode;
    }

    public final String toString() {
        int i4 = this.f13165b;
        if (i4 == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(i4 * 5);
        sb2.append('[');
        long[] jArr = this.f13164a;
        sb2.append(jArr[0]);
        for (int i10 = 1; i10 < i4; i10++) {
            sb2.append(", ");
            sb2.append(jArr[i10]);
        }
        sb2.append(']');
        return sb2.toString();
    }
}
