package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bx0 extends x8.a {
    public static final Parcelable.Creator<bx0> CREATOR = new hj(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6690c;

    public bx0(String str, int i4, String str2) {
        this.f6688a = i4;
        this.f6689b = str;
        this.f6690c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f6688a);
        cf.g1.D(parcel, 2, this.f6689b);
        cf.g1.D(parcel, 3, this.f6690c);
        cf.g1.L(parcel, iK);
    }
}
