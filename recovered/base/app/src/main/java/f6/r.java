package f6;

import af.x2;
import cf.e1;
import cf.l3;
import kb.a2;
import q1.g0;
import q1.i0;
import q1.j0;
import q1.q0;
import q1.u0;
import q1.v0;
import s1.h0;
import s1.o0;
import s1.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends x0.n implements s1.o, y {
    public l J;
    public x0.g K;
    public q1.j L;
    public float M;

    public final long A0(long j) {
        float fJ;
        int i4;
        float fM;
        boolean zF = m2.a.f(j);
        boolean zE = m2.a.e(j);
        if (!zF || !zE) {
            boolean z2 = m2.a.d(j) && m2.a.c(j);
            long jH = this.J.h();
            if (jH != c1.f.f2955c) {
                if (!z2 || (!zF && !zE)) {
                    float fD = c1.f.d(jH);
                    float fB = c1.f.b(jH);
                    if (Float.isInfinite(fD) || Float.isNaN(fD)) {
                        fJ = m2.a.j(j);
                    } else {
                        q6.e eVar = x.f21651b;
                        fJ = l3.m(fD, m2.a.j(j), m2.a.h(j));
                    }
                    if (Float.isInfinite(fB) || Float.isNaN(fB)) {
                        i4 = m2.a.i(j);
                    } else {
                        q6.e eVar2 = x.f21651b;
                        fM = l3.m(fB, m2.a.i(j), m2.a.g(j));
                    }
                    long jZ0 = z0(a2.a(fJ, fM));
                    return m2.a.a(j, cf.v.n(x2.q(c1.f.d(jZ0)), j), 0, cf.v.m(x2.q(c1.f.b(jZ0)), j), 0, 10);
                }
                fJ = m2.a.h(j);
                i4 = m2.a.g(j);
                fM = i4;
                long jZ1 = z0(a2.a(fJ, fM));
                return m2.a.a(j, cf.v.n(x2.q(c1.f.d(jZ1)), j), 0, cf.v.m(x2.q(c1.f.b(jZ1)), j), 0, 10);
            }
            if (z2) {
                return m2.a.a(j, m2.a.h(j), 0, m2.a.g(j), 0, 10);
            }
        }
        return j;
    }

    @Override // s1.y
    public final int a(o0 o0Var, g0 g0Var, int i4) {
        if (this.J.h() == c1.f.f2955c) {
            return g0Var.S(i4);
        }
        int iS = g0Var.S(m2.a.h(A0(cf.v.b(i4, 0, 13))));
        return Math.max(x2.q(c1.f.b(z0(a2.a(i4, iS)))), iS);
    }

    @Override // s1.y
    public final int c(o0 o0Var, g0 g0Var, int i4) {
        if (this.J.h() == c1.f.f2955c) {
            return g0Var.m(i4);
        }
        int iM = g0Var.m(m2.a.g(A0(cf.v.b(0, i4, 7))));
        return Math.max(x2.q(c1.f.d(z0(a2.a(iM, i4)))), iM);
    }

    @Override // s1.y
    public final i0 e(j0 j0Var, g0 g0Var, long j) {
        q0 q0VarB = g0Var.B(A0(j));
        return j0Var.E(q0VarB.f30208a, q0VarB.f30209b, wf.u.f35061a, new a1.h(q0VarB, 5));
    }

    @Override // s1.y
    public final int g(o0 o0Var, g0 g0Var, int i4) {
        if (this.J.h() == c1.f.f2955c) {
            return g0Var.c(i4);
        }
        int iC = g0Var.c(m2.a.h(A0(cf.v.b(i4, 0, 13))));
        return Math.max(x2.q(c1.f.b(z0(a2.a(i4, iC)))), iC);
    }

    @Override // s1.y
    public final int h(o0 o0Var, g0 g0Var, int i4) {
        if (this.J.h() == c1.f.f2955c) {
            return g0Var.r(i4);
        }
        int iR = g0Var.r(m2.a.g(A0(cf.v.b(0, i4, 7))));
        return Math.max(x2.q(c1.f.d(z0(a2.a(iR, i4)))), iR);
    }

    @Override // s1.o
    public final void i(h0 h0Var) {
        f1.b bVar = h0Var.f31833a;
        long jZ0 = z0(bVar.f());
        x0.g gVar = this.K;
        q6.e eVar = x.f21651b;
        long jA = e1.a(x2.q(c1.f.d(jZ0)), x2.q(c1.f.b(jZ0)));
        long jF = bVar.f();
        long jA2 = gVar.a(jA, e1.a(x2.q(c1.f.d(jF)), x2.q(c1.f.b(jF))), h0Var.getLayoutDirection());
        int i4 = m2.i.f28111c;
        float f10 = (int) (jA2 >> 32);
        float f11 = (int) (jA2 & 4294967295L);
        ((r8.i) bVar.f21508b.f16406b).m(f10, f11);
        this.J.f(h0Var, jZ0, this.M, null);
        ((r8.i) bVar.f21508b.f16406b).m(-f10, -f11);
        h0Var.a();
    }

    @Override // x0.n
    public final boolean p0() {
        return false;
    }

    public final long z0(long j) {
        if (c1.f.e(j)) {
            return c1.f.f2954b;
        }
        long jH = this.J.h();
        if (jH != c1.f.f2955c) {
            float fD = c1.f.d(jH);
            if (Float.isInfinite(fD) || Float.isNaN(fD)) {
                fD = c1.f.d(j);
            }
            float fB = c1.f.b(jH);
            if (Float.isInfinite(fB) || Float.isNaN(fB)) {
                fB = c1.f.b(j);
            }
            long jA = a2.a(fD, fB);
            long jA2 = this.L.a(jA, j);
            long j10 = u0.f30219a;
            if (jA2 == j10) {
                throw new IllegalStateException("ScaleFactor is unspecified");
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jA2 >> 32));
            if (!Float.isInfinite(fIntBitsToFloat) && !Float.isNaN(fIntBitsToFloat)) {
                if (jA2 == j10) {
                    throw new IllegalStateException("ScaleFactor is unspecified");
                }
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & jA2));
                if (!Float.isInfinite(fIntBitsToFloat2) && !Float.isNaN(fIntBitsToFloat2)) {
                    return v0.k(jA, jA2);
                }
            }
        }
        return j;
    }
}
