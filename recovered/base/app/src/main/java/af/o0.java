package af;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.List;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o0 implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f724f;

    public /* synthetic */ o0(n2 n2Var, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, xe.g gVar, zg.d dVar) {
        this.f719a = 1;
        this.f723e = dVar;
        this.f724f = n2Var;
        this.C = gVar;
        this.f720b = t0Var;
        this.f721c = t0Var2;
        this.f722d = t0Var3;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:85:0x031c  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        switch (this.f719a) {
            case 0:
                ug.c0 c0Var = (ug.c0) this.f723e;
                l0.t0 t0Var = (l0.t0) this.f720b;
                l0.t0 t0Var2 = (l0.t0) this.f721c;
                jf.i iVar = (jf.i) this.C;
                l0.t0 t0Var3 = (l0.t0) this.f722d;
                l0.t0 t0Var4 = (l0.t0) this.f724f;
                c.s(c0Var, t0Var, t0Var2, iVar, ((Double) obj).doubleValue(), ((Double) obj2).doubleValue());
                t0Var3.setValue(null);
                t0Var4.setValue(Boolean.FALSE);
                break;
            case 1:
                zg.d dVar = (zg.d) this.f723e;
                n2 n2Var = (n2) this.f724f;
                xe.g gVar = (xe.g) this.C;
                l0.t0 t0Var5 = (l0.t0) this.f720b;
                l0.t0 t0Var6 = (l0.t0) this.f721c;
                l0.t0 t0Var7 = (l0.t0) this.f722d;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-1224400529);
                    boolean zI = oVar.i(dVar) | oVar.i(n2Var) | oVar.g(gVar);
                    Object objM = oVar.M();
                    if (zI || objM == l0.k.f26310a) {
                        k0 k0Var = new k0(n2Var, t0Var5, t0Var6, t0Var7, gVar, dVar);
                        oVar.i0(k0Var);
                        objM = k0Var;
                    }
                    oVar.s(false);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, c.f467u, oVar, 805306368, 510);
                }
                return vf.r.f34459a;
            case 2:
                d1.f fVar = (d1.f) this.f723e;
                bf.d2 d2Var = (bf.d2) this.f720b;
                Context context = (Context) this.f721c;
                String str3 = (String) this.f722d;
                bf.g3 g3Var = (bf.g3) this.f724f;
                bf.p3 p3Var = (bf.p3) this.C;
                l0.o oVar2 = (l0.o) obj;
                int iIntValue = ((Integer) obj2).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                if ((iIntValue & 3) != 2 || !oVar2.E()) {
                    x0.o oVarO = kb.a2.o(x0.l.f35300a, kb.a2.l(oVar2));
                    oVar2.W(-483455358);
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i4 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarO);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar2, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_c5b4388de9);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "Invitation QR code";
                        }
                    } else {
                        str = "Invitation QR code";
                    }
                    f9.f.c(fVar, str, androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 220), oVar2, 384, 248);
                    a7.b(d2Var.f2397b, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI = context3.getString(R.string.t_27de53077e);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 == null) {
                            str2 = "Single use. Access remains until revoked.";
                        }
                    } else {
                        str2 = "Single use. Access remains until revoked.";
                    }
                    a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                    oVar2.W(-1633490746);
                    boolean zI2 = oVar2.i(context) | oVar2.g(str3);
                    Object objM2 = oVar2.M();
                    if (zI2 || objM2 == o0Var) {
                        objM2 = new bf.s2(0, context, str3);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM2, null, false, null, null, null, null, bf.a.I, oVar2, 805306368, 510);
                    oVar2.W(-1746271574);
                    boolean zI3 = oVar2.i(g3Var) | oVar2.i(p3Var) | oVar2.g(d2Var);
                    Object objM3 = oVar2.M();
                    if (zI3 || objM3 == o0Var) {
                        objM3 = new r0(8, g3Var, p3Var, d2Var);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM3, null, false, null, null, null, null, bf.a.J, oVar2, 805306368, 510);
                    l.c.w(oVar2, false, true, false, false);
                    break;
                } else {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            case 3:
                l0.x0 x0Var = (l0.x0) this.f723e;
                l0.t0 t0Var8 = (l0.t0) this.f720b;
                l0.t0 t0Var9 = (l0.t0) this.f721c;
                l0.t0 t0Var10 = (l0.t0) this.f722d;
                l0.t0 t0Var11 = (l0.t0) this.f724f;
                l0.x0 x0Var2 = (l0.x0) this.C;
                int iIntValue2 = ((Integer) obj).intValue();
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                x0Var.i(iIntValue2);
                t0Var8.setValue(bool);
                lf.u2.B(t0Var9, true);
                Boolean bool2 = Boolean.FALSE;
                t0Var10.setValue(bool2);
                t0Var11.setValue(bool2);
                lf.u2.L(x0Var2, 3);
                break;
            case 4:
                ((Integer) obj2).getClass();
                lf.x.w0((kg.a) this.f723e, (kg.c) this.f720b, (gf.l2) this.f721c, (gf.z) this.f722d, (kg.c) this.f724f, (kg.a) this.C, (l0.o) obj, l0.p.X(1));
                break;
            default:
                xe.g gVar2 = (xe.g) this.f723e;
                l0.t0 t0Var12 = (l0.t0) this.f720b;
                l0.t0 t0Var13 = (l0.t0) this.f721c;
                l0.t0 t0Var14 = (l0.t0) this.f722d;
                l0.t0 t0Var15 = (l0.t0) this.f724f;
                l0.t0 t0Var16 = (l0.t0) this.C;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarO2 = kb.a2.o(androidx.compose.foundation.layout.c.i(x0.l.f35300a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 450, 1), kb.a2.l(oVar3));
                    oVar3.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i10 = oVar3.P;
                    l0.e1 e1VarO2 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarO2);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar3);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar3);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar3, i10, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar3), oVar3, 2058660585);
                    boolean zBooleanValue = ((Boolean) t0Var12.getValue()).booleanValue();
                    oVar3.W(5004770);
                    Object objM4 = oVar3.M();
                    l0.o0 o0Var2 = l0.k.f26310a;
                    if (objM4 == o0Var2) {
                        objM4 = new lf.g2(t0Var12, 16);
                        oVar3.i0(objM4);
                    }
                    kg.c cVar = (kg.c) objM4;
                    oVar3.s(false);
                    List list = (List) t0Var13.getValue();
                    oVar3.W(5004770);
                    Object objM5 = oVar3.M();
                    if (objM5 == o0Var2) {
                        objM5 = new lf.g2(t0Var13, 17);
                        oVar3.i0(objM5);
                    }
                    kg.c cVar2 = (kg.c) objM5;
                    oVar3.s(false);
                    String str4 = (String) t0Var14.getValue();
                    oVar3.W(5004770);
                    Object objM6 = oVar3.M();
                    if (objM6 == o0Var2) {
                        objM6 = new lf.g2(t0Var14, 18);
                        oVar3.i0(objM6);
                    }
                    oVar3.s(false);
                    x6.t(zBooleanValue, cVar, list, cVar2, str4, (kg.c) objM6, gVar2.f35966n, !((Boolean) t0Var15.getValue()).booleanValue(), false, false, oVar3, 199728, 768);
                    String str5 = (String) t0Var16.getValue();
                    if (str5 == null) {
                        oVar3.W(-1644872712);
                    } else {
                        oVar3.W(-1644872711);
                        a7.b(str5, null, of.k.f28748z, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                    }
                    oVar3.s(false);
                    l.c.w(oVar3, false, true, false, false);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ o0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i4) {
        this.f719a = i4;
        this.f723e = obj;
        this.f720b = obj2;
        this.f721c = obj3;
        this.f722d = obj4;
        this.f724f = obj5;
        this.C = obj6;
    }

    public /* synthetic */ o0(kg.a aVar, kg.c cVar, gf.l2 l2Var, gf.z zVar, kg.c cVar2, kg.a aVar2, int i4) {
        this.f719a = 4;
        this.f723e = aVar;
        this.f720b = cVar;
        this.f721c = l2Var;
        this.f722d = zVar;
        this.f724f = cVar2;
        this.C = aVar2;
    }

    public /* synthetic */ o0(ug.c0 c0Var, l0.t0 t0Var, l0.t0 t0Var2, jf.i iVar, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f719a = 0;
        this.f723e = c0Var;
        this.f720b = t0Var;
        this.f721c = t0Var2;
        this.C = iVar;
        this.f722d = t0Var3;
        this.f724f = t0Var4;
    }
}
