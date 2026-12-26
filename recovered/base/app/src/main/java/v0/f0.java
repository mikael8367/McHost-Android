package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f33925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kg.c f33927g;

    public f0(g gVar, kg.c cVar, boolean z2) {
        kg.c cVarF;
        super(0, k.f33938e);
        this.f33925e = gVar;
        this.f33926f = z2;
        this.f33927g = m.k(cVar, (gVar == null || (cVarF = gVar.f()) == null) ? ((b) m.f33954i.get()).f33901e : cVarF, false);
    }

    @Override // v0.g
    public final void c() {
        g gVar;
        this.f33930c = true;
        if (!this.f33926f || (gVar = this.f33925e) == null) {
            return;
        }
        gVar.c();
    }

    @Override // v0.g
    public final int d() {
        return u().d();
    }

    @Override // v0.g
    public final k e() {
        return u().e();
    }

    @Override // v0.g
    public final kg.c f() {
        return this.f33927g;
    }

    @Override // v0.g
    public final boolean g() {
        return u().g();
    }

    @Override // v0.g
    public final kg.c i() {
        return null;
    }

    @Override // v0.g
    public final void k() {
        s.e();
        throw null;
    }

    @Override // v0.g
    public final void l() {
        s.e();
        throw null;
    }

    @Override // v0.g
    public final void m() {
        u().m();
    }

    @Override // v0.g
    public final void n(z zVar) {
        u().n(zVar);
    }

    @Override // v0.g
    public final g t(kg.c cVar) {
        return m.h(u().t(null), m.k(cVar, this.f33927g, true), true);
    }

    public final g u() {
        g gVar = this.f33925e;
        return gVar == null ? (g) m.f33954i.get() : gVar;
    }
}
