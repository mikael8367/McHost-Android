package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 implements v.i1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u0.m f33133i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0.x0 f33134a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33138e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.x0 f33135b = l0.p.K(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w.k f33136c = new w.k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0.x0 f33137d = l0.p.K(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v.p f33139f = new v.p(new c(this, 4));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l0.a0 f33140g = l0.p.D(new l1(this, 3));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l0.a0 f33141h = l0.p.D(new l1(this, 2));

    static {
        k kVar = k.f33103f;
        u0.m mVar = u0.n.f33227a;
        f33133i = new u0.m(m1.f33130a, kVar);
    }

    public n1(int i4) {
        this.f33134a = l0.p.K(i4);
    }

    @Override // v.i1
    public final boolean a() {
        return this.f33139f.a();
    }

    @Override // v.i1
    public final boolean b() {
        return ((Boolean) this.f33141h.getValue()).booleanValue();
    }

    @Override // v.i1
    public final boolean c() {
        return ((Boolean) this.f33140g.getValue()).booleanValue();
    }

    @Override // v.i1
    public final float d(float f10) {
        return this.f33139f.d(f10);
    }

    @Override // v.i1
    public final Object e(x0 x0Var, kg.e eVar, cg.c cVar) {
        Object objE = this.f33139f.e(x0Var, eVar, cVar);
        return objE == bg.a.f2840a ? objE : vf.r.f34459a;
    }
}
