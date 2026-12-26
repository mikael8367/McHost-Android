package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yn extends th implements ao {
    public yn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo", 0);
    }

    @Override // com.google.android.gms.internal.ads.ao
    public final String zza() {
        Parcel parcelZ1 = z1(g1(), 2);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ao
    public final ArrayList zzb() {
        Parcel parcelZ1 = z1(g1(), 3);
        ArrayList arrayList = parcelZ1.readArrayList(vh.f13893a);
        parcelZ1.recycle();
        return arrayList;
    }
}
