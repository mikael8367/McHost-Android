package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kg.c f33923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33924f;

    public f(int i4, k kVar, kg.c cVar) {
        super(i4, kVar);
        this.f33923e = cVar;
        this.f33924f = 1;
    }

    @Override // v0.g
    public final void c() {
        if (this.f33930c) {
            return;
        }
        l();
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
        return this.f33923e;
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
        this.f33924f++;
    }

    @Override // v0.g
    public final void l() {
        int i4 = this.f33924f - 1;
        this.f33924f = i4;
        if (i4 == 0) {
            a();
        }
    }

    @Override // v0.g
    public final void n(z zVar) {
        ze.f fVar = m.f33946a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // v0.g
    public final g t(kg.c cVar) {
        m.d(this);
        return new e(this.f33929b, this.f33928a, cVar, this);
    }

    @Override // v0.g
    public final void m() {
    }
}
