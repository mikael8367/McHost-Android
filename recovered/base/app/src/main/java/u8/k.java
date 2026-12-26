package u8;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.ads.ur;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import s1.v;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33361a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Messenger f33362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f33363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f33364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f33365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f33366f;

    public k(m mVar) {
        this.f33366f = mVar;
        tx0 tx0Var = new tx0(Looper.getMainLooper(), new se.n(this, 2), 4);
        Looper.getMainLooper();
        this.f33362b = new Messenger(tx0Var);
        this.f33364d = new ArrayDeque();
        this.f33365e = new SparseArray();
    }

    public final synchronized boolean a(l lVar) {
        int i4 = this.f33361a;
        if (i4 != 0) {
            if (i4 == 1) {
                this.f33364d.add(lVar);
                return true;
            }
            if (i4 != 2) {
                return false;
            }
            this.f33364d.add(lVar);
            ((ScheduledExecutorService) this.f33366f.f33376d).execute(new i(this, 1));
            return true;
        }
        this.f33364d.add(lVar);
        z.k(this.f33361a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f33361a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            a9.b bVarB = a9.b.b();
            m mVar = this.f33366f;
            if (bVarB.a((Context) mVar.f33375c, intent, this, 1)) {
                ((ScheduledExecutorService) mVar.f33376d).schedule(new i(this, 0), 30L, TimeUnit.SECONDS);
            } else {
                b("Unable to bind to service");
            }
        } catch (SecurityException e10) {
            c("Unable to bind to service", e10);
        }
        return true;
    }

    public final synchronized void b(String str) {
        c(str, null);
    }

    public final synchronized void c(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i4 = this.f33361a;
            if (i4 == 0) {
                throw new IllegalStateException();
            }
            if (i4 != 1 && i4 != 2) {
                if (i4 != 3) {
                    return;
                }
                this.f33361a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f33361a = 4;
            a9.b.b().c((Context) this.f33366f.f33375c, this);
            ur urVar = new ur(11, str, securityException);
            ArrayDeque arrayDeque = this.f33364d;
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((l) it.next()).c(urVar);
            }
            arrayDeque.clear();
            int i10 = 0;
            while (true) {
                SparseArray sparseArray = this.f33365e;
                if (i10 >= sparseArray.size()) {
                    sparseArray.clear();
                    return;
                } else {
                    ((l) sparseArray.valueAt(i10)).c(urVar);
                    i10++;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void d() {
        try {
            if (this.f33361a == 2 && this.f33364d.isEmpty() && this.f33365e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f33361a = 3;
                a9.b.b().c((Context) this.f33366f.f33375c, this);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f33366f.f33376d).execute(new cr0(26, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f33366f.f33376d).execute(new i(this, 2));
    }
}
