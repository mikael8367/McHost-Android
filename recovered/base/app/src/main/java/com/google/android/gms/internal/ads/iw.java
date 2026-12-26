package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class iw extends uh implements jw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9187a = 0;

    public iw() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        qw owVar = null;
        qw owVar2 = null;
        v7.p1 p1Var = null;
        rw rwVar = null;
        mw kwVar = null;
        switch (i4) {
            case 1:
                v7.b3 b3Var = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    owVar = iInterfaceQueryLocalInterface instanceof qw ? (qw) iInterfaceQueryLocalInterface : new ow(strongBinder);
                }
                vh.f(parcel);
                c2(b3Var, owVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    kwVar = iInterfaceQueryLocalInterface2 instanceof mw ? (mw) iInterfaceQueryLocalInterface2 : new kw(strongBinder2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback", 0);
                }
                vh.f(parcel);
                l0(kwVar);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzh = zzh();
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeInt(zZzh ? 1 : 0);
                return true;
            case 4:
                String strZzi = zzi();
                parcel2.writeNoException();
                parcel2.writeString(strZzi);
                return true;
            case 5:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                v0(aVarZ1);
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    rwVar = iInterfaceQueryLocalInterface3 instanceof rw ? (rw) iInterfaceQueryLocalInterface3 : new rw(strongBinder3, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener", 0);
                }
                vh.f(parcel);
                G3(rwVar);
                parcel2.writeNoException();
                return true;
            case 7:
                uw uwVar = (uw) vh.b(parcel, uw.CREATOR);
                vh.f(parcel);
                H3(uwVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener");
                    p1Var = iInterfaceQueryLocalInterface4 instanceof v7.p1 ? (v7.p1) iInterfaceQueryLocalInterface4 : new v7.p1(strongBinder4, "com.google.android.gms.ads.internal.client.IOnAdMetadataChangedListener", 0);
                }
                vh.f(parcel);
                J1(p1Var);
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundleZzf = zzf();
                parcel2.writeNoException();
                vh.d(parcel2, bundleZzf);
                return true;
            case 10:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                ClassLoader classLoader2 = vh.f13893a;
                boolean z2 = parcel.readInt() != 0;
                vh.f(parcel);
                z2(aVarZ2, z2);
                parcel2.writeNoException();
                return true;
            case 11:
                gw gwVarZzk = zzk();
                parcel2.writeNoException();
                vh.e(parcel2, gwVarZzk);
                return true;
            case 12:
                v7.w1 w1VarZzl = zzl();
                parcel2.writeNoException();
                vh.e(parcel2, w1VarZzl);
                return true;
            case 13:
                v7.r1 r1VarI4 = v7.u2.i4(parcel.readStrongBinder());
                vh.f(parcel);
                T2(r1VarI4);
                parcel2.writeNoException();
                return true;
            case 14:
                v7.b3 b3Var2 = (v7.b3) vh.b(parcel, v7.b3.CREATOR);
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    owVar2 = iInterfaceQueryLocalInterface5 instanceof qw ? (qw) iInterfaceQueryLocalInterface5 : new ow(strongBinder5);
                }
                vh.f(parcel);
                r1(b3Var2, owVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                boolean zA = vh.a(parcel);
                vh.f(parcel);
                E3(zA);
                parcel2.writeNoException();
                return true;
            case 16:
                String strZzm = zzm();
                parcel2.writeNoException();
                parcel2.writeString(strZzm);
                return true;
            case 17:
                long jZzp = zzp();
                parcel2.writeNoException();
                parcel2.writeLong(jZzp);
                return true;
            case 18:
                long j = parcel.readLong();
                vh.f(parcel);
                i2(j);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
