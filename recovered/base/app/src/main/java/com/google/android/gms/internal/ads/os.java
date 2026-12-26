package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class os extends uh implements ps {
    public os() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static ps i4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof ps ? (ps) iInterfaceQueryLocalInterface : new ns(iBinder);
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
                int i10 = parcel.readInt();
                vh.f(parcel);
                zzg(i10);
                break;
            case 4:
                zzh();
                break;
            case 5:
                zzi();
                break;
            case 6:
                zzj();
                break;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                }
                vh.f(parcel);
                break;
            case 8:
                zzk();
                break;
            case 9:
                String string = parcel.readString();
                String string2 = parcel.readString();
                vh.f(parcel);
                z3(string, string2);
                break;
            case 10:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
                }
                parcel.readString();
                vh.f(parcel);
                break;
            case 11:
                zzn();
                break;
            case 12:
                parcel.readString();
                vh.f(parcel);
                break;
            case 13:
                k();
                break;
            case 14:
                ew ewVar = (ew) vh.b(parcel, ew.CREATOR);
                vh.f(parcel);
                v3(ewVar);
                break;
            case 15:
                a();
                break;
            case 16:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    fwVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    fwVar = iInterfaceQueryLocalInterface instanceof gw ? (gw) iInterfaceQueryLocalInterface : new fw(strongBinder3);
                }
                vh.f(parcel);
                W(fwVar);
                break;
            case 17:
                int i11 = parcel.readInt();
                vh.f(parcel);
                x(i11);
                break;
            case 18:
                s2();
                break;
            case 19:
                vh.f(parcel);
                break;
            case 20:
                g();
                break;
            case 21:
                String string3 = parcel.readString();
                vh.f(parcel);
                y(string3);
                break;
            case 22:
                int i12 = parcel.readInt();
                String string4 = parcel.readString();
                vh.f(parcel);
                c4(i12, string4);
                break;
            case 23:
                v7.z1 z1Var = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
                vh.f(parcel);
                r2(z1Var);
                break;
            case 24:
                v7.z1 z1Var2 = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
                vh.f(parcel);
                V3(z1Var2);
                break;
            case 25:
                d();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
