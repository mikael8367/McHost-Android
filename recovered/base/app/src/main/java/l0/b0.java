package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg.c f26233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c0 f26234b;

    public b0(kg.c cVar) {
        this.f26233a = cVar;
    }

    @Override // l0.n1
    public final void e() {
        c0 c0Var = this.f26234b;
        if (c0Var != null) {
            c0Var.a();
        }
        this.f26234b = null;
    }

    @Override // l0.n1
    public final void g() {
        this.f26234b = (c0) this.f26233a.invoke(p.f26402h);
    }

    @Override // l0.n1
    public final void a() {
    }
}
