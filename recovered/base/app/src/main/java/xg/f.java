package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f36074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.c f36075b;

    public f(g gVar, kg.c cVar) {
        this.f36074a = gVar;
        this.f36075b = cVar;
    }

    @Override // xg.g
    public final Object collect(h hVar, ag.c cVar) {
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        c0Var.f26126a = yg.c.f36620b;
        Object objCollect = this.f36074a.collect(new b5.k(this, c0Var, hVar), cVar);
        return objCollect == bg.a.f2840a ? objCollect : vf.r.f34459a;
    }
}
