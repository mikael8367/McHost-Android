package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f32458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a1 f32459b = l0.p.M(null, l0.o0.f26392e);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f32460c;

    public t0(y0 y0Var, c1 c1Var, String str) {
        this.f32460c = y0Var;
        this.f32458a = c1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final s0 a(kg.c cVar, kg.c cVar2) {
        l0.a1 a1Var = this.f32459b;
        s0 s0Var = (s0) a1Var.getValue();
        y0 y0Var = this.f32460c;
        if (s0Var == null) {
            Object objInvoke = cVar2.invoke(y0Var.b());
            Object objInvoke2 = cVar2.invoke(y0Var.b());
            c1 c1Var = this.f32458a;
            n nVar = (n) c1Var.f32354a.invoke(objInvoke2);
            nVar.d();
            w0 w0Var = new w0(y0Var, objInvoke, nVar, c1Var);
            s0Var = new s0(this, w0Var, cVar, cVar2);
            a1Var.setValue(s0Var);
            y0Var.f32486h.add(w0Var);
        }
        s0Var.f32456c = (kotlin.jvm.internal.n) cVar2;
        s0Var.f32455b = cVar;
        s0Var.a(y0Var.c());
        return s0Var;
    }
}
