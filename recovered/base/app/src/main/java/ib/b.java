package ib;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f23717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23718b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Task f23719c = Tasks.forResult(null);

    public b(ExecutorService executorService) {
        this.f23717a = executorService;
    }

    public final Task a(Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.f23718b) {
            taskContinueWithTask = this.f23719c.continueWithTask(this.f23717a, new b7.b(runnable, 9));
            this.f23719c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    public final Task b(Callable callable) {
        Task taskContinueWithTask;
        synchronized (this.f23718b) {
            taskContinueWithTask = this.f23719c.continueWithTask(this.f23717a, new b7.b(callable, 8));
            this.f23719c = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f23717a.execute(runnable);
    }
}
