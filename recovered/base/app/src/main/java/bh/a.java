package bh;

import ea.r;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater E = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");
    public boolean C;
    public final /* synthetic */ c D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f2850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f2851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f2852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2855f;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a(c cVar, int i4) {
        this.D = cVar;
        setDaemon(true);
        setContextClassLoader(c.class.getClassLoader());
        this.f2850a = new m();
        this.f2851b = new c0();
        this.f2852c = b.f2859d;
        this.nextParkedWorker = c.G;
        int iNanoTime = (int) System.nanoTime();
        this.f2855f = iNanoTime == 0 ? 42 : iNanoTime;
        f(i4);
    }

    public final i a(boolean z2) {
        i iVarE;
        i iVarE2;
        long j;
        b bVar = this.f2852c;
        b bVar2 = b.f2856a;
        c cVar = this.D;
        i iVar = null;
        m mVar = this.f2850a;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.E;
            do {
                j = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f2883b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 == null || !iVar2.f2874b) {
                            int i4 = m.f2885d.get(mVar);
                            int i10 = m.f2884c.get(mVar);
                            while (i4 != i10 && m.f2886e.get(mVar) != 0) {
                                i10--;
                                i iVarC = mVar.c(i10, true);
                                if (iVarC != null) {
                                    iVar = iVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                                iVar = iVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == iVar2);
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar.f2867f.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.E.compareAndSet(cVar, j, j - 4398046511104L));
            this.f2852c = b.f2856a;
        }
        if (z2) {
            boolean z8 = d(cVar.f2862a * 2) == 0;
            if (z8 && (iVarE2 = e()) != null) {
                return iVarE2;
            }
            mVar.getClass();
            i iVarB = (i) m.f2883b.getAndSet(mVar, null);
            if (iVarB == null) {
                iVarB = mVar.b();
            }
            if (iVarB != null) {
                return iVarB;
            }
            if (!z8 && (iVarE = e()) != null) {
                return iVarE;
            }
        } else {
            i iVarE3 = e();
            if (iVarE3 != null) {
                return iVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i4) {
        int i10 = this.f2855f;
        int i11 = i10 ^ (i10 << 13);
        int i12 = i11 ^ (i11 >> 17);
        int i13 = i12 ^ (i12 << 5);
        this.f2855f = i13;
        int i14 = i4 - 1;
        return (i14 & i4) == 0 ? i13 & i14 : (i13 & Integer.MAX_VALUE) % i4;
    }

    public final i e() {
        int iD = d(2);
        c cVar = this.D;
        if (iD == 0) {
            i iVar = (i) cVar.f2866e.d();
            return iVar != null ? iVar : (i) cVar.f2867f.d();
        }
        i iVar2 = (i) cVar.f2867f.d();
        return iVar2 != null ? iVar2 : (i) cVar.f2866e.d();
    }

    public final void f(int i4) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.D.f2865d);
        sb2.append("-worker-");
        sb2.append(i4 == 0 ? "TERMINATED" : String.valueOf(i4));
        setName(sb2.toString());
        this.indexInArray = i4;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        b bVar2 = this.f2852c;
        boolean z2 = bVar2 == b.f2856a;
        if (z2) {
            c.E.addAndGet(this.D, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f2852c = bVar;
        }
        return z2;
    }

    public final i i(int i4) {
        long j;
        i iVarC;
        long j10;
        long j11;
        i iVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.E;
        c cVar = this.D;
        int i10 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        i iVar2 = null;
        if (i10 < 2) {
            return null;
        }
        int iD = d(i10);
        int i11 = 0;
        long jMin = Long.MAX_VALUE;
        while (i11 < i10) {
            iD++;
            if (iD > i10) {
                iD = 1;
            }
            a aVar = (a) cVar.C.b(iD);
            if (aVar != null && aVar != this) {
                m mVar = aVar.f2850a;
                if (i4 != 3) {
                    mVar.getClass();
                    int i12 = m.f2885d.get(mVar);
                    int i13 = m.f2884c.get(mVar);
                    boolean z2 = i4 == 1;
                    while (true) {
                        if (i12 != i13) {
                            j = 0;
                            if (!z2 || m.f2886e.get(mVar) != 0) {
                                int i14 = i12 + 1;
                                iVarC = mVar.c(i12, z2);
                                if (iVarC != null) {
                                    break;
                                }
                                i12 = i14;
                            }
                        } else {
                            j = 0;
                        }
                        iVarC = iVar2;
                        break;
                    }
                } else {
                    iVarC = mVar.b();
                    j = 0;
                }
                c0 c0Var = this.f2851b;
                if (iVarC == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f2883b;
                        i iVar3 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar3 == null) {
                            j10 = -1;
                        } else {
                            j10 = -1;
                            if (((iVar3.f2874b ? 1 : 2) & i4) != 0) {
                                k.f2881f.getClass();
                                m mVar2 = mVar;
                                long jNanoTime = System.nanoTime() - iVar3.f2873a;
                                long j12 = k.f2877b;
                                if (jNanoTime < j12) {
                                    j11 = j12 - jNanoTime;
                                    iVar = null;
                                    break;
                                }
                                do {
                                    iVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(mVar2, iVar3, null)) {
                                        c0Var.f26126a = iVar3;
                                        j11 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(mVar2) == iVar3);
                                mVar = mVar2;
                                iVar2 = null;
                            }
                        }
                        j11 = -2;
                        iVar = iVar2;
                        break;
                    }
                } else {
                    c0Var.f26126a = iVarC;
                    iVar = iVar2;
                    j11 = -1;
                    j10 = -1;
                }
                if (j11 == j10) {
                    i iVar4 = (i) c0Var.f26126a;
                    c0Var.f26126a = iVar;
                    return iVar4;
                }
                if (j11 > j) {
                    jMin = Math.min(jMin, j11);
                }
            }
            i11++;
            iVar2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f2854e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                if (c.F.get(this.D) != 1) {
                    b bVar = this.f2852c;
                    b bVar2 = b.f2860e;
                    if (bVar == bVar2) {
                        break loop0;
                    }
                    i iVarA = a(this.C);
                    if (iVarA != null) {
                        this.f2854e = 0L;
                        c cVar = this.D;
                        this.f2853d = 0L;
                        if (this.f2852c == b.f2858c) {
                            this.f2852c = b.f2857b;
                        }
                        if (!iVarA.f2874b) {
                            try {
                                iVarA.run();
                                break;
                            } catch (Throwable th2) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                                break;
                            }
                        }
                        if (h(b.f2857b) && !cVar.m0() && !cVar.l0(c.E.get(cVar))) {
                            cVar.m0();
                        }
                        try {
                            iVarA.run();
                        } catch (Throwable th3) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th3);
                        }
                        c.E.addAndGet(cVar, -2097152L);
                        if (this.f2852c == bVar2) {
                            break;
                        }
                        this.f2852c = b.f2859d;
                        break;
                    }
                    this.C = false;
                    if (this.f2854e == 0) {
                        Object obj = this.nextParkedWorker;
                        r rVar = c.G;
                        if (obj != rVar) {
                            E.set(this, -1);
                            while (this.nextParkedWorker != c.G) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = E;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                c cVar2 = this.D;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.F;
                                if (atomicIntegerFieldUpdater2.get(cVar2) == 1) {
                                    break;
                                }
                                b bVar3 = this.f2852c;
                                b bVar4 = b.f2860e;
                                if (bVar3 == bVar4) {
                                    break;
                                }
                                h(b.f2858c);
                                Thread.interrupted();
                                if (this.f2853d == 0) {
                                    j = 2097151;
                                    this.f2853d = System.nanoTime() + this.D.f2864c;
                                } else {
                                    j = 2097151;
                                }
                                LockSupport.parkNanos(this.D.f2864c);
                                if (System.nanoTime() - this.f2853d >= 0) {
                                    this.f2853d = 0L;
                                    c cVar3 = this.D;
                                    synchronized (cVar3.C) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(cVar3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c.E;
                                                if (((int) (atomicLongFieldUpdater.get(cVar3) & j)) > cVar3.f2862a) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i4 = this.indexInArray;
                                                        f(0);
                                                        cVar3.X(this, i4, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar3) & j);
                                                        if (andDecrement != i4) {
                                                            Object objB = cVar3.C.b(andDecrement);
                                                            kotlin.jvm.internal.m.c(objB);
                                                            a aVar = (a) objB;
                                                            cVar3.C.c(i4, aVar);
                                                            aVar.f(i4);
                                                            cVar3.X(aVar, andDecrement, i4);
                                                        }
                                                        cVar3.C.c(andDecrement, null);
                                                        this.f2852c = bVar4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                }
                            }
                        } else {
                            c cVar4 = this.D;
                            if (this.nextParkedWorker == rVar) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.D;
                                while (true) {
                                    long j10 = atomicLongFieldUpdater2.get(cVar4);
                                    int i10 = this.indexInArray;
                                    this.nextParkedWorker = cVar4.C.b((int) (j10 & 2097151));
                                    c cVar5 = cVar4;
                                    if (c.D.compareAndSet(cVar5, j10, ((j10 + 2097152) & (-2097152)) | ((long) i10))) {
                                        break;
                                    } else {
                                        cVar4 = cVar5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            h(b.f2858c);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f2854e);
                            this.f2854e = 0L;
                            break;
                        }
                        z2 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(b.f2860e);
    }
}
