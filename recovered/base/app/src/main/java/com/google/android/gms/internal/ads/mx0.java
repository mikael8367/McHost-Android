package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mx0 extends th implements nx0 {
    @Override // com.google.android.gms.internal.ads.nx0
    public final void G(int i4) {
        Parcel parcelG1 = g1();
        parcelG1.writeInt(i4);
        G1(parcelG1, 7);
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void L3() {
        Parcel parcelG1 = g1();
        parcelG1.writeIntArray(null);
        G1(parcelG1, 4);
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void c3(e9.b bVar, String str) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, bVar);
        parcelG1.writeString(str);
        parcelG1.writeString(null);
        G1(parcelG1, 8);
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void e2(byte[] bArr) {
        Parcel parcelG1 = g1();
        parcelG1.writeByteArray(bArr);
        G1(parcelG1, 5);
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void zze() {
        G1(g1(), 3);
    }

    @Override // com.google.android.gms.internal.ads.nx0
    public final void zzh(int i4) {
        Parcel parcelG1 = g1();
        parcelG1.writeInt(i4);
        G1(parcelG1, 6);
    }
}
