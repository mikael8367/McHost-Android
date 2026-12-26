package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gx0 extends x8.a {
    public static final Parcelable.Creator<gx0> CREATOR = new hj(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f8439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8440c;

    public gx0(byte[] bArr, int i4, int i10) {
        this.f8438a = i4;
        this.f8439b = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
        this.f8440c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f8438a);
        cf.g1.w(parcel, 2, this.f8439b);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f8440c);
        cf.g1.L(parcel, iK);
    }

    public gx0() {
        this(null, 1, 1);
    }
}
