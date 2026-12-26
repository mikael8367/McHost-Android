package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xx extends x8.a {
    public static final Parcelable.Creator<xx> CREATOR = new hj(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v7.e3 f14659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v7.b3 f14660d;

    public xx(String str, String str2, v7.e3 e3Var, v7.b3 b3Var) {
        this.f14657a = str;
        this.f14658b = str2;
        this.f14659c = e3Var;
        this.f14660d = b3Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f14657a);
        cf.g1.D(parcel, 2, this.f14658b);
        cf.g1.C(parcel, 3, this.f14659c, i4);
        cf.g1.C(parcel, 4, this.f14660d, i4);
        cf.g1.L(parcel, iK);
    }
}
