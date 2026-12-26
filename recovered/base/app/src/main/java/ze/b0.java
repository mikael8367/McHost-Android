package ze;

import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.pj;
import cf.t5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.t1;
import l0.e1;
import l0.h2;
import l0.i2;
import l0.r1;
import q1.v0;
import x.a1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zg.d f37249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f37250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f37251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f37252e;

    public /* synthetic */ b0(zg.d dVar, u uVar, h2 h2Var, l0.t0 t0Var, int i4) {
        this.f37248a = i4;
        this.f37249b = dVar;
        this.f37250c = uVar;
        this.f37251d = h2Var;
        this.f37252e = t0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        int i4 = this.f37248a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                x.t Card = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Card, "$this$Card");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                    return rVar;
                }
                x0.l lVar = x0.l.f35300a;
                x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, 20);
                x.d dVar = x.i.f35174a;
                x.f fVar = new x.f(12);
                oVar.W(-483455358);
                q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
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
                aVarH.invoke(new r1(oVar), oVar, 0);
                oVar.W(2058660585);
                of.f0.g(t5.i(), null, androidx.compose.foundation.layout.c.l(lVar, 32), of.k.f28729f, oVar, 3504, 0);
                String strF = qf.c.f(R.string.t_aa157f1a8d, "Better servers, together");
                i2 i2Var = d7.f24060a;
                a7.b(strF, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24013g, oVar, 0, 0, 65534);
                a7.b(qf.c.f(R.string.t_4363e7e39c, "Share startup results and errors to improve plugin and modpack compatibility. Worlds, chat and passwords stay private."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                x0.f fVar2 = x0.b.F;
                oVar.W(693286680);
                q1.h0 h0VarA2 = a1.a(x.i.f35174a, fVar2, oVar);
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
                String strF2 = qf.c.f(R.string.t_a1937c11f4, "Automatic reports");
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                a7.b(strF2, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24015i, oVar, 0, 0, 65532);
                boolean zBooleanValue = ((Boolean) this.f37251d.getValue()).booleanValue();
                oVar.W(-1746271574);
                zg.d dVar2 = this.f37249b;
                boolean zI = oVar.i(dVar2);
                u uVar = this.f37250c;
                boolean zI2 = zI | oVar.i(uVar);
                Object objM = oVar.M();
                if (zI2 || objM == l0.k.f26310a) {
                    objM = new af.h0(13, (Object) dVar2, (Object) uVar, this.f37252e);
                    oVar.i0(objM);
                }
                oVar.s(false);
                of.f0.n(zBooleanValue, (kg.c) objM, null, false, null, null, oVar, 0, 124);
                l.c.w(oVar, false, true, false, false);
                l.c.w(oVar, false, true, false, false);
                return rVar;
            default:
                y.c item = (y.c) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    t1.c(null, of.h0.a(22), t1.u(of.k.f28725b, oVar2), null, pj.b(1, of.k.f28727d), t0.f.b(oVar2, -1199353418, new b0(this.f37249b, this.f37250c, this.f37251d, this.f37252e, 0)), oVar2, 221184, 9);
                }
                return rVar;
        }
    }
}
