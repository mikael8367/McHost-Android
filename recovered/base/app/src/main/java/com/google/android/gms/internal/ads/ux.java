package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ux extends th implements wx {
    public final tx i4(e9.b bVar, is isVar) {
        tx rxVar;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, bVar);
        vh.e(parcelG1, isVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 2);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            rxVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            rxVar = iInterfaceQueryLocalInterface instanceof tx ? (tx) iInterfaceQueryLocalInterface : new rx(strongBinder);
        }
        parcelZ1.recycle();
        return rxVar;
    }
}
