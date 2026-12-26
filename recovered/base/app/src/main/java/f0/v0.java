package f0;

import d0.a2;
import d0.z1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements d0.h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21462a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21464c;

    public v0(k1 k1Var, boolean z2) {
        this.f21464c = k1Var;
        this.f21463b = z2;
    }

    @Override // d0.h1
    public final void a(long j) {
        switch (this.f21462a) {
            case 0:
                w0 w0Var = (w0) this.f21464c;
                if (w0Var.d() == null) {
                    return;
                }
                s sVarF = w0Var.f();
                kotlin.jvm.internal.m.c(sVarF);
                boolean z2 = this.f21463b;
                Object obj = w0Var.f21467a.f21283c.get(Long.valueOf((z2 ? sVarF.f21439a : sVarF.f21440b).f21434c));
                if (obj == null) {
                    throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds");
                }
                o oVar = (o) obj;
                q1.r rVarC = oVar.c();
                if (rVarC == null) {
                    throw new IllegalStateException("Current selectable should have layout coordinates.");
                }
                long jA = oVar.a(sVarF, z2);
                if (d9.a.p(jA)) {
                    return;
                }
                w0Var.f21477l.setValue(new c1.c(w0Var.i().k(rVarC, l0.a(jA))));
                w0Var.f21478m.setValue(new c1.c(c1.c.f2936b));
                return;
            default:
                return;
        }
    }

    @Override // d0.h1
    public final void b() {
        switch (this.f21462a) {
            case 0:
                w0 w0Var = (w0) this.f21464c;
                w0Var.k(true);
                w0Var.f21481p.setValue(null);
                w0Var.f21482q.setValue(null);
                break;
            default:
                k1 k1Var = (k1) this.f21464c;
                k1Var.f21374o.setValue(null);
                k1Var.f21375p.setValue(null);
                k1Var.n(true);
                break;
        }
    }

    @Override // d0.h1
    public final void c() {
        switch (this.f21462a) {
            case 0:
                w0 w0Var = (w0) this.f21464c;
                w0Var.k(true);
                w0Var.f21481p.setValue(null);
                w0Var.f21482q.setValue(null);
                break;
            default:
                k1 k1Var = (k1) this.f21464c;
                k1Var.f21374o.setValue(null);
                k1Var.f21375p.setValue(null);
                k1Var.n(true);
                break;
        }
    }

    @Override // d0.h1
    public final void d() {
        s sVarF;
        q1.r rVarC;
        a2 a2VarD;
        switch (this.f21462a) {
            case 0:
                w0 w0Var = (w0) this.f21464c;
                boolean z2 = this.f21463b;
                if ((z2 ? (c1.c) w0Var.f21479n.getValue() : (c1.c) w0Var.f21480o.getValue()) != null && (sVarF = w0Var.f()) != null) {
                    o oVarC = w0Var.c(z2 ? sVarF.f21439a : sVarF.f21440b);
                    if (oVarC != null && (rVarC = oVarC.c()) != null) {
                        long jA = oVarC.a(sVarF, z2);
                        if (!d9.a.p(jA)) {
                            w0Var.f21482q.setValue(new c1.c(w0Var.i().k(rVarC, l0.a(jA))));
                            w0Var.f21481p.setValue(z2 ? d0.r0.f19187b : d0.r0.f19188c);
                            w0Var.k(false);
                            break;
                        }
                    }
                }
                break;
            default:
                k1 k1Var = (k1) this.f21464c;
                boolean z8 = this.f21463b;
                k1Var.f21374o.setValue(z8 ? d0.r0.f19187b : d0.r0.f19188c);
                long jA2 = l0.a(k1Var.h(z8));
                z1 z1Var = k1Var.f21364d;
                if (z1Var != null && (a2VarD = z1Var.d()) != null) {
                    long jE = a2VarD.e(jA2);
                    k1Var.f21371l = jE;
                    k1Var.f21375p.setValue(new c1.c(jE));
                    k1Var.f21373n = c1.c.f2936b;
                    k1Var.f21376q = -1;
                    z1 z1Var2 = k1Var.f21364d;
                    if (z1Var2 != null) {
                        z1Var2.f19283q.setValue(Boolean.TRUE);
                    }
                    k1Var.n(false);
                    break;
                }
                break;
        }
    }

    @Override // d0.h1
    public final void e(long j) {
        switch (this.f21462a) {
            case 0:
                w0 w0Var = (w0) this.f21464c;
                l0.a1 a1Var = w0Var.f21477l;
                l0.a1 a1Var2 = w0Var.f21478m;
                if (w0Var.d() != null) {
                    a1Var2.setValue(new c1.c(c1.c.g(((c1.c) a1Var2.getValue()).f2940a, j)));
                    long jG = c1.c.g(((c1.c) a1Var.getValue()).f2940a, ((c1.c) a1Var2.getValue()).f2940a);
                    if (w0Var.m(jG, ((c1.c) a1Var.getValue()).f2940a, this.f21463b, u.f21453g)) {
                        a1Var.setValue(new c1.c(jG));
                        a1Var2.setValue(new c1.c(c1.c.f2936b));
                    }
                    break;
                }
                break;
            default:
                k1 k1Var = (k1) this.f21464c;
                long jG2 = c1.c.g(k1Var.f21373n, j);
                k1Var.f21373n = jG2;
                k1Var.f21375p.setValue(new c1.c(c1.c.g(k1Var.f21371l, jG2)));
                g2.u uVarI = k1Var.i();
                c1.c cVarG = k1Var.g();
                kotlin.jvm.internal.m.c(cVarG);
                k1.a(k1Var, uVarI, cVarG.f2940a, false, this.f21463b, u.f21453g, true);
                k1Var.n(false);
                break;
        }
    }

    @Override // d0.h1
    public final void onCancel() {
        switch (this.f21462a) {
            case 0:
                w0 w0Var = (w0) this.f21464c;
                w0Var.k(true);
                w0Var.f21481p.setValue(null);
                w0Var.f21482q.setValue(null);
                break;
        }
    }

    public v0(boolean z2, w0 w0Var) {
        this.f21463b = z2;
        this.f21464c = w0Var;
    }

    private final void f() {
    }

    private final void g(long j) {
    }
}
