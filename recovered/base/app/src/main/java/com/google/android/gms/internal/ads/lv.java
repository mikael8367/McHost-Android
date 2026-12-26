package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lv extends th implements nv {
    public lv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener", 0);
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void O2(ParcelFileDescriptor parcelFileDescriptor) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, parcelFileDescriptor);
        G1(parcelG1, 1);
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void b2(z7.m mVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, mVar);
        G1(parcelG1, 2);
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void o1(ParcelFileDescriptor parcelFileDescriptor, qv qvVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, parcelFileDescriptor);
        vh.c(parcelG1, qvVar);
        G1(parcelG1, 3);
    }
}
