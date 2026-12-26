package ib;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i3.d f23716a = new i3.d(0);

    public static Task a(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ad.b bVar = new ad.b(2, taskCompletionSource, new AtomicBoolean(false), cancellationTokenSource);
        i3.d dVar = f23716a;
        task.continueWithTask(dVar, bVar);
        task2.continueWithTask(dVar, bVar);
        return taskCompletionSource.getTask();
    }
}
