package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hu extends th implements iu {
    public hu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils", 0);
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void D(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 4);
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void I3(String[] strArr, int[] iArr, e9.a aVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeStringArray(strArr);
        parcelG1.writeIntArray(iArr);
        vh.e(parcelG1, aVar);
        G1(parcelG1, 5);
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void T(Intent intent) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, intent);
        G1(parcelG1, 1);
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void j3(e9.a aVar, x7.a aVar2) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, aVar2);
        G1(parcelG1, 6);
    }

    @Override // com.google.android.gms.internal.ads.iu
    public final void zzg() {
        G1(g1(), 3);
    }
}
