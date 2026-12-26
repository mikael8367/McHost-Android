package pa;

import cf.th;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends r0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29893c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f29894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f29895e;

    public y0(z0 z0Var, Callable callable) {
        this.f29894d = z0Var;
        callable.getClass();
        this.f29895e = callable;
    }

    @Override // pa.r0
    public final void a(Throwable th2) {
        switch (this.f29893c) {
            case 0:
                this.f29894d.o(th2);
                break;
            default:
                this.f29894d.o(th2);
                break;
        }
    }

    @Override // pa.r0
    public final void b(Object obj) {
        switch (this.f29893c) {
            case 0:
                this.f29894d.p((ListenableFuture) obj);
                break;
            default:
                this.f29894d.n(obj);
                break;
        }
    }

    @Override // pa.r0
    public final boolean d() {
        switch (this.f29893c) {
            case 0:
                break;
        }
        return this.f29894d.isDone();
    }

    @Override // pa.r0
    public final Object e() {
        switch (this.f29893c) {
            case 0:
                y yVar = (y) this.f29895e;
                ListenableFuture listenableFutureCall = yVar.call();
                th.l(listenableFutureCall, yVar, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s");
                return listenableFutureCall;
            default:
                return ((Callable) this.f29895e).call();
        }
    }

    @Override // pa.r0
    public final String f() {
        switch (this.f29893c) {
            case 0:
                return ((y) this.f29895e).toString();
            default:
                return ((Callable) this.f29895e).toString();
        }
    }

    public y0(z0 z0Var, y yVar) {
        this.f29894d = z0Var;
        this.f29895e = yVar;
    }
}
