package pa;

import com.google.android.gms.internal.measurement.d6;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends r0 {
    public final Object C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f29822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f29823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f29825f;

    public b0(c0 c0Var, Executor executor) {
        this.f29823d = c0Var;
        executor.getClass();
        this.f29822c = executor;
    }

    @Override // pa.r0
    public final void a(Throwable th2) {
        c0 c0Var = this.f29823d;
        c0Var.J = null;
        if (th2 instanceof ExecutionException) {
            c0Var.o(((ExecutionException) th2).getCause());
        } else if (th2 instanceof CancellationException) {
            c0Var.cancel(false);
        } else {
            c0Var.o(th2);
        }
    }

    @Override // pa.r0
    public final void b(Object obj) {
        this.f29823d.J = null;
        switch (this.f29824e) {
            case 0:
                this.f29825f.p((ListenableFuture) obj);
                break;
            default:
                this.f29825f.n(obj);
                break;
        }
    }

    @Override // pa.r0
    public final boolean d() {
        return this.f29823d.isDone();
    }

    @Override // pa.r0
    public final Object e() {
        switch (this.f29824e) {
            case 0:
                return ((d6) this.C).call();
            default:
                return ((Callable) this.C).call();
        }
    }

    @Override // pa.r0
    public final String f() {
        switch (this.f29824e) {
            case 0:
                return ((d6) this.C).toString();
            default:
                return ((Callable) this.C).toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, d6 d6Var, Executor executor) {
        this(c0Var, executor);
        this.f29824e = 0;
        this.f29825f = c0Var;
        this.C = d6Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, Callable callable) {
        this(c0Var, d0.f29830a);
        this.f29824e = 1;
        this.f29825f = c0Var;
        this.C = callable;
    }
}
