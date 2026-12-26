package x9;

import com.google.android.gms.internal.ads.xs;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends q1 {
    public static final AtomicLong G = new AtomicLong(Long.MIN_VALUE);
    public final e1 C;
    public final e1 D;
    public final Object E;
    public final Semaphore F;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g1 f35558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g1 f35559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PriorityBlockingQueue f35560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedBlockingQueue f35561f;

    public h1(j1 j1Var) {
        super(j1Var);
        this.E = new Object();
        this.F = new Semaphore(2);
        this.f35560e = new PriorityBlockingQueue();
        this.f35561f = new LinkedBlockingQueue();
        this.C = new e1(this, "Thread death: Uncaught exception on worker thread");
        this.D = new e1(this, "Thread death: Uncaught exception on network thread");
    }

    public final void B() {
        if (Thread.currentThread() != this.f35559d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final void D() {
        if (Thread.currentThread() == this.f35558c) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean E() {
        return Thread.currentThread() == this.f35558c;
    }

    public final f1 F(Callable callable) {
        z();
        f1 f1Var = new f1(this, callable, false);
        if (Thread.currentThread() != this.f35558c) {
            M(f1Var);
            return f1Var;
        }
        if (!this.f35560e.isEmpty()) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.E.e("Callable skipped the worker queue.");
        }
        f1Var.run();
        return f1Var;
    }

    public final f1 G(Callable callable) {
        z();
        f1 f1Var = new f1(this, callable, true);
        if (Thread.currentThread() == this.f35558c) {
            f1Var.run();
            return f1Var;
        }
        M(f1Var);
        return f1Var;
    }

    public final void H(Runnable runnable) {
        z();
        w8.z.h(runnable);
        M(new f1(this, runnable, false, "Task exception on worker thread"));
    }

    public final Object J(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            h1 h1Var = ((j1) this.f20791a).C;
            j1.l(h1Var);
            h1Var.H(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                t0 t0Var = ((j1) this.f20791a).f35599f;
                j1.l(t0Var);
                xs xsVar = t0Var.E;
                StringBuilder sb2 = new StringBuilder(str.length() + 24);
                sb2.append("Interrupted waiting for ");
                sb2.append(str);
                xsVar.e(sb2.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            t0 t0Var2 = ((j1) this.f20791a).f35599f;
            j1.l(t0Var2);
            t0Var2.E.e("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void K(Runnable runnable) {
        z();
        M(new f1(this, runnable, true, "Task exception on worker thread"));
    }

    public final void L(Runnable runnable) {
        z();
        f1 f1Var = new f1(this, runnable, false, "Task exception on network thread");
        synchronized (this.E) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.f35561f;
                linkedBlockingQueue.add(f1Var);
                g1 g1Var = this.f35559d;
                if (g1Var == null) {
                    g1 g1Var2 = new g1(this, "Measurement Network", linkedBlockingQueue);
                    this.f35559d = g1Var2;
                    g1Var2.setUncaughtExceptionHandler(this.D);
                    this.f35559d.start();
                } else {
                    Object obj = g1Var.f35534a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void M(f1 f1Var) {
        synchronized (this.E) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f35560e;
                priorityBlockingQueue.add(f1Var);
                g1 g1Var = this.f35558c;
                if (g1Var == null) {
                    g1 g1Var2 = new g1(this, "Measurement Worker", priorityBlockingQueue);
                    this.f35558c = g1Var2;
                    g1Var2.setUncaughtExceptionHandler(this.C);
                    this.f35558c.start();
                } else {
                    Object obj = g1Var.f35534a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ea.l
    public final void x() {
        if (Thread.currentThread() != this.f35558c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // x9.q1
    public final boolean y() {
        return false;
    }
}
