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
public final class j extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f34114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f34115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ is f34116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f34117e;

    public j(n nVar, Context context, String str, is isVar) {
        this.f34114b = context;
        this.f34115c = str;
        this.f34116d = isVar;
        Objects.requireNonNull(nVar);
        this.f34117e = nVar;
    }

    @Override // v7.o
    public final Object a() {
        n.G(this.f34114b, "native_ad");
        return new p2();
    }

    @Override // v7.o
    public final Object b() {
        h0 h0Var;
        Context context = this.f34114b;
        yl.a(context);
        boolean zBooleanValue = ((Boolean) r.f34166e.f34169c.a(yl.f15236uc)).booleanValue();
        n nVar = this.f34117e;
        is isVar = this.f34116d;
        String str = this.f34115c;
        if (!zBooleanValue) {
            fp fpVar = (fp) nVar.f34144b;
            try {
                e9.b bVar = new e9.b(context);
                h0 h0Var2 = (h0) fpVar.d(context);
                Parcel parcelG1 = h0Var2.g1();
                vh.e(parcelG1, bVar);
                parcelG1.writeString(str);
                vh.e(parcelG1, isVar);
                parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel parcelZ1 = h0Var2.z1(parcelG1, 1);
                IBinder strongBinder = parcelZ1.readStrongBinder();
                parcelZ1.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                return iInterfaceQueryLocalInterface instanceof g0 ? (g0) iInterfaceQueryLocalInterface : new e0(strongBinder);
            } catch (RemoteException e10) {
                e = e10;
                a8.m.g("Could not create remote builder for AdLoader.", e);
                return null;
            } catch (e9.c e11) {
                e = e11;
                a8.m.g("Could not create remote builder for AdLoader.", e);
                return null;
            }
        }
        try {
            e9.b bVar2 = new e9.b(context);
            try {
                IBinder iBinderB = th.S(context).b("com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl");
                if (iBinderB == null) {
                    h0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
                    h0Var = iInterfaceQueryLocalInterface2 instanceof h0 ? (h0) iInterfaceQueryLocalInterface2 : new h0(iBinderB);
                }
                Parcel parcelG2 = h0Var.g1();
                vh.e(parcelG2, bVar2);
                parcelG2.writeString(str);
                vh.e(parcelG2, isVar);
                parcelG2.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel parcelZ2 = h0Var.z1(parcelG2, 1);
                IBinder strongBinder2 = parcelZ2.readStrongBinder();
                parcelZ2.recycle();
                if (strongBinder2 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                return iInterfaceQueryLocalInterface3 instanceof g0 ? (g0) iInterfaceQueryLocalInterface3 : new e0(strongBinder2);
            } catch (Exception e12) {
                throw new a8.n(e12);
            }
        } catch (a8.n e13) {
            e = e13;
            ev evVarA = dv.a(context);
            nVar.getClass();
            evVarA.b("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        } catch (RemoteException e14) {
            e = e14;
            ev evVarA2 = dv.a(context);
            nVar.getClass();
            evVarA2.b("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        } catch (NullPointerException e15) {
            e = e15;
            ev evVarA3 = dv.a(context);
            nVar.getClass();
            evVarA3.b("ClientApiBroker.createAdLoaderBuilder", e);
            return null;
        }
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.n0(new e9.b(this.f34114b), this.f34115c, this.f34116d, ModuleDescriptor.MODULE_VERSION);
    }
}
