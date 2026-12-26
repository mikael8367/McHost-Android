package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class zn extends uh implements ao {
    public static ao i4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        return iInterfaceQueryLocalInterface instanceof ao ? (ao) iInterfaceQueryLocalInterface : new yn(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 2) {
            parcel2.writeNoException();
            parcel2.writeString(((tn) this).f13282a);
            return true;
        }
        if (i4 != 3) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeList(((tn) this).f13284c);
        return true;
    }
}
