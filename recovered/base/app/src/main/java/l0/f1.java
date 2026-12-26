package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 implements t0, ug.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ag.h f26270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f26271b;

    public f1(t0 t0Var, ag.h hVar) {
        this.f26270a = hVar;
        this.f26271b = t0Var;
    }

    @Override // ug.c0
    public final ag.h getCoroutineContext() {
        return this.f26270a;
    }

    @Override // l0.h2
    public final Object getValue() {
        return this.f26271b.getValue();
    }

    @Override // l0.t0
    public final void setValue(Object obj) {
        this.f26271b.setValue(obj);
    }
}
