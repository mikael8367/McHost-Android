package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class iq extends x8.a {
    public static final Parcelable.Creator<iq> CREATOR = new hj(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f9128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f9129c;

    public iq(String str, String[] strArr, String[] strArr2) {
        this.f9127a = str;
        this.f9128b = strArr;
        this.f9129c = strArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f9127a);
        cf.g1.E(parcel, 2, this.f9128b);
        cf.g1.E(parcel, 3, this.f9129c);
        cf.g1.L(parcel, iK);
    }
}
