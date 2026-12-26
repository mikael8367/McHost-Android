package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jv extends th implements kv {
    @Override // com.google.android.gms.internal.ads.kv
    public final void D3(qv qvVar, nv nvVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, qvVar);
        vh.e(parcelG1, nvVar);
        G1(parcelG1, 6);
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void K3(String str, nv nvVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        vh.e(parcelG1, nvVar);
        G1(parcelG1, 7);
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void Y(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        G1(parcelG1, 9);
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void Y3(qv qvVar, nv nvVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, qvVar);
        vh.e(parcelG1, nvVar);
        G1(parcelG1, 5);
    }

    @Override // com.google.android.gms.internal.ads.kv
    public final void v2(qv qvVar, nv nvVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, qvVar);
        vh.e(parcelG1, nvVar);
        G1(parcelG1, 4);
    }
}
