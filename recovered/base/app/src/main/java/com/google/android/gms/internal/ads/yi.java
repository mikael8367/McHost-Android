package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yi extends th implements zi {
    @Override // com.google.android.gms.internal.ads.zi
    public final void x0(e9.a aVar, dj djVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, djVar);
        G1(parcelG1, 4);
    }

    @Override // com.google.android.gms.internal.ads.zi
    public final v7.w1 zzg() {
        Parcel parcelZ1 = z1(g1(), 5);
        v7.w1 w1VarI4 = h70.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return w1VarI4;
    }
}
