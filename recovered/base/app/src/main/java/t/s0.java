package t;

import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f32454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.c f32455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.n f32456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f32457d;

    /* JADX WARN: Multi-variable type inference failed */
    public s0(t0 t0Var, w0 w0Var, kg.c cVar, kg.c cVar2) {
        this.f32457d = t0Var;
        this.f32454a = w0Var;
        this.f32455b = cVar;
        this.f32456c = (kotlin.jvm.internal.n) cVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r1v5, types: [kg.c, kotlin.jvm.internal.n] */
    public final void a(u0 u0Var) {
        Object objInvoke = this.f32456c.invoke(u0Var.c());
        boolean zD = this.f32457d.f32460c.d();
        w0 w0Var = this.f32454a;
        if (zD) {
            w0Var.f(this.f32456c.invoke(u0Var.a()), objInvoke, (w) this.f32455b.invoke(u0Var));
        } else {
            w0Var.g(objInvoke, (w) this.f32455b.invoke(u0Var));
        }
    }

    @Override // l0.h2
    public final Object getValue() {
        a(this.f32457d.f32460c.c());
        return this.f32454a.D.getValue();
    }
}
