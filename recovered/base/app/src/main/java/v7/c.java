package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import cf.th;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.ads.ev;
import com.google.android.gms.internal.ads.fp;
import com.google.android.gms.internal.ads.ou;
import com.google.android.gms.internal.ads.pu;
import com.google.android.gms.internal.ads.qu;
import com.google.android.gms.internal.ads.ru;
import com.google.android.gms.internal.ads.su;
import com.google.android.gms.internal.ads.tu;
import com.google.android.gms.internal.ads.vh;
import com.google.android.gms.internal.ads.yl;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdActivity f34030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f34031c;

    public c(n nVar, AdActivity adActivity) {
        this.f34030b = adActivity;
        Objects.requireNonNull(nVar);
        this.f34031c = nVar;
    }

    @Override // v7.o
    public final /* bridge */ /* synthetic */ Object a() {
        n.G(this.f34030b, "ad_overlay");
        return null;
    }

    @Override // v7.o
    public final Object b() {
        IInterface ruVar;
        AdActivity adActivity = this.f34030b;
        yl.a(adActivity);
        boolean zBooleanValue = ((Boolean) r.f34166e.f34169c.a(yl.f15236uc)).booleanValue();
        n nVar = this.f34031c;
        if (!zBooleanValue) {
            fp fpVar = (fp) nVar.f34147e;
            try {
                e9.b bVar = new e9.b(adActivity);
                ru ruVar2 = (ru) ((tu) fpVar.d(adActivity));
                Parcel parcelG1 = ruVar2.g1();
                vh.e(parcelG1, bVar);
                Parcel parcelZ1 = ruVar2.z1(parcelG1, 1);
                IBinder strongBinder = parcelZ1.readStrongBinder();
                parcelZ1.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                return iInterfaceQueryLocalInterface instanceof qu ? (qu) iInterfaceQueryLocalInterface : new ou(strongBinder);
            } catch (RemoteException e10) {
                a8.m.g("Could not create remote AdOverlay.", e10);
                return null;
            } catch (e9.c e11) {
                a8.m.g("Could not create remote AdOverlay.", e11);
                return null;
            }
        }
        try {
            e9.b bVar2 = new e9.b(adActivity);
            try {
                IBinder iBinderB = th.S(adActivity).b("com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl");
                int i4 = su.f12926a;
                if (iBinderB == null) {
                    ruVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
                    ruVar = iInterfaceQueryLocalInterface2 instanceof tu ? (tu) iInterfaceQueryLocalInterface2 : new ru(iBinderB);
                }
                ru ruVar3 = (ru) ruVar;
                Parcel parcelG2 = ruVar3.g1();
                vh.e(parcelG2, bVar2);
                Parcel parcelZ2 = ruVar3.z1(parcelG2, 1);
                IBinder strongBinder2 = parcelZ2.readStrongBinder();
                parcelZ2.recycle();
                int i10 = pu.f11739a;
                if (strongBinder2 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface3 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
                return iInterfaceQueryLocalInterface3 instanceof qu ? (qu) iInterfaceQueryLocalInterface3 : new ou(strongBinder2);
            } catch (Exception e12) {
                throw new a8.n(e12);
            }
        } catch (a8.n | RemoteException | NullPointerException e13) {
            ev evVarA = dv.a(adActivity.getApplicationContext());
            nVar.getClass();
            evVarA.b("ClientApiBroker.createAdOverlay", e13);
            return null;
        }
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.zzf(new e9.b(this.f34030b));
    }
}
