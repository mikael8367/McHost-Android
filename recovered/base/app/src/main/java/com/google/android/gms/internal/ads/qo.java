package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qo extends th implements ro {
    public qo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd", 0);
    }

    @Override // com.google.android.gms.internal.ads.ro
    public final boolean R(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        Parcel parcelZ1 = z1(parcelG1, 17);
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.ro
    public final boolean d3(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        Parcel parcelZ1 = z1(parcelG1, 10);
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.ro
    public final String zzh() {
        Parcel parcelZ1 = z1(g1(), 4);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ro
    public final e9.a zzm() {
        return s.f0.j(z1(g1(), 9));
    }
}
