package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fw extends th implements gw {
    public fw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem", 0);
    }

    @Override // com.google.android.gms.internal.ads.gw
    public final String zze() {
        Parcel parcelZ1 = z1(g1(), 1);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.gw
    public final int zzf() {
        Parcel parcelZ1 = z1(g1(), 2);
        int i4 = parcelZ1.readInt();
        parcelZ1.recycle();
        return i4;
    }
}
