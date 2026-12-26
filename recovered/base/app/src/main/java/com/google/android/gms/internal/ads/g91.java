package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g91 extends o91 {
    /* JADX WARN: Multi-variable type inference failed */
    public static Object i(ListenableFuture listenableFuture) {
        Object obj;
        Throwable thB;
        if (listenableFuture instanceof e91) {
            Object z81Var = ((g91) listenableFuture).f11250a;
            if (z81Var instanceof z81) {
                z81 z81Var2 = (z81) z81Var;
                if (z81Var2.f15596a) {
                    Throwable th2 = z81Var2.f15597b;
                    z81Var = th2 != null ? new z81(th2, false) : z81.f15595d;
                }
            }
            Objects.requireNonNull(z81Var);
            return z81Var;
        }
        if ((listenableFuture instanceof eb1) && (thB = ((eb1) listenableFuture).b()) != null) {
            return new c91(thB);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        boolean z2 = true;
        if ((!o91.f11249f) && zIsCancelled) {
            z81 z81Var3 = z81.f15595d;
            Objects.requireNonNull(z81Var3);
            return z81Var3;
        }
        boolean z8 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = listenableFuture.get();
                        break;
                    } catch (Error e10) {
                        e = e10;
                        return new c91(e);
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
                return new c91(e);
            } catch (CancellationException e12) {
                return !zIsCancelled ? new c91(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(listenableFuture)), e12)) : new z81(e12, false);
            } catch (ExecutionException e13) {
                return zIsCancelled ? new z81(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(listenableFuture)), e13), false) : new c91(e13.getCause());
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? o91.f11247d : obj;
        }
        String strValueOf = String.valueOf(listenableFuture);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 84);
        sb2.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
        sb2.append(strValueOf);
        return new z81(new IllegalArgumentException(sb2.toString()), false);
    }

    public static Object j(Object obj) throws ExecutionException {
        if (obj instanceof z81) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((z81) obj).f15597b);
            throw cancellationException;
        }
        if (obj instanceof c91) {
            throw new ExecutionException(((c91) obj).f6837a);
        }
        if (obj == o91.f11247d) {
            return null;
        }
        return obj;
    }

    public static boolean k(Object obj) {
        return !(obj instanceof a91);
    }

    public static void p(g91 g91Var, boolean z2) {
        d91 d91Var = null;
        while (true) {
            for (n91 n91VarR = o91.C.R(g91Var); n91VarR != null; n91VarR = n91VarR.f10819b) {
                Thread thread = n91VarR.f10818a;
                if (thread != null) {
                    n91VarR.f10818a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z2) {
                g91Var.l();
            }
            g91Var.g();
            d91 d91Var2 = d91Var;
            d91 d91VarW = o91.C.W(g91Var);
            d91 d91Var3 = d91Var2;
            while (d91VarW != null) {
                d91 d91Var4 = d91VarW.f7209c;
                d91VarW.f7209c = d91Var3;
                d91Var3 = d91VarW;
                d91VarW = d91Var4;
            }
            while (d91Var3 != null) {
                Runnable runnable = d91Var3.f7207a;
                d91Var = d91Var3.f7209c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof a91) {
                    a91 a91Var = (a91) runnable;
                    g91Var = a91Var.f6190a;
                    if (g91Var.f11250a == a91Var) {
                        if (o91.C.b0(g91Var, a91Var, i(a91Var.f6191b))) {
                            z2 = false;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = d91Var3.f7208b;
                    Objects.requireNonNull(executor);
                    r(runnable, executor);
                }
                d91Var3 = d91Var;
            }
            return;
        }
    }

    public static void r(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            Logger loggerA = o91.f11248e.a();
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", s.f0.q(new StringBuilder(strValueOf.length() + 57 + strValueOf2.length()), "RuntimeException while executing runnable ", strValueOf, " with executor ", strValueOf2), (Throwable) e10);
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void a(Runnable runnable, Executor executor) {
        d91 d91Var;
        d91 d91Var2 = d91.f7206d;
        iz.Q(runnable, "Runnable was null.");
        iz.Q(executor, "Executor was null.");
        if (!isDone() && (d91Var = this.f11251b) != d91Var2) {
            d91 d91Var3 = new d91(runnable, executor);
            do {
                d91Var3.f7209c = d91Var;
                if (o91.C.P(this, d91Var, d91Var3)) {
                    return;
                } else {
                    d91Var = this.f11251b;
                }
            } while (d91Var != d91Var2);
        }
        r(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.eb1
    public final Throwable b() {
        if (!(this instanceof e91)) {
            return null;
        }
        Object obj = this.f11250a;
        if (obj instanceof c91) {
            return ((c91) obj).f6837a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        z81 z81Var;
        Object obj = this.f11250a;
        if (!(obj instanceof a91) && !(obj == null)) {
            return false;
        }
        if (o91.f11249f) {
            z81Var = new z81(new CancellationException("Future.cancel() was called."), z2);
        } else {
            z81Var = z2 ? z81.f15594c : z81.f15595d;
            Objects.requireNonNull(z81Var);
        }
        g91 g91Var = this;
        boolean z8 = false;
        while (true) {
            if (o91.C.b0(g91Var, obj, z81Var)) {
                p(g91Var, z2);
                if (obj instanceof a91) {
                    ListenableFuture listenableFuture = ((a91) obj).f6191b;
                    if (listenableFuture instanceof e91) {
                        g91Var = (g91) listenableFuture;
                        obj = g91Var.f11250a;
                        if (!(obj == null) && !(obj instanceof a91)) {
                            return true;
                        }
                        z8 = true;
                    } else {
                        listenableFuture.cancel(z2);
                    }
                }
                return true;
            }
            obj = g91Var.f11250a;
            if (k(obj)) {
                return z8;
            }
        }
    }

    public boolean d(Object obj) {
        if (obj == null) {
            obj = o91.f11247d;
        }
        if (!o91.C.b0(this, null, obj)) {
            return false;
        }
        p(this, false);
        return true;
    }

    public boolean f(Throwable th2) {
        if (!o91.C.b0(this, null, new c91(th2))) {
            return false;
        }
        p(this, false);
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        n91 n91Var = n91.f10817c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f11250a;
        if ((obj2 != null) && k(obj2)) {
            return j(obj2);
        }
        n91 n91Var2 = this.f11252c;
        if (n91Var2 != n91Var) {
            n91 n91Var3 = new n91();
            do {
                s80 s80Var = o91.C;
                s80Var.y(n91Var3, n91Var2);
                if (s80Var.J(this, n91Var2, n91Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            c(n91Var3);
                            throw new InterruptedException();
                        }
                        obj = this.f11250a;
                    } while (!((obj != null) & k(obj)));
                    return j(obj);
                }
                n91Var2 = this.f11252c;
            } while (n91Var2 != n91Var);
        }
        Object obj3 = this.f11250a;
        Objects.requireNonNull(obj3);
        return j(obj3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String h() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(String.valueOf(delay).length() + 21);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f11250a instanceof z81;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f11250a;
        return (obj != null) & k(obj);
    }

    public final boolean m() {
        Object obj = this.f11250a;
        return (obj instanceof z81) && ((z81) obj).f15596a;
    }

    public final void n(ListenableFuture listenableFuture) {
        c91 c91Var;
        listenableFuture.getClass();
        Object obj = this.f11250a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (o91.C.b0(this, null, i(listenableFuture))) {
                    p(this, false);
                    return;
                }
                return;
            }
            a91 a91Var = new a91(this, listenableFuture);
            if (o91.C.b0(this, null, a91Var)) {
                try {
                    listenableFuture.a(a91Var, da1.f7227a);
                    return;
                } catch (Throwable th2) {
                    try {
                        c91Var = new c91(th2);
                    } catch (Error | Exception unused) {
                        c91Var = c91.f6836b;
                    }
                    o91.C.b0(this, a91Var, c91Var);
                    return;
                }
            }
            obj = this.f11250a;
        }
        if (obj instanceof z81) {
            listenableFuture.cancel(((z81) obj).f15596a);
        }
    }

    public final void o(Future future) {
        if ((future != null) && (this.f11250a instanceof z81)) {
            future.cancel(m());
        }
    }

    public final void q(StringBuilder sb2) {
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

    public String toString() {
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
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            q(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f11250a;
            if (obj instanceof a91) {
                sb2.append(", setFuture=[");
                ListenableFuture listenableFuture = ((a91) obj).f6191b;
                try {
                    if (listenableFuture == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(listenableFuture);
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
                    strConcat = h();
                    if (tt.n(strConcat)) {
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
                q(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j10;
        boolean z2;
        n91 n91Var = n91.f10817c;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.f11250a;
            if ((obj != null) & k(obj)) {
                return j(obj);
            }
            long j11 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                n91 n91Var2 = this.f11252c;
                if (n91Var2 != n91Var) {
                    n91 n91Var3 = new n91();
                    z2 = true;
                    while (true) {
                        s80 s80Var = o91.C;
                        s80Var.y(n91Var3, n91Var2);
                        if (s80Var.J(this, n91Var2, n91Var3)) {
                            j10 = j11;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f11250a;
                                    if ((obj2 != null) & k(obj2)) {
                                        return j(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    c(n91Var3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            c(n91Var3);
                            break;
                        }
                        long j12 = j11;
                        n91Var2 = this.f11252c;
                        if (n91Var2 != n91Var) {
                            j11 = j12;
                        }
                    }
                }
                Object obj3 = this.f11250a;
                Objects.requireNonNull(obj3);
                return j(obj3);
            }
            j10 = 0;
            z2 = true;
            while (nanos > j10) {
                Object obj4 = this.f11250a;
                if ((obj4 != null ? z2 : false) & k(obj4)) {
                    return j(obj4);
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
            String lowerCase2 = timeUnit.toString().toLowerCase(locale);
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
            s.f0.x(sb2, "Waited ", j, " ");
            sb2.append(lowerCase2);
            String string3 = sb2.toString();
            if (nanos + 1000 < j10) {
                String strConcat = string3.concat(" (plus ");
                long j13 = -nanos;
                long jConvert = timeUnit.convert(j13, TimeUnit.NANOSECONDS);
                long nanos2 = j13 - timeUnit.toNanos(jConvert);
                boolean z8 = (jConvert == j10 || nanos2 > 1000) ? z2 : false;
                if (jConvert > j10) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(jConvert).length() + strConcat.length() + 1 + String.valueOf(lowerCase).length());
                    s.f0.x(sb3, strConcat, jConvert, " ");
                    sb3.append(lowerCase);
                    String string4 = sb3.toString();
                    if (z8) {
                        string4 = string4.concat(",");
                    }
                    strConcat = string4.concat(" ");
                }
                if (z8) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(nanos2).length() + strConcat.length() + 13);
                    sb4.append(strConcat);
                    sb4.append(nanos2);
                    sb4.append(" nanoseconds ");
                    strConcat = sb4.toString();
                }
                string3 = strConcat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(a4.a.j(new StringBuilder(string3.length() + 5 + String.valueOf(string).length()), string3, " for ", string));
        }
        throw new InterruptedException();
    }

    public void g() {
    }

    public void l() {
    }
}
