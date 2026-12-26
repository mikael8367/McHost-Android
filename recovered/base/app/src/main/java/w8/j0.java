package w8;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements ServiceConnection {
    public final /* synthetic */ l0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f34795a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34796b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f34798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f34799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f34800f;

    public j0(l0 l0Var, i0 i0Var) {
        this.C = l0Var;
        this.f34799e = i0Var;
    }

    public final v8.b a(String str, Executor executor) throws Throwable {
        try {
            Intent intentA = b0.a(this.C.f34815b, this.f34799e);
            this.f34796b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(b9.e.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                l0 l0Var = this.C;
                a9.b bVar = l0Var.f34817d;
                Context context = l0Var.f34815b;
                i0 i0Var = this.f34799e;
                try {
                    boolean zD = bVar.d(context, str, intentA, this, 4225, executor);
                    this.f34797c = zD;
                    if (zD) {
                        l0Var.f34816c.sendMessageDelayed(l0Var.f34816c.obtainMessage(1, i0Var), l0Var.f34819f);
                        v8.b bVar2 = v8.b.f34193f;
                        StrictMode.setVmPolicy(vmPolicy);
                        return bVar2;
                    }
                    this.f34796b = 2;
                    try {
                        l0Var.f34817d.c(l0Var.f34815b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    v8.b bVar3 = new v8.b(16, null, null);
                    StrictMode.setVmPolicy(vmPolicy);
                    return bVar3;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    StrictMode.setVmPolicy(vmPolicy);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (a0 e10) {
            return e10.f34738a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        l0 l0Var = this.C;
        synchronized (l0Var.f34814a) {
            try {
                l0Var.f34816c.removeMessages(1, this.f34799e);
                this.f34798d = iBinder;
                this.f34800f = componentName;
                Iterator it = this.f34795a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f34796b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        l0 l0Var = this.C;
        synchronized (l0Var.f34814a) {
            try {
                l0Var.f34816c.removeMessages(1, this.f34799e);
                this.f34798d = null;
                this.f34800f = componentName;
                Iterator it = this.f34795a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f34796b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
