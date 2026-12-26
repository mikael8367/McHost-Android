package v7;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import cf.th;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.ju;
import com.google.android.gms.internal.ads.mu;
import com.google.android.gms.internal.ads.nu;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f34071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ is f34072c;

    public f(n nVar, Context context, is isVar) {
        this.f34071b = context;
        this.f34072c = isVar;
    }

    @Override // v7.o
    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    @Override // v7.o
    public final Object b() {
        nu juVar;
        Context context = this.f34071b;
        e9.b bVar = new e9.b(context);
        try {
            try {
                IBinder iBinderB = th.S(context).b("com.google.android.gms.ads.DynamiteOfflineUtilsCreatorImpl");
                int i4 = mu.f10689a;
                if (iBinderB == null) {
                    juVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
                    juVar = iInterfaceQueryLocalInterface instanceof nu ? (nu) iInterfaceQueryLocalInterface : new ju(iBinderB, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator", 0);
                }
                return ((ju) juVar).i4(bVar, this.f34072c);
            } catch (a8.n | RemoteException | NullPointerException unused) {
                return null;
            }
        } catch (Exception e10) {
            throw new a8.n(e10);
        }
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.T1(new e9.b(this.f34071b), this.f34072c, ModuleDescriptor.MODULE_VERSION);
    }
}
