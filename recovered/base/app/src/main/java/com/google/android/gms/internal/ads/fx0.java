package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fx0 extends x8.a {
    public static final Parcelable.Creator<fx0> CREATOR = new hj(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8122e;

    public fx0(int i4, int i10, int i11, String str, String str2) {
        this.f8118a = i4;
        this.f8119b = i10;
        this.f8120c = str;
        this.f8121d = str2;
        this.f8122e = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f8118a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f8119b);
        cf.g1.D(parcel, 3, this.f8120c);
        cf.g1.D(parcel, 4, this.f8121d);
        cf.g1.J(parcel, 5, 4);
        parcel.writeInt(this.f8122e);
        cf.g1.L(parcel, iK);
    }
}
