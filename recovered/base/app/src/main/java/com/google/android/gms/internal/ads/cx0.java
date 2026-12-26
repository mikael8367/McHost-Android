package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cx0 extends x8.a {
    public static final Parcelable.Creator<cx0> CREATOR = new hj(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ne f7037b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f7038c;

    public cx0(int i4, byte[] bArr) {
        this.f7036a = i4;
        this.f7038c = bArr;
        zzb();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f7036a);
        byte[] bArrB = this.f7038c;
        if (bArrB == null) {
            bArrB = this.f7037b.b();
        }
        cf.g1.w(parcel, 2, bArrB);
        cf.g1.L(parcel, iK);
    }

    public final void zzb() {
        ne neVar = this.f7037b;
        if (neVar != null || this.f7038c == null) {
            if (neVar == null || this.f7038c != null) {
                if (neVar != null && this.f7038c != null) {
                    throw new IllegalStateException("Invalid internal representation - full");
                }
                if (neVar != null || this.f7038c != null) {
                    throw new IllegalStateException("Impossible");
                }
                throw new IllegalStateException("Invalid internal representation - empty");
            }
        }
    }
}
