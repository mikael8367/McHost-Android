package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ox0 extends uh implements nx0 {
    public ox0() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 2:
                e9.b.z1(parcel.readStrongBinder());
                parcel.readString();
                vh.f(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                vh.f(parcel);
                break;
            case 5:
                parcel.createByteArray();
                vh.f(parcel);
                break;
            case 6:
                parcel.readInt();
                vh.f(parcel);
                break;
            case 7:
                parcel.readInt();
                vh.f(parcel);
                break;
            case 8:
                e9.b.z1(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                vh.f(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void L3() {
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void G(int i4) {
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void e2(byte[] bArr) {
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void zzh(int i4) {
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void c3(e9.b bVar, String str) {
    }
}
