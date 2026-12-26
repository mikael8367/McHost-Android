package n1;

import d0.z0;
import f0.o0;
import kotlin.jvm.internal.c0;
import s1.f1;
import s1.k1;
import t1.c1;
import t1.j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends x0.n implements k1, f1, s1.l {
    public boolean J;

    public final void A0() {
        vf.r rVar;
        n nVar;
        c0 c0Var = new c0();
        s1.f.D(this, new b0.d(c0Var, 13));
        k kVar = (k) c0Var.f26126a;
        if (kVar != null) {
            kVar.z0();
            rVar = vf.r.f34459a;
        } else {
            rVar = null;
        }
        if (rVar != null || (nVar = (n) s1.f.p(this, c1.f32546r)) == null) {
            return;
        }
        m.f28314a.getClass();
        j0.f32591a.a(((t1.q) nVar).f32638a, o.f28315a);
    }

    public final void B0() {
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x();
        xVar.f26132a = true;
        s1.f.F(this, new o0(xVar, 1));
        if (xVar.f26132a) {
            z0();
        }
    }

    @Override // s1.f1
    public final void X(h hVar, i iVar, long j) {
        if (iVar == i.f28310b) {
            int i4 = hVar.f28308d;
            if (i4 == 4) {
                this.J = true;
                B0();
            } else if (i4 == 5) {
                this.J = false;
                A0();
            }
        }
    }

    @Override // s1.k1
    public final /* bridge */ /* synthetic */ Object l() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // x0.n
    public final void t0() {
        this.J = false;
        A0();
    }

    public final void z0() {
        a aVar = z0.f19267b;
        c0 c0Var = new c0();
        s1.f.D(this, new b6.j(c0Var, 2));
        n nVar = (n) s1.f.p(this, c1.f32546r);
        if (nVar != null) {
            j0.f32591a.a(((t1.q) nVar).f32638a, aVar);
        }
    }

    @Override // s1.f1
    public final void F() {
    }
}
