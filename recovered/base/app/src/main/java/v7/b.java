package v7;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import cf.th;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.hw;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.jw;
import com.google.android.gms.internal.ads.nw;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f34021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f34022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ is f34023d;

    public b(n nVar, Context context, String str, is isVar) {
        this.f34021b = context;
        this.f34022c = str;
        this.f34023d = isVar;
    }

    @Override // v7.o
    public final Object a() {
        n.G(this.f34021b, "rewarded");
        return new t2();
    }

    @Override // v7.o
    public final Object b() {
        nw nwVar;
        String str = this.f34022c;
        is isVar = this.f34023d;
        Context context = this.f34021b;
        e9.b bVar = new e9.b(context);
        try {
            try {
                IBinder iBinderB = th.S(context).b("com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl");
                if (iBinderB == null) {
                    nwVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
                    nwVar = iInterfaceQueryLocalInterface instanceof nw ? (nw) iInterfaceQueryLocalInterface : new nw(iBinderB, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator", 0);
                }
                IBinder iBinderI4 = nwVar.i4(bVar, str, isVar);
                if (iBinderI4 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface2 = iBinderI4.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
                return iInterfaceQueryLocalInterface2 instanceof jw ? (jw) iInterfaceQueryLocalInterface2 : new hw(iBinderI4);
            } catch (Exception e10) {
                throw new a8.n(e10);
            }
        } catch (a8.n e11) {
            e = e11;
            a8.m.i("#007 Could not call remote method.", e);
            return null;
        } catch (RemoteException e12) {
            e = e12;
            a8.m.i("#007 Could not call remote method.", e);
            return null;
        }
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.N3(new e9.b(this.f34021b), this.f34022c, this.f34023d, ModuleDescriptor.MODULE_VERSION);
    }
}
