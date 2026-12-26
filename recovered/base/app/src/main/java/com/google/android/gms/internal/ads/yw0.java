package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yw0 extends x8.a {
    public static final Parcelable.Creator<yw0> CREATOR = new hj(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f15425b;

    public yw0(int i4, byte[] bArr) {
        this.f15424a = i4;
        this.f15425b = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f15424a);
        cf.g1.w(parcel, 2, this.f15425b);
        cf.g1.L(parcel, iK);
    }
}
