package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class za0 extends uh implements eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ib0 f15614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e9.a f15615b;

    public za0(ib0 ib0Var) {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
        this.f15614a = ib0Var;
    }

    public static float i4(e9.a aVar) {
        Drawable drawable;
        return (aVar == null || (drawable = (Drawable) e9.b.G1(aVar)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        float f10;
        y0 y0VarZzN;
        int i10;
        int i11;
        int i12;
        yo yoVar;
        u00 u00Var;
        float fZzm = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (i4) {
            case 2:
                ib0 ib0Var = this.f15614a;
                synchronized (ib0Var) {
                    f10 = ib0Var.f9004x;
                }
                if (f10 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    synchronized (ib0Var) {
                        fZzm = ib0Var.f9004x;
                    }
                } else if (ib0Var.r() != null) {
                    try {
                        fZzm = ib0Var.r().zzm();
                    } catch (RemoteException e10) {
                        int i13 = z7.z.f37050b;
                        a8.m.d("Remote exception getting video controller aspect ratio.", e10);
                    }
                    break;
                } else {
                    e9.a aVar = this.f15615b;
                    if (aVar != null) {
                        fZzm = i4(aVar);
                    } else if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15055je)).booleanValue() || ib0Var.i() == null || (y0VarZzN = ib0Var.i().zzN()) == null || (i10 = y0VarZzN.f14687c) < 0 || (i11 = y0VarZzN.f14686b) <= 0) {
                        go goVarB = ib0Var.b();
                        if (goVarB != null) {
                            float fZzd = (goVarB.zzd() == -1 || goVarB.zze() == -1) ? 0.0f : goVarB.zzd() / goVarB.zze();
                            fZzm = fZzd == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? i4(goVarB.zza()) : fZzd;
                        }
                    } else {
                        fZzm = i10 / i11;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeFloat(fZzm);
                return true;
            case 3:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                this.f15615b = aVarZ1;
                parcel2.writeNoException();
                return true;
            case 4:
                e9.a aVarZzg = zzg();
                parcel2.writeNoException();
                vh.e(parcel2, aVarZzg);
                return true;
            case 5:
                ib0 ib0Var2 = this.f15614a;
                if (ib0Var2.r() != null) {
                    fZzm = ib0Var2.r().zzj();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(fZzm);
                return true;
            case 6:
                ib0 ib0Var3 = this.f15614a;
                if (ib0Var3.r() != null) {
                    fZzm = ib0Var3.r().zzk();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(fZzm);
                return true;
            case 7:
                v7.a2 a2VarR = this.f15614a.r();
                parcel2.writeNoException();
                vh.e(parcel2, a2VarR);
                return true;
            case 8:
                i12 = this.f15614a.r() != null ? 1 : 0;
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeInt(i12);
                return true;
            case 9:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    yoVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    yoVar = iInterfaceQueryLocalInterface instanceof yo ? (yo) iInterfaceQueryLocalInterface : new yo(strongBinder, "com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener", 0);
                }
                vh.f(parcel);
                ib0 ib0Var4 = this.f15614a;
                if (ib0Var4.r() instanceof m10) {
                    m10 m10Var = (m10) ib0Var4.r();
                    synchronized (m10Var.f10430b) {
                        m10Var.J = yoVar;
                        break;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 10:
                ib0 ib0Var5 = this.f15614a;
                synchronized (ib0Var5) {
                    u00Var = ib0Var5.j;
                }
                i12 = u00Var != null ? 1 : 0;
                parcel2.writeNoException();
                ClassLoader classLoader2 = vh.f13893a;
                parcel2.writeInt(i12);
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.eo
    public final e9.a zzg() {
        e9.a aVar = this.f15615b;
        if (aVar != null) {
            return aVar;
        }
        go goVarB = this.f15614a.b();
        if (goVarB == null) {
            return null;
        }
        return goVarB.zza();
    }
}
