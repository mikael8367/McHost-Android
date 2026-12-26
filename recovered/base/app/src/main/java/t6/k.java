package t6;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import bf.x0;
import java.lang.ref.WeakReference;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f32855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f32856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o6.g f32857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32859e = true;

    public k(e6.i iVar) {
        this.f32855a = new WeakReference(iVar);
    }

    public final synchronized void a() {
        r rVar;
        o6.g dVar;
        try {
            e6.i iVar = (e6.i) this.f32855a.get();
            if (iVar != null) {
                if (this.f32857c == null) {
                    if (iVar.f20743d.f32849b) {
                        Context context = iVar.f20740a;
                        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                        if (connectivityManager == null || u2.b.a(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                            dVar = new kj.d(8);
                        } else {
                            try {
                                dVar = new x0(connectivityManager, this);
                            } catch (Exception unused) {
                                dVar = new kj.d(8);
                            }
                        }
                    } else {
                        dVar = new kj.d(8);
                    }
                    this.f32857c = dVar;
                    this.f32859e = dVar.a();
                }
                rVar = r.f34459a;
            } else {
                rVar = null;
            }
            if (rVar == null) {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f32858d) {
                return;
            }
            this.f32858d = true;
            Context context = this.f32856b;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            o6.g gVar = this.f32857c;
            if (gVar != null) {
                gVar.shutdown();
            }
            this.f32855a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        try {
            if ((((e6.i) this.f32855a.get()) != null ? r.f34459a : null) == null) {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int i4) {
        r rVar;
        try {
            e6.i iVar = (e6.i) this.f32855a.get();
            if (iVar != null) {
                n6.e eVar = (n6.e) iVar.f20742c.getValue();
                if (eVar != null) {
                    eVar.f28401a.j(i4);
                    a8.g gVar = eVar.f28402b;
                    synchronized (gVar) {
                        if (i4 >= 10 && i4 != 20) {
                            gVar.b();
                        }
                    }
                }
                rVar = r.f34459a;
            } else {
                rVar = null;
            }
            if (rVar == null) {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
