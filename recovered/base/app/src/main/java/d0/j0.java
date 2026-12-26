package d0;

import cf.th;
import j0.f5;
import j0.g5;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19091d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(int i4, Object obj, Object obj2, boolean z2) {
        super(1);
        this.f19088a = i4;
        this.f19089b = z2;
        this.f19090c = obj;
        this.f19091d = obj2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f19088a;
        int i10 = 4;
        vf.r rVar = null;
        vf.r rVar2 = vf.r.f34459a;
        boolean z2 = this.f19089b;
        Object obj2 = this.f19091d;
        Object obj3 = this.f19090c;
        switch (i4) {
            case 0:
                a2.g gVar = (a2.g) obj;
                z1 z1Var = (z1) obj3;
                if (!z2) {
                    return Boolean.FALSE;
                }
                g2.a0 a0Var = z1Var.f19272e;
                e0 e0Var = z1Var.f19286t;
                if (a0Var != null) {
                    g2.u uVarF = z1Var.f19271d.f(th.F(new g2.k(), new g2.a(gVar, 1)));
                    a0Var.a(null, uVarF);
                    e0Var.invoke(uVarF);
                    rVar = rVar2;
                }
                if (rVar == null) {
                    g2.u uVar = (g2.u) obj2;
                    a2.g gVar2 = uVar.f21872a;
                    long j = uVar.f21873b;
                    String str = gVar2.f79a;
                    int i11 = a2.a0.f51c;
                    int i12 = (int) (j >> 32);
                    String string = sg.k.D0(str, i12, (int) (j & 4294967295L), gVar).toString();
                    int length = gVar.f79a.length() + i12;
                    e0Var.invoke(new g2.u(string, cf.e1.b(length, length), 4));
                }
                return Boolean.TRUE;
            case 1:
                return new f5(z2, (m2.b) obj3, (g5) obj, (kg.c) obj2);
            case 2:
                r4.k kVar = (r4.k) obj3;
                s4.j jVar = new s4.j((List) obj2, kVar, z2);
                kVar.D.a(jVar);
                return new q1(i10, kVar, jVar);
            case 3:
                y1.j jVar2 = (y1.j) obj;
                qg.p[] pVarArr = y1.s.f36466a;
                y1.t tVar = y1.q.f36450l;
                qg.p[] pVarArr2 = y1.s.f36466a;
                qg.p pVar = pVarArr2[6];
                tVar.a(jVar2, Boolean.TRUE);
                u.n1 n1Var = (u.n1) obj3;
                y1.h hVar = new y1.h(new u.l1(n1Var, 0), new u.l1(n1Var, 1), false);
                if (z2) {
                    y1.t tVar2 = y1.q.f36454p;
                    qg.p pVar2 = pVarArr2[9];
                    tVar2.a(jVar2, hVar);
                } else {
                    y1.t tVar3 = y1.q.f36453o;
                    qg.p pVar3 = pVarArr2[8];
                    tVar3.a(jVar2, hVar);
                }
                jVar2.d(y1.i.f36401d, new y1.a(null, new f0.f((zg.d) obj2, z2, n1Var)));
                return rVar2;
            default:
                n1.q qVar = (n1.q) obj;
                o1.c.a((o1.b) obj3, qVar);
                if (!n1.o.c(qVar)) {
                    long jF = n1.o.f(qVar, false);
                    qVar.a();
                    wg.x xVar = (wg.x) obj2;
                    if (z2) {
                        jF = c1.c.h(-1.0f, jF);
                    }
                    xVar.f(new v.r(jF));
                }
                return rVar2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(List list, r4.k kVar, boolean z2) {
        super(1);
        this.f19088a = 2;
        this.f19090c = kVar;
        this.f19089b = z2;
        this.f19091d = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(o1.b bVar, wg.x xVar, boolean z2) {
        super(1);
        this.f19088a = 4;
        this.f19090c = bVar;
        this.f19091d = xVar;
        this.f19089b = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(boolean z2, z1 z1Var, y1.j jVar, g2.u uVar) {
        super(1);
        this.f19088a = 0;
        this.f19089b = z2;
        this.f19090c = z1Var;
        this.f19091d = uVar;
    }
}
