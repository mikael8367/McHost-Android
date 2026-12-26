package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nq extends x8.a {
    public static final Parcelable.Creator<nq> CREATOR = new hj(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10969d;

    public nq(String str, int i4, String str2, boolean z2) {
        this.f10966a = str;
        this.f10967b = z2;
        this.f10968c = i4;
        this.f10969d = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f10966a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f10967b ? 1 : 0);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f10968c);
        cf.g1.D(parcel, 4, this.f10969d);
        cf.g1.L(parcel, iK);
    }
}
