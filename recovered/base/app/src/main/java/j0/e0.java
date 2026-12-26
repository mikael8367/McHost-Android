package j0;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24063a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f24068f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(kg.e eVar, f5 f5Var, kg.a aVar, zg.d dVar, t0.a aVar2) {
        super(2);
        this.f24065c = eVar;
        this.f24066d = f5Var;
        this.f24067e = aVar;
        this.f24068f = dVar;
        this.f24064b = aVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        t0.a aVar;
        boolean z2;
        boolean z8;
        s1.h hVar;
        Object p3Var;
        HorizontalAlignElement horizontalAlignElement;
        switch (this.f24063a) {
            case 0:
                ((Number) obj2).intValue();
                i0.c((x0.o) this.f24065c, (t0.a) this.f24064b, (kg.f) this.f24066d, (x.h1) this.f24067e, (b7) this.f24068f, (l0.o) obj, l0.p.X(391));
                break;
            case 1:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x2.b((kg.e) this.f24065c, (kg.e) this.f24066d, (t0.a) this.f24064b, (kg.e) this.f24067e, (kg.e) this.f24068f, oVar, 384);
                }
                break;
            case 2:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    kg.e eVar = (kg.e) this.f24065c;
                    f5 f5Var = (f5) this.f24066d;
                    kg.a aVar2 = (kg.a) this.f24067e;
                    zg.d dVar = (zg.d) this.f24068f;
                    t0.a aVar3 = (t0.a) this.f24064b;
                    oVar2.W(-483455358);
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i4 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(fillElement);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    s1.h hVar2 = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar2, oVar2);
                    s1.h hVar3 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar3, oVar2);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar2, i4, hVar4);
                    }
                    l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                    oVar2.W(-11289086);
                    if (eVar != null) {
                        String strZ = t1.z(R.string.m3c_bottom_sheet_collapse_description, oVar2);
                        String strZ2 = t1.z(R.string.m3c_bottom_sheet_dismiss_description, oVar2);
                        String strZ3 = t1.z(R.string.m3c_bottom_sheet_expand_description, oVar2);
                        HorizontalAlignElement horizontalAlignElement2 = new HorizontalAlignElement(x0.b.I);
                        oVar2.W(-11288530);
                        boolean zG = oVar2.g(f5Var) | oVar2.g(strZ2) | oVar2.g(aVar2) | oVar2.g(strZ3) | oVar2.i(dVar) | oVar2.g(strZ);
                        Object objM = oVar2.M();
                        if (zG || objM == l0.k.f26310a) {
                            hVar = hVar3;
                            horizontalAlignElement = horizontalAlignElement2;
                            aVar = aVar3;
                            p3Var = new p3(f5Var, strZ2, strZ3, strZ, aVar2, dVar, 0);
                            oVar2.i0(p3Var);
                        } else {
                            hVar = hVar3;
                            p3Var = objM;
                            aVar = aVar3;
                            horizontalAlignElement = horizontalAlignElement2;
                        }
                        oVar2.s(false);
                        x0.o oVarA = y1.l.a(horizontalAlignElement, true, (kg.c) p3Var);
                        oVar2.W(733328855);
                        q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar2);
                        oVar2.W(-1323940314);
                        int i10 = oVar2.P;
                        l0.e1 e1VarO2 = oVar2.o();
                        t0.a aVarH2 = q1.v0.h(oVarA);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarC, hVar2, oVar2);
                        l0.p.V(e1VarO2, hVar, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                            l.c.r(i10, oVar2, i10, hVar4);
                        }
                        l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                        eVar.invoke(oVar2, 0);
                        z2 = false;
                        oVar2.s(false);
                        z8 = true;
                        oVar2.s(true);
                        oVar2.s(false);
                        oVar2.s(false);
                    } else {
                        aVar = aVar3;
                        z2 = false;
                        z8 = true;
                    }
                    oVar2.s(z2);
                    aVar.invoke(x.t.f35249a, oVar2, 6);
                    oVar2.s(z2);
                    com.google.android.recaptcha.internal.a.t(oVar2, z8, z2, z2);
                }
                break;
            case 3:
                l0.o oVar3 = (l0.o) obj;
                int iIntValue = ((Number) obj2).intValue();
                r4.k kVar = (r4.k) this.f24065c;
                if ((iIntValue & 11) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    l0.p.e(kVar, new b1.e(11, (v0.r) this.f24066d, kVar, (s4.l) this.f24067e), oVar3);
                    v6.a.a(kVar, (u0.c) this.f24064b, t0.f.b(oVar3, -497631156, new f0.a0(10, (s4.k) this.f24068f, kVar)), oVar3, 456);
                }
                break;
            default:
                ((Number) obj2).intValue();
                cf.v.c((r4.a0) this.f24065c, (String) this.f24064b, (kg.c) this.f24066d, (kg.c) this.f24067e, (kg.c) this.f24068f, (l0.o) obj, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(r4.k kVar, u0.g gVar, v0.r rVar, s4.l lVar, s4.k kVar2) {
        super(2);
        this.f24065c = kVar;
        this.f24064b = gVar;
        this.f24066d = rVar;
        this.f24067e = lVar;
        this.f24068f = kVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(r4.a0 a0Var, String str, kg.c cVar, kg.c cVar2, kg.c cVar3, kg.c cVar4, kg.c cVar5, int i4) {
        super(2);
        this.f24065c = a0Var;
        this.f24064b = str;
        this.f24066d = cVar;
        this.f24067e = cVar2;
        this.f24068f = cVar5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(t0.a aVar, t0.a aVar2, t0.a aVar3, t0.a aVar4, t0.a aVar5) {
        super(2);
        this.f24065c = aVar;
        this.f24066d = aVar2;
        this.f24064b = aVar3;
        this.f24067e = aVar4;
        this.f24068f = aVar5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(x0.o oVar, t0.a aVar, kg.f fVar, x.h1 h1Var, b7 b7Var, int i4) {
        super(2);
        this.f24065c = oVar;
        this.f24064b = aVar;
        this.f24066d = fVar;
        this.f24067e = h1Var;
        this.f24068f = b7Var;
    }
}
