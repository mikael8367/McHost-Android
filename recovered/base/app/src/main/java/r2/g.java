package r2;

import cf.jg;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements ListenableFuture {
    public static final Object C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f31253d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f31254e = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jg f31255f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f31256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c f31257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile f f31258c;

    static {
        jg eVar;
        try {
            eVar = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            eVar = new e();
        }
        f31255f = eVar;
        if (th != null) {
            f31254e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        C = new Object();
    }

    public static void d(g gVar) {
        f fVar;
        c cVar;
        c cVar2;
        c cVar3;
        do {
            fVar = gVar.f31258c;
        } while (!f31255f.e(gVar, fVar, f.f31250c));
        while (true) {
            cVar = null;
            if (fVar == null) {
                break;
            }
            Thread thread = fVar.f31251a;
            if (thread != null) {
                fVar.f31251a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f31252b;
        }
        gVar.c();
        do {
            cVar2 = gVar.f31257b;
        } while (!f31255f.c(gVar, cVar2, c.f31241d));
        while (true) {
            cVar3 = cVar;
            cVar = cVar2;
            if (cVar == null) {
                break;
            }
            cVar2 = cVar.f31244c;
            cVar.f31244c = cVar3;
        }
        while (cVar3 != null) {
            c cVar4 = cVar3.f31244c;
            f(cVar3.f31242a, cVar3.f31243b);
            cVar3 = cVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f31254e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            Throwable th2 = ((a) obj).f31239b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof b) {
            throw new ExecutionException(((b) obj).f31240a);
        }
        if (obj == C) {
            return null;
        }
        return obj;
    }

    public static Object h(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th2) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        c cVar = this.f31257b;
        c cVar2 = c.f31241d;
        if (cVar != cVar2) {
            c cVar3 = new c(runnable, executor);
            do {
                cVar3.f31244c = cVar;
                if (f31255f.c(this, cVar, cVar3)) {
                    return;
                } else {
                    cVar = this.f31257b;
                }
            } while (cVar != cVar2);
        }
        f(runnable, executor);
    }

    public final void b(StringBuilder sb2) {
        try {
            Object objH = h(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(objH == this ? "this future" : String.valueOf(objH));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        a aVar;
        Object obj = this.f31256a;
        if (obj == null) {
            if (f31253d) {
                aVar = new a(new CancellationException("Future.cancel() was called."), z2);
            } else {
                aVar = z2 ? a.f31236c : a.f31237d;
            }
            if (f31255f.d(this, obj, aVar)) {
                d(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        f fVar = f.f31250c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f31256a;
        if (obj != null) {
            return g(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f fVar2 = this.f31258c;
            if (fVar2 != fVar) {
                f fVar3 = new f();
                while (true) {
                    jg jgVar = f31255f;
                    jgVar.v(fVar3, fVar2);
                    if (jgVar.e(this, fVar2, fVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                j(fVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f31256a;
                            if (obj2 != null) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(fVar3);
                        break;
                    }
                    fVar2 = this.f31258c;
                    if (fVar2 == fVar) {
                    }
                }
            }
            return g(this.f31256a);
        }
        while (nanos > 0) {
            Object obj3 = this.f31256a;
            if (obj3 != null) {
                return g(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strY = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strY2 = l.c.y(strY, " (plus ");
            long j10 = -nanos;
            long jConvert = timeUnit.convert(j10, TimeUnit.NANOSECONDS);
            long nanos2 = j10 - timeUnit.toNanos(jConvert);
            boolean z2 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strY3 = strY2 + jConvert + " " + lowerCase;
                if (z2) {
                    strY3 = l.c.y(strY3, ",");
                }
                strY2 = l.c.y(strY3, " ");
            }
            if (z2) {
                strY2 = strY2 + nanos2 + " nanoseconds ";
            }
            strY = l.c.y(strY2, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(l.c.y(strY, " but future completed as timeout expired"));
        }
        throw new TimeoutException(l.c.i(strY, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f31256a instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f31256a != null;
    }

    public final void j(f fVar) {
        fVar.f31251a = null;
        while (true) {
            f fVar2 = this.f31258c;
            if (fVar2 == f.f31250c) {
                return;
            }
            f fVar3 = null;
            while (fVar2 != null) {
                f fVar4 = fVar2.f31252b;
                if (fVar2.f31251a != null) {
                    fVar3 = fVar2;
                } else if (fVar3 != null) {
                    fVar3.f31252b = fVar4;
                    if (fVar3.f31251a == null) {
                    }
                } else if (!f31255f.e(this, fVar2, fVar4)) {
                }
                fVar2 = fVar4;
            }
            return;
        }
    }

    public boolean k(Object obj) {
        if (obj == null) {
            obj = C;
        }
        if (!f31255f.d(this, null, obj)) {
            return false;
        }
        d(this);
        return true;
    }

    public boolean l(Throwable th2) {
        th2.getClass();
        if (!f31255f.d(this, null, new b(th2))) {
            return false;
        }
        d(this);
        return true;
    }

    public final String toString() {
        String strI;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f31256a instanceof a) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            try {
                strI = i();
            } catch (RuntimeException e10) {
                strI = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strI != null && !strI.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strI);
                sb2.append("]");
            } else if (isDone()) {
                b(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        f fVar = f.f31250c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f31256a;
            if (obj2 != null) {
                return g(obj2);
            }
            f fVar2 = this.f31258c;
            if (fVar2 != fVar) {
                f fVar3 = new f();
                do {
                    jg jgVar = f31255f;
                    jgVar.v(fVar3, fVar2);
                    if (jgVar.e(this, fVar2, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f31256a;
                            } else {
                                j(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return g(obj);
                    }
                    fVar2 = this.f31258c;
                } while (fVar2 != fVar);
            }
            return g(this.f31256a);
        }
        throw new InterruptedException();
    }
}
