package ug;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y0 extends z0 implements j0 {
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f33622f = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater D = AtomicIntegerFieldUpdater.newUpdater(y0.class, "_isCompleted$volatile");

    public final void A0(long j, w0 w0Var) {
        int iC;
        Thread threadR0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
        w0 w0Var2 = null;
        if (D.get(this) == 1) {
            iC = 1;
        } else {
            x0 x0Var = (x0) atomicReferenceFieldUpdater.get(this);
            if (x0Var == null) {
                x0 x0Var2 = new x0();
                x0Var2.f33619c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, x0Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.m.c(obj);
                x0Var = (x0) obj;
            }
            iC = w0Var.c(j, x0Var, this);
        }
        if (iC != 0) {
            if (iC == 1) {
                v0(j, w0Var);
                return;
            } else {
                if (iC != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        x0 x0Var3 = (x0) atomicReferenceFieldUpdater.get(this);
        if (x0Var3 != null) {
            synchronized (x0Var3) {
                w0[] w0VarArr = x0Var3.f37559a;
                w0Var2 = w0VarArr != null ? w0VarArr[0] : null;
            }
        }
        if (w0Var2 != w0Var || Thread.currentThread() == (threadR0 = r0())) {
            return;
        }
        LockSupport.unpark(threadR0);
    }

    @Override // ug.j0
    public final void I(long j, m mVar) {
        long j10 = 0;
        if (j > 0) {
            j10 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j10 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            u0 u0Var = new u0(this, j10 + jNanoTime, mVar);
            A0(jNanoTime, u0Var);
            mVar.v(new j(u0Var, 2));
        }
    }

    public r0 Q(long j, g2 g2Var, ag.h hVar) {
        return g0.f33552a.Q(j, g2Var, hVar);
    }

    @Override // ug.y
    public final void l0(ag.h hVar, Runnable runnable) {
        w0(runnable);
    }

    @Override // ug.z0
    public void shutdown() {
        w0 w0VarB;
        d2.f33528a.set(null);
        D.set(this, 1);
        ea.r rVar = e0.f33533c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33622f;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, rVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof zg.m) {
                ((zg.m) obj).b();
                break;
            } else {
                if (obj == rVar) {
                    break;
                }
                zg.m mVar = new zg.m(8, true);
                mVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (t0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            x0 x0Var = (x0) C.get(this);
            if (x0Var == null) {
                return;
            }
            synchronized (x0Var) {
                w0VarB = zg.w.f37558b.get(x0Var) > 0 ? x0Var.b(0) : null;
            }
            if (w0VarB == null) {
                return;
            } else {
                v0(jNanoTime, w0VarB);
            }
        }
    }

    @Override // ug.z0
    public final long t0() {
        Runnable runnable;
        w0 w0Var;
        ea.r rVar = e0.f33533c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33622f;
        if (!u0()) {
            x0();
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != null) {
                    if (obj instanceof zg.m) {
                        zg.m mVar = (zg.m) obj;
                        Object objD = mVar.d();
                        if (objD != zg.m.f37542g) {
                            runnable = (Runnable) objD;
                            break;
                        }
                        zg.m mVarC = mVar.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (obj != rVar) {
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                                runnable = (Runnable) obj;
                                break loop0;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == obj);
                    }
                }
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            wf.k kVar = this.f33628d;
            if (((kVar == null || kVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof zg.m) {
                        long j = zg.m.f37541f.get((zg.m) obj2);
                        if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == rVar) {
                        return Long.MAX_VALUE;
                    }
                }
                x0 x0Var = (x0) C.get(this);
                if (x0Var != null) {
                    synchronized (x0Var) {
                        w0[] w0VarArr = x0Var.f37559a;
                        w0Var = w0VarArr != null ? w0VarArr[0] : null;
                    }
                    if (w0Var != null) {
                        long jNanoTime = w0Var.f33615a - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void w0(Runnable runnable) {
        x0();
        if (!y0(runnable)) {
            f0.E.w0(runnable);
            return;
        }
        Thread threadR0 = r0();
        if (Thread.currentThread() != threadR0) {
            LockSupport.unpark(threadR0);
        }
    }

    public final void x0() {
        w0 w0VarB;
        x0 x0Var = (x0) C.get(this);
        if (x0Var == null || zg.w.f37558b.get(x0Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (x0Var) {
                try {
                    w0[] w0VarArr = x0Var.f37559a;
                    w0VarB = null;
                    w0 w0Var = w0VarArr != null ? w0VarArr[0] : null;
                    if (w0Var != null) {
                        w0VarB = ((jNanoTime - w0Var.f33615a) > 0L ? 1 : ((jNanoTime - w0Var.f33615a) == 0L ? 0 : -1)) >= 0 ? y0(w0Var) : false ? x0Var.b(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (w0VarB != null);
    }

    public final boolean y0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33622f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (D.get(this) == 1) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof zg.m)) {
                if (obj == e0.f33533c) {
                    return false;
                }
                zg.m mVar = new zg.m(8, true);
                mVar.a((Runnable) obj);
                mVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            zg.m mVar2 = (zg.m) obj;
            int iA = mVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                zg.m mVarC = mVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    public final boolean z0() {
        Object obj;
        long j;
        wf.k kVar = this.f33628d;
        if (kVar != null ? kVar.isEmpty() : true) {
            x0 x0Var = (x0) C.get(this);
            if (x0Var == null) {
                obj = f33622f.get(this);
                if (obj != null) {
                    if (obj instanceof zg.m) {
                        j = zg.m.f37541f.get((zg.m) obj);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == e0.f33533c) {
                    }
                }
                return true;
            }
            if (zg.w.f37558b.get(x0Var) == 0) {
                obj = f33622f.get(this);
                if (obj != null) {
                    if (obj instanceof zg.m) {
                        j = zg.m.f37541f.get((zg.m) obj);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == e0.f33533c) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
