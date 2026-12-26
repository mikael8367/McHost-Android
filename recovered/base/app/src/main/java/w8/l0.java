package w8;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.ads.tx0;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f34811g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static l0 f34812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static HandlerThread f34813i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f34814a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile tx0 f34816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a9.b f34817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f34818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f34819f;

    public l0(Context context, Looper looper) {
        k0 k0Var = new k0(this);
        this.f34815b = context.getApplicationContext();
        tx0 tx0Var = new tx0(looper, k0Var, 5);
        Looper.getMainLooper();
        this.f34816c = tx0Var;
        this.f34817d = a9.b.b();
        this.f34818e = 5000L;
        this.f34819f = 300000L;
    }

    public static l0 a(Context context) {
        synchronized (f34811g) {
            try {
                if (f34812h == null) {
                    f34812h = new l0(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f34812h;
    }

    public final v8.b b(i0 i0Var, e0 e0Var, String str, Executor executor) {
        v8.b bVarA;
        HashMap map = this.f34814a;
        synchronized (map) {
            try {
                j0 j0Var = (j0) map.get(i0Var);
                if (executor == null) {
                    executor = null;
                }
                if (j0Var == null) {
                    j0Var = new j0(this, i0Var);
                    j0Var.f34795a.put(e0Var, e0Var);
                    bVarA = j0Var.a(str, executor);
                    map.put(i0Var, j0Var);
                } else {
                    this.f34816c.removeMessages(0, i0Var);
                    if (j0Var.f34795a.containsKey(e0Var)) {
                        String string = i0Var.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    j0Var.f34795a.put(e0Var, e0Var);
                    int i4 = j0Var.f34796b;
                    if (i4 == 1) {
                        e0Var.onServiceConnected(j0Var.f34800f, j0Var.f34798d);
                    } else if (i4 == 2) {
                        bVarA = j0Var.a(str, executor);
                    }
                    bVarA = null;
                }
                if (j0Var.f34797c) {
                    return v8.b.f34193f;
                }
                if (bVarA == null) {
                    bVarA = new v8.b(-1, null, null);
                }
                return bVarA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(String str, ServiceConnection serviceConnection, boolean z2) {
        i0 i0Var = new i0(str, z2);
        z.i(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f34814a;
        synchronized (map) {
            try {
                j0 j0Var = (j0) map.get(i0Var);
                if (j0Var == null) {
                    String string = i0Var.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!j0Var.f34795a.containsKey(serviceConnection)) {
                    String string2 = i0Var.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                j0Var.f34795a.remove(serviceConnection);
                if (j0Var.f34795a.isEmpty()) {
                    this.f34816c.sendMessageDelayed(this.f34816c.obtainMessage(0, i0Var), this.f34818e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
