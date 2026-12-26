package pa;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends i0 {
    public final ListenableFuture E;

    public j0(ListenableFuture listenableFuture) {
        this.E = listenableFuture;
    }

    @Override // pa.r, com.google.common.util.concurrent.ListenableFuture
    public final void a(Runnable runnable, Executor executor) {
        this.E.a(runnable, executor);
    }

    @Override // pa.r, java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        return this.E.cancel(z2);
    }

    @Override // pa.r, java.util.concurrent.Future
    public final Object get() {
        return this.E.get();
    }

    @Override // pa.r, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.E.isCancelled();
    }

    @Override // pa.r, java.util.concurrent.Future
    public final boolean isDone() {
        return this.E.isDone();
    }

    @Override // pa.r
    public final String toString() {
        return this.E.toString();
    }

    @Override // pa.r, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.E.get(j, timeUnit);
    }
}
