package v7;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import cf.th;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.ux;
import com.google.android.gms.internal.ads.vx;
import com.google.android.gms.internal.ads.wx;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f34050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ is f34051c;

    public e(n nVar, Context context, is isVar) {
        this.f34050b = context;
        this.f34051c = isVar;
        Objects.requireNonNull(nVar);
    }

    @Override // v7.o
    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    @Override // v7.o
    public final Object b() {
        IInterface uxVar;
        Context context = this.f34050b;
        e9.b bVar = new e9.b(context);
        try {
            try {
                IBinder iBinderB = th.S(context).b("com.google.android.gms.ads.DynamiteSignalGeneratorCreatorImpl");
                int i4 = vx.f13999a;
                if (iBinderB == null) {
                    uxVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
                    uxVar = iInterfaceQueryLocalInterface instanceof wx ? (wx) iInterfaceQueryLocalInterface : new ux(iBinderB, "com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator", 0);
                }
                return ((ux) uxVar).i4(bVar, this.f34051c);
            } catch (a8.n | RemoteException | NullPointerException unused) {
                return null;
            }
        } catch (Exception e10) {
            throw new a8.n(e10);
        }
    }

    @Override // v7.o
    public final Object c(x0 x0Var) {
        return x0Var.f1(new e9.b(this.f34050b), this.f34051c, ModuleDescriptor.MODULE_VERSION);
    }
}
