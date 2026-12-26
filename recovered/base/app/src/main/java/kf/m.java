package kf;

import android.app.Activity;
import androidx.lifecycle.z0;
import cf.j3;
import df.y1;
import ef.b1;
import gf.h3;
import gf.l2;
import gf.p2;
import gf.s2;
import gf.v2;
import java.io.File;
import java.util.List;
import java.util.WeakHashMap;
import l0.e1;
import l0.h2;
import l0.r1;
import l0.t0;
import lf.z3;
import q1.v0;
import qf.f6;
import x.d1;
import x.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements kg.e {
    public final /* synthetic */ h2 C;
    public final /* synthetic */ h2 D;
    public final /* synthetic */ h2 E;
    public final /* synthetic */ h2 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f26012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f26014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f26015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26016f;

    public /* synthetic */ m(s0 s0Var, l2 l2Var, Activity activity, t0 t0Var, t0 t0Var2, t0 t0Var3, t0 t0Var4, t0 t0Var5, t0 t0Var6) {
        this.f26011a = 0;
        this.f26013c = s0Var;
        this.f26014d = l2Var;
        this.f26015e = activity;
        this.f26016f = t0Var;
        this.C = t0Var2;
        this.D = t0Var3;
        this.f26012b = t0Var4;
        this.E = t0Var5;
        this.F = t0Var6;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Object y1Var;
        l0.o oVar;
        boolean z2;
        int i4 = 12;
        switch (this.f26011a) {
            case 0:
                s0 s0Var = (s0) this.f26013c;
                l2 l2Var = (l2) this.f26014d;
                Activity activity = (Activity) this.f26015e;
                h2 h2Var = (h2) this.f26016f;
                h2 h2Var2 = this.C;
                h2 h2Var3 = this.D;
                t0 t0Var = this.f26012b;
                h2 h2Var4 = this.E;
                h2 h2Var5 = this.F;
                l0.o oVar2 = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                if ((iIntValue & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else if (kotlin.jvm.internal.m.a(s0Var, m0.f26017d)) {
                    oVar2.W(-1754712229);
                    oVar2.W(-49441252);
                    WeakHashMap weakHashMap = i1.f35183v;
                    d1 d1Var = x.b.e(oVar2).f35193k;
                    oVar2.s(false);
                    we.c.c(oVar2, new x.x(d1Var, x.h.P));
                    oVar2.s(false);
                } else {
                    oVar2.W(-1754707621);
                    oVar2.W(-483455358);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(lVar);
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
                    l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
                    xe.l lVar2 = (xe.l) h2Var.getValue();
                    xe.l lVar3 = (xe.l) h2Var2.getValue();
                    List list = (List) h2Var3.getValue();
                    oVar2.W(5004770);
                    boolean zI = oVar2.i(l2Var);
                    Object objM = oVar2.M();
                    if (zI || objM == o0Var) {
                        oVar = oVar2;
                        y1Var = new y1(1, l2Var, l2.class, "selectTunnelRoute", "selectTunnelRoute(Lcom/mcdroid/data/model/TunnelRoutePreference;)V", 0, 8);
                        oVar.i0(y1Var);
                    } else {
                        y1Var = objM;
                        oVar = oVar2;
                    }
                    oVar.s(false);
                    h0.y(lVar2, lVar3, list, (kg.c) ((qg.e) y1Var), ((Boolean) t0Var.getValue()).booleanValue(), oVar, 0);
                    if (((Boolean) t0Var.getValue()).booleanValue() || ((Number) h2Var4.getValue()).longValue() <= 0) {
                        oVar.W(2094364845);
                        oVar.s(false);
                    } else {
                        oVar.W(898835283);
                        String strJ = j3.j(((Number) h2Var4.getValue()).longValue());
                        long jLongValue = ((Number) h2Var4.getValue()).longValue();
                        boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
                        oVar.W(5004770);
                        boolean zI2 = oVar.i(l2Var);
                        Object objM2 = oVar.M();
                        if (zI2 || objM2 == o0Var) {
                            objM2 = new s2(l2Var, 17);
                            oVar.i0(objM2);
                        }
                        oVar.s(false);
                        h0.x(strJ, jLongValue, zBooleanValue, (kg.a) objM2, oVar, 0);
                        oVar.s(false);
                    }
                    if (!kotlin.jvm.internal.m.a(s0Var, q0.f26040d) || ((Boolean) t0Var.getValue()).booleanValue()) {
                        z2 = false;
                        oVar.W(2095404461);
                        oVar.s(false);
                    } else {
                        oVar.W(2094469408);
                        ve.d0 d0Var = l2Var.f22559b;
                        t0 t0VarX = l0.p.x(d0Var.f34336s, Long.valueOf(d0Var.u()), null, oVar, 2);
                        t0 t0VarX2 = l0.p.x(l2Var.f22559b.f34335r, 0L, null, oVar, 2);
                        t0 t0VarY = l0.p.y(f6.f30645b, oVar);
                        boolean zBooleanValue2 = ((Boolean) t0Var.getValue()).booleanValue();
                        long jLongValue2 = ((Number) t0VarX.getValue()).longValue();
                        long j = l2Var.f22559b.f34327i;
                        long jLongValue3 = ((Number) t0VarX2.getValue()).longValue();
                        long jLongValue4 = ((Number) t0VarY.getValue()).longValue();
                        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
                        if (zBooleanValue2 || jLongValue3 > 0 || jLongValue2 <= 0 || jLongValue2 > j || (jLongValue4 > 0 && Math.abs((jCurrentTimeMillis + jLongValue2) - jLongValue4) < 120)) {
                            z2 = false;
                            oVar.W(2095382637);
                            oVar.s(false);
                        } else {
                            oVar.W(2094992471);
                            qf.t.a(l2Var.f22562c, "window_bar", oVar, 48);
                            long jLongValue5 = ((Number) t0VarX.getValue()).longValue();
                            boolean zBooleanValue3 = ((Boolean) h2Var5.getValue()).booleanValue();
                            oVar.W(-1633490746);
                            boolean zI3 = oVar.i(activity) | oVar.i(l2Var);
                            Object objM3 = oVar.M();
                            if (zI3 || objM3 == o0Var) {
                                objM3 = new p2(activity, l2Var);
                                oVar.i0(objM3);
                            }
                            kg.a aVar = (kg.a) objM3;
                            oVar.s(false);
                            oVar.W(5004770);
                            boolean zG = oVar.g(t0VarX);
                            Object objM4 = oVar.M();
                            if (zG || objM4 == o0Var) {
                                objM4 = new v2(t0VarX, 12);
                                oVar.i0(objM4);
                            }
                            z2 = false;
                            oVar.s(false);
                            i0.b(jLongValue5, zBooleanValue3, aVar, (kg.a) objM4, oVar, 0);
                            oVar.s(false);
                        }
                        oVar.s(z2);
                    }
                    l.c.w(oVar, z2, true, z2, z2);
                    oVar.s(z2);
                }
                break;
            case 1:
                zg.d dVar = (zg.d) this.f26013c;
                h3 h3Var = (h3) this.f26014d;
                xe.g gVar = (xe.g) this.f26015e;
                kg.a aVar2 = (kg.a) this.f26016f;
                t0 t0Var2 = this.f26012b;
                t0 t0Var3 = (t0) this.C;
                t0 t0Var4 = (t0) this.D;
                t0 t0Var5 = (t0) this.E;
                t0 t0Var6 = (t0) this.F;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    boolean z8 = !((Boolean) t0Var2.getValue()).booleanValue();
                    oVar3.W(-1224400529);
                    boolean zI4 = oVar3.i(dVar) | oVar3.i(h3Var) | oVar3.g(gVar) | oVar3.g(aVar2);
                    Object objM5 = oVar3.M();
                    if (zI4 || objM5 == l0.k.f26310a) {
                        z3 z3Var = new z3(dVar, t0Var3, t0Var4, t0Var5, t0Var2, h3Var, gVar, aVar2, t0Var6);
                        oVar3.i0(z3Var);
                        objM5 = z3Var;
                    }
                    oVar3.s(false);
                    of.f0.o((kg.a) objM5, null, z8, null, null, null, null, t0.f.b(oVar3, -1939048358, new b1(t0Var2, i4)), oVar3, 805306368, 506);
                }
                break;
            default:
                zg.d dVar2 = (zg.d) this.f26013c;
                gf.z zVar = (gf.z) this.f26014d;
                String str = (String) this.f26015e;
                File file = (File) this.f26016f;
                t0 t0Var7 = this.f26012b;
                t0 t0Var8 = (t0) this.C;
                t0 t0Var9 = (t0) this.D;
                t0 t0Var10 = (t0) this.E;
                t0 t0Var11 = (t0) this.F;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    oVar4.W(-1224400529);
                    boolean zI5 = oVar4.i(dVar2) | oVar4.i(zVar) | oVar4.g(str) | oVar4.i(file);
                    Object objM6 = oVar4.M();
                    if (zI5 || objM6 == l0.k.f26310a) {
                        z3 z3Var2 = new z3(t0Var7, zVar, str, file, dVar2, t0Var8, t0Var9, t0Var10, t0Var11);
                        oVar4.i0(z3Var2);
                        objM6 = z3Var2;
                    }
                    oVar4.s(false);
                    of.f0.o((kg.a) objM6, null, false, null, null, null, null, lf.x.f27733u, oVar4, 805306368, 510);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ m(zg.d dVar, z0 z0Var, Object obj, Object obj2, t0 t0Var, t0 t0Var2, t0 t0Var3, t0 t0Var4, t0 t0Var5, int i4) {
        this.f26011a = i4;
        this.f26013c = dVar;
        this.f26014d = z0Var;
        this.f26015e = obj;
        this.f26016f = obj2;
        this.f26012b = t0Var;
        this.C = t0Var2;
        this.D = t0Var3;
        this.E = t0Var4;
        this.F = t0Var5;
    }
}
