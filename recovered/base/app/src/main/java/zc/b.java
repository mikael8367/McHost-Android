package zc;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f37156d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i3.d f37157e = new i3.d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f37158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f37159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Task f37160c = null;

    public b(Executor executor, k kVar) {
        this.f37158a = executor;
        this.f37159b = kVar;
    }

    public static Object a(Task task) throws ExecutionException, TimeoutException {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        u8.g gVar = new u8.g();
        Executor executor = f37157e;
        task.addOnSuccessListener(executor, gVar);
        task.addOnFailureListener(executor, gVar);
        task.addOnCanceledListener(executor, gVar);
        if (!gVar.f33353a.await(5L, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (task.isSuccessful()) {
            return task.getResult();
        }
        throw new ExecutionException(task.getException());
    }

    public final synchronized Task b() {
        try {
            Task task = this.f37160c;
            if (task == null || (task.isComplete() && !this.f37160c.isSuccessful())) {
                this.f37160c = Tasks.call(this.f37158a, new b6.d(this.f37159b, 5));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f37160c;
    }

    public final c c() {
        synchronized (this) {
            try {
                Task task = this.f37160c;
                if (task != null && task.isSuccessful()) {
                    return (c) this.f37160c.getResult();
                }
                try {
                    Task taskB = b();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    return (c) a(taskB);
                } catch (InterruptedException | ExecutionException | TimeoutException e10) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e10);
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
