package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements l0, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o1 f33845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y0 f33846b;

    @Override // v.b0
    public final void a(float f10) {
        o1 o1Var = this.f33845a;
        o1Var.a(this.f33846b, o1Var.d(f10), 1);
    }

    @Override // v.l0
    public final Object d(c cVar, g gVar) {
        Object objE = this.f33845a.f33786a.e(u.x0.f33183b, new c(this, cVar, (ag.c) null, 5), gVar);
        return objE == bg.a.f2840a ? objE : vf.r.f34459a;
    }
}
