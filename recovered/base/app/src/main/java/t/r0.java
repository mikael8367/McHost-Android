package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements e {
    public final n C;
    public final long D;
    public final n E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f32448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c1 f32449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f32452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f32453f;

    public r0(h hVar, c1 c1Var, Object obj, Object obj2, n nVar) {
        e1 e1VarA = hVar.a(c1Var);
        this.f32448a = e1VarA;
        this.f32449b = c1Var;
        this.f32450c = obj;
        this.f32451d = obj2;
        n nVar2 = (n) c1Var.f32354a.invoke(obj);
        this.f32452e = nVar2;
        kg.c cVar = c1Var.f32354a;
        n nVar3 = (n) cVar.invoke(obj2);
        this.f32453f = nVar3;
        n nVarG = nVar != null ? c.g(nVar) : ((n) cVar.invoke(obj)).c();
        this.C = nVarG;
        this.D = e1VarA.c(nVar2, nVar3, nVarG);
        this.E = e1VarA.g(nVar2, nVar3, nVarG);
    }

    @Override // t.e
    public final boolean a() {
        return this.f32448a.a();
    }

    @Override // t.e
    public final long b() {
        return this.D;
    }

    @Override // t.e
    public final c1 c() {
        return this.f32449b;
    }

    @Override // t.e
    public final n d(long j) {
        if (e(j)) {
            return this.E;
        }
        return this.f32448a.h(j, this.f32452e, this.f32453f, this.C);
    }

    @Override // t.e
    public final Object f(long j) {
        if (e(j)) {
            return this.f32451d;
        }
        n nVarD = this.f32448a.d(j, this.f32452e, this.f32453f, this.C);
        int iB = nVarD.b();
        for (int i4 = 0; i4 < iB; i4++) {
            if (Float.isNaN(nVarD.a(i4))) {
                throw new IllegalStateException(("AnimationVector cannot contain a NaN. " + nVarD + ". Animation: " + this + ", playTimeNanos: " + j).toString());
            }
        }
        return this.f32449b.f32355b.invoke(nVarD);
    }

    @Override // t.e
    public final Object g() {
        return this.f32451d;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f32450c + " -> " + this.f32451d + ",initial velocity: " + this.C + ", duration: " + (this.D / 1000000) + " ms,animationSpec: " + this.f32448a;
    }
}
