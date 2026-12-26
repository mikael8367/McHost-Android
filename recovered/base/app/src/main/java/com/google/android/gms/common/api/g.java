package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends x8.a {
    public static final Parcelable.Creator<g> CREATOR = new q(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5950d;

    public g(int i4, int i10, int i11, boolean z2) {
        this.f5947a = i4;
        this.f5948b = i10;
        this.f5949c = i11;
        this.f5950d = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f5947a == gVar.f5947a && this.f5948b == gVar.f5948b && this.f5949c == gVar.f5949c && this.f5950d == gVar.f5950d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5947a), Integer.valueOf(this.f5948b), Integer.valueOf(this.f5949c), Boolean.valueOf(this.f5950d)});
    }

    public final String toString() {
        int i4 = this.f5947a;
        int length = String.valueOf(i4).length();
        int i10 = this.f5948b;
        int length2 = String.valueOf(i10).length();
        int i11 = this.f5949c;
        int length3 = String.valueOf(i11).length();
        boolean z2 = this.f5950d;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z2).length() + 1);
        a4.a.t(sb2, "ComplianceOptions{callerProductId=", i4, ", dataOwnerProductId=", i10);
        sb2.append(", processingReason=");
        sb2.append(i11);
        sb2.append(", isUserData=");
        sb2.append(z2);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f5947a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f5948b);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f5949c);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f5950d ? 1 : 0);
        g1.L(parcel, iK);
    }
}
