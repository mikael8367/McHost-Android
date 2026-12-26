package bf;

import androidx.compose.foundation.layout.FillElement;
import cf.pj;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c4;
import j0.c7;
import j0.d7;
import j0.i4;
import j0.m6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p3 f2678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e.h f2679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2680e;

    public /* synthetic */ q2(l0.t0 t0Var, p3 p3Var, e.h hVar, l0.t0 t0Var2, int i4) {
        this.f2676a = i4;
        this.f2677b = t0Var;
        this.f2678c = p3Var;
        this.f2679d = hVar;
        this.f2680e = t0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x0232  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        l0.o0 o0Var;
        l0.t0 t0Var;
        boolean z2;
        e.h hVar;
        boolean zI;
        Object objM;
        int i4 = this.f2676a;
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
                    float f10 = 16;
                    of.l.c(null, null, new x.u0(f10, f10, f10, f10), t0.f.b(oVar, 114970920, new q2(this.f2677b, this.f2678c, this.f2679d, this.f2680e, 1)), oVar, 3456, 3);
                }
                break;
            default:
                x.t BlockCard = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a7.b(qf.c.f(R.string.t_d59b6abaa7, "Join a server"), null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24014h, oVar2, 384, 0, 65530);
                    float f11 = 8;
                    x0.l lVar = x0.l.f35300a;
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, f11));
                    l0.t0 t0Var2 = this.f2677b;
                    String str = (String) t0Var2.getValue();
                    d1.m0 m0VarA = of.h0.a(12);
                    c4 c4Var = c4.f23995a;
                    m6 m6VarC = c4.c(0L, 0L, 0L, 0L, 0L, 0L, of.k.f28729f, of.k.f28727d, 0L, 0L, 0L, oVar2, 2147477503);
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    oVar2.W(5004770);
                    Object objM2 = oVar2.M();
                    l0.o0 o0Var2 = l0.k.f26310a;
                    if (objM2 == o0Var2) {
                        objM2 = new af.z(t0Var2, 9);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    i4.a(str, (kg.c) objM2, fillElement, false, null, a.B, null, null, null, null, null, false, null, null, null, true, 0, 0, null, m0VarA, m6VarC, oVar2, 1573296, 12582912, 1966008);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 10));
                    x.d dVar = x.i.f35174a;
                    q1.h0 h0VarA = x.a1.a(x8.b.e(f11, oVar2, 693286680), x0.b.E, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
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
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar2);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    x.f0 f0Var = x.f0.f35158c;
                    String strF = qf.c.f(R.string.t_37a460a1de, "Add server");
                    oVar2.W(-1633490746);
                    p3 p3Var = this.f2678c;
                    boolean zI2 = oVar2.i(p3Var);
                    Object objM3 = oVar2.M();
                    if (!zI2) {
                        o0Var = o0Var2;
                        if (objM3 != o0Var) {
                            t0Var = t0Var2;
                        }
                        kg.a aVar = (kg.a) objM3;
                        oVar2.s(false);
                        l0.o0 o0Var3 = o0Var;
                        x0.o oVarB = f0Var.b(1.0f, true);
                        h1.f fVarF = androidx.datastore.preferences.protobuf.l1.f();
                        if (!((Boolean) this.f2680e.getValue()).booleanValue() || sg.k.s0((String) t0Var.getValue())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        float f12 = 48;
                        of.l.b(strF, aVar, oVarB, null, fVarF, z2, f12, false, false, oVar2, 1572864, 392);
                        String strF2 = qf.c.f(R.string.hr_scan, "Scan QR code");
                        oVar2.W(5004770);
                        hVar = this.f2679d;
                        zI = oVar2.i(hVar);
                        objM = oVar2.M();
                        if (zI || objM == o0Var3) {
                            objM = new a0(hVar, 1);
                            oVar2.i0(objM);
                        }
                        oVar2.s(false);
                        of.l.b(strF2, (kg.a) objM, f0Var.b(1.0f, true), of.a.Stone, pj.o(), false, f12, false, false, oVar2, 1575936, 416);
                        l.c.w(oVar2, false, true, false, false);
                    } else {
                        o0Var = o0Var2;
                    }
                    t0Var = t0Var2;
                    objM3 = new af.c0(8, p3Var, t0Var);
                    oVar2.i0(objM3);
                    kg.a aVar2 = (kg.a) objM3;
                    oVar2.s(false);
                    l0.o0 o0Var4 = o0Var;
                    x0.o oVarB2 = f0Var.b(1.0f, true);
                    h1.f fVarF2 = androidx.datastore.preferences.protobuf.l1.f();
                    if (((Boolean) this.f2680e.getValue()).booleanValue()) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    float f13 = 48;
                    of.l.b(strF, aVar2, oVarB2, null, fVarF2, z2, f13, false, false, oVar2, 1572864, 392);
                    String strF3 = qf.c.f(R.string.hr_scan, "Scan QR code");
                    oVar2.W(5004770);
                    hVar = this.f2679d;
                    zI = oVar2.i(hVar);
                    objM = oVar2.M();
                    if (zI) {
                        objM = new a0(hVar, 1);
                        oVar2.i0(objM);
                    } else {
                        objM = new a0(hVar, 1);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    of.l.b(strF3, (kg.a) objM, f0Var.b(1.0f, true), of.a.Stone, pj.o(), false, f13, false, false, oVar2, 1575936, 416);
                    l.c.w(oVar2, false, true, false, false);
                }
                break;
        }
        return rVar;
    }
}
