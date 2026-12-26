package n4;

import ag.h;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.h1;
import ug.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements AutoCloseable, c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f28387a;

    public a(h coroutineContext) {
        m.f(coroutineContext, "coroutineContext");
        this.f28387a = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        i1 i1Var = (i1) this.f28387a.get(h1.f33558a);
        if (i1Var != null) {
            i1Var.cancel(null);
        }
    }

    @Override // ug.c0
    public final h getCoroutineContext() {
        return this.f28387a;
    }
}
