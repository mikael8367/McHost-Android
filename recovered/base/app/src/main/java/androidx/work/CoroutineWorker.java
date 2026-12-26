package androidx.work;

import ag.c;
import ag.h;
import android.content.Context;
import bg.a;
import cf.nj;
import cf.th;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.m;
import r5.f;
import r5.g;
import r5.i;
import r5.u;
import ug.e0;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineWorker extends u {
    private final y coroutineContext;
    private final WorkerParameters params;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        m.f(appContext, "appContext");
        m.f(params, "params");
        this.params = params;
        this.coroutineContext = f.f31440b;
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, c cVar) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(c cVar);

    public y getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(c cVar) {
        return getForegroundInfo$suspendImpl(this, cVar);
    }

    @Override // r5.u
    public final ListenableFuture getForegroundInfoAsync() {
        return nj.o(getCoroutineContext().plus(e0.c()), new g(this, null, 0));
    }

    @Override // r5.u
    public final void onStopped() {
        super.onStopped();
    }

    public final Object setForeground(r5.m mVar, c cVar) throws Throwable {
        ListenableFuture foregroundAsync = setForegroundAsync(mVar);
        m.e(foregroundAsync, "setForegroundAsync(foregroundInfo)");
        Object objD = th.d(foregroundAsync, cVar);
        return objD == a.f2840a ? objD : r.f34459a;
    }

    public final Object setProgress(i iVar, c cVar) throws Throwable {
        ListenableFuture progressAsync = setProgressAsync(iVar);
        m.e(progressAsync, "setProgressAsync(data)");
        Object objD = th.d(progressAsync, cVar);
        return objD == a.f2840a ? objD : r.f34459a;
    }

    @Override // r5.u
    public final ListenableFuture startWork() {
        h coroutineContext = !m.a(getCoroutineContext(), f.f31440b) ? getCoroutineContext() : this.params.f1779g;
        m.e(coroutineContext, "if (coroutineContext != …rkerContext\n            }");
        return nj.o(coroutineContext.plus(e0.c()), new g(this, null, 1));
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }
}
