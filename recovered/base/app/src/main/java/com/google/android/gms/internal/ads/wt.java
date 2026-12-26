package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wt extends x8.a {
    public static final Parcelable.Creator<wt> CREATOR = new hj(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14294c;

    public wt(int i4, int i10, int i11) {
        this.f14292a = i4;
        this.f14293b = i10;
        this.f14294c = i11;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof wt)) {
            wt wtVar = (wt) obj;
            if (wtVar.f14294c == this.f14294c && wtVar.f14293b == this.f14293b && wtVar.f14292a == this.f14292a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new int[]{this.f14292a, this.f14293b, this.f14294c});
    }

    public final String toString() {
        int i4 = this.f14292a;
        int length = String.valueOf(i4).length();
        int i10 = this.f14293b;
        int length2 = String.valueOf(i10).length();
        int i11 = this.f14294c;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 1, length2, 1, String.valueOf(i11).length()));
        sb2.append(i4);
        sb2.append(".");
        sb2.append(i10);
        sb2.append(".");
        sb2.append(i11);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f14292a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f14293b);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f14294c);
        cf.g1.L(parcel, iK);
    }
}
