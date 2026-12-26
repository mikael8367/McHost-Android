package v;

import lf.p3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f33754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p3 f33755b;

    public k1(o1 o1Var, p3 p3Var) {
        this.f33754a = o1Var;
        this.f33755b = p3Var;
    }

    @Override // v.y0
    public final float a(float f10) {
        o1 o1Var = this.f33754a;
        long j = ((c1.c) this.f33755b.invoke(new c1.c(o1Var.d(f10)))).f2940a;
        return o1Var.f33787b == r0.f33812b ? c1.c.d(j) : c1.c.e(j);
    }
}
