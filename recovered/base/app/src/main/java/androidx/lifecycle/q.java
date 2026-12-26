package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements t, ug.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f1489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ag.h f1490b;

    public q(p pVar, ag.h coroutineContext) {
        ug.i1 i1Var;
        kotlin.jvm.internal.m.f(coroutineContext, "coroutineContext");
        this.f1489a = pVar;
        this.f1490b = coroutineContext;
        if (pVar.b() != o.f1478a || (i1Var = (ug.i1) coroutineContext.get(ug.h1.f33558a)) == null) {
            return;
        }
        i1Var.cancel(null);
    }

    @Override // ug.c0
    public final ag.h getCoroutineContext() {
        return this.f1490b;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, n nVar) {
        p pVar = this.f1489a;
        if (pVar.b().compareTo(o.f1478a) <= 0) {
            pVar.c(this);
            ug.i1 i1Var = (ug.i1) this.f1490b.get(ug.h1.f33558a);
            if (i1Var != null) {
                i1Var.cancel(null);
            }
        }
    }
}
