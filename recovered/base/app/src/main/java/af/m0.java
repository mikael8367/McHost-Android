package af;

import cf.x5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f678b;

    public /* synthetic */ m0(o3 o3Var, int i4) {
        this.f677a = i4;
        this.f678b = o3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f677a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(x0.l.f35300a, 12);
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    o3 o3Var = this.f678b;
                    a7.b(o3Var.f732b, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                    a7.b("X " + ((int) o3Var.f733c) + "  Y " + ((int) o3Var.f734d) + "  Z " + ((int) o3Var.f735e), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    of.f0.g(x5.j(), qf.c.b(new Object[]{this.f678b.f732b}, R.string.t_f69ba51121, "Center on %1$s"), androidx.compose.foundation.layout.a.j(x0.l.f35300a, 5), of.k.f28724a, oVar2, 3456, 0);
                }
                break;
            default:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    a7.b(this.f678b.f732b, androidx.compose.foundation.layout.a.l(x0.l.f35300a, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar3.l(d7.f24060a)).f24020o, oVar3, 432, 3072, 57336);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
