package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xn extends x8.a {
    public static final Parcelable.Creator<xn> CREATOR = new hj(2);
    public final boolean C;
    public final int D;
    public final int E;
    public final boolean F;
    public final int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v7.y2 f14603f;

    public xn(int i4, boolean z2, int i10, boolean z8, int i11, v7.y2 y2Var, boolean z10, int i12, int i13, boolean z11, int i14) {
        this.f14598a = i4;
        this.f14599b = z2;
        this.f14600c = i10;
        this.f14601d = z8;
        this.f14602e = i11;
        this.f14603f = y2Var;
        this.C = z10;
        this.D = i12;
        this.F = z11;
        this.E = i13;
        this.G = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f14598a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f14599b ? 1 : 0);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f14600c);
        cf.g1.J(parcel, 4, 4);
        parcel.writeInt(this.f14601d ? 1 : 0);
        cf.g1.J(parcel, 5, 4);
        parcel.writeInt(this.f14602e);
        cf.g1.C(parcel, 6, this.f14603f, i4);
        cf.g1.J(parcel, 7, 4);
        parcel.writeInt(this.C ? 1 : 0);
        cf.g1.J(parcel, 8, 4);
        parcel.writeInt(this.D);
        cf.g1.J(parcel, 9, 4);
        parcel.writeInt(this.E);
        cf.g1.J(parcel, 10, 4);
        parcel.writeInt(this.F ? 1 : 0);
        cf.g1.J(parcel, 11, 4);
        parcel.writeInt(this.G);
        cf.g1.L(parcel, iK);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public xn(s7.c cVar) {
        boolean z2 = cVar.f32064a;
        int i4 = cVar.f32065b;
        boolean z8 = cVar.f32067d;
        int i10 = cVar.f32068e;
        p7.t tVar = cVar.f32069f;
        this(4, z2, i4, z8, i10, tVar != null ? new v7.y2(tVar) : null, cVar.f32070g, cVar.f32066c, 0, false, 0);
    }
}
