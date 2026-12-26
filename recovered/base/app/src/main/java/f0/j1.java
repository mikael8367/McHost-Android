package f0;

import d0.a2;
import d0.z1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 implements d0.h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k1 f21353b;

    public /* synthetic */ j1(k1 k1Var, int i4) {
        this.f21352a = i4;
        this.f21353b = k1Var;
    }

    @Override // d0.h1
    public final void a(long j) {
        a2 a2VarD;
        k1 k1Var;
        long j10;
        a2 a2VarD2;
        a2 a2VarD3;
        switch (this.f21352a) {
            case 0:
                k1 k1Var2 = this.f21353b;
                long jA = l0.a(k1Var2.h(true));
                z1 z1Var = k1Var2.f21364d;
                if (z1Var != null && (a2VarD = z1Var.d()) != null) {
                    long jE = a2VarD.e(jA);
                    k1Var2.f21371l = jE;
                    k1Var2.f21375p.setValue(new c1.c(jE));
                    k1Var2.f21373n = c1.c.f2936b;
                    k1Var2.f21374o.setValue(d0.r0.f19186a);
                    k1Var2.n(false);
                    break;
                }
                break;
            default:
                k1 k1Var3 = this.f21353b;
                l0.a1 a1Var = k1Var3.f21374o;
                if (((d0.r0) a1Var.getValue()) == null) {
                    a1Var.setValue(d0.r0.f19188c);
                    k1Var3.f21376q = -1;
                    k1Var3.j();
                    z1 z1Var2 = k1Var3.f21364d;
                    if (z1Var2 == null || (a2VarD3 = z1Var2.d()) == null || !a2VarD3.c(j)) {
                        k1Var = k1Var3;
                        j10 = j;
                        z1 z1Var3 = k1Var.f21364d;
                        if (z1Var3 != null && (a2VarD2 = z1Var3.d()) != null) {
                            int iB = k1Var.f21362b.b(a2VarD2.b(true, j10));
                            g2.u uVarC = k1.c(k1Var.i().f21872a, cf.e1.b(iB, iB));
                            k1Var.f(false);
                            k1Var.l(d0.s0.f19200c);
                            j1.a aVar = k1Var.f21369i;
                            if (aVar != null) {
                                ((j1.b) aVar).a();
                            }
                            k1Var.f21363c.invoke(uVarC);
                        }
                    } else if (k1Var3.i().f21872a.f79a.length() != 0) {
                        k1Var3.f(false);
                        k1Var = k1Var3;
                        j10 = j;
                        k1Var.f21372m = Integer.valueOf((int) (k1.a(k1Var3, g2.u.a(k1Var3.i(), null, a2.a0.f50b, 5), j, true, false, u.f21453g, true) >> 32));
                    }
                    k1Var.f21371l = j10;
                    k1Var.f21375p.setValue(new c1.c(j10));
                    k1Var.f21373n = c1.c.f2936b;
                    break;
                }
                break;
        }
    }

    @Override // d0.h1
    public final void b() {
        switch (this.f21352a) {
            case 0:
                k1 k1Var = this.f21353b;
                k1Var.f21374o.setValue(null);
                k1Var.f21375p.setValue(null);
                break;
            default:
                k1 k1Var2 = this.f21353b;
                k1Var2.f21374o.setValue(null);
                k1Var2.f21375p.setValue(null);
                k1Var2.n(true);
                k1Var2.f21372m = null;
                break;
        }
    }

    @Override // d0.h1
    public final void c() {
        switch (this.f21352a) {
            case 0:
                k1 k1Var = this.f21353b;
                k1Var.f21374o.setValue(null);
                k1Var.f21375p.setValue(null);
                break;
        }
    }

    @Override // d0.h1
    public final void d() {
        int i4 = this.f21352a;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0093  */
    /* JADX WARN: Code duplicated, block: B:21:0x0097  */
    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    @Override // d0.h1
    public final void e(long j) {
        a2 a2VarD;
        j1.a aVar;
        a2 a2VarD2;
        Integer num;
        int iB;
        switch (this.f21352a) {
            case 0:
                k1 k1Var = this.f21353b;
                k1Var.f21373n = c1.c.g(k1Var.f21373n, j);
                z1 z1Var = k1Var.f21364d;
                if (z1Var != null && (a2VarD = z1Var.d()) != null) {
                    k1Var.f21375p.setValue(new c1.c(c1.c.g(k1Var.f21371l, k1Var.f21373n)));
                    g2.o oVar = k1Var.f21362b;
                    c1.c cVarG = k1Var.g();
                    kotlin.jvm.internal.m.c(cVarG);
                    int iB2 = oVar.b(a2VarD.b(true, cVarG.f2940a));
                    long jB = cf.e1.b(iB2, iB2);
                    if (!a2.a0.a(jB, k1Var.i().f21873b)) {
                        z1 z1Var2 = k1Var.f21364d;
                        if ((z1Var2 == null || ((Boolean) z1Var2.f19283q.getValue()).booleanValue()) && (aVar = k1Var.f21369i) != null) {
                            ((j1.b) aVar).a();
                        }
                        k1Var.f21363c.invoke(k1.c(k1Var.i().f21872a, jB));
                        break;
                    }
                }
                break;
            default:
                t tVar = u.f21453g;
                k1 k1Var2 = this.f21353b;
                if (k1Var2.i().f21872a.f79a.length() != 0) {
                    k1Var2.f21373n = c1.c.g(k1Var2.f21373n, j);
                    z1 z1Var3 = k1Var2.f21364d;
                    if (z1Var3 != null && (a2VarD2 = z1Var3.d()) != null) {
                        k1Var2.f21375p.setValue(new c1.c(c1.c.g(k1Var2.f21371l, k1Var2.f21373n)));
                        if (k1Var2.f21372m == null) {
                            c1.c cVarG2 = k1Var2.g();
                            kotlin.jvm.internal.m.c(cVarG2);
                            if (a2VarD2.c(cVarG2.f2940a)) {
                                num = k1Var2.f21372m;
                                if (num != null) {
                                    iB = num.intValue();
                                } else {
                                    iB = a2VarD2.b(false, k1Var2.f21371l);
                                }
                                c1.c cVarG3 = k1Var2.g();
                                kotlin.jvm.internal.m.c(cVarG3);
                                int iB3 = a2VarD2.b(false, cVarG3.f2940a);
                                if (k1Var2.f21372m == null || iB != iB3) {
                                    g2.u uVarI = k1Var2.i();
                                    c1.c cVarG4 = k1Var2.g();
                                    kotlin.jvm.internal.m.c(cVarG4);
                                    k1.a(k1Var2, uVarI, cVarG4.f2940a, false, false, tVar, true);
                                }
                            } else {
                                int iB4 = k1Var2.f21362b.b(a2VarD2.b(true, k1Var2.f21371l));
                                g2.o oVar2 = k1Var2.f21362b;
                                c1.c cVarG5 = k1Var2.g();
                                kotlin.jvm.internal.m.c(cVarG5);
                                if (iB4 == oVar2.b(a2VarD2.b(true, cVarG5.f2940a))) {
                                    tVar = u.f21450d;
                                }
                                g2.u uVarI2 = k1Var2.i();
                                c1.c cVarG6 = k1Var2.g();
                                kotlin.jvm.internal.m.c(cVarG6);
                                k1.a(k1Var2, uVarI2, cVarG6.f2940a, false, false, tVar, true);
                            }
                        } else {
                            num = k1Var2.f21372m;
                            if (num != null) {
                                iB = num.intValue();
                            } else {
                                iB = a2VarD2.b(false, k1Var2.f21371l);
                            }
                            c1.c cVarG7 = k1Var2.g();
                            kotlin.jvm.internal.m.c(cVarG7);
                            int iB5 = a2VarD2.b(false, cVarG7.f2940a);
                            if (k1Var2.f21372m == null) {
                            }
                            g2.u uVarI3 = k1Var2.i();
                            c1.c cVarG8 = k1Var2.g();
                            kotlin.jvm.internal.m.c(cVarG8);
                            k1.a(k1Var2, uVarI3, cVarG8.f2940a, false, false, tVar, true);
                        }
                        int i4 = a2.a0.f51c;
                    }
                    k1Var2.n(false);
                    break;
                }
                break;
        }
    }

    @Override // d0.h1
    public final void onCancel() {
        int i4 = this.f21352a;
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }
}
