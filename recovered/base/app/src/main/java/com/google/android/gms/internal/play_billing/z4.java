package com.google.android.gms.internal.play_billing;

import cf.pj;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class z4 implements w0 {
    public static final Object C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f18169d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f18170e = Logger.getLogger(z4.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final pj f18171f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f18172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile u2 f18173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile y4 f18174c;

    static {
        pj x4Var;
        try {
            x4Var = new z3(AtomicReferenceFieldUpdater.newUpdater(y4.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(y4.class, y4.class, "b"), AtomicReferenceFieldUpdater.newUpdater(z4.class, y4.class, "c"), AtomicReferenceFieldUpdater.newUpdater(z4.class, u2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(z4.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            x4Var = new x4();
        }
        Throwable th3 = th;
        f18171f = x4Var;
        if (th3 != null) {
            f18170e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
        C = new Object();
    }

    public static void c(z4 z4Var) {
        y4 y4Var;
        pj pjVar;
        u2 u2Var;
        u2 u2Var2;
        u2 u2Var3;
        do {
            y4Var = z4Var.f18174c;
            pjVar = f18171f;
        } while (!pjVar.A(z4Var, y4Var, y4.f18153c));
        while (true) {
            u2Var = null;
            if (y4Var == null) {
                break;
            }
            Thread thread = y4Var.f18154a;
            if (thread != null) {
                y4Var.f18154a = null;
                LockSupport.unpark(thread);
            }
            y4Var = y4Var.f18155b;
        }
        do {
            u2Var2 = z4Var.f18173b;
        } while (!pjVar.y(z4Var, u2Var2, u2.f18108d));
        while (true) {
            u2Var3 = u2Var;
            u2Var = u2Var2;
            if (u2Var == null) {
                break;
            }
            u2Var2 = u2Var.f18111c;
            u2Var.f18111c = u2Var3;
        }
        while (u2Var3 != null) {
            Runnable runnable = u2Var3.f18109a;
            u2 u2Var4 = u2Var3.f18111c;
            f(runnable, u2Var3.f18110b);
            u2Var3 = u2Var4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f18170e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", com.google.android.recaptcha.internal.a.l("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e10);
        }
    }

    public static final Object h(Object obj) throws ExecutionException {
        if (obj instanceof k1) {
            Throwable th2 = ((k1) obj).f18019a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof i2) {
            throw new ExecutionException(((i2) obj).f18009a);
        }
        if (obj == C) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String b() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        k1 k1Var;
        Object obj = this.f18172a;
        if (obj != null) {
            return false;
        }
        if (f18169d) {
            k1Var = new k1(new CancellationException("Future.cancel() was called."));
        } else {
            k1Var = z2 ? k1.f18017b : k1.f18018c;
        }
        if (!f18171f.z(this, obj, k1Var)) {
            return false;
        }
        c(this);
        return true;
    }

    public final void d(StringBuilder sb2) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = true;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (RuntimeException e10) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e10.getClass());
                sb2.append(" thrown from get()]");
                return;
            } catch (ExecutionException e11) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e11.getCause());
                sb2.append("]");
                return;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        sb2.append(obj == this ? "this future" : String.valueOf(obj));
        sb2.append("]");
    }

    @Override // com.google.android.gms.internal.play_billing.w0
    public final void e(Runnable runnable, Executor executor) {
        executor.getClass();
        u2 u2Var = this.f18173b;
        u2 u2Var2 = u2.f18108d;
        if (u2Var != u2Var2) {
            u2 u2Var3 = new u2(runnable, executor);
            do {
                u2Var3.f18111c = u2Var;
                if (f18171f.y(this, u2Var, u2Var3)) {
                    return;
                } else {
                    u2Var = this.f18173b;
                }
            } while (u2Var != u2Var2);
        }
        f(runnable, executor);
    }

    public final void g(y4 y4Var) {
        y4Var.f18154a = null;
        while (true) {
            y4 y4Var2 = this.f18174c;
            if (y4Var2 != y4.f18153c) {
                y4 y4Var3 = null;
                while (y4Var2 != null) {
                    y4 y4Var4 = y4Var2.f18155b;
                    if (y4Var2.f18154a != null) {
                        y4Var3 = y4Var2;
                    } else if (y4Var3 != null) {
                        y4Var3.f18155b = y4Var4;
                        if (y4Var3.f18154a == null) {
                        }
                    } else if (!f18171f.A(this, y4Var2, y4Var4)) {
                    }
                    y4Var2 = y4Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f18172a;
        if (obj2 != null) {
            return h(obj2);
        }
        y4 y4Var = this.f18174c;
        y4 y4Var2 = y4.f18153c;
        if (y4Var != y4Var2) {
            y4 y4Var3 = new y4();
            do {
                pj pjVar = f18171f;
                pjVar.w(y4Var3, y4Var);
                if (pjVar.A(this, y4Var, y4Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            g(y4Var3);
                            throw new InterruptedException();
                        }
                        obj = this.f18172a;
                    } while (obj == null);
                    return h(obj);
                }
                y4Var = this.f18174c;
            } while (y4Var != y4Var2);
        }
        return h(this.f18172a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f18172a instanceof k1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f18172a != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f18172a instanceof k1) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            d(sb2);
        } else {
            try {
                strConcat = b();
            } catch (RuntimeException e10) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e10.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strConcat);
                sb2.append("]");
            } else if (isDone()) {
                d(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.f18172a;
            if (obj != null) {
                return h(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                y4 y4Var = this.f18174c;
                y4 y4Var2 = y4.f18153c;
                if (y4Var != y4Var2) {
                    y4 y4Var3 = new y4();
                    while (true) {
                        pj pjVar = f18171f;
                        pjVar.w(y4Var3, y4Var);
                        if (pjVar.A(this, y4Var, y4Var3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f18172a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    g(y4Var3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(y4Var3);
                            break;
                        }
                        y4Var = this.f18174c;
                        if (y4Var == y4Var2) {
                        }
                    }
                }
                return h(this.f18172a);
            }
            while (nanos > 0) {
                Object obj3 = this.f18172a;
                if (obj3 != null) {
                    return h(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j10 = -nanos;
                long jConvert = timeUnit.convert(j10, TimeUnit.NANOSECONDS);
                long nanos2 = j10 - timeUnit.toNanos(jConvert);
                boolean z2 = true;
                if (jConvert != 0 && nanos2 <= 1000) {
                    z2 = false;
                }
                if (jConvert > 0) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z2) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z2) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(l.c.i(strConcat, " for ", string));
        }
        throw new InterruptedException();
    }
}
