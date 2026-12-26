package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jq extends x8.a {
    public static final Parcelable.Creator<jq> CREATOR = new hj(4);
    public final boolean C;
    public final long D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f9463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f9464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f9465f;

    public jq(boolean z2, String str, int i4, byte[] bArr, String[] strArr, String[] strArr2, boolean z8, long j) {
        this.f9460a = z2;
        this.f9461b = str;
        this.f9462c = i4;
        this.f9463d = bArr;
        this.f9464e = strArr;
        this.f9465f = strArr2;
        this.C = z8;
        this.D = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f9460a ? 1 : 0);
        cf.g1.D(parcel, 2, this.f9461b);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f9462c);
        cf.g1.w(parcel, 4, this.f9463d);
        cf.g1.E(parcel, 5, this.f9464e);
        cf.g1.E(parcel, 6, this.f9465f);
        cf.g1.J(parcel, 7, 4);
        parcel.writeInt(this.C ? 1 : 0);
        cf.g1.J(parcel, 8, 8);
        parcel.writeLong(this.D);
        cf.g1.L(parcel, iK);
    }
}
