package a1;

import af.x2;
import cf.e1;
import cf.v;
import com.unity3d.services.UnityAdsConstants;
import d1.m;
import kb.a2;
import q1.g0;
import q1.i0;
import q1.j;
import q1.j0;
import q1.q0;
import q1.v0;
import s1.h0;
import s1.o;
import s1.o0;
import s1.y;
import wf.u;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends n implements y, o {
    public g1.b J;
    public boolean K;
    public x0.g L;
    public j M;
    public float N;
    public m O;

    public static boolean A0(long j) {
        if (c1.f.a(j, c1.f.f2955c)) {
            return false;
        }
        float fB = c1.f.b(j);
        return (Float.isInfinite(fB) || Float.isNaN(fB)) ? false : true;
    }

    public static boolean B0(long j) {
        if (c1.f.a(j, c1.f.f2955c)) {
            return false;
        }
        float fD = c1.f.d(j);
        return (Float.isInfinite(fD) || Float.isNaN(fD)) ? false : true;
    }

    public final long C0(long j) {
        boolean z2 = false;
        boolean z8 = m2.a.d(j) && m2.a.c(j);
        if (m2.a.f(j) && m2.a.e(j)) {
            z2 = true;
        }
        if ((!z0() && z8) || z2) {
            return m2.a.a(j, m2.a.h(j), 0, m2.a.g(j), 0, 10);
        }
        long jH = this.J.h();
        long jA = a2.a(v.n(B0(jH) ? x2.q(c1.f.d(jH)) : m2.a.j(j), j), v.m(A0(jH) ? x2.q(c1.f.b(jH)) : m2.a.i(j), j));
        if (z0()) {
            long jA2 = a2.a(!B0(this.J.h()) ? c1.f.d(jA) : c1.f.d(this.J.h()), !A0(this.J.h()) ? c1.f.b(jA) : c1.f.b(this.J.h()));
            jA = (c1.f.d(jA) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || c1.f.b(jA) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? c1.f.f2954b : v0.k(jA2, this.M.a(jA2, jA));
        }
        return m2.a.a(j, v.n(x2.q(c1.f.d(jA)), j), 0, v.m(x2.q(c1.f.b(jA)), j), 0, 10);
    }

    @Override // s1.y
    public final int a(o0 o0Var, g0 g0Var, int i4) {
        if (!z0()) {
            return g0Var.S(i4);
        }
        long jC0 = C0(v.b(i4, 0, 13));
        return Math.max(m2.a.i(jC0), g0Var.S(i4));
    }

    @Override // s1.y
    public final int c(o0 o0Var, g0 g0Var, int i4) {
        if (!z0()) {
            return g0Var.m(i4);
        }
        long jC0 = C0(v.b(0, i4, 7));
        return Math.max(m2.a.j(jC0), g0Var.m(i4));
    }

    @Override // s1.y
    public final i0 e(j0 j0Var, g0 g0Var, long j) {
        q0 q0VarB = g0Var.B(C0(j));
        return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, u.f35061a, new h(q0VarB, 0));
    }

    @Override // s1.y
    public final int g(o0 o0Var, g0 g0Var, int i4) {
        if (!z0()) {
            return g0Var.c(i4);
        }
        long jC0 = C0(v.b(i4, 0, 13));
        return Math.max(m2.a.i(jC0), g0Var.c(i4));
    }

    @Override // s1.y
    public final int h(o0 o0Var, g0 g0Var, int i4) {
        if (!z0()) {
            return g0Var.r(i4);
        }
        long jC0 = C0(v.b(0, i4, 7));
        return Math.max(m2.a.j(jC0), g0Var.r(i4));
    }

    @Override // s1.o
    public final void i(h0 h0Var) {
        f1.b bVar = h0Var.f31833a;
        long jH = this.J.h();
        long jA = a2.a(B0(jH) ? c1.f.d(jH) : c1.f.d(bVar.f()), A0(jH) ? c1.f.b(jH) : c1.f.b(bVar.f()));
        long jK = (c1.f.d(bVar.f()) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || c1.f.b(bVar.f()) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? c1.f.f2954b : v0.k(jA, this.M.a(jA, bVar.f()));
        long jA2 = this.L.a(e1.a(x2.q(c1.f.d(jK)), x2.q(c1.f.b(jK))), e1.a(x2.q(c1.f.d(bVar.f())), x2.q(c1.f.b(bVar.f()))), h0Var.getLayoutDirection());
        int i4 = m2.i.f28111c;
        float f10 = (int) (jA2 >> 32);
        float f11 = (int) (jA2 & 4294967295L);
        ((r8.i) bVar.f21508b.f16406b).m(f10, f11);
        this.J.f(h0Var, jK, this.N, this.O);
        ((r8.i) bVar.f21508b.f16406b).m(-f10, -f11);
        h0Var.a();
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.J + ", sizeToIntrinsics=" + this.K + ", alignment=" + this.L + ", alpha=" + this.N + ", colorFilter=" + this.O + ')';
    }

    public final boolean z0() {
        return this.K && this.J.h() != c1.f.f2955c;
    }
}
