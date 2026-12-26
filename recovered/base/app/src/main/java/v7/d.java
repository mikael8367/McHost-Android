package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import cf.th;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.yl;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OutOfContextTestingActivity f34034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ is f34035c;

    public d(n nVar, OutOfContextTestingActivity outOfContextTestingActivity, is isVar) {
        this.f34034b = outOfContextTestingActivity;
        this.f34035c = isVar;
        Objects.requireNonNull(nVar);
    }

    @Override // v7.o
    public final /* bridge */ /* synthetic */ Object a() {
        n.G(this.f34034b, "out_of_context_tester");
        return null;
    }

    @Override // v7.o
    public final Object b() {
        u1 u1Var;
        OutOfContextTestingActivity outOfContextTestingActivity = this.f34034b;
        e9.b bVar = new e9.b(outOfContextTestingActivity);
        yl.a(outOfContextTestingActivity);
        if (((Boolean) r.f34166e.f34169c.a(yl.f14918bb)).booleanValue()) {
            try {
                try {
                    IBinder iBinderB = th.S(outOfContextTestingActivity).b("com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl");
                    if (iBinderB == null) {
                        u1Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
                        u1Var = iInterfaceQueryLocalInterface instanceof u1 ? (u1) iInterfaceQueryLocalInterface : new u1(iBinderB, "com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator", 0);
                    }
                    return u1Var.i4(bVar, this.f34035c);
                } catch (Exception e10) {
                    throw new a8.n(e10);
                }
            } catch (a8.n e11) {
                e = e11;
                dv.a(outOfContextTestingActivity).b("ClientApiBroker.getOutOfContextTester", e);
                return null;
            } catch (RemoteException e12) {
                e = e12;
                dv.a(outOfContextTestingActivity).b("ClientApiBroker.getOutOfContextTester", e);
                return null;
            } catch (NullPointerException e13) {
                e = e13;
                dv.a(outOfContextTestingActivity).b("ClientApiBroker.getOutOfContextTester", e);
                return null;
            }
        }
        return null;
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        OutOfContextTestingActivity outOfContextTestingActivity = this.f34034b;
        e9.b bVar = new e9.b(outOfContextTestingActivity);
        yl.a(outOfContextTestingActivity);
        if (((Boolean) r.f34166e.f34169c.a(yl.f14918bb)).booleanValue()) {
            return x0Var.A0(bVar, this.f34035c, ModuleDescriptor.MODULE_VERSION);
        }
        return null;
    }
}
