package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jr0 extends x8.a {
    public static final Parcelable.Creator<jr0> CREATOR = new hj(19);
    public final String C;
    public final int D;
    public final int E;
    public final int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ir0 f9489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9492f;

    public jr0(int i4, int i10, int i11, int i12, String str, int i13, int i14) {
        ir0[] ir0VarArrValues = ir0.values();
        this.f9487a = null;
        this.f9488b = i4;
        this.f9489c = ir0VarArrValues[i4];
        this.f9490d = i10;
        this.f9491e = i11;
        this.f9492f = i12;
        this.C = str;
        this.D = i13;
        this.F = new int[]{1, 2, 3}[i13];
        this.E = i14;
        int i15 = new int[]{1}[i14];
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f9488b);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f9490d);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f9491e);
        cf.g1.J(parcel, 4, 4);
        parcel.writeInt(this.f9492f);
        cf.g1.D(parcel, 5, this.C);
        cf.g1.J(parcel, 6, 4);
        parcel.writeInt(this.D);
        cf.g1.J(parcel, 7, 4);
        parcel.writeInt(this.E);
        cf.g1.L(parcel, iK);
    }

    public jr0(Context context, ir0 ir0Var, int i4, int i10, int i11, String str, String str2) {
        ir0.values();
        this.f9487a = context;
        this.f9488b = ir0Var.ordinal();
        this.f9489c = ir0Var;
        this.f9490d = i4;
        this.f9491e = i10;
        this.f9492f = i11;
        this.C = str;
        int i12 = "oldest".equals(str2) ? 1 : (!"lru".equals(str2) && "lfu".equals(str2)) ? 3 : 2;
        this.F = i12;
        this.D = i12 - 1;
        this.E = 0;
    }
}
