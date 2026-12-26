package b0;

import cf.v;
import com.unity3d.services.UnityAdsConstants;
import d0.u1;
import d0.w1;
import kg.f;
import kotlin.jvm.internal.n;
import l0.o;
import l0.o0;
import l0.p;
import l0.t0;
import s.f0;
import t1.c1;
import u.q0;
import u.s0;
import v.i1;
import v.r0;
import w.k;
import x0.l;
import y1.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1803a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(w1 w1Var, boolean z2, k kVar) {
        super(3);
        this.f1805c = w1Var;
        this.f1804b = z2;
        this.f1806d = kVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.f1803a) {
            case 0:
                o oVar = (o) obj2;
                ((Number) obj3).intValue();
                oVar.W(-2124609672);
                oVar.W(-492369756);
                Object objM = oVar.M();
                if (objM == l0.k.f26310a) {
                    objM = f0.v(oVar);
                }
                oVar.s(false);
                x0.o oVarN = v.N(l.f35300a, this.f1804b, (k) objM, (q0) oVar.l(s0.f33169a), true, (g) this.f1805c, (kg.a) this.f1806d);
                oVar.s(false);
                return oVarN;
            default:
                o oVar2 = (o) obj2;
                ((Number) obj3).intValue();
                w1 w1Var = (w1) this.f1805c;
                oVar2.W(805428266);
                boolean z2 = ((r0) w1Var.f19238e.getValue()) == r0.f33811a || !(oVar2.l(c1.f32539k) == m2.l.f28119b);
                oVar2.W(753734506);
                boolean zG = oVar2.g(w1Var);
                Object objM2 = oVar2.M();
                o0 o0Var = l0.k.f26310a;
                if (zG || objM2 == o0Var) {
                    objM2 = new d(w1Var, 3);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                oVar2.W(-180460798);
                t0 t0VarR = p.R((kg.c) objM2, oVar2);
                oVar2.W(-492369756);
                Object objM3 = oVar2.M();
                if (objM3 == o0Var) {
                    v.p pVar = new v.p(new d0.n(t0VarR, 5));
                    oVar2.i0(pVar);
                    objM3 = pVar;
                }
                oVar2.s(false);
                i1 i1Var = (i1) objM3;
                oVar2.s(false);
                oVar2.W(511388516);
                boolean zG2 = oVar2.g(i1Var) | oVar2.g(w1Var);
                Object objM4 = oVar2.M();
                if (zG2 || objM4 == o0Var) {
                    objM4 = new u1(i1Var, w1Var);
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                x0.o oVarB = androidx.compose.foundation.gestures.a.b(l.f35300a, (u1) objM4, (r0) w1Var.f19238e.getValue(), null, this.f1804b && w1Var.f19235b.h() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z2, null, (k) this.f1806d);
                oVar2.s(false);
                return oVarB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z2, g gVar, kg.a aVar) {
        super(3);
        this.f1804b = z2;
        this.f1805c = gVar;
        this.f1806d = aVar;
    }
}
