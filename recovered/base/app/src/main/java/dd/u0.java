package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements fd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19690a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.c f19691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fd.c f19692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.c f19693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final fd.c f19694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final fd.c f19695f;

    public u0(fd.c cVar, fd.c cVar2, fd.c cVar3, fd.c cVar4, fd.c cVar5) {
        this.f19691b = cVar;
        this.f19692c = cVar2;
        this.f19693d = cVar3;
        this.f19694e = cVar4;
        this.f19695f = cVar5;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f19690a) {
            case 0:
                return new t0((ra.e) ((k0) this.f19695f).f19644b, (cc.d) this.f19691b.get(), (gd.j) this.f19692c.get(), (l) this.f19693d.get(), (ag.h) this.f19694e.get());
            default:
                return new gd.c((k1) this.f19691b.get(), (cc.d) this.f19692c.get(), (b) this.f19693d.get(), (gd.d) this.f19694e.get(), (gd.m) this.f19695f.get());
        }
    }

    public u0(k0 k0Var, fd.c cVar, fd.c cVar2, fd.c cVar3, fd.c cVar4) {
        this.f19695f = k0Var;
        this.f19691b = cVar;
        this.f19692c = cVar2;
        this.f19693d = cVar3;
        this.f19694e = cVar4;
    }
}
