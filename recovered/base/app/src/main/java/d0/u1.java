package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u1 implements v.i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v.i1 f19222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a0 f19223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.a0 f19224c;

    public u1(v.i1 i1Var, w1 w1Var) {
        this.f19222a = i1Var;
        this.f19223b = l0.p.D(new t1(w1Var, 1));
        this.f19224c = l0.p.D(new t1(w1Var, 0));
    }

    @Override // v.i1
    public final boolean a() {
        return this.f19222a.a();
    }

    @Override // v.i1
    public final boolean b() {
        return ((Boolean) this.f19224c.getValue()).booleanValue();
    }

    @Override // v.i1
    public final boolean c() {
        return ((Boolean) this.f19223b.getValue()).booleanValue();
    }

    @Override // v.i1
    public final float d(float f10) {
        return this.f19222a.d(f10);
    }

    @Override // v.i1
    public final Object e(u.x0 x0Var, kg.e eVar, cg.c cVar) {
        return this.f19222a.e(x0Var, eVar, cVar);
    }
}
