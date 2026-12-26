package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ra extends x8.a implements Comparable {
    public static final Parcelable.Creator<ra> CREATOR = new e7(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17606b;

    public ra(int i4, int i10) {
        this.f17605a = i4;
        this.f17606b = i10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ra raVar = (ra) obj;
        int i4 = raVar.f17605a;
        int i10 = this.f17605a;
        if (i10 < i4) {
            return -1;
        }
        if (i10 > i4) {
            return 1;
        }
        int i11 = raVar.f17606b;
        int i12 = this.f17606b;
        if (i12 < i11) {
            return -1;
        }
        return i12 > i11 ? 1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0004, code lost:
    
        r0 = (r3 = (com.google.android.gms.internal.measurement.ra) r3).f17605a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
    
        r3 = r3.f17606b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.ra
            if (r0 == 0) goto L1c
            com.google.android.gms.internal.measurement.ra r3 = (com.google.android.gms.internal.measurement.ra) r3
            int r0 = r3.f17605a
            int r1 = r2.f17605a
            if (r1 >= r0) goto Ld
            goto L1c
        Ld:
            if (r1 <= r0) goto L10
            goto L1c
        L10:
            int r3 = r3.f17606b
            int r0 = r2.f17606b
            if (r0 >= r3) goto L17
            goto L1c
        L17:
            if (r0 <= r3) goto L1a
            goto L1c
        L1a:
            r3 = 1
            return r3
        L1c:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.ra.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.f17605a * 31) + this.f17606b;
    }

    public final String toString() {
        int i4 = this.f17605a;
        int length = String.valueOf(i4).length();
        int i10 = this.f17606b;
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(i10).length() + 1);
        a4.a.t(sb2, "GenericDimension(", i4, ", ", i10);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f17605a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f17606b);
        cf.g1.L(parcel, iK);
    }
}
