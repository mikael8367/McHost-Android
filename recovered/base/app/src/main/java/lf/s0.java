package lf;

import cf.cc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gf.l f27506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27507c;

    public /* synthetic */ s0(gf.l lVar, l0.t0 t0Var, int i4) {
        this.f27505a = i4;
        this.f27506b = lVar;
        this.f27507c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27505a) {
            case 0:
                l0.t0 t0Var = this.f27507c;
                gf.l.i(this.f27506b, new cf.c0(((gf.j) t0Var.getValue()).f22489a.f3338a, ((gf.j) t0Var.getValue()).f22489a.f3344g, 62), null);
                break;
            case 1:
                cc ccVar = ((gf.j) this.f27507c.getValue()).f22496h;
                kotlin.jvm.internal.m.c(ccVar);
                this.f27506b.h(ccVar);
                break;
            case 2:
                l0.t0 t0Var2 = this.f27507c;
                gf.l.i(this.f27506b, cf.c0.a(((gf.j) t0Var2.getValue()).f22489a, null, 0, null, null, null, false, 125), ((gf.j) t0Var2.getValue()).f22490b);
                break;
            default:
                this.f27507c.setValue(this.f27506b);
                break;
        }
        return vf.r.f34459a;
    }
}
