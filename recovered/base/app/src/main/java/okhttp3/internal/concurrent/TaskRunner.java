package okhttp3.internal.concurrent;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.m;
import l.c;
import nh.a;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskRunner {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f29095h = new Companion(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TaskRunner f29096i;
    public static final Logger j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RealBackend f29097a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29100d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29098b = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f29101e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f29102f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TaskRunner$runnable$1 f29103g = new Runnable() { // from class: okhttp3.internal.concurrent.TaskRunner$runnable$1
        @Override // java.lang.Runnable
        public final void run() {
            Task taskC;
            long jNanoTime;
            while (true) {
                TaskRunner taskRunner = this.f29105a;
                synchronized (taskRunner) {
                    taskC = taskRunner.c();
                }
                if (taskC == null) {
                    return;
                }
                TaskQueue taskQueue = taskC.f29085c;
                m.c(taskQueue);
                TaskRunner taskRunner2 = this.f29105a;
                TaskRunner.f29095h.getClass();
                boolean zIsLoggable = TaskRunner.j.isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = System.nanoTime();
                    TaskLoggerKt.a(taskC, taskQueue, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    TaskRunner.a(taskRunner2, taskC);
                    if (zIsLoggable) {
                        TaskLoggerKt.a(taskC, taskQueue, "finished run in ".concat(TaskLoggerKt.b(System.nanoTime() - jNanoTime)));
                    }
                } catch (Throwable th2) {
                    try {
                        taskRunner2.f29097a.a(this);
                        throw th2;
                    } catch (Throwable th3) {
                        if (zIsLoggable) {
                            TaskLoggerKt.a(taskC, taskQueue, "failed a run in ".concat(TaskLoggerKt.b(System.nanoTime() - jNanoTime)));
                        }
                        throw th3;
                    }
                }
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface Backend {
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class RealBackend implements Backend {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadPoolExecutor f29104a;

        public RealBackend(a aVar) {
            this.f29104a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), aVar);
        }

        public final void a(TaskRunner$runnable$1 runnable) {
            m.f(runnable, "runnable");
            this.f29104a.execute(runnable);
        }
    }

    static {
        String name = Util.f29074h + " TaskRunner";
        m.f(name, "name");
        f29096i = new TaskRunner(new RealBackend(new a(name, true)));
        Logger logger = Logger.getLogger(TaskRunner.class.getName());
        m.e(logger, "getLogger(TaskRunner::class.java.name)");
        j = logger;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [okhttp3.internal.concurrent.TaskRunner$runnable$1] */
    public TaskRunner(RealBackend realBackend) {
        this.f29097a = realBackend;
    }

    public static final void a(TaskRunner taskRunner, Task task) {
        byte[] bArr = Util.f29067a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(task.f29083a);
        try {
            long jA = task.a();
            synchronized (taskRunner) {
                taskRunner.b(task, jA);
            }
        } finally {
            synchronized (taskRunner) {
                taskRunner.b(task, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(Task task, long j10) {
        byte[] bArr = Util.f29067a;
        TaskQueue taskQueue = task.f29085c;
        m.c(taskQueue);
        if (taskQueue.f29090d != task) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z2 = taskQueue.f29092f;
        taskQueue.f29092f = false;
        taskQueue.f29090d = null;
        this.f29101e.remove(taskQueue);
        if (j10 != -1 && !z2 && !taskQueue.f29089c) {
            taskQueue.e(task, j10, true);
        }
        if (taskQueue.f29091e.isEmpty()) {
            return;
        }
        this.f29102f.add(taskQueue);
    }

    public final Task c() {
        long j10;
        Task task;
        boolean z2;
        byte[] bArr = Util.f29067a;
        while (true) {
            ArrayList arrayList = this.f29102f;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i4 = 0;
            Task task2 = null;
            while (true) {
                if (i4 >= size) {
                    j10 = jNanoTime;
                    task = null;
                    z2 = false;
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                Task task3 = (Task) ((TaskQueue) obj).f29091e.get(0);
                j10 = jNanoTime;
                task = null;
                long jMax = Math.max(0L, task3.f29086d - j10);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (task2 != null) {
                        z2 = true;
                        break;
                    }
                    task2 = task3;
                }
                jNanoTime = j10;
            }
            ArrayList arrayList2 = this.f29101e;
            if (task2 != null) {
                byte[] bArr2 = Util.f29067a;
                task2.f29086d = -1L;
                TaskQueue taskQueue = task2.f29085c;
                m.c(taskQueue);
                taskQueue.f29091e.remove(task2);
                arrayList.remove(taskQueue);
                taskQueue.f29090d = task2;
                arrayList2.add(taskQueue);
                if (z2 || (!this.f29099c && !arrayList.isEmpty())) {
                    this.f29097a.a(this.f29103g);
                }
                return task2;
            }
            if (this.f29099c) {
                if (jMin >= this.f29100d - j10) {
                    return task;
                }
                notify();
                return task;
            }
            this.f29099c = true;
            this.f29100d = j10 + jMin;
            try {
                try {
                    long j11 = jMin / 1000000;
                    long j12 = jMin - (1000000 * j11);
                    if (j11 > 0 || jMin > 0) {
                        wait(j11, (int) j12);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((TaskQueue) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        TaskQueue taskQueue2 = (TaskQueue) arrayList.get(size3);
                        taskQueue2.b();
                        if (taskQueue2.f29091e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
                this.f29099c = false;
            } catch (Throwable th2) {
                this.f29099c = false;
                throw th2;
            }
        }
    }

    public final void d(TaskQueue taskQueue) {
        m.f(taskQueue, "taskQueue");
        byte[] bArr = Util.f29067a;
        if (taskQueue.f29090d == null) {
            boolean zIsEmpty = taskQueue.f29091e.isEmpty();
            ArrayList arrayList = this.f29102f;
            if (zIsEmpty) {
                arrayList.remove(taskQueue);
            } else {
                m.f(arrayList, "<this>");
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            }
        }
        if (this.f29099c) {
            notify();
        } else {
            this.f29097a.a(this.f29103g);
        }
    }

    public final TaskQueue e() {
        int i4;
        synchronized (this) {
            i4 = this.f29098b;
            this.f29098b = i4 + 1;
        }
        return new TaskQueue(this, c.e(i4, "Q"));
    }
}
