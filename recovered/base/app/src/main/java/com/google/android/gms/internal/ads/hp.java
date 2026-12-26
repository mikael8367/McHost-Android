package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hp extends uh implements xo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zq0 f8714a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp(zq0 zq0Var) {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
        this.f8714a = zq0Var;
    }

    @Override // com.google.android.gms.internal.ads.xo
    public final void S0(ro roVar) {
        ry0 ry0Var;
        String strZzh;
        zq0 zq0Var = this.f8714a;
        com.google.ads.mediation.e eVar = (com.google.ads.mediation.e) zq0Var.f15752b;
        synchronized (zq0Var) {
            ry0Var = (ry0) zq0Var.f15754d;
            if (ry0Var == null) {
                ry0Var = new ry0(roVar);
                zq0Var.f15754d = ry0Var;
            }
        }
        zq0 zq0Var2 = (zq0) eVar.f5849b;
        zq0Var2.getClass();
        w8.z.d("#008 Must be called on the main UI thread.");
        try {
            strZzh = ((ro) ry0Var.f12567b).zzh();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
            strZzh = null;
        }
        a8.m.a("Adapter called onAdLoaded with template id ".concat(String.valueOf(strZzh)));
        zq0Var2.f15754d = ry0Var;
        try {
            ((ps) zq0Var2.f15752b).zzj();
        } catch (RemoteException e11) {
            a8.m.i("#007 Could not call remote method.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        ro qoVar;
        if (i4 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            qoVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
            qoVar = iInterfaceQueryLocalInterface instanceof ro ? (ro) iInterfaceQueryLocalInterface : new qo(strongBinder);
        }
        vh.f(parcel);
        S0(qoVar);
        parcel2.writeNoException();
        return true;
    }
}
