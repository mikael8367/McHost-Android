package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class av extends x8.a {
    public static final Parcelable.Creator<av> CREATOR = new hj(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6335b;

    public av(IBinder iBinder, IBinder iBinder2) {
        this.f6334a = (View) e9.b.G1(e9.b.z1(iBinder));
        this.f6335b = (Map) e9.b.G1(e9.b.z1(iBinder2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.y(parcel, 1, new e9.b(this.f6334a));
        cf.g1.y(parcel, 2, new e9.b(this.f6335b));
        cf.g1.L(parcel, iK);
    }
}
