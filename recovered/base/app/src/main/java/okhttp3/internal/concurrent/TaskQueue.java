package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TaskRunner f29087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Task f29090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f29091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29092f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class AwaitIdleTask extends Task {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final CountDownLatch f29093e;

        public AwaitIdleTask() {
            super(c.n(new StringBuilder(), Util.f29074h, " awaitIdle"), false);
            this.f29093e = new CountDownLatch(1);
        }

        @Override // okhttp3.internal.concurrent.Task
        public final long a() {
            this.f29093e.countDown();
            return -1L;
        }
    }

    public TaskQueue(TaskRunner taskRunner, String name) {
        m.f(name, "name");
        this.f29087a = taskRunner;
        this.f29088b = name;
        this.f29091e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = Util.f29067a;
        synchronized (this.f29087a) {
            if (b()) {
                this.f29087a.d(this);
            }
        }
    }

    public final boolean b() {
        Task task = this.f29090d;
        if (task != null && task.f29084b) {
            this.f29092f = true;
        }
        ArrayList arrayList = this.f29091e;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((Task) arrayList.get(size)).f29084b) {
                Task task2 = (Task) arrayList.get(size);
                TaskRunner.f29095h.getClass();
                if (TaskRunner.j.isLoggable(Level.FINE)) {
                    TaskLoggerKt.a(task2, this, "canceled");
                }
                arrayList.remove(size);
                z2 = true;
            }
        }
        return z2;
    }

    public final void c(Task task, long j) {
        m.f(task, "task");
        synchronized (this.f29087a) {
            if (!this.f29089c) {
                if (e(task, j, false)) {
                    this.f29087a.d(this);
                }
            } else if (task.f29084b) {
                TaskRunner.f29095h.getClass();
                if (TaskRunner.j.isLoggable(Level.FINE)) {
                    TaskLoggerKt.a(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                TaskRunner.f29095h.getClass();
                if (TaskRunner.j.isLoggable(Level.FINE)) {
                    TaskLoggerKt.a(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[LOOP:0: B:23:0x006f->B:27:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0085 A[EDGE_INSN: B:39:0x0085->B:29:0x0085 BREAK  A[LOOP:0: B:23:0x006f->B:27:0x0081], SYNTHETIC] */
    public final boolean e(Task task, long j, boolean z2) {
        int size;
        int size2;
        int i4;
        Object obj;
        String strConcat;
        m.f(task, "task");
        TaskQueue taskQueue = task.f29085c;
        if (taskQueue != this) {
            if (taskQueue != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.f29085c = this;
        }
        long jNanoTime = System.nanoTime();
        long j10 = jNanoTime + j;
        ArrayList arrayList = this.f29091e;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf == -1) {
            task.f29086d = j10;
            TaskRunner.f29095h.getClass();
            if (TaskRunner.j.isLoggable(Level.FINE)) {
                if (z2) {
                    strConcat = "run again after ".concat(TaskLoggerKt.b(j10 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(TaskLoggerKt.b(j10 - jNanoTime));
                }
                TaskLoggerKt.a(task, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i4 = 0;
            while (true) {
                if (i4 < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i4);
                i4++;
                if (((Task) obj).f29086d - jNanoTime > j) {
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, task);
            if (size2 == 0) {
                return true;
            }
        } else if (task.f29086d <= j10) {
            TaskRunner.f29095h.getClass();
            if (TaskRunner.j.isLoggable(Level.FINE)) {
                TaskLoggerKt.a(task, this, "already scheduled");
                return false;
            }
        } else {
            arrayList.remove(iIndexOf);
            task.f29086d = j10;
            TaskRunner.f29095h.getClass();
            if (TaskRunner.j.isLoggable(Level.FINE)) {
                if (z2) {
                    strConcat = "run again after ".concat(TaskLoggerKt.b(j10 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(TaskLoggerKt.b(j10 - jNanoTime));
                }
                TaskLoggerKt.a(task, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i4 = 0;
            while (true) {
                if (i4 < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i4);
                i4++;
                if (((Task) obj).f29086d - jNanoTime > j) {
                    break;
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, task);
            if (size2 == 0) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        byte[] bArr = Util.f29067a;
        synchronized (this.f29087a) {
            this.f29089c = true;
            if (b()) {
                this.f29087a.d(this);
            }
        }
    }

    public final String toString() {
        return this.f29088b;
    }
}
