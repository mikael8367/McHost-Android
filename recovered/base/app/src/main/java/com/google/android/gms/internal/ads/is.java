package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class is extends uh implements ks {
    public is() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static ks i4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof ks ? (ks) iInterfaceQueryLocalInterface : new js(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator", 0);
    }

    @Override // com.google.android.gms.internal.ads.ks
    public final boolean e0(String str) {
        try {
            return c8.a.class.isAssignableFrom(Class.forName(str, false, is.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 104);
            sb2.append("Could not load custom event implementation class as Adapter: ");
            sb2.append(str);
            sb2.append(", assuming old custom event implementation.");
            a8.m.f(sb2.toString());
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i4 == 1) {
            String string = parcel.readString();
            vh.f(parcel);
            ms msVarZza = zza(string);
            parcel2.writeNoException();
            vh.e(parcel2, msVarZza);
            return true;
        }
        if (i4 == 2) {
            String string2 = parcel.readString();
            vh.f(parcel);
            boolean zZzb = zzb(string2);
            parcel2.writeNoException();
            parcel2.writeInt(zZzb ? 1 : 0);
            return true;
        }
        if (i4 == 3) {
            String string3 = parcel.readString();
            vh.f(parcel);
            qt qtVarZzd = zzd(string3);
            parcel2.writeNoException();
            vh.e(parcel2, qtVarZzd);
            return true;
        }
        if (i4 != 4) {
            return false;
        }
        String string4 = parcel.readString();
        vh.f(parcel);
        boolean zE0 = e0(string4);
        parcel2.writeNoException();
        parcel2.writeInt(zE0 ? 1 : 0);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ks
    public final ms zza(String str) throws RemoteException {
        try {
            try {
                Class<?> cls = Class.forName(str, false, is.class.getClassLoader());
                if (c8.g.class.isAssignableFrom(cls)) {
                    return new at((c8.g) cls.getDeclaredConstructor(null).newInstance(null));
                }
                if (c8.a.class.isAssignableFrom(cls)) {
                    return new at((c8.a) cls.getDeclaredConstructor(null).newInstance(null));
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 64);
                sb2.append("Could not instantiate mediation adapter: ");
                sb2.append(str);
                sb2.append(" (not a valid adapter).");
                a8.m.f(sb2.toString());
                throw new RemoteException();
            } catch (Throwable unused) {
                a8.m.a("Reflection failed, retrying using direct instantiation");
                if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                    return new at(new AdMobAdapter());
                }
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    return new at(new CustomEventAdapter());
                }
                throw new RemoteException();
            }
        } catch (Throwable th2) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
            sb3.append("Could not instantiate mediation adapter: ");
            sb3.append(str);
            sb3.append(". ");
            a8.m.g(sb3.toString(), th2);
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.ks
    public final boolean zzb(String str) {
        try {
            return d8.a.class.isAssignableFrom(Class.forName(str, false, is.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 88);
            sb2.append("Could not load custom event implementation class: ");
            sb2.append(str);
            sb2.append(", trying Adapter implementation class.");
            a8.m.f(sb2.toString());
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.ks
    public final qt zzd(String str) throws RemoteException {
        try {
            return new ut((RtbAdapter) Class.forName(str, false, tt.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
        } catch (Throwable unused) {
            throw new RemoteException();
        }
    }
}
