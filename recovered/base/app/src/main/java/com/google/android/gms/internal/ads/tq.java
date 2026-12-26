package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tq extends x8.a {
    public static final Parcelable.Creator<tq> CREATOR = new hj(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f13300b;

    public tq(Bundle bundle, String str) {
        this.f13299a = str;
        this.f13300b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f13299a);
        cf.g1.v(parcel, 2, this.f13300b);
        cf.g1.L(parcel, iK);
    }
}
