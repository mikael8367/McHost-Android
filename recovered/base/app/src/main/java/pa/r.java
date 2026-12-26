package pa;

import cf.th;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.Objects;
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
public abstract class r extends qa.a implements ListenableFuture {
    public static final Object C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f29875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f29876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final cf.v f29877f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f29878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile f f29879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile q f29880c;

    static {
        boolean z2;
        Throwable th2;
        cf.v iVar;
        try {
            z2 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z2 = false;
        }
        f29875d = z2;
        f29876e = Logger.getLogger(r.class.getName());
        Throwable th3 = null;
        try {
            iVar = new p();
            th2 = null;
        } catch (Throwable th4) {
            th2 = th4;
            try {
                iVar = new g(AtomicReferenceFieldUpdater.newUpdater(q.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(q.class, q.class, "b"), AtomicReferenceFieldUpdater.newUpdater(r.class, q.class, "c"), AtomicReferenceFieldUpdater.newUpdater(r.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "a"));
            } catch (Throwable th5) {
                th3 = th5;
                iVar = new i();
            }
        }
        f29877f = iVar;
        if (th3 != null) {
            Logger logger = f29876e;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", th2);
            logger.log(level, "SafeAtomicHelper is broken!", th3);
        }
        C = new Object();
    }

    public static void g(r rVar) {
        f fVar = null;
        while (true) {
            for (q qVarA = f29877f.A(rVar); qVarA != null; qVarA = qVarA.f29873b) {
                Thread thread = qVarA.f29872a;
                if (thread != null) {
                    qVarA.f29872a = null;
                    LockSupport.unpark(thread);
                }
            }
            rVar.d();
            f fVar2 = fVar;
            f fVarZ = f29877f.z(rVar);
            f fVar3 = fVar2;
            while (fVarZ != null) {
                f fVar4 = fVarZ.f29843c;
                fVarZ.f29843c = fVar3;
                fVar3 = fVarZ;
                fVarZ = fVar4;
            }
            while (fVar3 != null) {
                fVar = fVar3.f29843c;
                Runnable runnable = fVar3.f29841a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof h) {
                    h hVar = (h) runnable;
                    rVar = hVar.f29858a;
                    if (rVar.f29878a == hVar) {
                        if (f29877f.g(rVar, hVar, j(hVar.f29859b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = fVar3.f29842b;
                    Objects.requireNonNull(executor);
                    h(runnable, executor);
                }
                fVar3 = fVar;
            }
            return;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 57);
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            f29876e.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    public static Object i(Object obj) throws ExecutionException {
        if (obj instanceof d) {
            Throwable th2 = ((d) obj).f29829b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof e) {
            throw new ExecutionException(((e) obj).f29833a);
        }
        if (obj == C) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object j(ListenableFuture listenableFuture) {
        Object obj;
        Throwable thB;
        if (listenableFuture instanceof j) {
            Object dVar = ((r) listenableFuture).f29878a;
            if (dVar instanceof d) {
                d dVar2 = (d) dVar;
                if (dVar2.f29828a) {
                    dVar = dVar2.f29829b != null ? new d(dVar2.f29829b, false) : d.f29827d;
                }
            }
            Objects.requireNonNull(dVar);
            return dVar;
        }
        if ((listenableFuture instanceof qa.a) && (thB = ((qa.a) listenableFuture).b()) != null) {
            return new e(thB);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        boolean z2 = true;
        if ((!f29875d) && zIsCancelled) {
            d dVar3 = d.f29827d;
            Objects.requireNonNull(dVar3);
            return dVar3;
        }
        boolean z8 = false;
        while (true) {
            try {
                try {
                    obj = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    z8 = z2;
                } catch (Throwable th2) {
                    if (z8) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (CancellationException e10) {
                if (zIsCancelled) {
                    return new d(e10, false);
                }
                String strValueOf = String.valueOf(listenableFuture);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 77);
                sb2.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
                sb2.append(strValueOf);
                return new e(new IllegalArgumentException(sb2.toString(), e10));
            } catch (ExecutionException e11) {
                if (!zIsCancelled) {
                    return new e(e11.getCause());
                }
                String strValueOf2 = String.valueOf(listenableFuture);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 84);
                sb3.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
                sb3.append(strValueOf2);
                return new d(new IllegalArgumentException(sb3.toString(), e11), false);
            } catch (Throwable th3) {
                return new e(th3);
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? C : obj;
        }
        String strValueOf3 = String.valueOf(listenableFuture);
        StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 84);
        sb4.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
        sb4.append(strValueOf3);
        return new d(new IllegalArgumentException(sb4.toString()), false);
    }

    public void a(Runnable runnable, Executor executor) {
        f fVar;
        f fVar2 = f.f29840d;
        th.m(executor, "Executor was null.");
        if (!isDone() && (fVar = this.f29879b) != fVar2) {
            f fVar3 = new f(runnable, executor);
            do {
                fVar3.f29843c = fVar;
                if (f29877f.f(this, fVar, fVar3)) {
                    return;
                } else {
                    fVar = this.f29879b;
                }
            } while (fVar != fVar2);
        }
        h(runnable, executor);
    }

    @Override // qa.a
    public final Throwable b() {
        if (!(this instanceof j)) {
            return null;
        }
        Object obj = this.f29878a;
        if (obj instanceof e) {
            return ((e) obj).f29833a;
        }
        return null;
    }

    public final void c(StringBuilder sb2) {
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
        f(sb2, obj);
        sb2.append("]");
    }

    public boolean cancel(boolean z2) {
        d dVar;
        Object obj = this.f29878a;
        if (!(obj == null) && !(obj instanceof h)) {
            return false;
        }
        if (f29875d) {
            dVar = new d(new CancellationException("Future.cancel() was called."), z2);
        } else {
            dVar = z2 ? d.f29826c : d.f29827d;
            Objects.requireNonNull(dVar);
        }
        r rVar = this;
        boolean z8 = false;
        while (true) {
            if (f29877f.g(rVar, obj, dVar)) {
                if (z2) {
                    rVar.k();
                }
                g(rVar);
                if (obj instanceof h) {
                    ListenableFuture listenableFuture = ((h) obj).f29859b;
                    if (listenableFuture instanceof j) {
                        rVar = (r) listenableFuture;
                        obj = rVar.f29878a;
                        if ((obj == null) | (obj instanceof h)) {
                            z8 = true;
                        }
                    } else {
                        listenableFuture.cancel(z2);
                    }
                }
                return true;
            }
            obj = rVar.f29878a;
            if (!(obj instanceof h)) {
                return z8;
            }
        }
    }

    public final void f(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z2;
        long j10;
        q qVar = q.f29871c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f29878a;
        if ((obj != null) && (!(obj instanceof h))) {
            return i(obj);
        }
        long j11 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            q qVar2 = this.f29880c;
            if (qVar2 != qVar) {
                q qVar3 = new q();
                z2 = true;
                while (true) {
                    cf.v vVar = f29877f;
                    vVar.K(qVar3, qVar2);
                    if (vVar.h(this, qVar2, qVar3)) {
                        j10 = j11;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m(qVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f29878a;
                            if ((obj2 != null) && (!(obj2 instanceof h))) {
                                return i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m(qVar3);
                        break;
                    }
                    long j12 = j11;
                    qVar2 = this.f29880c;
                    if (qVar2 != qVar) {
                        j11 = j12;
                    }
                }
            }
            Object obj3 = this.f29878a;
            Objects.requireNonNull(obj3);
            return i(obj3);
        }
        z2 = true;
        j10 = 0;
        while (nanos > j10) {
            Object obj4 = this.f29878a;
            if ((obj4 != null ? z2 : false) && (!(obj4 instanceof h))) {
                return i(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb2 = new StringBuilder(s.f0.h(28, lowerCase2));
        sb2.append("Waited ");
        sb2.append(j);
        sb2.append(" ");
        sb2.append(lowerCase2);
        String string3 = sb2.toString();
        if (nanos + 1000 < j10) {
            String strConcat = String.valueOf(string3).concat(" (plus ");
            long j13 = -nanos;
            long jConvert = timeUnit.convert(j13, TimeUnit.NANOSECONDS);
            long nanos2 = j13 - timeUnit.toNanos(jConvert);
            boolean z8 = (jConvert == j10 || nanos2 > 1000) ? z2 : false;
            if (jConvert > j10) {
                String strValueOf = String.valueOf(strConcat);
                StringBuilder sb3 = new StringBuilder(s.f0.h(strValueOf.length() + 21, lowerCase));
                sb3.append(strValueOf);
                sb3.append(jConvert);
                sb3.append(" ");
                sb3.append(lowerCase);
                String string4 = sb3.toString();
                if (z8) {
                    string4 = String.valueOf(string4).concat(",");
                }
                strConcat = String.valueOf(string4).concat(" ");
            }
            if (z8) {
                String strValueOf2 = String.valueOf(strConcat);
                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 33);
                sb4.append(strValueOf2);
                sb4.append(nanos2);
                sb4.append(" nanoseconds ");
                strConcat = sb4.toString();
            }
            string3 = String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(String.valueOf(string3).concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(a4.a.h(string3, " for ", s.f0.h(s.f0.h(5, string3), string), string));
    }

    public boolean isCancelled() {
        return this.f29878a instanceof d;
    }

    public boolean isDone() {
        Object obj = this.f29878a;
        return (!(obj instanceof h)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String l() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    public final void m(q qVar) {
        qVar.f29872a = null;
        while (true) {
            q qVar2 = this.f29880c;
            if (qVar2 == q.f29871c) {
                return;
            }
            q qVar3 = null;
            while (qVar2 != null) {
                q qVar4 = qVar2.f29873b;
                if (qVar2.f29872a != null) {
                    qVar3 = qVar2;
                } else if (qVar3 != null) {
                    qVar3.f29873b = qVar4;
                    if (qVar3.f29872a == null) {
                    }
                } else if (!f29877f.h(this, qVar2, qVar4)) {
                }
                qVar2 = qVar4;
            }
            return;
        }
    }

    public boolean n(Object obj) {
        if (obj == null) {
            obj = C;
        }
        if (!f29877f.g(this, null, obj)) {
            return false;
        }
        g(this);
        return true;
    }

    public boolean o(Throwable th2) {
        th2.getClass();
        if (!f29877f.g(this, null, new e(th2))) {
            return false;
        }
        g(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public boolean p(ListenableFuture listenableFuture) {
        e eVar;
        listenableFuture.getClass();
        Object obj = this.f29878a;
        if (obj != null) {
            if (obj instanceof d) {
                listenableFuture.cancel(((d) obj).f29828a);
            }
        } else if (listenableFuture.isDone()) {
            if (f29877f.g(this, null, j(listenableFuture))) {
                g(this);
                return true;
            }
        } else {
            h hVar = new h(this, listenableFuture);
            if (f29877f.g(this, null, hVar)) {
                try {
                    listenableFuture.a(hVar, d0.f29830a);
                    return true;
                } catch (Throwable th2) {
                    try {
                        eVar = new e(th2);
                    } catch (Throwable unused) {
                        eVar = e.f29832b;
                    }
                    f29877f.g(this, hVar, eVar);
                    return true;
                }
            }
            obj = this.f29878a;
            if (obj instanceof d) {
                listenableFuture.cancel(((d) obj).f29828a);
            }
        }
        return false;
    }

    public final boolean q() {
        Object obj = this.f29878a;
        return (obj instanceof d) && ((d) obj).f29828a;
    }

    public String toString() {
        String string;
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
            c(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f29878a;
            if (obj instanceof h) {
                sb2.append(", setFuture=[");
                ListenableFuture listenableFuture = ((h) obj).f29859b;
                try {
                    if (listenableFuture == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(listenableFuture);
                    }
                } catch (RuntimeException e10) {
                    e = e10;
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e.getClass());
                } catch (StackOverflowError e11) {
                    e = e11;
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(e.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    string = l();
                    if (ka.g.a(string)) {
                        string = null;
                    }
                } catch (RuntimeException | StackOverflowError e12) {
                    String strValueOf = String.valueOf(e12.getClass());
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 38);
                    sb3.append("Exception thrown from implementation: ");
                    sb3.append(strValueOf);
                    string = sb3.toString();
                }
                if (string != null) {
                    sb2.append(", info=[");
                    sb2.append(string);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                c(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void d() {
    }

    public void k() {
    }

    public Object get() throws InterruptedException {
        Object obj;
        q qVar = q.f29871c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f29878a;
            if ((obj2 != null) & (!(obj2 instanceof h))) {
                return i(obj2);
            }
            q qVar2 = this.f29880c;
            if (qVar2 != qVar) {
                q qVar3 = new q();
                do {
                    cf.v vVar = f29877f;
                    vVar.K(qVar3, qVar2);
                    if (vVar.h(this, qVar2, qVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f29878a;
                            } else {
                                m(qVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof h))));
                        return i(obj);
                    }
                    qVar2 = this.f29880c;
                } while (qVar2 != qVar);
            }
            Object obj3 = this.f29878a;
            Objects.requireNonNull(obj3);
            return i(obj3);
        }
        throw new InterruptedException();
    }
}
