package pa;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b4.o f29881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b4.o f29882b;

    static {
        int i4 = 2;
        f29881a = new b4.o(i4);
        f29882b = new b4.o(i4);
    }

    public abstract void a(Throwable th2);

    public abstract void b(Object obj);

    public final void c() {
        b4.o oVar = f29882b;
        b4.o oVar2 = f29881a;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            q0 q0Var = new q0(this);
            q0.a(q0Var, Thread.currentThread());
            if (compareAndSet(runnable, q0Var)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(oVar2)) == oVar) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    public abstract boolean d();

    public abstract Object e();

    public abstract String f();

    public final void g(Thread thread) {
        Runnable runnable = (Runnable) get();
        q0 q0Var = null;
        boolean z2 = false;
        int i4 = 0;
        while (true) {
            boolean z8 = runnable instanceof q0;
            b4.o oVar = f29882b;
            if (!z8 && runnable != oVar) {
                break;
            }
            if (z8) {
                q0Var = (q0) runnable;
            }
            i4++;
            if (i4 <= 1000) {
                Thread.yield();
            } else if (runnable == oVar || compareAndSet(runnable, oVar)) {
                z2 = Thread.interrupted() || z2;
                LockSupport.park(q0Var);
            }
            runnable = (Runnable) get();
        }
        if (z2) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objE = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zD = d();
            b4.o oVar = f29881a;
            if (!zD) {
                try {
                    objE = e();
                } catch (Throwable th2) {
                    if (!compareAndSet(threadCurrentThread, oVar)) {
                        g(threadCurrentThread);
                    }
                    if (zD) {
                        return;
                    }
                    a(th2);
                    return;
                }
            }
            if (!compareAndSet(threadCurrentThread, oVar)) {
                g(threadCurrentThread);
            }
            if (zD) {
                return;
            }
            b(objE);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strH;
        Runnable runnable = (Runnable) get();
        if (runnable == f29881a) {
            strH = "running=[DONE]";
        } else if (runnable instanceof q0) {
            strH = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            strH = a4.a.h("running=[RUNNING ON ", name, s.f0.h(21, name), "]");
        } else {
            strH = "running=[NOT STARTED YET]";
        }
        String strF = f();
        return a4.a.h(strH, ", ", s.f0.h(s.f0.h(2, strH), strF), strF);
    }
}
