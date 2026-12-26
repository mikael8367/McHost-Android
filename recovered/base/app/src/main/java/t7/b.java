package t7;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import v8.f;
import v8.g;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v8.a f32864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j9.d f32865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32867d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f32868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f32869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f32870g;

    public b(Context context, long j, boolean z2) {
        Context applicationContext;
        z.h(context);
        if (z2 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f32869f = context;
        this.f32866c = false;
        this.f32870g = j;
    }

    public static a a(Context context) {
        b bVar = new b(context, -1L, true);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            bVar.d(false);
            a aVarF = bVar.f();
            e(aVarF, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            bVar.c();
            return aVarF;
        } catch (Throwable th2) {
            try {
                e(null, -1L, th2);
                throw th2;
            } catch (Throwable th3) {
                bVar.c();
                throw th3;
            }
        }
    }

    public static boolean b(Context context) {
        boolean z2;
        b bVar = new b(context, -1L, false);
        try {
            bVar.d(false);
            z.g("Calling this from your main thread can lead to deadlock");
            synchronized (bVar) {
                try {
                    if (!bVar.f32866c) {
                        synchronized (bVar.f32867d) {
                            d dVar = bVar.f32868e;
                            if (dVar == null || !dVar.f32876d) {
                                throw new IOException("AdvertisingIdClient is not connected.");
                            }
                        }
                        try {
                            bVar.d(false);
                            if (!bVar.f32866c) {
                                throw new IOException("AdvertisingIdClient cannot reconnect.");
                            }
                        } catch (Exception e10) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                        }
                    }
                    z.h(bVar.f32864a);
                    z.h(bVar.f32865b);
                    try {
                        j9.b bVar2 = (j9.b) bVar.f32865b;
                        bVar2.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        Parcel parcelM = bVar2.m(parcelObtain, 6);
                        int i4 = j9.a.f24905a;
                        z2 = parcelM.readInt() != 0;
                        parcelM.recycle();
                    } catch (RemoteException e11) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                        throw new IOException("Remote exception");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            bVar.g();
            bVar.c();
            return z2;
        } catch (Throwable th3) {
            bVar.c();
            throw th3;
        }
    }

    public static void e(a aVar, long j, Throwable th2) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            String str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
            map.put("app_context", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            if (aVar != null) {
                if (true != aVar.f32863b) {
                    str = "0";
                }
                map.put("limit_ad_tracking", str);
                String str2 = aVar.f32862a;
                if (str2 != null) {
                    map.put("ad_id_size", Integer.toString(str2.length()));
                }
            }
            if (th2 != null) {
                map.put("error", th2.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j));
            new c(map, 0).start();
        }
    }

    public final void c() {
        z.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f32869f == null || this.f32864a == null) {
                    return;
                }
                try {
                    if (this.f32866c) {
                        a9.b.b().c(this.f32869f, this.f32864a);
                    }
                } catch (Throwable th2) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th2);
                }
                this.f32866c = false;
                this.f32865b = null;
                this.f32864a = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void d(boolean z2) {
        z.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f32866c) {
                    c();
                }
                Context context = this.f32869f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iD = f.f34210b.d(context, 12451000);
                    if (iD != 0 && iD != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    v8.a aVar = new v8.a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!a9.b.b().a(context, intent, aVar, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f32864a = aVar;
                        try {
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            IBinder iBinderA = aVar.a();
                            int i4 = j9.c.f24907a;
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.f32865b = iInterfaceQueryLocalInterface instanceof j9.d ? (j9.d) iInterfaceQueryLocalInterface : new j9.b(iBinderA);
                            this.f32866c = true;
                            if (z2) {
                                g();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (Throwable th3) {
                        throw new IOException(th3);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new g();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final a f() {
        a aVar;
        z.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f32866c) {
                    synchronized (this.f32867d) {
                        d dVar = this.f32868e;
                        if (dVar == null || !dVar.f32876d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f32866c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                z.h(this.f32864a);
                z.h(this.f32865b);
                try {
                    j9.b bVar = (j9.b) this.f32865b;
                    bVar.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    Parcel parcelM = bVar.m(parcelObtain, 1);
                    String string = parcelM.readString();
                    parcelM.recycle();
                    j9.b bVar2 = (j9.b) this.f32865b;
                    bVar2.getClass();
                    Parcel parcelObtain2 = Parcel.obtain();
                    parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i4 = j9.a.f24905a;
                    parcelObtain2.writeInt(1);
                    Parcel parcelM2 = bVar2.m(parcelObtain2, 2);
                    boolean z2 = parcelM2.readInt() != 0;
                    parcelM2.recycle();
                    aVar = new a(string, z2);
                } catch (RemoteException e11) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        g();
        return aVar;
    }

    public final void finalize() throws Throwable {
        c();
        super.finalize();
    }

    public final void g() {
        synchronized (this.f32867d) {
            d dVar = this.f32868e;
            if (dVar != null) {
                dVar.f32875c.countDown();
                try {
                    this.f32868e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.f32870g;
            if (j > 0) {
                this.f32868e = new d(this, j);
            }
        }
    }
}
