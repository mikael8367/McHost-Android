package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class io extends th implements ko {
    public io(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate", 0);
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final void O0(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 6);
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final void Q2(eo eoVar) {
        Parcel parcelG1 = g1();
        ClassLoader classLoader = vh.f13893a;
        parcelG1.writeStrongBinder(null);
        G1(parcelG1, 8);
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final void S3(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 3);
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final void X1(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 7);
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final void a3(e9.a aVar, String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        vh.e(parcelG1, aVar);
        G1(parcelG1, 1);
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final void q0(e9.b bVar, int i4) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, bVar);
        parcelG1.writeInt(i4);
        G1(parcelG1, 5);
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final void s1(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 9);
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final e9.a zzb(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        return s.f0.j(z1(parcelG1, 2));
    }
}
