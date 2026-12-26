package zg;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ug.g0;
import ug.g2;
import ug.j0;
import ug.r0;
import ug.y;
import x9.f2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends y implements j0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater C = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f37529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f37530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f37532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f37533f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public h(y yVar, int i4) {
        j0 j0Var = yVar instanceof j0 ? (j0) yVar : null;
        this.f37529b = j0Var == null ? g0.f33552a : j0Var;
        this.f37530c = yVar;
        this.f37531d = i4;
        this.f37532e = new k();
        this.f37533f = new Object();
    }

    @Override // ug.j0
    public final void I(long j, ug.m mVar) {
        this.f37529b.I(j, mVar);
    }

    @Override // ug.j0
    public final r0 Q(long j, g2 g2Var, ag.h hVar) {
        return this.f37529b.Q(j, g2Var, hVar);
    }

    @Override // ug.y
    public final void l0(ag.h hVar, Runnable runnable) {
        Runnable runnableP0;
        this.f37532e.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C;
        if (atomicIntegerFieldUpdater.get(this) >= this.f37531d || !q0() || (runnableP0 = p0()) == null) {
            return;
        }
        try {
            b.i(this.f37530c, this, new f2(10, this, runnableP0));
        } catch (Throwable th2) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // ug.y
    public final void m0(ag.h hVar, Runnable runnable) {
        Runnable runnableP0;
        this.f37532e.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C;
        if (atomicIntegerFieldUpdater.get(this) >= this.f37531d || !q0() || (runnableP0 = p0()) == null) {
            return;
        }
        try {
            this.f37530c.m0(this, new f2(10, this, runnableP0));
        } catch (Throwable th2) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // ug.y
    public final y o0(int i4) {
        b.a(1);
        return 1 >= this.f37531d ? this : super.o0(1);
    }

    public final Runnable p0() {
        while (true) {
            Runnable runnable = (Runnable) this.f37532e.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f37533f) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f37532e.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean q0() {
        synchronized (this.f37533f) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C;
            if (atomicIntegerFieldUpdater.get(this) >= this.f37531d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // ug.y
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f37530c);
        sb2.append(".limitedParallelism(");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f37531d, ')');
    }
}
