package d0;

import j0.h5;
import j0.k2;
import j0.q5;
import j0.r5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f19265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(Object obj, Object obj2, boolean z2, Object obj3, Object obj4, Object obj5, Object obj6, int i4, int i10) {
        super(2);
        this.f19260a = i10;
        this.f19263d = obj;
        this.f19264e = obj2;
        this.f19261b = z2;
        this.f19265f = obj3;
        this.C = obj4;
        this.D = obj5;
        this.E = obj6;
        this.f19262c = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f19260a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                int iIntValue = ((Number) obj2).intValue();
                f0.k1 k1Var = (f0.k1) this.f19263d;
                z1 z1Var = (z1) this.f19264e;
                if ((iIntValue & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    y yVar = new y(z1Var, (kg.c) this.f19265f, (g2.u) this.C, (g2.o) this.D, (m2.b) this.E, this.f19262c);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(x0.l.f35300a);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(yVar, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    boolean z2 = false;
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    oVar.s(false);
                    oVar.s(true);
                    oVar.s(false);
                    s0 s0VarA = z1Var.a();
                    s0 s0Var = s0.f19198a;
                    boolean z8 = this.f19261b;
                    if (s0VarA != s0Var && z1Var.c() != null) {
                        q1.r rVarC = z1Var.c();
                        kotlin.jvm.internal.m.c(rVarC);
                        if (rVarC.i() && z8) {
                            z2 = true;
                        }
                    }
                    z0.h(k1Var, z2, oVar, 8);
                    if (z1Var.a() == s0.f19200c && z8) {
                        z0.g(k1Var, oVar, 8);
                    }
                }
                break;
            case 1:
                ((Number) obj2).intValue();
                j0.t1.g((kg.a) this.f19263d, (x0.o) this.f19264e, this.f19261b, (d1.m0) this.f19265f, (k2) this.C, (w.k) this.D, (t0.a) this.E, (l0.o) obj, l0.p.X(this.f19262c | 1));
                break;
            default:
                ((Number) obj2).intValue();
                q5.b((r5) this.f19263d, (x0.o) this.f19264e, this.f19261b, (h5) this.f19265f, (w.k) this.C, (t0.a) this.D, (t0.a) this.E, (l0.o) obj, l0.p.X(this.f19262c | 1));
                break;
        }
        return vf.r.f34459a;
    }
}
