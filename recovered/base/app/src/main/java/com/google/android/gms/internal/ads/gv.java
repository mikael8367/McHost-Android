package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gv extends x8.a {
    public static final Parcelable.Creator<gv> CREATOR = new hj(10);
    public final String A0;
    public final Bundle B0;
    public final PackageInfo C;
    public final String D;
    public final String E;
    public final String F;
    public final a8.a G;
    public final Bundle H;
    public final int I;
    public final List J;
    public final Bundle K;
    public final boolean L;
    public final int M;
    public final int N;
    public final float O;
    public final String P;
    public final long Q;
    public final String R;
    public final List S;
    public final String T;
    public final xn U;
    public final List V;
    public final long W;
    public final String X;
    public final float Y;
    public final int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8400a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f8401a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f8402b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f8403b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v7.b3 f8404c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final String f8405c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v7.e3 f8406d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final boolean f8407d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8408e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final String f8409e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ApplicationInfo f8410f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f8411f0;
    public final int g0;
    public final Bundle h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final String f8412i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final v7.c2 f8413j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f8414k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Bundle f8415l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final String f8416m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final String f8417n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final String f8418o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final boolean f8419p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final List f8420q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final String f8421r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final List f8422s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final int f8423t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final boolean f8424u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final boolean f8425v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final boolean f8426w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final ArrayList f8427x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final String f8428y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final uq f8429z0;

    public gv(int i4, Bundle bundle, v7.b3 b3Var, v7.e3 e3Var, String str, ApplicationInfo applicationInfo, PackageInfo packageInfo, String str2, String str3, String str4, a8.a aVar, Bundle bundle2, int i10, ArrayList arrayList, Bundle bundle3, boolean z2, int i11, int i12, float f10, String str5, long j, String str6, ArrayList arrayList2, String str7, xn xnVar, ArrayList arrayList3, long j10, String str8, float f11, boolean z8, int i13, int i14, boolean z10, String str9, String str10, boolean z11, int i15, Bundle bundle4, String str11, v7.c2 c2Var, boolean z12, Bundle bundle5, String str12, String str13, String str14, boolean z13, ArrayList arrayList4, String str15, ArrayList arrayList5, int i16, boolean z14, boolean z15, boolean z16, ArrayList arrayList6, String str16, uq uqVar, String str17, Bundle bundle6) {
        this.f8400a = i4;
        this.f8402b = bundle;
        this.f8404c = b3Var;
        this.f8406d = e3Var;
        this.f8408e = str;
        this.f8410f = applicationInfo;
        this.C = packageInfo;
        this.D = str2;
        this.E = str3;
        this.F = str4;
        this.G = aVar;
        this.H = bundle2;
        this.I = i10;
        this.J = arrayList;
        this.V = arrayList3 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList3);
        this.K = bundle3;
        this.L = z2;
        this.M = i11;
        this.N = i12;
        this.O = f10;
        this.P = str5;
        this.Q = j;
        this.R = str6;
        this.S = arrayList2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList2);
        this.T = str7;
        this.U = xnVar;
        this.W = j10;
        this.X = str8;
        this.Y = f11;
        this.f8407d0 = z8;
        this.Z = i13;
        this.f8401a0 = i14;
        this.f8403b0 = z10;
        this.f8405c0 = str9;
        this.f8409e0 = str10;
        this.f8411f0 = z11;
        this.g0 = i15;
        this.h0 = bundle4;
        this.f8412i0 = str11;
        this.f8413j0 = c2Var;
        this.f8414k0 = z12;
        this.f8415l0 = bundle5;
        this.f8416m0 = str12;
        this.f8417n0 = str13;
        this.f8418o0 = str14;
        this.f8419p0 = z13;
        this.f8420q0 = arrayList4;
        this.f8421r0 = str15;
        this.f8422s0 = arrayList5;
        this.f8423t0 = i16;
        this.f8424u0 = z14;
        this.f8425v0 = z15;
        this.f8426w0 = z16;
        this.f8427x0 = arrayList6;
        this.f8428y0 = str16;
        this.f8429z0 = uqVar;
        this.A0 = str17;
        this.B0 = bundle6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f8400a);
        cf.g1.v(parcel, 2, this.f8402b);
        cf.g1.C(parcel, 3, this.f8404c, i4);
        cf.g1.C(parcel, 4, this.f8406d, i4);
        cf.g1.D(parcel, 5, this.f8408e);
        cf.g1.C(parcel, 6, this.f8410f, i4);
        cf.g1.C(parcel, 7, this.C, i4);
        cf.g1.D(parcel, 8, this.D);
        cf.g1.D(parcel, 9, this.E);
        cf.g1.D(parcel, 10, this.F);
        cf.g1.C(parcel, 11, this.G, i4);
        cf.g1.v(parcel, 12, this.H);
        cf.g1.J(parcel, 13, 4);
        parcel.writeInt(this.I);
        cf.g1.F(parcel, 14, this.J);
        cf.g1.v(parcel, 15, this.K);
        cf.g1.J(parcel, 16, 4);
        parcel.writeInt(this.L ? 1 : 0);
        cf.g1.J(parcel, 18, 4);
        parcel.writeInt(this.M);
        cf.g1.J(parcel, 19, 4);
        parcel.writeInt(this.N);
        cf.g1.J(parcel, 20, 4);
        parcel.writeFloat(this.O);
        cf.g1.D(parcel, 21, this.P);
        cf.g1.J(parcel, 25, 8);
        parcel.writeLong(this.Q);
        cf.g1.D(parcel, 26, this.R);
        cf.g1.F(parcel, 27, this.S);
        cf.g1.D(parcel, 28, this.T);
        cf.g1.C(parcel, 29, this.U, i4);
        cf.g1.F(parcel, 30, this.V);
        cf.g1.J(parcel, 31, 8);
        parcel.writeLong(this.W);
        cf.g1.D(parcel, 33, this.X);
        cf.g1.J(parcel, 34, 4);
        parcel.writeFloat(this.Y);
        cf.g1.J(parcel, 35, 4);
        parcel.writeInt(this.Z);
        cf.g1.J(parcel, 36, 4);
        parcel.writeInt(this.f8401a0);
        cf.g1.J(parcel, 37, 4);
        parcel.writeInt(this.f8403b0 ? 1 : 0);
        cf.g1.D(parcel, 39, this.f8405c0);
        cf.g1.J(parcel, 40, 4);
        parcel.writeInt(this.f8407d0 ? 1 : 0);
        cf.g1.D(parcel, 41, this.f8409e0);
        cf.g1.J(parcel, 42, 4);
        parcel.writeInt(this.f8411f0 ? 1 : 0);
        cf.g1.J(parcel, 43, 4);
        parcel.writeInt(this.g0);
        cf.g1.v(parcel, 44, this.h0);
        cf.g1.D(parcel, 45, this.f8412i0);
        cf.g1.C(parcel, 46, this.f8413j0, i4);
        cf.g1.J(parcel, 47, 4);
        parcel.writeInt(this.f8414k0 ? 1 : 0);
        cf.g1.v(parcel, 48, this.f8415l0);
        cf.g1.D(parcel, 49, this.f8416m0);
        cf.g1.D(parcel, 50, this.f8417n0);
        cf.g1.D(parcel, 51, this.f8418o0);
        cf.g1.J(parcel, 52, 4);
        parcel.writeInt(this.f8419p0 ? 1 : 0);
        cf.g1.A(parcel, 53, this.f8420q0);
        cf.g1.D(parcel, 54, this.f8421r0);
        cf.g1.F(parcel, 55, this.f8422s0);
        cf.g1.J(parcel, 56, 4);
        parcel.writeInt(this.f8423t0);
        cf.g1.J(parcel, 57, 4);
        parcel.writeInt(this.f8424u0 ? 1 : 0);
        cf.g1.J(parcel, 58, 4);
        parcel.writeInt(this.f8425v0 ? 1 : 0);
        cf.g1.J(parcel, 59, 4);
        parcel.writeInt(this.f8426w0 ? 1 : 0);
        cf.g1.F(parcel, 60, this.f8427x0);
        cf.g1.D(parcel, 61, this.f8428y0);
        cf.g1.C(parcel, 63, this.f8429z0, i4);
        cf.g1.D(parcel, 64, this.A0);
        cf.g1.v(parcel, 65, this.B0);
        cf.g1.L(parcel, iK);
    }
}
