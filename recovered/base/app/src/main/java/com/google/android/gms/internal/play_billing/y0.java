package com.google.android.gms.internal.play_billing;

import cf.hj;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends p0 implements k0 {
    public w0 D;
    public ScheduledFuture E;

    public static Object d(Object obj) throws ExecutionException {
        if (obj instanceof g0) {
            Throwable th2 = ((g0) obj).f18001b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof i0) {
            throw new ExecutionException(((i0) obj).f18008a);
        }
        if (obj == p0.f18064d) {
            return null;
        }
        return obj;
    }

    public static boolean g(Object obj) {
        return !(obj instanceof h0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(w0 w0Var) {
        Object obj;
        Throwable thB;
        if (w0Var instanceof k0) {
            Object g0Var = ((y0) w0Var).f18067a;
            if (g0Var instanceof g0) {
                g0 g0Var2 = (g0) g0Var;
                if (g0Var2.f18000a) {
                    Throwable th2 = g0Var2.f18001b;
                    g0Var = th2 != null ? new g0(th2, false) : g0.f17999d;
                }
            }
            Objects.requireNonNull(g0Var);
            return g0Var;
        }
        if ((w0Var instanceof z0) && (thB = ((z0) w0Var).b()) != null) {
            return new i0(thB);
        }
        boolean zIsCancelled = w0Var.isCancelled();
        boolean z2 = true;
        if ((!p0.f18066f) && zIsCancelled) {
            g0 g0Var3 = g0.f17999d;
            Objects.requireNonNull(g0Var3);
            return g0Var3;
        }
        boolean z8 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = w0Var.get();
                        break;
                    } catch (Error e10) {
                        e = e10;
                        return new i0(e);
                    }
                } catch (InterruptedException unused) {
                    z8 = z2;
                } catch (Throwable th3) {
                    if (z8) {
                        Thread.currentThread().interrupt();
                    }
                    throw th3;
                }
            } catch (Error | Exception e11) {
                e = e11;
                return new i0(e);
            } catch (CancellationException e12) {
                return !zIsCancelled ? new i0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(w0Var)), e12)) : new g0(e12, false);
            } catch (ExecutionException e13) {
                return zIsCancelled ? new g0(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(w0Var)), e13), false) : new i0(e13.getCause());
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        if (zIsCancelled) {
            return new g0(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(w0Var))), false);
        }
        return obj == null ? p0.f18064d : obj;
    }

    public static void j(y0 y0Var) {
        j0 j0Var = null;
        while (true) {
            y0Var.getClass();
            for (o0 o0VarZ = p0.C.z(y0Var); o0VarZ != null; o0VarZ = o0VarZ.f18060b) {
                Thread thread = o0VarZ.f18059a;
                if (thread != null) {
                    o0VarZ.f18059a = null;
                    LockSupport.unpark(thread);
                }
            }
            w0 w0Var = y0Var.D;
            if ((y0Var.f18067a instanceof g0) & (w0Var != null)) {
                Object obj = y0Var.f18067a;
                w0Var.cancel((obj instanceof g0) && ((g0) obj).f18000a);
            }
            ScheduledFuture scheduledFuture = y0Var.E;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            y0Var.D = null;
            y0Var.E = null;
            j0 j0Var2 = j0Var;
            j0 j0VarX = p0.C.x(y0Var);
            j0 j0Var3 = j0Var2;
            while (j0VarX != null) {
                j0 j0Var4 = j0VarX.f18013c;
                j0VarX.f18013c = j0Var3;
                j0Var3 = j0VarX;
                j0VarX = j0Var4;
            }
            while (j0Var3 != null) {
                Runnable runnable = j0Var3.f18011a;
                j0 j0Var5 = j0Var3.f18013c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof h0) {
                    h0 h0Var = (h0) runnable;
                    y0Var = h0Var.f18003a;
                    if (y0Var.f18067a != h0Var) {
                        continue;
                    } else if (p0.C.D(y0Var, h0Var, h(h0Var.f18004b))) {
                        j0Var = j0Var5;
                    }
                } else {
                    Executor executor = j0Var3.f18012b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                j0Var3 = j0Var5;
            }
            return;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            p0.f18065e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", com.google.android.recaptcha.internal.a.l("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.z0
    public final Throwable b() {
        if (!(this instanceof k0)) {
            return null;
        }
        Object obj = this.f18067a;
        if (obj instanceof i0) {
            return ((i0) obj).f18008a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        g0 g0Var;
        Object obj = this.f18067a;
        if (!(obj instanceof h0) && !(obj == null)) {
            return false;
        }
        if (p0.f18066f) {
            g0Var = new g0(new CancellationException("Future.cancel() was called."), z2);
        } else {
            g0Var = z2 ? g0.f17998c : g0.f17999d;
            Objects.requireNonNull(g0Var);
        }
        y0 y0Var = this;
        boolean z8 = false;
        while (true) {
            if (p0.C.D(y0Var, obj, g0Var)) {
                j(y0Var);
                if (obj instanceof h0) {
                    w0 w0Var = ((h0) obj).f18004b;
                    if (w0Var instanceof k0) {
                        y0Var = (y0) w0Var;
                        obj = y0Var.f18067a;
                        if ((obj == null) | (obj instanceof h0)) {
                            z8 = true;
                        }
                    } else {
                        w0Var.cancel(z2);
                    }
                }
                return true;
            }
            obj = y0Var.f18067a;
            if (g(obj)) {
                return z8;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.w0
    public final void e(Runnable runnable, Executor executor) {
        j0 j0Var;
        j0 j0Var2 = j0.f18010d;
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        if (!isDone() && (j0Var = this.f18068b) != j0Var2) {
            j0 j0Var3 = new j0(runnable, executor);
            do {
                j0Var3.f18013c = j0Var;
                if (p0.C.C(this, j0Var, j0Var3)) {
                    return;
                } else {
                    j0Var = this.f18068b;
                }
            } while (j0Var != j0Var2);
        }
        k(runnable, executor);
    }

    public final String f() {
        w0 w0Var = this.D;
        ScheduledFuture scheduledFuture = this.E;
        if (w0Var == null) {
            return null;
        }
        String strO = s.f0.o("inputFuture=[", w0Var.toString(), "]");
        if (scheduledFuture == null) {
            return strO;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return strO;
        }
        return strO + ", remaining delay=[" + delay + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        o0 o0Var = o0.f18058c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f18067a;
        if ((obj2 != null) && g(obj2)) {
            return d(obj2);
        }
        o0 o0Var2 = this.f18069c;
        if (o0Var2 != o0Var) {
            o0 o0Var3 = new o0();
            do {
                hj hjVar = p0.C;
                hjVar.A(o0Var3, o0Var2);
                if (hjVar.E(this, o0Var2, o0Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            c(o0Var3);
                            throw new InterruptedException();
                        }
                        obj = this.f18067a;
                    } while (!((obj != null) & g(obj)));
                    return d(obj);
                }
                o0Var2 = this.f18069c;
            } while (o0Var2 != o0Var);
        }
        Object obj3 = this.f18067a;
        Objects.requireNonNull(obj3);
        return d(obj3);
    }

    public final void i(StringBuilder sb2) {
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
            } catch (ExecutionException e10) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e10.getCause());
                sb2.append("]");
                return;
            } catch (Exception e11) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e11.getClass());
                sb2.append(" thrown from get()]");
                return;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        if (obj == null) {
            sb2.append("null");
        } else if (obj == this) {
            sb2.append("this future");
        } else {
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb2.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f18067a instanceof g0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f18067a;
        return (obj != null) & g(obj);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (this.f18067a instanceof g0) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            i(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f18067a;
            if (obj instanceof h0) {
                sb2.append(", setFuture=[");
                w0 w0Var = ((h0) obj).f18004b;
                try {
                    if (w0Var == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(w0Var);
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th2.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strConcat = f();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th3) {
                    if ((th3 instanceof Error) && !(th3 instanceof StackOverflowError)) {
                        throw th3;
                    }
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th3.getClass()));
                }
                if (strConcat != null) {
                    sb2.append(", info=[");
                    sb2.append(strConcat);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                i(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j10;
        o0 o0Var = o0.f18058c;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.f18067a;
            if ((obj != null) & g(obj)) {
                return d(obj);
            }
            long j11 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                o0 o0Var2 = this.f18069c;
                if (o0Var2 != o0Var) {
                    o0 o0Var3 = new o0();
                    while (true) {
                        hj hjVar = p0.C;
                        hjVar.A(o0Var3, o0Var2);
                        if (hjVar.E(this, o0Var2, o0Var3)) {
                            j10 = j11;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f18067a;
                                    if ((obj2 != null) & g(obj2)) {
                                        return d(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    c(o0Var3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            c(o0Var3);
                            break;
                        }
                        long j12 = j11;
                        o0Var2 = this.f18069c;
                        if (o0Var2 != o0Var) {
                            j11 = j12;
                        }
                    }
                }
                Object obj3 = this.f18067a;
                Objects.requireNonNull(obj3);
                return d(obj3);
            }
            j10 = 0;
            while (nanos > j10) {
                Object obj4 = this.f18067a;
                if ((obj4 != null) & g(obj4)) {
                    return d(obj4);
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
            if (nanos + 1000 < j10) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j13 = -nanos;
                long jConvert = timeUnit.convert(j13, TimeUnit.NANOSECONDS);
                long nanos2 = j13 - timeUnit.toNanos(jConvert);
                boolean z2 = jConvert == j10 || nanos2 > 1000;
                if (jConvert > j10) {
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
