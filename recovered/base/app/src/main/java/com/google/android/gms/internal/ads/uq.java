package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uq extends x8.a {
    public static final Parcelable.Creator<uq> CREATOR = new hj(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13660d;

    public uq(int i4, int i10, int i11, String str) {
        this.f13657a = i4;
        this.f13658b = i10;
        this.f13659c = str;
        this.f13660d = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f13658b);
        cf.g1.D(parcel, 2, this.f13659c);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f13660d);
        cf.g1.J(parcel, 1000, 4);
        parcel.writeInt(this.f13657a);
        cf.g1.L(parcel, iK);
    }
}
