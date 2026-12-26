package kf;

import j0.a7;
import j0.c7;
import j0.d7;
import l0.e1;
import q1.v0;
import x.a1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f26074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1.f f26075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26076d;

    public /* synthetic */ z(String str, h1.f fVar, t0.a aVar, int i4, int i10) {
        this.f26073a = i10;
        this.f26076d = str;
        this.f26075c = fVar;
        this.f26074b = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f26073a;
        h1.f fVar = this.f26075c;
        String str = this.f26076d;
        vf.r rVar = vf.r.f34459a;
        t0.a aVar = this.f26074b;
        switch (i4) {
            case 0:
                ((Integer) obj2).getClass();
                h0.w(str, fVar, aVar, (l0.o) obj, l0.p.X(385));
                break;
            case 1:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, 14);
                    x.d dVar = x.i.f35174a;
                    float f10 = 10;
                    x.f fVar2 = new x.f(f10);
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar2, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarJ);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar3);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    x0.f fVar3 = x0.b.F;
                    x.f fVar4 = new x.f(f10);
                    oVar.W(693286680);
                    q1.h0 h0VarA2 = a1.a(fVar4, fVar3, oVar);
                    oVar.W(-1323940314);
                    int i11 = oVar.P;
                    e1 e1VarO2 = oVar.o();
                    t0.a aVarH2 = v0.h(lVar);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar);
                    l0.p.V(e1VarO2, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar, i11, hVar3);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    of.f0.g(this.f26075c, null, androidx.compose.foundation.layout.c.l(lVar, 20), of.k.f28729f, oVar, 3504, 0);
                    a7.b(this.f26076d, null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24015i, oVar, 196992, 0, 65498);
                    l.c.w(oVar, false, true, false, false);
                    aVar.invoke(x.t.f35249a, oVar, 6);
                    oVar.s(false);
                    com.google.android.recaptcha.internal.a.t(oVar, true, false, false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                lf.x.u(str, fVar, aVar, (l0.o) obj, l0.p.X(385));
                break;
        }
        return rVar;
    }

    public /* synthetic */ z(t0.a aVar, h1.f fVar, String str) {
        this.f26073a = 1;
        this.f26074b = aVar;
        this.f26075c = fVar;
        this.f26076d = str;
    }
}
