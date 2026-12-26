package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f33918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kg.c f33919f;

    public e(int i4, k kVar, kg.c cVar, g gVar) {
        super(i4, kVar);
        this.f33918e = gVar;
        gVar.k();
        if (cVar != null) {
            kg.c cVarF = gVar.f();
            if (cVarF != null) {
                cVar = new a(cVar, cVarF, 1);
            }
        } else {
            cVar = gVar.f();
        }
        this.f33919f = cVar;
    }

    @Override // v0.g
    public final void c() {
        g gVar = this.f33918e;
        if (this.f33930c) {
            return;
        }
        if (this.f33929b != gVar.d()) {
            a();
        }
        gVar.l();
        this.f33930c = true;
        synchronized (m.f33947b) {
            int i4 = this.f33931d;
            if (i4 >= 0) {
                m.t(i4);
                this.f33931d = -1;
            }
        }
    }

    @Override // v0.g
    public final kg.c f() {
        return this.f33919f;
    }

    @Override // v0.g
    public final boolean g() {
        return true;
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
    public final void n(z zVar) {
        ze.f fVar = m.f33946a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // v0.g
    public final g t(kg.c cVar) {
        return new e(this.f33929b, this.f33928a, cVar, this.f33918e);
    }

    @Override // v0.g
    public final void m() {
    }
}
