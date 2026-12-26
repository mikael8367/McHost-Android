package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class lw extends uh implements mw {
    public lw() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        gw fwVar;
        switch (i4) {
            case 1:
                zze();
                break;
            case 2:
                zzf();
                break;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    fwVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    fwVar = iInterfaceQueryLocalInterface instanceof gw ? (gw) iInterfaceQueryLocalInterface : new fw(strongBinder);
                }
                vh.f(parcel);
                Y0(fwVar);
                break;
            case 4:
                int i10 = parcel.readInt();
                vh.f(parcel);
                zzh(i10);
                break;
            case 5:
                v7.z1 z1Var = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
                vh.f(parcel);
                y3(z1Var);
                break;
            case 6:
                zzj();
                break;
            case 7:
                zzk();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
