package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d7 extends x8.a {
    public static final Parcelable.Creator<d7> CREATOR = new e7(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f17118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17119e;

    public d7(long j, long j10, boolean z2, Bundle bundle, String str) {
        this.f17115a = j;
        this.f17116b = j10;
        this.f17117c = z2;
        this.f17118d = bundle;
        this.f17119e = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 8);
        parcel.writeLong(this.f17115a);
        cf.g1.J(parcel, 2, 8);
        parcel.writeLong(this.f17116b);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f17117c ? 1 : 0);
        cf.g1.v(parcel, 7, this.f17118d);
        cf.g1.D(parcel, 8, this.f17119e);
        cf.g1.L(parcel, iK);
    }
}
