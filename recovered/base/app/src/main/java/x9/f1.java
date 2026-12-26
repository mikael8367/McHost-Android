package x9;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f35523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(h1 h1Var, Runnable runnable, boolean z2, String str) {
        super(runnable, null);
        this.f35523d = h1Var;
        long andIncrement = h1.G.getAndIncrement();
        this.f35520a = andIncrement;
        this.f35522c = str;
        this.f35521b = z2;
        if (andIncrement == Long.MAX_VALUE) {
            t0 t0Var = ((j1) h1Var.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        f1 f1Var = (f1) obj;
        boolean z2 = f1Var.f35521b;
        boolean z8 = this.f35521b;
        if (z8 != z2) {
            return !z8 ? 1 : -1;
        }
        long j = f1Var.f35520a;
        long j10 = this.f35520a;
        if (j10 < j) {
            return -1;
        }
        if (j10 > j) {
            return 1;
        }
        t0 t0Var = ((j1) this.f35523d.f20791a).f35599f;
        j1.l(t0Var);
        t0Var.C.f(Long.valueOf(j10), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        t0 t0Var = ((j1) this.f35523d.f20791a).f35599f;
        j1.l(t0Var);
        t0Var.f35750f.f(th2, this.f35522c);
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(h1 h1Var, Callable callable, boolean z2) {
        super(callable);
        this.f35523d = h1Var;
        long andIncrement = h1.G.getAndIncrement();
        this.f35520a = andIncrement;
        this.f35522c = "Task exception on worker thread";
        this.f35521b = z2;
        if (andIncrement == Long.MAX_VALUE) {
            t0 t0Var = ((j1) h1Var.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Tasks index overflow");
        }
    }
}
