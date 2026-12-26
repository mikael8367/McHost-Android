package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nw extends th {
    public final IBinder i4(e9.b bVar, String str, is isVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, bVar);
        parcelG1.writeString(str);
        vh.e(parcelG1, isVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 1);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        parcelZ1.recycle();
        return strongBinder;
    }
}
