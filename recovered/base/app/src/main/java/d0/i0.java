package d0;

import cf.th;
import j0.o5;
import j0.r5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19081a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19083c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(boolean z2, z1 z1Var, y1.j jVar) {
        super(1);
        this.f19082b = z2;
        this.f19083c = z1Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f19081a;
        Object obj2 = this.f19083c;
        boolean z2 = this.f19082b;
        vf.r rVar = null;
        vf.r rVar2 = vf.r.f34459a;
        switch (i4) {
            case 0:
                a2.g gVar = (a2.g) obj;
                z1 z1Var = (z1) obj2;
                if (!z2) {
                    return Boolean.FALSE;
                }
                g2.a0 a0Var = z1Var.f19272e;
                e0 e0Var = z1Var.f19286t;
                if (a0Var != null) {
                    g2.u uVarF = z1Var.f19271d.f(th.F(new g2.g(), new g2.a(gVar, 1)));
                    a0Var.a(null, uVarF);
                    e0Var.invoke(uVarF);
                    rVar = rVar2;
                }
                if (rVar == null) {
                    String str = gVar.f79a;
                    int length = str.length();
                    e0Var.invoke(new g2.u(str, cf.e1.b(length, length), 4));
                }
                return Boolean.TRUE;
            default:
                y1.j jVar = (y1.j) obj;
                if (!z2) {
                    qg.p[] pVarArr = y1.s.f36466a;
                    jVar.d(y1.q.f36448i, rVar2);
                }
                o5 o5Var = new o5((r5) obj2, 0);
                qg.p[] pVarArr2 = y1.s.f36466a;
                jVar.d(y1.i.f36403f, new y1.a(null, o5Var));
                return rVar2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(boolean z2, r5 r5Var) {
        super(1);
        this.f19082b = z2;
        this.f19083c = r5Var;
    }
}
