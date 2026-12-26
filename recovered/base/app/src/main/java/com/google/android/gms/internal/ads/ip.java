package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ip extends uh implements bp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9119b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip(Object obj, int i4) {
        super("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
        this.f9118a = i4;
        this.f9119b = obj;
    }

    @Override // com.google.android.gms.internal.ads.bp
    public final void P2(ep epVar) {
        String strZze;
        String strZzg;
        String strZzi;
        String strZzj;
        Double dValueOf;
        String strZzl;
        String strZzm;
        switch (this.f9118a) {
            case 0:
                n8 n8Var = new n8(epVar);
                com.google.ads.mediation.e eVar = (com.google.ads.mediation.e) this.f9119b;
                eVar.getClass();
                com.google.ads.mediation.a aVar = new com.google.ads.mediation.a();
                aVar.f5841l = new Bundle();
                ep epVar2 = (ep) n8Var.f10801b;
                Object objG1 = null;
                try {
                    strZze = epVar2.zze();
                } catch (RemoteException e10) {
                    a8.m.d("", e10);
                    strZze = null;
                }
                aVar.f5831a = strZze;
                aVar.f5832b = (ArrayList) n8Var.f10802c;
                try {
                    strZzg = epVar2.zzg();
                } catch (RemoteException e11) {
                    a8.m.d("", e11);
                    strZzg = null;
                }
                aVar.f5833c = strZzg;
                aVar.f5834d = (ho) n8Var.f10803d;
                try {
                    strZzi = epVar2.zzi();
                } catch (RemoteException e12) {
                    a8.m.d("", e12);
                    strZzi = null;
                }
                aVar.f5835e = strZzi;
                try {
                    strZzj = epVar2.zzj();
                } catch (RemoteException e13) {
                    a8.m.d("", e13);
                    strZzj = null;
                }
                aVar.f5836f = strZzj;
                try {
                    double dZzk = epVar2.zzk();
                    dValueOf = dZzk != -1.0d ? Double.valueOf(dZzk) : null;
                } catch (RemoteException e14) {
                    a8.m.d("", e14);
                }
                aVar.f5837g = dValueOf;
                try {
                    strZzl = epVar2.zzl();
                } catch (RemoteException e15) {
                    a8.m.d("", e15);
                    strZzl = null;
                }
                aVar.f5838h = strZzl;
                try {
                    strZzm = epVar2.zzm();
                } catch (RemoteException e16) {
                    a8.m.d("", e16);
                    strZzm = null;
                }
                aVar.f5839i = strZzm;
                try {
                    e9.a aVarP = epVar2.p();
                    if (aVarP != null) {
                        objG1 = e9.b.G1(aVarP);
                    }
                } catch (RemoteException e17) {
                    a8.m.d("", e17);
                }
                aVar.f5840k = objG1;
                aVar.f5842m = true;
                aVar.f5843n = true;
                p7.s sVar = (p7.s) n8Var.f10804e;
                try {
                    if (epVar2.zzn() != null) {
                        sVar.a(epVar2.zzn());
                    }
                } catch (RemoteException e18) {
                    a8.m.d("Exception occurred while getting video controller", e18);
                }
                aVar.j = sVar;
                c8.s sVar2 = eVar.f5849b;
                AbstractAdViewAdapter abstractAdViewAdapter = eVar.f5848a;
                zq0 zq0Var = (zq0) sVar2;
                zq0Var.getClass();
                w8.z.d("#008 Must be called on the main UI thread.");
                a8.m.a("Adapter called onAdLoaded.");
                zq0Var.f15753c = aVar;
                if (!(abstractAdViewAdapter instanceof AdMobAdapter)) {
                    Object obj = new Object();
                    new vs();
                    synchronized (obj) {
                    }
                }
                try {
                    ((ps) zq0Var.f15752b).zzj();
                    return;
                } catch (RemoteException e19) {
                    a8.m.i("#007 Could not call remote method.", e19);
                    return;
                }
            default:
                gu guVar = new gu(epVar);
                u50 u50Var = (u50) this.f9119b;
                ((og0) u50Var.f13491b).i4(guVar, (String) u50Var.f13492c);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        ep dpVar;
        if (i4 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            dpVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
            dpVar = iInterfaceQueryLocalInterface instanceof ep ? (ep) iInterfaceQueryLocalInterface : new dp(strongBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd", 0);
        }
        vh.f(parcel);
        P2(dpVar);
        parcel2.writeNoException();
        return true;
    }
}
