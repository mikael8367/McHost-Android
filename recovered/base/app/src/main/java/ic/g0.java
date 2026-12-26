package ic;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.lifecycle.h0;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f23776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f23777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f23778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f23779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23780f;

    public g0(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new a8.b("Firebase-FirebaseInstanceIdServiceConnection", 2));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f23778d = new ArrayDeque();
        this.f23780f = false;
        Context applicationContext = context.getApplicationContext();
        this.f23775a = applicationContext;
        this.f23776b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f23777c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f23778d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                e0 e0Var = this.f23779e;
                if (e0Var == null || !e0Var.isBinderAlive()) {
                    c();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f23779e.a((f0) this.f23778d.poll());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized Task b(Intent intent) {
        f0 f0Var;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            f0Var = new f0(intent);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f23777c;
            f0Var.f23771b.getTask().addOnCompleteListener(scheduledThreadPoolExecutor, new b7.b(scheduledThreadPoolExecutor.schedule(new h0(f0Var, 10), 20L, TimeUnit.SECONDS), 14));
            this.f23778d.add(f0Var);
            a();
        } catch (Throwable th2) {
            throw th2;
        }
        return f0Var.f23771b.getTask();
    }

    public final void c() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder("binder is dead. start connection? ");
            sb2.append(!this.f23780f);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f23780f) {
            return;
        }
        this.f23780f = true;
        try {
            if (a9.b.b().a(this.f23775a, this.f23776b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
            while (true) {
                ArrayDeque arrayDeque = this.f23778d;
                if (arrayDeque.isEmpty()) {
                    return;
                } else {
                    ((f0) arrayDeque.poll()).f23771b.trySetResult(null);
                }
            }
        } catch (SecurityException e10) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
        }
        this.f23780f = false;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f23780f = false;
            if (iBinder instanceof e0) {
                this.f23779e = (e0) iBinder;
                a();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            ArrayDeque arrayDeque = this.f23778d;
            while (!arrayDeque.isEmpty()) {
                ((f0) arrayDeque.poll()).f23771b.trySetResult(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        a();
    }
}
