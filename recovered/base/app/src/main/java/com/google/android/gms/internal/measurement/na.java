package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class na extends x8.a {
    public static final Parcelable.Creator<na> CREATOR = new e7(5);
    public final int[] C;
    public final byte[][] D;
    public final int[] E;
    public final byte[][] F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f17484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[][] f17485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[][] f17486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f17487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f17488f;

    public na(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.f17483a = str;
        this.f17484b = bArr;
        this.f17485c = bArr2;
        this.f17486d = bArr3;
        this.f17487e = bArr4;
        this.f17488f = bArr5;
        this.C = iArr;
        this.D = bArr6;
        this.E = iArr2;
        this.F = bArr7;
    }

    public static void e(StringBuilder sb2, String str, byte[][] bArr) {
        sb2.append(str);
        sb2.append("=");
        if (bArr == null) {
            sb2.append("null");
            return;
        }
        sb2.append("(");
        boolean z2 = true;
        int i4 = 0;
        while (i4 < bArr.length) {
            byte[] bArr2 = bArr[i4];
            if (!z2) {
                sb2.append(", ");
            }
            sb2.append("'");
            w8.z.h(bArr2);
            sb2.append(Base64.encodeToString(bArr2, 3));
            sb2.append("'");
            i4++;
            z2 = false;
        }
        sb2.append(")");
    }

    public static Set g(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSetN = z7.e0.n(length);
        for (byte[] bArr2 : bArr) {
            w8.z.h(bArr2);
            hashSetN.add(Base64.encodeToString(bArr2, 3));
        }
        return hashSetN;
    }

    public static List h(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i4 = 0; i4 < iArr.length; i4 += 2) {
            arrayList.add(new ra(iArr[i4], iArr[i4 + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    public final boolean equals(Object obj) {
        Object objN;
        Object objN2;
        int length;
        int length2;
        if (obj instanceof na) {
            na naVar = (na) obj;
            if (b1.b(this.f17483a, naVar.f17483a) && b1.b(f(), naVar.f()) && b1.b(g(this.f17485c), g(naVar.f17485c)) && b1.b(g(this.f17486d), g(naVar.f17486d)) && b1.b(g(this.f17487e), g(naVar.f17487e)) && b1.b(g(this.f17488f), g(naVar.f17488f))) {
                int[] iArr = this.C;
                if (iArr == null || (length2 = iArr.length) == 0) {
                    objN = Collections.EMPTY_SET;
                } else {
                    objN = z7.e0.n(length2);
                    for (int i4 : iArr) {
                        objN.add(Integer.valueOf(i4));
                    }
                }
                int[] iArr2 = naVar.C;
                if (iArr2 == null || (length = iArr2.length) == 0) {
                    objN2 = Collections.EMPTY_SET;
                } else {
                    objN2 = z7.e0.n(length);
                    for (int i10 : iArr2) {
                        objN2.add(Integer.valueOf(i10));
                    }
                }
                if (b1.b(objN, objN2) && b1.b(h(this.E), h(naVar.E)) && b1.b(g(this.F), g(naVar.F))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Set f() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.D;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.f17484b;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return g((byte[][]) arrayList.toArray(new byte[0][]));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ExperimentTokens");
        sb2.append("(");
        String str = this.f17483a;
        sb2.append(str == null ? "null" : a4.a.j(new StringBuilder(str.length() + 2), "'", str, "'"));
        sb2.append(", direct==");
        byte[] bArr = this.f17484b;
        if (bArr == null) {
            sb2.append("null");
        } else {
            sb2.append("'");
            sb2.append(Base64.encodeToString(bArr, 3));
            sb2.append("'");
        }
        sb2.append(", ");
        e(sb2, "GAIA=", this.f17485c);
        sb2.append(", ");
        e(sb2, "PSEUDO=", this.f17486d);
        sb2.append(", ");
        e(sb2, "ALWAYS=", this.f17487e);
        sb2.append(", ");
        e(sb2, "OTHER=", this.f17488f);
        sb2.append(", weak=");
        sb2.append(Arrays.toString(this.C));
        sb2.append(", ");
        e(sb2, "directs=", this.D);
        sb2.append(", genDims=");
        sb2.append(Arrays.toString(h(this.E).toArray()));
        sb2.append(", ");
        e(sb2, "external=", this.F);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f17483a);
        cf.g1.w(parcel, 3, this.f17484b);
        cf.g1.x(parcel, 4, this.f17485c);
        cf.g1.x(parcel, 5, this.f17486d);
        cf.g1.x(parcel, 6, this.f17487e);
        cf.g1.x(parcel, 7, this.f17488f);
        cf.g1.z(parcel, 8, this.C);
        cf.g1.x(parcel, 9, this.D);
        cf.g1.z(parcel, 10, this.E);
        cf.g1.x(parcel, 11, this.F);
        cf.g1.L(parcel, iK);
    }
}
