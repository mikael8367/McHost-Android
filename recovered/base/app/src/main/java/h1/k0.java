package h1;

import l0.a1;
import l0.o0;
import l0.x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends g1.b {
    public final a1 C;
    public final f0 D;
    public final x0 E;
    public float F;
    public d1.m G;
    public int H;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a1 f23017f;

    public k0(c cVar) {
        c1.f fVar = new c1.f(c1.f.f2954b);
        o0 o0Var = o0.f26392e;
        this.f23017f = l0.p.M(fVar, o0Var);
        this.C = l0.p.M(Boolean.FALSE, o0Var);
        f0 f0Var = new f0(cVar);
        f0Var.f22971f = new a2.a(this, 15);
        this.D = f0Var;
        this.E = l0.p.K(0);
        this.F = 1.0f;
        this.H = -1;
    }

    @Override // g1.b
    public final boolean b(float f10) {
        this.F = f10;
        return true;
    }

    @Override // g1.b
    public final void c(d1.m mVar) {
        this.G = mVar;
    }

    @Override // g1.b
    public final long h() {
        return ((c1.f) this.f23017f.getValue()).f2957a;
    }

    @Override // g1.b
    public final void i(s1.h0 h0Var) {
        f1.b bVar = h0Var.f31833a;
        d1.m mVar = this.G;
        f0 f0Var = this.D;
        if (mVar == null) {
            mVar = (d1.m) f0Var.f22972g.getValue();
        }
        if (((Boolean) this.C.getValue()).booleanValue() && h0Var.getLayoutDirection() == m2.l.f28119b) {
            long jE0 = bVar.e0();
            com.google.android.gms.internal.p000firebaseauthapi.f fVar = bVar.f21508b;
            long jI = fVar.i();
            fVar.h().g();
            ((r8.i) fVar.f16406b).j(-1.0f, 1.0f, jE0);
            f0Var.e(h0Var, this.F, mVar);
            fVar.h().q();
            fVar.m(jI);
        } else {
            f0Var.e(h0Var, this.F, mVar);
        }
        this.H = this.E.h();
    }
}
