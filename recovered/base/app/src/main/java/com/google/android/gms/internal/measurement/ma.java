package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ma extends x8.a {
    public static final Parcelable.Creator<ma> CREATOR = new e7(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17461a;

    public ma(byte[] bArr) {
        this.f17461a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.w(parcel, 2, this.f17461a);
        cf.g1.L(parcel, iK);
    }
}
