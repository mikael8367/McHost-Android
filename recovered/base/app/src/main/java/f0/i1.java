package f0;

import cf.th;
import d0.a2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a2.g f21339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2.y f21341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g2.o f21342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n1 f21343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f21344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a2.g f21345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g2.u f21346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a2 f21347i;

    public i1(g2.u uVar, g2.o oVar, a2 a2Var, n1 n1Var) {
        a2.g gVar = uVar.f21872a;
        long j = uVar.f21873b;
        a2.y yVar = a2Var != null ? a2Var.f18967a : null;
        this.f21339a = gVar;
        this.f21340b = j;
        this.f21341c = yVar;
        this.f21342d = oVar;
        this.f21343e = n1Var;
        this.f21344f = j;
        this.f21345g = gVar;
        this.f21346h = uVar;
        this.f21347i = a2Var;
    }

    public final List a(kg.c cVar) {
        if (!a2.a0.b(this.f21344f)) {
            return th.F(new g2.a("", 0), new g2.t(a2.a0.e(this.f21344f), a2.a0.e(this.f21344f)));
        }
        g2.j jVar = (g2.j) cVar.invoke(this);
        if (jVar != null) {
            return th.E(jVar);
        }
        return null;
    }

    public final Integer b() {
        a2.y yVar = this.f21341c;
        if (yVar == null) {
            return null;
        }
        int iD = a2.a0.d(this.f21344f);
        g2.o oVar = this.f21342d;
        return Integer.valueOf(oVar.b(yVar.f(yVar.g(oVar.e(iD)), true)));
    }

    public final Integer c() {
        int length;
        a2.y yVar = this.f21341c;
        if (yVar == null) {
            return null;
        }
        int iP = p();
        while (true) {
            a2.g gVar = this.f21339a;
            if (iP < gVar.f79a.length()) {
                int length2 = this.f21345g.f79a.length() - 1;
                if (iP <= length2) {
                    length2 = iP;
                }
                long jP = yVar.p(length2);
                int i4 = a2.a0.f51c;
                int i10 = (int) (jP & 4294967295L);
                if (i10 > iP) {
                    length = this.f21342d.b(i10);
                    break;
                }
                iP++;
            } else {
                length = gVar.f79a.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer d() {
        int iB;
        a2.y yVar = this.f21341c;
        if (yVar == null) {
            return null;
        }
        for (int iP = p(); iP > 0; iP--) {
            int length = this.f21345g.f79a.length() - 1;
            if (iP <= length) {
                length = iP;
            }
            long jP = yVar.p(length);
            int i4 = a2.a0.f51c;
            int i10 = (int) (jP >> 32);
            if (i10 < iP) {
                iB = this.f21342d.b(i10);
                return Integer.valueOf(iB);
            }
        }
        iB = 0;
        return Integer.valueOf(iB);
    }

    public final boolean e() {
        a2.y yVar = this.f21341c;
        return (yVar != null ? yVar.n(p()) : null) != l2.h.f26513b;
    }

    public final int f(a2.y yVar, int i4) {
        int iP = p();
        n1 n1Var = this.f21343e;
        if (n1Var.f21407a == null) {
            n1Var.f21407a = Float.valueOf(yVar.c(iP).f2942a);
        }
        int iG = yVar.g(iP) + i4;
        if (iG < 0) {
            return 0;
        }
        if (iG >= yVar.f156b.f95f) {
            return this.f21345g.f79a.length();
        }
        float fE = yVar.e(iG) - 1;
        Float f10 = n1Var.f21407a;
        kotlin.jvm.internal.m.c(f10);
        float fFloatValue = f10.floatValue();
        if ((e() && fFloatValue >= yVar.j(iG)) || (!e() && fFloatValue <= yVar.i(iG))) {
            return yVar.f(iG, true);
        }
        return this.f21342d.b(yVar.m(d9.a.a(f10.floatValue(), fE)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int g(a2 a2Var, int i4) {
        c1.d dVarY;
        q1.r rVar = a2Var.f18968b;
        a2.y yVar = a2Var.f18967a;
        if (rVar == null) {
            dVarY = c1.d.f2941e;
        } else {
            q1.r rVar2 = a2Var.f18969c;
            dVarY = rVar2 != null ? rVar2.y(rVar, true) : null;
            if (dVarY == null) {
                dVarY = c1.d.f2941e;
            }
        }
        long j = this.f21346h.f21873b;
        int i10 = a2.a0.f51c;
        int i11 = (int) (j & 4294967295L);
        g2.o oVar = this.f21342d;
        c1.d dVarC = yVar.c(oVar.e(i11));
        return oVar.b(yVar.m(d9.a.a(dVarC.f2942a, (c1.f.b(kb.a2.a(dVarY.d(), dVarY.c())) * i4) + dVarC.f2943b)));
    }

    public final void h() {
        n1 n1Var = this.f21343e;
        n1Var.f21407a = null;
        a2.g gVar = this.f21345g;
        if (gVar.f79a.length() > 0) {
            if (e()) {
                n1Var.f21407a = null;
                if (gVar.f79a.length() > 0) {
                    String str = gVar.f79a;
                    long j = this.f21344f;
                    int i4 = a2.a0.f51c;
                    int iR = d0.z0.r((int) (j & 4294967295L), str);
                    if (iR != -1) {
                        o(iR, iR);
                        return;
                    }
                    return;
                }
                return;
            }
            n1Var.f21407a = null;
            if (gVar.f79a.length() > 0) {
                String str2 = gVar.f79a;
                long j10 = this.f21344f;
                int i10 = a2.a0.f51c;
                int iO = d0.z0.o((int) (j10 & 4294967295L), str2);
                if (iO != -1) {
                    o(iO, iO);
                }
            }
        }
    }

    public final void i() {
        this.f21343e.f21407a = null;
        a2.g gVar = this.f21345g;
        String str = gVar.f79a;
        String str2 = gVar.f79a;
        if (str.length() > 0) {
            int iP = d0.z0.p(str2, a2.a0.d(this.f21344f));
            if (iP == a2.a0.d(this.f21344f) && iP != str2.length()) {
                iP = d0.z0.p(str2, iP + 1);
            }
            o(iP, iP);
        }
    }

    public final void j() {
        this.f21343e.f21407a = null;
        a2.g gVar = this.f21345g;
        String str = gVar.f79a;
        String str2 = gVar.f79a;
        if (str.length() > 0) {
            int iQ = d0.z0.q(str2, a2.a0.e(this.f21344f));
            if (iQ == a2.a0.e(this.f21344f) && iQ != 0) {
                iQ = d0.z0.q(str2, iQ - 1);
            }
            o(iQ, iQ);
        }
    }

    public final void k() {
        n1 n1Var = this.f21343e;
        n1Var.f21407a = null;
        a2.g gVar = this.f21345g;
        if (gVar.f79a.length() > 0) {
            if (e()) {
                n1Var.f21407a = null;
                if (gVar.f79a.length() > 0) {
                    String str = gVar.f79a;
                    long j = this.f21344f;
                    int i4 = a2.a0.f51c;
                    int iO = d0.z0.o((int) (j & 4294967295L), str);
                    if (iO != -1) {
                        o(iO, iO);
                        return;
                    }
                    return;
                }
                return;
            }
            n1Var.f21407a = null;
            if (gVar.f79a.length() > 0) {
                String str2 = gVar.f79a;
                long j10 = this.f21344f;
                int i10 = a2.a0.f51c;
                int iR = d0.z0.r((int) (j10 & 4294967295L), str2);
                if (iR != -1) {
                    o(iR, iR);
                }
            }
        }
    }

    public final void l() {
        Integer numB;
        this.f21343e.f21407a = null;
        if (this.f21345g.f79a.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        o(iIntValue, iIntValue);
    }

    public final void m() {
        Integer numValueOf = null;
        this.f21343e.f21407a = null;
        if (this.f21345g.f79a.length() > 0) {
            a2.y yVar = this.f21341c;
            if (yVar != null) {
                int iE = a2.a0.e(this.f21344f);
                g2.o oVar = this.f21342d;
                numValueOf = Integer.valueOf(oVar.b(yVar.k(yVar.g(oVar.e(iE)))));
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                o(iIntValue, iIntValue);
            }
        }
    }

    public final void n() {
        if (this.f21345g.f79a.length() > 0) {
            int i4 = a2.a0.f51c;
            this.f21344f = cf.e1.b((int) (this.f21340b >> 32), (int) (this.f21344f & 4294967295L));
        }
    }

    public final void o(int i4, int i10) {
        this.f21344f = cf.e1.b(i4, i10);
    }

    public final int p() {
        long j = this.f21344f;
        int i4 = a2.a0.f51c;
        return this.f21342d.e((int) (j & 4294967295L));
    }
}
