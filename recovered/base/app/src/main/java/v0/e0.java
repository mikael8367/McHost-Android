package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f33920o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f33921p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f33922q;

    public e0(c cVar, kg.c cVar2, kg.c cVar3, boolean z2, boolean z8) {
        kg.c cVar4;
        kg.c cVar5;
        super(0, k.f33938e, m.k(cVar2, (cVar == null || (cVar5 = cVar.f33901e) == null) ? ((b) m.f33954i.get()).f33901e : cVar5, z2), m.b(cVar3, (cVar == null || (cVar4 = cVar.f33902f) == null) ? ((b) m.f33954i.get()).f33902f : cVar4));
        this.f33920o = cVar;
        this.f33921p = z2;
        this.f33922q = z8;
    }

    @Override // v0.c
    public final c A(kg.c cVar, kg.c cVar2) {
        kg.c cVarK = m.k(cVar, this.f33901e, true);
        kg.c cVarB = m.b(cVar2, this.f33902f);
        return !this.f33921p ? new e0(B().A(null, cVarB), cVarK, cVarB, false, true) : B().A(cVarK, cVarB);
    }

    public final c B() {
        c cVar = this.f33920o;
        return cVar == null ? (c) m.f33954i.get() : cVar;
    }

    @Override // v0.c, v0.g
    public final void c() {
        c cVar;
        this.f33930c = true;
        if (!this.f33922q || (cVar = this.f33920o) == null) {
            return;
        }
        cVar.c();
    }

    @Override // v0.g
    public final int d() {
        return B().d();
    }

    @Override // v0.g
    public final k e() {
        return B().e();
    }

    @Override // v0.c, v0.g
    public final boolean g() {
        return B().g();
    }

    @Override // v0.c, v0.g
    public final int h() {
        return B().h();
    }

    @Override // v0.c, v0.g
    public final void k() {
        s.e();
        throw null;
    }

    @Override // v0.c, v0.g
    public final void l() {
        s.e();
        throw null;
    }

    @Override // v0.c, v0.g
    public final void m() {
        B().m();
    }

    @Override // v0.c, v0.g
    public final void n(z zVar) {
        B().n(zVar);
    }

    @Override // v0.g
    public final void q(int i4) {
        s.e();
        throw null;
    }

    @Override // v0.g
    public final void r(k kVar) {
        s.e();
        throw null;
    }

    @Override // v0.c, v0.g
    public final void s(int i4) {
        B().s(i4);
    }

    @Override // v0.c, v0.g
    public final g t(kg.c cVar) {
        kg.c cVarK = m.k(cVar, this.f33901e, true);
        return !this.f33921p ? m.h(B().t(null), cVarK, true) : B().t(cVarK);
    }

    @Override // v0.c
    public final s v() {
        return B().v();
    }

    @Override // v0.c
    public final n0.b w() {
        return B().w();
    }

    @Override // v0.c
    public final void z(n0.b bVar) {
        s.e();
        throw null;
    }
}
