package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class aw extends x8.a {
    public static final Parcelable.Creator<aw> CREATOR = new hj(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v7.b3 f6346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6347b;

    public aw(String str, v7.b3 b3Var) {
        this.f6346a = b3Var;
        this.f6347b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.C(parcel, 2, this.f6346a, i4);
        cf.g1.D(parcel, 3, this.f6347b);
        cf.g1.L(parcel, iK);
    }
}
