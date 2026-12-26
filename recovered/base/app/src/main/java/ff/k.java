package ff;

import androidx.datastore.preferences.protobuf.l1;
import androidx.room.p0;
import bf.b0;
import cf.nj;
import com.fatfrog.mchost.R;
import ea.z;
import kotlin.jvm.internal.m;
import l0.e1;
import l0.o;
import l0.o0;
import l0.p;
import l0.r1;
import lf.x;
import of.f0;
import q1.h0;
import q1.v0;
import vf.r;
import x.s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f21777b;

    public /* synthetic */ k(kg.c cVar, int i4) {
        this.f21776a = i4;
        this.f21777b = cVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f21776a;
        r rVar = r.f34459a;
        o0 o0Var = l0.k.f26310a;
        kg.c cVar = this.f21777b;
        switch (i4) {
            case 0:
                o oVar = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(5004770);
                    boolean zG = oVar.g(cVar);
                    Object objM = oVar.M();
                    if (zG || objM == o0Var) {
                        objM = new b0(cVar, 8);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    f0.o((kg.a) objM, null, false, null, null, null, null, g.f21763a, oVar, 805306368, 510);
                }
                break;
            case 1:
                o oVar2 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(5004770);
                    boolean zG2 = oVar2.g(cVar);
                    Object objM2 = oVar2.M();
                    if (zG2 || objM2 == o0Var) {
                        objM2 = new b0(cVar, 9);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    f0.o((kg.a) objM2, null, false, null, null, null, null, g.f21764b, oVar2, 805306368, 510);
                }
                break;
            default:
                o oVar3 = (o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(12);
                    oVar3.W(-483455358);
                    h0 h0VarA = s.a(fVar, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i10 = oVar3.P;
                    e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(x0.l.f35300a);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar);
                    } else {
                        oVar3.l0();
                    }
                    p.V(h0VarA, s1.j.f31847f, oVar3);
                    p.V(e1VarO, s1.j.f31846e, oVar3);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar3.O || !m.a(oVar3.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar3, i10, hVar);
                    }
                    aVarH.invoke(new r1(oVar3), oVar3, 0);
                    oVar3.W(2058660585);
                    h1.f fVarK = nj.k();
                    String strP = p0.p(R.string.play_mode_online, oVar3);
                    oVar3.W(5004770);
                    boolean zG3 = oVar3.g(cVar);
                    Object objM3 = oVar3.M();
                    if (zG3 || objM3 == o0Var) {
                        objM3 = new b0(cVar, 12);
                        oVar3.i0(objM3);
                    }
                    oVar3.s(false);
                    x.h0(fVarK, strP, true, (kg.a) objM3, oVar3, 384);
                    h1.f fVarJ = z.j();
                    String strP2 = p0.p(R.string.play_mode_home, oVar3);
                    oVar3.W(5004770);
                    boolean zG4 = oVar3.g(cVar);
                    Object objM4 = oVar3.M();
                    if (zG4 || objM4 == o0Var) {
                        objM4 = new b0(cVar, 13);
                        oVar3.i0(objM4);
                    }
                    oVar3.s(false);
                    x.h0(fVarJ, strP2, false, (kg.a) objM4, oVar3, 384);
                    if (wf.l.H(new ve.j[]{ve.j.f34370a, ve.j.f34371b, null}).contains(ve.j.f34372c)) {
                        oVar3.W(382696912);
                        h1.f fVarI = l1.i();
                        String strP3 = p0.p(R.string.play_mode_port_forwarding, oVar3);
                        oVar3.W(5004770);
                        boolean zG5 = oVar3.g(cVar);
                        Object objM5 = oVar3.M();
                        if (zG5 || objM5 == o0Var) {
                            objM5 = new b0(cVar, 14);
                            oVar3.i0(objM5);
                        }
                        oVar3.s(false);
                        x.h0(fVarI, strP3, false, (kg.a) objM5, oVar3, 384);
                    } else {
                        oVar3.W(-1021163074);
                    }
                    oVar3.s(false);
                    l.c.w(oVar3, false, true, false, false);
                }
                break;
        }
        return rVar;
    }
}
