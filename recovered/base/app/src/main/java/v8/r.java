package v8;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import cf.g1;
import w8.w;
import w8.x;
import w8.y;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f34232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f34233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile y f34234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f34235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f34236e;

    static {
        new m(n.G1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), 0);
        new m(n.G1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), 1);
        new m(n.G1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), 2);
        new m(n.G1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), 3);
        f34232a = new m(n.G1("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), 4);
        f34233b = new m(n.G1("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 5);
        f34235d = new Object();
    }

    public static void a() {
        y wVar;
        if (f34234c != null) {
            return;
        }
        z.h(f34236e);
        synchronized (f34235d) {
            try {
                if (f34234c == null) {
                    IBinder iBinderB = f9.d.c(f34236e, f9.d.f21674e, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i4 = x.f34855b;
                    if (iBinderB == null) {
                        wVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        wVar = iInterfaceQueryLocalInterface instanceof y ? (y) iInterfaceQueryLocalInterface : new w(iBinderB, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 6);
                    }
                    f34234c = wVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static u b(String str, o oVar, boolean z2, boolean z8) {
        try {
            a();
            z.h(f34236e);
            try {
                y yVar = f34234c;
                e9.b bVar = new e9.b(f34236e.getPackageManager());
                w wVar = (w) yVar;
                Parcel parcelU0 = wVar.u0();
                int i4 = p9.g.f29821a;
                boolean z10 = true;
                parcelU0.writeInt(1);
                int iK = g1.K(parcelU0, 20293);
                g1.D(parcelU0, 1, str);
                g1.y(parcelU0, 2, oVar);
                g1.J(parcelU0, 3, 4);
                parcelU0.writeInt(z2 ? 1 : 0);
                g1.J(parcelU0, 4, 4);
                parcelU0.writeInt(z8 ? 1 : 0);
                g1.L(parcelU0, iK);
                p9.g.b(parcelU0, bVar);
                Parcel parcelI0 = wVar.i0(parcelU0, 5);
                if (parcelI0.readInt() == 0) {
                    z10 = false;
                }
                parcelI0.recycle();
                return z10 ? u.f34243d : new t(new p(z2, str, oVar));
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                return u.c("module call", e10);
            }
        } catch (f9.a e11) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            return u.c("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }
}
