package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rx extends th implements tx {
    public rx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator", 0);
    }

    @Override // com.google.android.gms.internal.ads.tx
    public final e9.a F2(e9.a aVar, e9.a aVar2, String str, e9.a aVar3) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, aVar2);
        parcelG1.writeString(str);
        vh.e(parcelG1, aVar3);
        return s.f0.j(z1(parcelG1, 11));
    }

    @Override // com.google.android.gms.internal.ads.tx
    public final void X3(e9.a aVar, xx xxVar, qx qxVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, xxVar);
        vh.e(parcelG1, qxVar);
        G1(parcelG1, 1);
    }

    @Override // com.google.android.gms.internal.ads.tx
    public final void w(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 8);
    }
}
