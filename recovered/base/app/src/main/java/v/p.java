package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f33793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f33794b = new o(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u.z0 f33795c = new u.z0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0.a1 f33796d = l0.p.M(Boolean.FALSE, l0.o0.f26392e);

    /* JADX WARN: Multi-variable type inference failed */
    public p(kg.c cVar) {
        this.f33793a = (kotlin.jvm.internal.n) cVar;
    }

    @Override // v.i1
    public final boolean a() {
        return ((Boolean) this.f33796d.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // v.i1
    public final float d(float f10) {
        return ((Number) this.f33793a.invoke(Float.valueOf(f10))).floatValue();
    }

    @Override // v.i1
    public final Object e(u.x0 x0Var, kg.e eVar, cg.c cVar) {
        Object objM = ug.e0.m(new c(this, x0Var, eVar, null, 3), cVar);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }
}
