package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hv extends x8.a {
    public static final Parcelable.Creator<hv> CREATOR = new hj(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f8800b;

    public hv(List list, boolean z2) {
        this.f8799a = z2;
        this.f8800b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f8799a ? 1 : 0);
        cf.g1.F(parcel, 3, this.f8800b);
        cf.g1.L(parcel, iK);
    }
}
