package r2;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements ListenableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f31263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f31264b = new j(this);

    public k(h hVar) {
        this.f31263a = new WeakReference(hVar);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void a(Runnable runnable, Executor executor) {
        this.f31264b.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        h hVar = (h) this.f31263a.get();
        boolean zCancel = this.f31264b.cancel(z2);
        if (zCancel && hVar != null) {
            hVar.f31259a = null;
            hVar.f31260b = null;
            hVar.f31261c.k(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f31264b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f31264b.f31256a instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f31264b.isDone();
    }

    public final String toString() {
        return this.f31264b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f31264b.get(j, timeUnit);
    }
}
