package d0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final vf.g f19087a;

    static {
        wf.t tVar = wf.t.f35060a;
        f19087a = new vf.g(tVar, tVar);
    }

    public static final void a(a2.g gVar, List list, l0.o oVar, int i4) {
        oVar.X(-1794596951);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a2.e eVar = (a2.e) list.get(i10);
            kg.f fVar = (kg.f) eVar.f72a;
            int i11 = eVar.f73b;
            int i12 = eVar.f74c;
            h hVar = h.f19072b;
            oVar.W(-1323940314);
            int i13 = oVar.P;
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
            l0.p.V(hVar, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar2 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar, i13, hVar2);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            fVar.invoke(gVar.subSequence(i11, i12).f79a, oVar, 0);
            oVar.s(false);
            oVar.s(true);
            oVar.s(false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new i(gVar, i4, 0, list);
        }
    }
}
