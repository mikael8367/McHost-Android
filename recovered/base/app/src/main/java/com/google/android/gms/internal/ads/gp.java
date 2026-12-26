package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gp extends uh implements vo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zq0 f8336a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(zq0 zq0Var) {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
        this.f8336a = zq0Var;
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
        String string = parcel.readString();
        vh.f(parcel);
        w3(qoVar, string);
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.vo
    public final void w3(ro roVar, String str) {
        ry0 ry0Var;
        zq0 zq0Var = this.f8336a;
        if (((com.google.ads.mediation.e) zq0Var.f15753c) == null) {
            return;
        }
        synchronized (zq0Var) {
            ry0Var = (ry0) zq0Var.f15754d;
            if (ry0Var == null) {
                ry0Var = new ry0(roVar);
                zq0Var.f15754d = ry0Var;
            }
        }
        zq0 zq0Var2 = (zq0) ((com.google.ads.mediation.e) zq0Var.f15753c).f5849b;
        zq0Var2.getClass();
        try {
            ((ps) zq0Var2.f15752b).k3((ro) ry0Var.f12567b, str);
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }
}
