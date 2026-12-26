package lf;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s5 extends kotlin.jvm.internal.n implements kg.g {
    public final /* synthetic */ l0.h2 C;
    public final /* synthetic */ l0.h2 D;
    public final /* synthetic */ l0.t0 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f27519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f27520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.c f27522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gf.l2 f27523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.h2 f27524f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(List list, kg.c cVar, Context context, kg.c cVar2, gf.l2 l2Var, l0.h2 h2Var, l0.h2 h2Var2, l0.h2 h2Var3, l0.t0 t0Var) {
        super(4);
        this.f27519a = list;
        this.f27520b = cVar;
        this.f27521c = context;
        this.f27522d = cVar2;
        this.f27523e = l2Var;
        this.f27524f = h2Var;
        this.C = h2Var2;
        this.D = h2Var3;
        this.E = t0Var;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i4;
        y.c cVar = (y.c) obj;
        int iIntValue = ((Number) obj2).intValue();
        l0.o oVar = (l0.o) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 14) == 0) {
            i4 = (oVar.g(cVar) ? 4 : 2) | iIntValue2;
        } else {
            i4 = iIntValue2;
        }
        if ((iIntValue2 & 112) == 0) {
            i4 |= oVar.e(iIntValue) ? 32 : 16;
        }
        if ((i4 & 731) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            xe.g gVar = (xe.g) this.f27519a.get(iIntValue);
            oVar.W(-1599038762);
            xe.i iVar = xe.i.f35980a;
            Map map = (Map) this.f27524f.getValue();
            String str = gVar.f35954a;
            Float f10 = (Float) map.get(str);
            String str2 = (String) ((Map) this.C.getValue()).get(str);
            boolean zContains = ((Set) this.D.getValue()).contains(str);
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = p5.f27334b;
                oVar.i0(objM);
            }
            kg.a aVar = (kg.a) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == o0Var) {
                objH = p5.f27335c;
                oVar.i0(objH);
            }
            kg.a aVar2 = (kg.a) objH;
            oVar.s(false);
            oVar.W(-1633490746);
            kg.c cVar2 = this.f27520b;
            boolean zG = oVar.g(cVar2) | oVar.g(gVar);
            Object objM2 = oVar.M();
            if (zG || objM2 == o0Var) {
                objM2 = new i5(cVar2, gVar, 2);
                oVar.i0(objM2);
            }
            kg.a aVar3 = (kg.a) objM2;
            oVar.s(false);
            oVar.W(-1633490746);
            boolean zG2 = oVar.g(gVar);
            Object objM3 = oVar.M();
            if (zG2 || objM3 == o0Var) {
                objM3 = new k5(gVar, this.E, 2);
                oVar.i0(objM3);
            }
            kg.a aVar4 = (kg.a) objM3;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH2 == o0Var) {
                objH2 = p5.f27336d;
                oVar.i0(objH2);
            }
            kg.a aVar5 = (kg.a) objH2;
            oVar.s(false);
            oVar.W(-1633490746);
            kg.c cVar3 = this.f27522d;
            boolean zG3 = oVar.g(cVar3) | oVar.g(gVar);
            Object objM4 = oVar.M();
            if (zG3 || objM4 == o0Var) {
                objM4 = new i5(cVar3, gVar, 3);
                oVar.i0(objM4);
            }
            kg.a aVar6 = (kg.a) objM4;
            oVar.s(false);
            oVar.W(-1633490746);
            gf.l2 l2Var = this.f27523e;
            boolean zI = oVar.i(l2Var) | oVar.g(gVar);
            Object objM5 = oVar.M();
            if (zI || objM5 == o0Var) {
                objM5 = new h5(l2Var, gVar, 3);
                oVar.i0(objM5);
            }
            oVar.s(false);
            x.K(gVar, iVar, aVar, aVar2, aVar3, aVar4, f10, str2, false, zContains, null, null, null, aVar5, this.f27521c, null, false, null, aVar6, (kg.a) objM5, null, null, false, null, null, false, false, null, null, false, null, null, null, null, null, null, null, null, null, false, oVar, 100666800, 3510, 2146664448, 511);
            oVar.s(false);
        }
        return vf.r.f34459a;
    }
}
