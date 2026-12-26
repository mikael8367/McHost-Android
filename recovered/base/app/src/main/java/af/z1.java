package af;

import cf.dc;
import cf.l7;
import cf.m7;
import cf.n7;
import cf.o7;
import cf.x7;
import cf.x8;
import cf.y8;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends kotlin.jvm.internal.n implements kg.g {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f954a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f959f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(ArrayList arrayList, ug.c0 c0Var, jf.i iVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4) {
        super(4);
        this.f956c = arrayList;
        this.f957d = c0Var;
        this.f958e = iVar;
        this.f955b = t0Var;
        this.f959f = t0Var2;
        this.C = t0Var3;
        this.D = t0Var4;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        boolean z2;
        boolean z8;
        y8 y8Var;
        int i4 = this.f954a;
        vf.r rVar = vf.r.f34459a;
        l0.o0 o0Var = l0.k.f26310a;
        Object obj5 = this.C;
        Object obj6 = this.f959f;
        List list = this.f956c;
        Object obj7 = this.D;
        Object obj8 = this.f958e;
        Object obj9 = this.f957d;
        switch (i4) {
            case 0:
                l0.t0 t0Var = (l0.t0) obj5;
                y.c cVar = (y.c) obj;
                int iIntValue = ((Number) obj2).intValue();
                l0.o oVar = (l0.o) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i10 = (iIntValue2 & 14) == 0 ? iIntValue2 | (oVar.g(cVar) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 112) == 0) {
                    i10 |= oVar.e(iIntValue) ? 32 : 16;
                }
                if ((i10 & 731) == 146 && oVar.E()) {
                    oVar.Q();
                } else {
                    c3 c3Var = (c3) ((ArrayList) list).get(iIntValue);
                    oVar.W(-1112463178);
                    oVar.W(-1224400529);
                    boolean zI = oVar.i((ug.c0) obj9) | oVar.g((jf.i) obj8) | oVar.g(c3Var);
                    Object objM = oVar.M();
                    if (zI || objM == o0Var) {
                        j1 j1Var = new j1(c3Var, (ug.c0) obj9, this.f955b, (l0.t0) obj6, (jf.i) obj8, t0Var);
                        oVar.i0(j1Var);
                        objM = j1Var;
                    }
                    oVar.s(false);
                    x0.o oVarF = androidx.compose.foundation.a.f(x0.l.f35300a, false, null, null, (kg.a) objM, 7);
                    float f10 = j0.s2.f24545a;
                    j0.x2.a(t0.f.b(oVar, 1421153213, new k1(c3Var, 0)), oVarF, t0.f.b(oVar, 146229658, new k1(c3Var, 1)), t0.f.b(oVar, 1152910905, new k1(c3Var, 2)), t0.f.b(oVar, -2135375144, new m1((l0.t0) obj7, c3Var, t0Var)), j0.s2.a(of.k.f28725b, oVar, 510), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar, 224262, 388);
                    oVar.s(false);
                }
                break;
            default:
                y.c cVar2 = (y.c) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                l0.o oVar2 = (l0.o) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                kg.e eVar = (kg.e) obj7;
                x8 x8Var = (x8) obj9;
                int i11 = (iIntValue4 & 14) == 0 ? iIntValue4 | (oVar2.g(cVar2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 112) == 0) {
                    i11 |= oVar2.e(iIntValue3) ? 32 : 16;
                }
                if ((i11 & 731) == 146 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    dc dcVar = (dc) list.get(iIntValue3);
                    oVar2.W(99875700);
                    Long lC0 = sg.r.c0(dcVar.f3521b);
                    l0.t0 t0Var2 = this.f955b;
                    dc dcVar2 = ((gf.j) t0Var2.getValue()).j;
                    boolean zA = kotlin.jvm.internal.m.a(dcVar2 != null ? dcVar2.f3521b : null, dcVar.f3521b);
                    boolean z10 = !((gf.j) t0Var2.getValue()).f22498k;
                    int[] iArr = o7.f4494a;
                    if (x8Var == null || x8Var.f5254b == null || (!((y8Var = x8Var.f5253a) == y8.f5338a || y8Var == y8.f5339b) || lC0 == null)) {
                        z2 = false;
                    } else {
                        Long l10 = x8Var.f5257e;
                        long jLongValue = lC0.longValue();
                        if (l10 != null && l10.longValue() == jLongValue) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (((String) obj8) != null) {
                        m7 label = o7.c(x8Var, ((n7) obj6).f4409a, lC0);
                        x7 x7Var = (x7) obj5;
                        kotlin.jvm.internal.m.f(label, "label");
                        l7 l7Var = label.f4309a;
                        if ((l7Var == l7.f4214e || l7Var == l7.f4213d) && x7Var == null) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                    } else {
                        z8 = false;
                    }
                    oVar2.W(-1633490746);
                    boolean zG = oVar2.g(eVar) | oVar2.i(dcVar);
                    Object objM2 = oVar2.M();
                    if (zG || objM2 == o0Var) {
                        objM2 = new bf.v2(4, eVar, dcVar);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    lf.x.X(dcVar, zA, z10, z2, z8, (kg.a) objM2, oVar2, 0);
                    oVar2.s(false);
                }
                break;
        }
        return rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(List list, x8 x8Var, String str, n7 n7Var, x7 x7Var, kg.e eVar, l0.t0 t0Var) {
        super(4);
        this.f956c = list;
        this.f957d = x8Var;
        this.f958e = str;
        this.f959f = n7Var;
        this.C = x7Var;
        this.D = eVar;
        this.f955b = t0Var;
    }
}
