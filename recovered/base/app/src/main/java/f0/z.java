package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0 f21500b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(w0 w0Var, int i4) {
        super(0);
        this.f21499a = i4;
        this.f21500b = w0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f21499a) {
            case 0:
                c1.c cVar = (c1.c) this.f21500b.f21479n.getValue();
                return new c1.c(cVar != null ? cVar.f2940a : c1.c.f2938d);
            case 1:
                c1.c cVar2 = (c1.c) this.f21500b.f21480o.getValue();
                return new c1.c(cVar2 != null ? cVar2.f2940a : c1.c.f2938d);
            case 2:
                w0 w0Var = this.f21500b;
                w0Var.k(true);
                w0Var.f21481p.setValue(null);
                w0Var.f21482q.setValue(null);
                return vf.r.f34459a;
            default:
                this.f21500b.h();
                return vf.r.f34459a;
        }
    }
}
