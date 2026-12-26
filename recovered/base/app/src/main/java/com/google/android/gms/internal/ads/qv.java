package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qv extends x8.a {
    public static final Parcelable.Creator<qv> CREATOR = new hj(13);
    public final String C;
    public final String D;
    public jr0 E;
    public String F;
    public final boolean G;
    public final boolean H;
    public final Bundle I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f12171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.a f12172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ApplicationInfo f12173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f12175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PackageInfo f12176f;

    public qv(Bundle bundle, a8.a aVar, ApplicationInfo applicationInfo, String str, ArrayList arrayList, PackageInfo packageInfo, String str2, String str3, jr0 jr0Var, String str4, boolean z2, boolean z8, Bundle bundle2) {
        this.f12171a = bundle;
        this.f12172b = aVar;
        this.f12174d = str;
        this.f12173c = applicationInfo;
        this.f12175e = arrayList;
        this.f12176f = packageInfo;
        this.C = str2;
        this.D = str3;
        this.E = jr0Var;
        this.F = str4;
        this.G = z2;
        this.H = z8;
        this.I = bundle2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.v(parcel, 1, this.f12171a);
        cf.g1.C(parcel, 2, this.f12172b, i4);
        cf.g1.C(parcel, 3, this.f12173c, i4);
        cf.g1.D(parcel, 4, this.f12174d);
        cf.g1.F(parcel, 5, this.f12175e);
        cf.g1.C(parcel, 6, this.f12176f, i4);
        cf.g1.D(parcel, 7, this.C);
        cf.g1.D(parcel, 9, this.D);
        cf.g1.C(parcel, 10, this.E, i4);
        cf.g1.D(parcel, 11, this.F);
        cf.g1.J(parcel, 12, 4);
        parcel.writeInt(this.G ? 1 : 0);
        cf.g1.J(parcel, 13, 4);
        parcel.writeInt(this.H ? 1 : 0);
        cf.g1.v(parcel, 14, this.I);
        cf.g1.L(parcel, iK);
    }
}
