package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class js extends th implements ks {
    @Override // com.google.android.gms.internal.ads.ks
    public final boolean e0(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        Parcel parcelZ1 = z1(parcelG1, 4);
        ClassLoader classLoader = vh.f13893a;
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.ks
    public final ms zza(String str) {
        ms lsVar;
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        Parcel parcelZ1 = z1(parcelG1, 1);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            lsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            lsVar = iInterfaceQueryLocalInterface instanceof ms ? (ms) iInterfaceQueryLocalInterface : new ls(strongBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter", 0);
        }
        parcelZ1.recycle();
        return lsVar;
    }

    @Override // com.google.android.gms.internal.ads.ks
    public final boolean zzb(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        Parcel parcelZ1 = z1(parcelG1, 2);
        ClassLoader classLoader = vh.f13893a;
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.ks
    public final qt zzd(String str) {
        qt ptVar;
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        Parcel parcelZ1 = z1(parcelG1, 3);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        int i4 = ut.f13671e;
        if (strongBinder == null) {
            ptVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
            ptVar = iInterfaceQueryLocalInterface instanceof qt ? (qt) iInterfaceQueryLocalInterface : new pt(strongBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter", 0);
        }
        parcelZ1.recycle();
        return ptVar;
    }
}
