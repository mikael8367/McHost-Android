package com.google.android.gms.internal.consent_sdk;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class j5 implements Iterable, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j5 f15981c = new j5(u5.f16117b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15982a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f15983b;

    static {
        int i4 = h5.f15961a;
    }

    public j5(byte[] bArr) {
        bArr.getClass();
        this.f15983b = bArr;
    }

    public static void f(int i4) {
        if (((i4 - 47) | 47) < 0) {
            throw new IndexOutOfBoundsException(l.c.e(i4, "End index: 47 >= "));
        }
    }

    public byte a(int i4) {
        return this.f15983b[i4];
    }

    public byte b(int i4) {
        return this.f15983b[i4];
    }

    public int d() {
        return this.f15983b.length;
    }

    public final boolean e(j5 j5Var) {
        if (!(j5Var instanceof j5)) {
            return j5Var.e(this);
        }
        int iD = d();
        if (iD > j5Var.d()) {
            throw new IllegalArgumentException("Length too large: " + iD + d());
        }
        if (iD > j5Var.d()) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Ran off end of other: 0, ", iD, j5Var.d(), ", "));
        }
        byte[] bArr = j5Var.f15983b;
        int i4 = 0;
        int i10 = 0;
        while (i4 < iD) {
            if (this.f15983b[i4] != bArr[i10]) {
                return false;
            }
            i4++;
            i10++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        int iD = d();
        if (iD != j5Var.d()) {
            return false;
        }
        if (iD == 0) {
            return true;
        }
        int i4 = this.f15982a;
        int i10 = j5Var.f15982a;
        if (i4 == 0 || i10 == 0 || i4 == i10) {
            return e(j5Var);
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f15982a;
        if (i4 != 0) {
            return i4;
        }
        int iD = d();
        int i10 = iD;
        for (int i11 = 0; i11 < iD; i11++) {
            i10 = (i10 * 31) + this.f15983b[i11];
        }
        if (i10 == 0) {
            i10 = 1;
        }
        this.f15982a = i10;
        return i10;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new androidx.datastore.preferences.protobuf.d(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iD = d();
        if (d() <= 50) {
            strConcat = b0.b(this);
        } else {
            f(d());
            byte[] bArr = this.f15983b;
            i5 i5Var = new i5(bArr);
            f(bArr.length);
            strConcat = b0.b(i5Var).concat("...");
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(iD);
        sb2.append(" contents=\"");
        return l.c.n(sb2, strConcat, "\">");
    }
}
