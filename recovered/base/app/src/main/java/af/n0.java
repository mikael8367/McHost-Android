package af;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import cf.cc;
import cf.n5;
import cf.n7;
import cf.x7;
import cf.x8;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.i4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n0 implements kg.f {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f697a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f702f;

    public /* synthetic */ n0(kg.e eVar, l0.t0 t0Var, gf.l lVar, gf.z zVar, String str, cc ccVar, l0.t0 t0Var2, x8 x8Var, n7 n7Var, x7 x7Var) {
        this.f700d = eVar;
        this.f698b = t0Var;
        this.f701e = lVar;
        this.f702f = zVar;
        this.C = str;
        this.D = ccVar;
        this.f699c = t0Var2;
        this.E = x8Var;
        this.F = n7Var;
        this.G = x7Var;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x015a  */
    /* JADX WARN: Code duplicated, block: B:95:0x037d  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        boolean z2;
        String str2;
        Object objI;
        String str3;
        Object objI2;
        boolean z8;
        Object objI3;
        l0.o oVar;
        switch (this.f697a) {
            case 0:
                x0.l lVar = x0.l.f35300a;
                l0.t0 t0Var = this.f698b;
                ArrayList arrayList = (ArrayList) this.E;
                ug.c0 c0Var = (ug.c0) this.F;
                jf.i iVar = (jf.i) this.G;
                l0.t0 t0Var2 = this.f699c;
                l0.t0 t0Var3 = (l0.t0) this.f700d;
                l0.t0 t0Var4 = (l0.t0) this.f701e;
                l0.t0 t0Var5 = (l0.t0) this.f702f;
                l0.t0 t0Var6 = (l0.t0) this.C;
                l0.t0 t0Var7 = (l0.t0) this.D;
                x.t ModalBottomSheet = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                kotlin.jvm.internal.m.f(ModalBottomSheet, "$this$ModalBottomSheet");
                if ((iIntValue & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI3 = context.getString(R.string.t_364519ea99);
                        } catch (Throwable th2) {
                            objI3 = n5.i(th2);
                        }
                        if (objI3 instanceof vf.h) {
                            objI3 = null;
                        }
                        str = (String) objI3;
                        if (str == null) {
                            str = "Saved places";
                        }
                    } else {
                        str = "Saved places";
                    }
                    float f10 = 20;
                    a7.b(str, androidx.compose.foundation.layout.a.j(lVar, f10), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24013g, oVar2, 48, 0, 65532);
                    String str4 = (String) t0Var.getValue();
                    x0.o oVarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.c.f1153a, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                    oVar2.W(5004770);
                    boolean zG = oVar2.g(t0Var);
                    Object objM = oVar2.M();
                    if (zG || objM == o0Var) {
                        objM = new z(t0Var, 1);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    i4.a(str4, (kg.c) objM, oVarL, false, null, c.f456i, null, c.j, null, null, null, false, null, null, null, true, 0, 0, null, null, null, oVar2, 102236544, 12582912, 8257208);
                    x0.o oVarL2 = androidx.compose.foundation.layout.a.l(x0.a.b(lVar, new f0.i(kb.a2.l(oVar2), false)), f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                    x.d dVar = x.i.f35174a;
                    q1.h0 h0VarA = x.a1.a(x8.b.e(8, oVar2, 693286680), x0.b.E, oVar2);
                    oVar2.W(-1323940314);
                    int i4 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarL2);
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
                    boolean z10 = ((String) t0Var3.getValue()) == null;
                    oVar2.W(5004770);
                    boolean zG2 = oVar2.g(t0Var3);
                    Object objM2 = oVar2.M();
                    if (zG2 || objM2 == o0Var) {
                        objM2 = new i0(t0Var3, 13);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    of.f0.f(z10, (kg.a) objM2, c.f457k, null, false, null, null, null, null, null, oVar2, 384, 4088);
                    oVar2.W(-1365166185);
                    for (vf.g gVar : n3.f714a) {
                        String str5 = (String) gVar.f34445a;
                        String str6 = (String) gVar.f34446b;
                        boolean zA = kotlin.jvm.internal.m.a((String) t0Var3.getValue(), str5);
                        oVar2.W(-1633490746);
                        boolean zG3 = oVar2.g(t0Var3) | oVar2.g(str5);
                        Object objM3 = oVar2.M();
                        if (zG3 || objM3 == o0Var) {
                            z8 = false;
                            objM3 = new u0(str5, t0Var3, 0);
                            oVar2.i0(objM3);
                        } else {
                            z8 = false;
                        }
                        oVar2.s(z8);
                        of.f0.f(zA, (kg.a) objM3, t0.f.b(oVar2, 611440981, new g0(str6, 1)), null, false, t0.f.b(oVar2, -921595496, new g0(str5, 2)), null, null, null, null, oVar2, 196992, 4056);
                    }
                    l.c.w(oVar2, false, false, true, false);
                    oVar2.s(false);
                    if (((List) t0Var4.getValue()).isEmpty()) {
                        oVar2.W(1013316999);
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI2 = context2.getString(R.string.t_c774f2f25a);
                            } catch (Throwable th3) {
                                objI2 = n5.i(th3);
                            }
                            if (objI2 instanceof vf.h) {
                                objI2 = null;
                            }
                            str3 = (String) objI2;
                            if (str3 == null) {
                                str3 = "Hold the map to mark a place.";
                            }
                        } else {
                            str3 = "Hold the map to mark a place.";
                        }
                        a7.b(str3, androidx.compose.foundation.layout.a.j(lVar, f10), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 432, 0, 131064);
                        oVar2.s(false);
                    } else {
                        if (arrayList.isEmpty()) {
                            oVar2.W(1013322781);
                            Context context3 = qf.c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI = context3.getString(R.string.t_0ebb2b7330);
                                } catch (Throwable th4) {
                                    objI = n5.i(th4);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str2 = (String) objI;
                                if (str2 == null) {
                                    str2 = "No matching places.";
                                }
                            } else {
                                str2 = "No matching places.";
                            }
                            a7.b(str2, androidx.compose.foundation.layout.a.j(lVar, f10), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 432, 0, 131064);
                            z2 = false;
                        } else {
                            z2 = false;
                            oVar2.W(1348356227);
                        }
                        oVar2.s(z2);
                    }
                    x0.o oVarI = androidx.compose.foundation.layout.c.i(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 420, 1);
                    oVar2.W(-1224400529);
                    boolean zI = oVar2.i(arrayList) | oVar2.i(c0Var) | oVar2.g(iVar) | oVar2.g(t0Var2);
                    Object objM4 = oVar2.M();
                    if (zI || objM4 == o0Var) {
                        v0 v0Var = new v0(arrayList, c0Var, iVar, t0Var5, t0Var6, t0Var7, t0Var2);
                        oVar2.i0(v0Var);
                        objM4 = v0Var;
                    }
                    oVar2.s(false);
                    n5.a(oVarI, null, null, false, null, null, null, false, (kg.c) objM4, oVar2, 6, 254);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.g(lVar, 24));
                }
                break;
            default:
                kg.e eVar = (kg.e) this.f700d;
                l0.t0 t0Var8 = this.f698b;
                gf.l lVar2 = (gf.l) this.f701e;
                gf.z zVar = (gf.z) this.f702f;
                String str7 = (String) this.C;
                cc ccVar = (cc) this.D;
                l0.t0 t0Var9 = this.f699c;
                x8 x8Var = (x8) this.E;
                n7 n7Var = (n7) this.F;
                x7 x7Var = (x7) this.G;
                y.c item = (y.c) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    boolean z11 = ((gf.j) t0Var9.getValue()).d() && ((gf.j) t0Var9.getValue()).f22500m != null;
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    oVar3.W(-1224400529);
                    boolean zG4 = oVar3.g(eVar) | oVar3.g(t0Var8) | oVar3.i(lVar2) | oVar3.i(zVar) | oVar3.g(str7) | oVar3.i(ccVar);
                    Object objM5 = oVar3.M();
                    if (zG4 || objM5 == l0.k.f26310a) {
                        oVar = oVar3;
                        lf.g1 g1Var = new lf.g1(eVar, lVar2, zVar, str7, ccVar, t0Var8, 0);
                        oVar.i0(g1Var);
                        objM5 = g1Var;
                    } else {
                        oVar = oVar3;
                    }
                    oVar.s(false);
                    of.f0.a((kg.a) objM5, fillElement, z11, null, null, null, null, t0.f.b(oVar, 1916375114, new gf.y2(eVar, x8Var, n7Var, x7Var, t0Var9, 2)), oVar, 805306416, 504);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ n0(l0.t0 t0Var, ArrayList arrayList, ug.c0 c0Var, jf.i iVar, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7) {
        this.f698b = t0Var;
        this.E = arrayList;
        this.F = c0Var;
        this.G = iVar;
        this.f699c = t0Var2;
        this.f700d = t0Var3;
        this.f701e = t0Var4;
        this.f702f = t0Var5;
        this.C = t0Var6;
        this.D = t0Var7;
    }
}
