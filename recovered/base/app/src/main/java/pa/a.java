package pa;

import cf.th;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {
    @Override // pa.c
    public final Object r(Object obj, Throwable th2) {
        z zVar = (z) obj;
        ListenableFuture listenableFutureApply = zVar.apply(th2);
        th.l(listenableFutureApply, zVar, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s");
        return listenableFutureApply;
    }

    @Override // pa.c
    public final void s(Object obj) {
        p((ListenableFuture) obj);
    }
}
