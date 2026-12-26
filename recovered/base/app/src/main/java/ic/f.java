package ic;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f23765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e0 f23766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f23767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23769e;

    public f() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a8.b("Firebase-Messaging-Intent-Handle", 2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f23765a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f23767c = new Object();
        this.f23769e = 0;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            d0.b(intent);
        }
        synchronized (this.f23767c) {
            try {
                int i4 = this.f23769e - 1;
                this.f23769e = i4;
                if (i4 == 0) {
                    stopSelfResult(this.f23768d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void b(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.f23766b == null) {
                this.f23766b = new e0(new xc.c(this, 19));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f23766b;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f23765a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i10) {
        synchronized (this.f23767c) {
            this.f23768d = i10;
            this.f23769e++;
        }
        Intent intent2 = (Intent) ((ArrayDeque) v.b().f23816e).poll();
        if (intent2 == null) {
            a(intent);
            return 2;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f23765a.execute(new b4.l(5, this, intent2, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        if (task.isComplete()) {
            a(intent);
            return 2;
        }
        task.addOnCompleteListener(new i3.d(0), new bb.r(2, this, intent));
        return 3;
    }
}
