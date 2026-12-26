package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class pa1 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final df f11576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final df f11577b;

    static {
        int i4 = 10;
        f11576a = new df(i4);
        f11577b = new df(i4);
    }

    public abstract Object a();

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        oa1 oa1Var = null;
        boolean z2 = false;
        int i4 = 0;
        while (true) {
            boolean z8 = runnable instanceof oa1;
            df dfVar = f11577b;
            if (!z8) {
                if (runnable != dfVar) {
                    break;
                }
            } else {
                oa1Var = (oa1) runnable;
            }
            i4++;
            if (i4 <= 1000) {
                Thread.yield();
            } else if (runnable == dfVar || compareAndSet(runnable, dfVar)) {
                z2 = Thread.interrupted() || z2;
                LockSupport.park(oa1Var);
            }
            runnable = (Runnable) get();
        }
        if (z2) {
            thread.interrupt();
        }
    }

    public abstract String c();

    public abstract boolean d();

    public abstract void e(Object obj);

    public abstract void f(Throwable th2);

    public final void g() {
        df dfVar = f11577b;
        df dfVar2 = f11576a;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            oa1 oa1Var = new oa1(this);
            oa1Var.a(Thread.currentThread());
            if (compareAndSet(runnable, oa1Var)) {
                try {
                    ((Thread) runnable).interrupt();
                    if (((Runnable) getAndSet(dfVar2)) == dfVar) {
                    }
                } finally {
                    if (((Runnable) getAndSet(dfVar2)) == dfVar) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objA = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zD = d();
            df dfVar = f11576a;
            if (!zD) {
                try {
                    objA = a();
                } catch (Throwable th2) {
                    try {
                        if (th2 instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, dfVar)) {
                            b(threadCurrentThread);
                        }
                        f(th2);
                        return;
                    } catch (Throwable th3) {
                        if (!compareAndSet(threadCurrentThread, dfVar)) {
                            b(threadCurrentThread);
                        }
                        e(null);
                        throw th3;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, dfVar)) {
                b(threadCurrentThread);
            }
            if (zD) {
                return;
            }
            e(objA);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strJ;
        Runnable runnable = (Runnable) get();
        if (runnable == f11576a) {
            strJ = "running=[DONE]";
        } else if (runnable instanceof oa1) {
            strJ = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            strJ = a4.a.j(new StringBuilder(String.valueOf(name).length() + 21), "running=[RUNNING ON ", name, "]");
        } else {
            strJ = "running=[NOT STARTED YET]";
        }
        String strC = c();
        return a4.a.j(new StringBuilder(strJ.length() + 2 + String.valueOf(strC).length()), strJ, ", ", strC);
    }
}
