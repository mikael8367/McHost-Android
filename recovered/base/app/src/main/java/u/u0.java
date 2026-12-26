package u;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0 f33172b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u0(v0 v0Var, int i4) {
        super(0);
        this.f33171a = i4;
        this.f33172b = v0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f33171a) {
            case 0:
                return new c1.c(this.f33172b.R);
            default:
                v0 v0Var = this.f33172b;
                View view = v0Var.N;
                View view2 = (View) s1.f.p(v0Var, t1.n0.f32621f);
                v0Var.N = view2;
                m2.b bVar = v0Var.O;
                m2.b bVar2 = (m2.b) s1.f.p(v0Var, t1.c1.f32534e);
                v0Var.O = bVar2;
                if (v0Var.P == null || !kotlin.jvm.internal.m.a(view2, view) || !kotlin.jvm.internal.m.a(bVar2, bVar)) {
                    v0Var.z0();
                }
                v0Var.A0();
                return vf.r.f34459a;
        }
    }
}
