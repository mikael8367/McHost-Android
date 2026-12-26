package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ax extends x8.a {
    public static final Parcelable.Creator<ax> CREATOR = new hj(17);
    public final boolean C;
    public final List D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f6364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6365f;

    public ax(String str, String str2, boolean z2, boolean z8, List list, boolean z10, boolean z11, List list2) {
        this.f6360a = str;
        this.f6361b = str2;
        this.f6362c = z2;
        this.f6363d = z8;
        this.f6364e = list;
        this.f6365f = z10;
        this.C = z11;
        this.D = list2 == null ? new ArrayList() : list2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f6360a);
        cf.g1.D(parcel, 3, this.f6361b);
        cf.g1.J(parcel, 4, 4);
        parcel.writeInt(this.f6362c ? 1 : 0);
        cf.g1.J(parcel, 5, 4);
        parcel.writeInt(this.f6363d ? 1 : 0);
        cf.g1.F(parcel, 6, this.f6364e);
        cf.g1.J(parcel, 7, 4);
        parcel.writeInt(this.f6365f ? 1 : 0);
        cf.g1.J(parcel, 8, 4);
        parcel.writeInt(this.C ? 1 : 0);
        cf.g1.F(parcel, 9, this.D);
        cf.g1.L(parcel, iK);
    }
}
