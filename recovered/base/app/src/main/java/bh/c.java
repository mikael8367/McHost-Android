package bh;

import ea.r;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import s.f0;
import ug.e0;
import zg.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater D = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater E = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater F = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");
    public static final r G = new r("NOT_IN_STACK", 4);
    public final p C;
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2864c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f2866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f2867f;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public c(int i4, int i10, long j, String str) {
        this.f2862a = i4;
        this.f2863b = i10;
        this.f2864c = j;
        this.f2865d = str;
        if (i4 < 1) {
            throw new IllegalArgumentException(f0.n("Core pool size ", i4, " should be at least 1").toString());
        }
        if (i10 < i4) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("Max pool size ", i10, i4, " should be greater than or equals to core pool size ").toString());
        }
        if (i10 > 2097150) {
            throw new IllegalArgumentException(f0.n("Max pool size ", i10, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.f2866e = new f();
        this.f2867f = new f();
        this.C = new p((i4 + 1) * 2);
        this.controlState$volatile = ((long) i4) << 42;
    }

    public static /* synthetic */ void Q(c cVar, Runnable runnable, int i4) {
        cVar.I(runnable, false, (i4 & 4) == 0);
    }

    public final void I(Runnable runnable, boolean z2, boolean z8) {
        i jVar;
        b bVar;
        k.f2881f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.f2873a = jNanoTime;
            jVar.f2874b = z2;
        } else {
            jVar = new j(runnable, jNanoTime, z2);
        }
        boolean z10 = jVar.f2874b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = E;
        long jAddAndGet = z10 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !kotlin.jvm.internal.m.a(aVar.D, this)) {
            aVar = null;
        }
        if (aVar != null && (bVar = aVar.f2852c) != b.f2860e && (jVar.f2874b || bVar != b.f2857b)) {
            aVar.C = true;
            m mVar = aVar.f2850a;
            if (z8) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.f2883b.getAndSet(mVar, jVar);
                jVar = iVar == null ? null : mVar.a(iVar);
            }
        }
        if (jVar != null) {
            if (!(jVar.f2874b ? this.f2867f.a(jVar) : this.f2866e.a(jVar))) {
                throw new RejectedExecutionException(l.c.n(new StringBuilder(), this.f2865d, " was terminated"));
            }
        }
        if (z10) {
            if (m0() || l0(jAddAndGet)) {
                return;
            }
            m0();
            return;
        }
        if (m0() || l0(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m0();
    }

    public final void X(a aVar, int i4, int i10) {
        while (true) {
            long j = D.get(this);
            int i11 = (int) (2097151 & j);
            long j10 = (2097152 + j) & (-2097152);
            if (i11 == i4) {
                if (i10 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == G) {
                            i11 = -1;
                            break;
                        }
                        if (objC == null) {
                            i11 = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        int iB = aVar2.b();
                        if (iB != 0) {
                            i11 = iB;
                            break;
                        }
                        objC = aVar2.c();
                    }
                } else {
                    i11 = i10;
                }
            }
            if (i11 >= 0) {
                if (D.compareAndSet(this, j, ((long) i11) | j10)) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i4;
        i iVarA;
        if (F.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
            if (aVar == null || !kotlin.jvm.internal.m.a(aVar.D, this)) {
                aVar = null;
            }
            synchronized (this.C) {
                i4 = (int) (E.get(this) & 2097151);
            }
            if (1 <= i4) {
                int i10 = 1;
                while (true) {
                    Object objB = this.C.b(i10);
                    kotlin.jvm.internal.m.c(objB);
                    a aVar2 = (a) objB;
                    if (aVar2 != aVar) {
                        while (aVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(10000L);
                        }
                        m mVar = aVar2.f2850a;
                        f fVar = this.f2867f;
                        mVar.getClass();
                        i iVar = (i) m.f2883b.getAndSet(mVar, null);
                        if (iVar != null) {
                            fVar.a(iVar);
                        }
                        while (true) {
                            i iVarB = mVar.b();
                            if (iVarB == null) {
                                break;
                            } else {
                                fVar.a(iVarB);
                            }
                        }
                    }
                    if (i10 == i4) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f2867f.b();
            this.f2866e.b();
            while (true) {
                if (aVar != null) {
                    iVarA = aVar.a(true);
                    if (iVarA == null) {
                        iVarA = (i) this.f2866e.d();
                        if (iVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    iVarA = (i) this.f2866e.d();
                    if (iVarA == null && (iVarA = (i) this.f2867f.d()) == null) {
                        break;
                    }
                }
                try {
                    iVarA.run();
                } catch (Throwable th2) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                }
            }
            if (aVar != null) {
                aVar.h(b.f2860e);
            }
            D.set(this, 0L);
            E.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Q(this, runnable, 6);
    }

    public final int k() {
        synchronized (this.C) {
            try {
                if (F.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = E;
                long j = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j & 2097151);
                int i10 = i4 - ((int) ((j & 4398044413952L) >> 21));
                if (i10 < 0) {
                    i10 = 0;
                }
                if (i10 >= this.f2862a) {
                    return 0;
                }
                if (i4 >= this.f2863b) {
                    return 0;
                }
                int i11 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.C.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                a aVar = new a(this, i11);
                this.C.c(i11, aVar);
                if (i11 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = i10 + 1;
                aVar.start();
                return i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean l0(long j) {
        int i4 = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i4 < 0) {
            i4 = 0;
        }
        int i10 = this.f2862a;
        if (i4 < i10) {
            int iK = k();
            if (iK == 1 && i10 > 1) {
                k();
            }
            if (iK > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean m0() {
        r rVar;
        int iB;
        while (true) {
            long j = D.get(this);
            a aVar = (a) this.C.b((int) (2097151 & j));
            if (aVar == null) {
                aVar = null;
            } else {
                long j10 = (2097152 + j) & (-2097152);
                Object objC = aVar.c();
                while (true) {
                    rVar = G;
                    if (objC == rVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar2 = (a) objC;
                    iB = aVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar2.c();
                }
                if (iB >= 0) {
                    if (D.compareAndSet(this, j, ((long) iB) | j10)) {
                        aVar.g(rVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.E.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        p pVar = this.C;
        int iA = pVar.a();
        int i4 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 1; i14 < iA; i14++) {
            a aVar = (a) pVar.b(i14);
            if (aVar != null) {
                m mVar = aVar.f2850a;
                mVar.getClass();
                int i15 = m.f2883b.get(mVar) != null ? (m.f2884c.get(mVar) - m.f2885d.get(mVar)) + 1 : m.f2884c.get(mVar) - m.f2885d.get(mVar);
                int iOrdinal = aVar.f2852c.ordinal();
                if (iOrdinal == 0) {
                    i4++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i15);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 1) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i15);
                    sb3.append('b');
                    arrayList.add(sb3.toString());
                } else if (iOrdinal == 2) {
                    i11++;
                } else if (iOrdinal == 3) {
                    i12++;
                    if (i15 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i15);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new bb.m(false);
                    }
                    i13++;
                }
            }
        }
        long j = E.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f2865d);
        sb5.append('@');
        sb5.append(e0.t(this));
        sb5.append("[Pool Size {core = ");
        int i16 = this.f2862a;
        sb5.append(i16);
        sb5.append(", max = ");
        sb5.append(this.f2863b);
        sb5.append("}, Worker States {CPU = ");
        sb5.append(i4);
        sb5.append(", blocking = ");
        sb5.append(i10);
        sb5.append(", parked = ");
        sb5.append(i11);
        sb5.append(", dormant = ");
        sb5.append(i12);
        sb5.append(", terminated = ");
        sb5.append(i13);
        sb5.append("}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f2866e.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f2867f.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i16 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
