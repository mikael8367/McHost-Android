package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f566f;

    public /* synthetic */ g1(float f10, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5) {
        this.f561a = f10;
        this.f562b = t0Var;
        this.f563c = t0Var2;
        this.f564d = t0Var3;
        this.f565e = t0Var4;
        this.f566f = t0Var5;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        c1.c cVar = (c1.c) obj;
        c1.c cVar2 = (c1.c) obj2;
        float fFloatValue = ((Float) obj3).floatValue();
        ((Float) obj4).getClass();
        ug.i1 i1Var = (ug.i1) this.f562b.getValue();
        if (i1Var != null) {
            i1Var.cancel(null);
        }
        o2 o2Var = (o2) this.f563c.getValue();
        float f10 = o2Var.f729c;
        float fM = cf.l3.m(fFloatValue * f10, this.f561a, 32.0f);
        float fD = c1.c.d(cVar.f2940a);
        l0.t0 t0Var = this.f564d;
        float f11 = fD - (((int) (((m2.k) t0Var.getValue()).f28117a >> 32)) / 2.0f);
        float fE = c1.c.e(cVar.f2940a) - (((int) (((m2.k) t0Var.getValue()).f28117a & 4294967295L)) / 2.0f);
        this.f565e.setValue(o2.a(o2Var, cf.l3.l((o2Var.f727a + ((double) (f11 / f10))) - ((double) ((c1.c.d(cVar2.f2940a) + f11) / fM)), -3.0E7d, 3.0E7d), cf.l3.l((o2Var.f728b + ((double) (fE / f10))) - ((double) ((c1.c.e(cVar2.f2940a) + fE) / fM)), -3.0E7d, 3.0E7d), fM, false, 8));
        this.f566f.setValue(null);
        return vf.r.f34459a;
    }
}
