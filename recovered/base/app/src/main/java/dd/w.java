package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w implements fd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f19698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.c f19699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fd.c f19700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.c f19701d;

    public w(k0 k0Var, fd.c cVar, fd.c cVar2, fd.c cVar3) {
        this.f19698a = k0Var;
        this.f19699b = cVar;
        this.f19700c = cVar2;
        this.f19701d = cVar3;
    }

    @Override // uf.a
    public final Object get() {
        return new o((ra.e) this.f19698a.f19644b, (gd.j) this.f19699b.get(), (ag.h) this.f19700c.get(), (y0) this.f19701d.get());
    }
}
