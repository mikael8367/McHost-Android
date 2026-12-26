package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u40 extends uh implements zi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t40 f13474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v7.k0 f13475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bp0 f13476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final se0 f13478e;

    public u40(t40 t40Var, v7.k0 k0Var, bp0 bp0Var, se0 se0Var) {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
        this.f13474a = t40Var;
        this.f13475b = k0Var;
        this.f13476c = bp0Var;
        this.f13478e = se0Var;
        ul ulVar = yl.f15292y1;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && Build.VERSION.SDK_INT >= 35) {
            this.f13477d = true;
        } else {
            this.f13477d = ((Boolean) rVar.f34169c.a(yl.f15309z1)).booleanValue();
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        u60 u60Var;
        u60 u60Var2;
        dj cjVar = null;
        String strI = null;
        v7.k0 k0Var = this.f13475b;
        t40 t40Var = this.f13474a;
        switch (i4) {
            case 2:
                parcel2.writeNoException();
                vh.e(parcel2, k0Var);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                }
                vh.f(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    cjVar = iInterfaceQueryLocalInterface instanceof dj ? (dj) iInterfaceQueryLocalInterface : new cj(strongBinder2, "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback", 0);
                }
                vh.f(parcel);
                x0(aVarZ1, cjVar);
                parcel2.writeNoException();
                return true;
            case 5:
                v7.w1 w1VarZzg = zzg();
                parcel2.writeNoException();
                vh.e(parcel2, w1VarZzg);
                return true;
            case 6:
                boolean zA = vh.a(parcel);
                vh.f(parcel);
                this.f13477d = zA;
                parcel2.writeNoException();
                return true;
            case 7:
                v7.r1 r1VarI4 = v7.u2.i4(parcel.readStrongBinder());
                vh.f(parcel);
                w8.z.d("setOnPaidEventListener must be called on the main UI thread.");
                bp0 bp0Var = this.f13476c;
                if (bp0Var != null) {
                    try {
                        if (!r1VarI4.zzf()) {
                            this.f13478e.b();
                        }
                    } catch (RemoteException e10) {
                        int i10 = z7.z.f37050b;
                        a8.m.b("Error in making CSI ping for reporting paid event callback", e10);
                    }
                    bp0Var.C.set(r1VarI4);
                    break;
                }
                parcel2.writeNoException();
                return true;
            case 8:
                try {
                    strI = k0Var.i();
                    break;
                } catch (RemoteException e11) {
                    int i11 = z7.z.f37050b;
                    a8.m.i("#007 Could not call remote method.", e11);
                }
                parcel2.writeNoException();
                parcel2.writeString(strI);
                return true;
            case 9:
                long j = (t40Var == null || (u60Var = t40Var.j) == null) ? 0L : u60Var.f13495a.get();
                parcel2.writeNoException();
                parcel2.writeLong(j);
                return true;
            case 10:
                long j10 = parcel.readLong();
                vh.f(parcel);
                if (t40Var != null && (u60Var2 = t40Var.j) != null) {
                    u60Var2.a(j10);
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zi
    public final void x0(e9.a aVar, dj djVar) {
        try {
            this.f13476c.f6644d.set(djVar);
            this.f13474a.c((Activity) e9.b.G1(aVar), this.f13477d);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zi
    public final v7.w1 zzg() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V7)).booleanValue()) {
            return this.f13474a.f11931f;
        }
        return null;
    }
}
