package lf;

import androidx.compose.foundation.layout.FillElement;
import cf.dc;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x0 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t1.r0 f27740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e.h f27743e;

    public /* synthetic */ x0(t1.r0 r0Var, String str, l0.t0 t0Var, e.h hVar, int i4) {
        this.f27739a = i4;
        this.f27740b = r0Var;
        this.f27741c = str;
        this.f27742d = t0Var;
        this.f27743e = hVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        boolean z2;
        int i4 = this.f27739a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                y.c item = (y.c) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    j0.t1.c(null, null, null, null, null, t0.f.b(oVar, 1223473738, new x0(this.f27740b, this.f27741c, this.f27742d, this.f27743e, 1)), oVar, 196608, 31);
                }
                break;
            default:
                x.t Card = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(Card, "$this$Card");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(x0.l.f35300a, 16);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(8);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    l0.t0 t0Var = this.f27742d;
                    dc dcVar = ((gf.j) t0Var.getValue()).j;
                    kotlin.jvm.internal.m.c(dcVar);
                    j0.a7.b(qf.c.b(new Object[]{dcVar.j.f5396b}, R.string.mp_manual_steps, "1. Open this release on CurseForge and download its file %1$s.\n2. Come back here and choose the downloaded file. McHost checks it and sets up the server."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                    l0.o oVar3 = oVar2;
                    oVar3.W(-1224400529);
                    t1.r0 r0Var = this.f27740b;
                    boolean zI = oVar3.i(r0Var);
                    String str = this.f27741c;
                    boolean zG = zI | oVar3.g(str) | oVar3.g(t0Var);
                    Object objM = oVar3.M();
                    l0.o0 o0Var = l0.k.f26310a;
                    if (zG || objM == o0Var) {
                        objM = new af.r0(23, r0Var, str, t0Var);
                        oVar3.i0(objM);
                    }
                    oVar3.s(false);
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    of.f0.j((kg.a) objM, fillElement, false, null, null, null, null, null, q.X, oVar3, 805306416, 508);
                    boolean z8 = !((gf.j) t0Var.getValue()).f22501n;
                    oVar3.W(5004770);
                    e.h hVar2 = this.f27743e;
                    boolean zI2 = oVar3.i(hVar2);
                    Object objM2 = oVar3.M();
                    if (zI2 || objM2 == o0Var) {
                        objM2 = new bf.a0(hVar2, 4);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(false);
                    of.f0.j((kg.a) objM2, fillElement, z8, null, null, null, null, null, q.Y, oVar3, 805306416, 504);
                    if (((gf.j) t0Var.getValue()).f22501n) {
                        oVar3.W(1646686092);
                        z2 = false;
                        jf.a.b(null, null, oVar3, 0, 3);
                    } else {
                        z2 = false;
                        oVar3.W(-492327166);
                    }
                    oVar3.s(z2);
                    String str2 = ((gf.j) t0Var.getValue()).f22500m;
                    if (str2 == null) {
                        oVar3.W(-492272266);
                    } else {
                        oVar3.W(-492272265);
                        j0.a7.b(qf.c.b(new Object[]{str2}, R.string.mp_manual_chosen, "Chosen: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(j0.d7.f24060a)).f24017l, oVar3, 0, 0, 65534);
                        oVar3 = oVar3;
                        z2 = false;
                    }
                    oVar3.s(z2);
                    l.c.w(oVar3, z2, true, z2, z2);
                }
                break;
        }
        return rVar;
    }
}
