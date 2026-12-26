package v7;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import cf.th;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.ads.ev;
import com.google.android.gms.internal.ads.fp;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.vh;
import com.google.android.gms.internal.ads.yl;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f34120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ is f34121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f34122d;

    public k(n nVar, Context context, is isVar) {
        this.f34120b = context;
        this.f34121c = isVar;
        Objects.requireNonNull(nVar);
        this.f34122d = nVar;
    }

    @Override // v7.o
    public final /* bridge */ /* synthetic */ Object a() {
        n.G(this.f34120b, "ads_preloader");
        return null;
    }

    @Override // v7.o
    public final Object b() {
        t0 t0Var;
        s0 r0Var;
        Context context = this.f34120b;
        e9.b bVar = new e9.b(context);
        yl.a(context);
        boolean zBooleanValue = ((Boolean) r.f34166e.f34169c.a(yl.f15236uc)).booleanValue();
        n nVar = this.f34122d;
        is isVar = this.f34121c;
        if (!zBooleanValue) {
            fp fpVar = (fp) nVar.f34148f;
            try {
                e9.b bVar2 = new e9.b(context);
                t0 t0Var2 = (t0) fpVar.d(context);
                Parcel parcelG1 = t0Var2.g1();
                vh.e(parcelG1, bVar2);
                vh.e(parcelG1, isVar);
                parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel parcelZ1 = t0Var2.z1(parcelG1, 1);
                IBinder strongBinder = parcelZ1.readStrongBinder();
                parcelZ1.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                return iInterfaceQueryLocalInterface instanceof s0 ? (s0) iInterfaceQueryLocalInterface : new r0(strongBinder);
            } catch (RemoteException e10) {
                e = e10;
                a8.m.g("Could not get remote AdPreloaderCreator.", e);
                return null;
            } catch (e9.c e11) {
                e = e11;
                a8.m.g("Could not get remote AdPreloaderCreator.", e);
                return null;
            } catch (NullPointerException e12) {
                e = e12;
                a8.m.g("Could not get remote AdPreloaderCreator.", e);
                return null;
            }
        }
        try {
            try {
                IBinder iBinderB = th.S(context).b("com.google.android.gms.ads.ChimeraAdPreloaderCreatorImpl");
                if (iBinderB == null) {
                    t0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloaderCreator");
                    t0Var = iInterfaceQueryLocalInterface2 instanceof t0 ? (t0) iInterfaceQueryLocalInterface2 : new t0(iBinderB);
                }
                Parcel parcelG2 = t0Var.g1();
                vh.e(parcelG2, bVar);
                vh.e(parcelG2, isVar);
                parcelG2.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel parcelZ2 = t0Var.z1(parcelG2, 1);
                IBinder strongBinder2 = parcelZ2.readStrongBinder();
                parcelZ2.recycle();
                if (strongBinder2 == null) {
                    r0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                    r0Var = iInterfaceQueryLocalInterface3 instanceof s0 ? (s0) iInterfaceQueryLocalInterface3 : new r0(strongBinder2);
                }
                r0Var.z0(isVar);
                return r0Var;
            } catch (Exception e13) {
                throw new a8.n(e13);
            }
        } catch (a8.n e14) {
            e = e14;
            ev evVarA = dv.a(context);
            nVar.getClass();
            evVarA.b("ClientApiBroker.getAdPreloader", e);
            return null;
        } catch (RemoteException e15) {
            e = e15;
            ev evVarA2 = dv.a(context);
            nVar.getClass();
            evVarA2.b("ClientApiBroker.getAdPreloader", e);
            return null;
        } catch (NullPointerException e16) {
            e = e16;
            ev evVarA3 = dv.a(context);
            nVar.getClass();
            evVarA3.b("ClientApiBroker.getAdPreloader", e);
            return null;
        }
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.t0(new e9.b(this.f34120b), this.f34121c, ModuleDescriptor.MODULE_VERSION);
    }
}
