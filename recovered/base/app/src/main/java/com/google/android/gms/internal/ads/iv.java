package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class iv extends x8.a {
    public static final Parcelable.Creator<iv> CREATOR = new hj(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9181a;

    public iv(String str) {
        this.f9181a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f9181a);
        cf.g1.L(parcel, iK);
    }
}
