package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gj extends x8.a {
    public static final Parcelable.Creator<gj> CREATOR = new hj(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ParcelFileDescriptor f8297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8301e;

    public gj(ParcelFileDescriptor parcelFileDescriptor, boolean z2, boolean z8, long j, boolean z10) {
        this.f8297a = parcelFileDescriptor;
        this.f8298b = z2;
        this.f8299c = z8;
        this.f8300d = j;
        this.f8301e = z10;
    }

    public final synchronized boolean e() {
        return this.f8297a != null;
    }

    public final synchronized ParcelFileDescriptor.AutoCloseInputStream f() {
        if (this.f8297a == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.f8297a);
        this.f8297a = null;
        return autoCloseInputStream;
    }

    public final synchronized boolean g() {
        return this.f8299c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        ParcelFileDescriptor parcelFileDescriptor;
        boolean z2;
        long j;
        int iK = cf.g1.K(parcel, 20293);
        synchronized (this) {
            parcelFileDescriptor = this.f8297a;
        }
        cf.g1.C(parcel, 2, parcelFileDescriptor, i4);
        synchronized (this) {
            z2 = this.f8298b;
        }
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean zG = g();
        cf.g1.J(parcel, 4, 4);
        parcel.writeInt(zG ? 1 : 0);
        synchronized (this) {
            j = this.f8300d;
        }
        cf.g1.J(parcel, 5, 8);
        parcel.writeLong(j);
        boolean zZzg = zzg();
        cf.g1.J(parcel, 6, 4);
        parcel.writeInt(zZzg ? 1 : 0);
        cf.g1.L(parcel, iK);
    }

    public final synchronized boolean zzg() {
        return this.f8301e;
    }
}
