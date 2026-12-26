package v7;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.widget.FrameLayout;
import cf.th;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.ads.ev;
import com.google.android.gms.internal.ads.fp;
import com.google.android.gms.internal.ads.io;
import com.google.android.gms.internal.ads.jo;
import com.google.android.gms.internal.ads.ko;
import com.google.android.gms.internal.ads.lo;
import com.google.android.gms.internal.ads.mo;
import com.google.android.gms.internal.ads.no;
import com.google.android.gms.internal.ads.vh;
import com.google.android.gms.internal.ads.yl;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f8.d f34137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f34138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f34139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f34140e;

    public m(n nVar, f8.d dVar, FrameLayout frameLayout, Context context) {
        this.f34137b = dVar;
        this.f34138c = frameLayout;
        this.f34139d = context;
        Objects.requireNonNull(nVar);
        this.f34140e = nVar;
    }

    @Override // v7.o
    public final Object a() {
        n.G(this.f34139d, "native_ad_view_delegate");
        return new s2();
    }

    @Override // v7.o
    public final Object b() {
        IInterface loVar;
        Context context = this.f34139d;
        yl.a(context);
        boolean zBooleanValue = ((Boolean) r.f34166e.f34169c.a(yl.f15236uc)).booleanValue();
        n nVar = this.f34140e;
        FrameLayout frameLayout = this.f34138c;
        f8.d dVar = this.f34137b;
        if (!zBooleanValue) {
            fp fpVar = (fp) nVar.f34146d;
            try {
                e9.b bVar = new e9.b(context);
                e9.b bVar2 = new e9.b(dVar);
                e9.b bVar3 = new e9.b(frameLayout);
                lo loVar2 = (lo) ((no) fpVar.d(context));
                Parcel parcelG1 = loVar2.g1();
                vh.e(parcelG1, bVar);
                vh.e(parcelG1, bVar2);
                vh.e(parcelG1, bVar3);
                parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel parcelZ1 = loVar2.z1(parcelG1, 1);
                IBinder strongBinder = parcelZ1.readStrongBinder();
                parcelZ1.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                return iInterfaceQueryLocalInterface instanceof ko ? (ko) iInterfaceQueryLocalInterface : new io(strongBinder);
            } catch (RemoteException e10) {
                e = e10;
                a8.m.g("Could not create remote NativeAdViewDelegate.", e);
                return null;
            } catch (e9.c e11) {
                e = e11;
                a8.m.g("Could not create remote NativeAdViewDelegate.", e);
                return null;
            }
        }
        try {
            e9.b bVar4 = new e9.b(context);
            e9.b bVar5 = new e9.b(dVar);
            e9.b bVar6 = new e9.b(frameLayout);
            try {
                IBinder iBinderB = th.S(context).b("com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl");
                int i4 = mo.f10661a;
                if (iBinderB == null) {
                    loVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
                    loVar = iInterfaceQueryLocalInterface2 instanceof no ? (no) iInterfaceQueryLocalInterface2 : new lo(iBinderB);
                }
                lo loVar3 = (lo) loVar;
                Parcel parcelG2 = loVar3.g1();
                vh.e(parcelG2, bVar4);
                vh.e(parcelG2, bVar5);
                vh.e(parcelG2, bVar6);
                parcelG2.writeInt(ModuleDescriptor.MODULE_VERSION);
                Parcel parcelZ2 = loVar3.z1(parcelG2, 1);
                IBinder strongBinder2 = parcelZ2.readStrongBinder();
                parcelZ2.recycle();
                int i10 = jo.f9453a;
                if (strongBinder2 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
                return iInterfaceQueryLocalInterface3 instanceof ko ? (ko) iInterfaceQueryLocalInterface3 : new io(strongBinder2);
            } catch (Exception e12) {
                throw new a8.n(e12);
            }
        } catch (a8.n | RemoteException | NullPointerException e13) {
            ev evVarA = dv.a(context);
            nVar.getClass();
            evVarA.b("ClientApiBroker.createNativeAdViewDelegate", e13);
            return null;
        }
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.j0(new e9.b(this.f34137b), new e9.b(this.f34138c));
    }
}
