package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.hu;
import com.google.android.gms.internal.ads.hw;
import com.google.android.gms.internal.ads.io;
import com.google.android.gms.internal.ads.iu;
import com.google.android.gms.internal.ads.iw;
import com.google.android.gms.internal.ads.jo;
import com.google.android.gms.internal.ads.jw;
import com.google.android.gms.internal.ads.ko;
import com.google.android.gms.internal.ads.ks;
import com.google.android.gms.internal.ads.oi0;
import com.google.android.gms.internal.ads.ou;
import com.google.android.gms.internal.ads.pu;
import com.google.android.gms.internal.ads.qu;
import com.google.android.gms.internal.ads.rx;
import com.google.android.gms.internal.ads.sx;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.tx;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends th implements x0 {
    @Override // v7.x0
    public final t1 A0(e9.a aVar, ks ksVar, int i4) {
        t1 s1Var;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 17);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            s1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            s1Var = iInterfaceQueryLocalInterface instanceof t1 ? (t1) iInterfaceQueryLocalInterface : new s1(strongBinder);
        }
        parcelZ1.recycle();
        return s1Var;
    }

    @Override // v7.x0
    public final k0 I1(e9.a aVar, e3 e3Var, String str, ks ksVar, int i4) {
        k0 i0Var;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, e3Var);
        parcelG1.writeString(str);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 13);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            i0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            i0Var = iInterfaceQueryLocalInterface instanceof k0 ? (k0) iInterfaceQueryLocalInterface : new i0(strongBinder);
        }
        parcelZ1.recycle();
        return i0Var;
    }

    @Override // v7.x0
    public final k0 K0(e9.a aVar, e3 e3Var, String str, ks ksVar, int i4) {
        k0 i0Var;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, e3Var);
        parcelG1.writeString(str);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 1);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            i0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            i0Var = iInterfaceQueryLocalInterface instanceof k0 ? (k0) iInterfaceQueryLocalInterface : new i0(strongBinder);
        }
        parcelZ1.recycle();
        return i0Var;
    }

    @Override // v7.x0
    public final jw N3(e9.a aVar, String str, ks ksVar, int i4) {
        jw hwVar;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeString(str);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 12);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        int i10 = iw.f9187a;
        if (strongBinder == null) {
            hwVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            hwVar = iInterfaceQueryLocalInterface instanceof jw ? (jw) iInterfaceQueryLocalInterface : new hw(strongBinder);
        }
        parcelZ1.recycle();
        return hwVar;
    }

    @Override // v7.x0
    public final g1 Q0(e9.a aVar, int i4) {
        g1 e1Var;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 9);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            e1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            e1Var = iInterfaceQueryLocalInterface instanceof g1 ? (g1) iInterfaceQueryLocalInterface : new e1(strongBinder);
        }
        parcelZ1.recycle();
        return e1Var;
    }

    @Override // v7.x0
    public final iu T1(e9.a aVar, ks ksVar, int i4) {
        iu huVar;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 15);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        int i10 = oi0.D;
        if (strongBinder == null) {
            huVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            huVar = iInterfaceQueryLocalInterface instanceof iu ? (iu) iInterfaceQueryLocalInterface : new hu(strongBinder);
        }
        parcelZ1.recycle();
        return huVar;
    }

    @Override // v7.x0
    public final tx f1(e9.a aVar, ks ksVar, int i4) {
        tx rxVar;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 14);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        int i10 = sx.f12962a;
        if (strongBinder == null) {
            rxVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            rxVar = iInterfaceQueryLocalInterface instanceof tx ? (tx) iInterfaceQueryLocalInterface : new rx(strongBinder);
        }
        parcelZ1.recycle();
        return rxVar;
    }

    @Override // v7.x0
    public final ko j0(e9.a aVar, e9.a aVar2) {
        ko ioVar;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, aVar2);
        Parcel parcelZ1 = z1(parcelG1, 5);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        int i4 = jo.f9453a;
        if (strongBinder == null) {
            ioVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
            ioVar = iInterfaceQueryLocalInterface instanceof ko ? (ko) iInterfaceQueryLocalInterface : new io(strongBinder);
        }
        parcelZ1.recycle();
        return ioVar;
    }

    @Override // v7.x0
    public final g0 n0(e9.a aVar, String str, ks ksVar, int i4) {
        g0 e0Var;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeString(str);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 3);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            e0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            e0Var = iInterfaceQueryLocalInterface instanceof g0 ? (g0) iInterfaceQueryLocalInterface : new e0(strongBinder);
        }
        parcelZ1.recycle();
        return e0Var;
    }

    @Override // v7.x0
    public final k0 o0(e9.a aVar, e3 e3Var, String str, ks ksVar, int i4) {
        k0 i0Var;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, e3Var);
        parcelG1.writeString(str);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 2);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            i0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            i0Var = iInterfaceQueryLocalInterface instanceof k0 ? (k0) iInterfaceQueryLocalInterface : new i0(strongBinder);
        }
        parcelZ1.recycle();
        return i0Var;
    }

    @Override // v7.x0
    public final s0 t0(e9.a aVar, ks ksVar, int i4) {
        s0 r0Var;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 18);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            r0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
            r0Var = iInterfaceQueryLocalInterface instanceof s0 ? (s0) iInterfaceQueryLocalInterface : new r0(strongBinder);
        }
        parcelZ1.recycle();
        return r0Var;
    }

    @Override // v7.x0
    public final qu zzf(e9.a aVar) {
        qu ouVar;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        Parcel parcelZ1 = z1(parcelG1, 8);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        int i4 = pu.f11739a;
        if (strongBinder == null) {
            ouVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            ouVar = iInterfaceQueryLocalInterface instanceof qu ? (qu) iInterfaceQueryLocalInterface : new ou(strongBinder);
        }
        parcelZ1.recycle();
        return ouVar;
    }
}
