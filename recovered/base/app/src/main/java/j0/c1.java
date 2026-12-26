package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f23984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x.t0 f23985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f23986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f23987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0.a f23988e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(float f10, x.t0 t0Var, kg.e eVar, long j, t0.a aVar, long j10) {
        super(2);
        this.f23984a = f10;
        this.f23985b = t0Var;
        this.f23986c = eVar;
        this.f23987d = j;
        this.f23988e = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        int iIntValue = ((Number) obj2).intValue();
        x0.g gVar = x0.b.f35287d;
        if ((iIntValue & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            float f10 = this.f23984a;
            x0.l lVar = x0.l.f35300a;
            x0.o oVarI = androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.b(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, 1), this.f23985b);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarI);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(b1.f23943b, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            oVar.W(651014582);
            kg.e eVar = this.f23986c;
            if (eVar != null) {
                x0.o oVarC = androidx.compose.ui.layout.a.c(lVar, "leadingIcon");
                oVar.W(733328855);
                q1.h0 h0VarC = x.n.c(gVar, false, oVar);
                oVar.W(-1323940314);
                int i10 = oVar.P;
                l0.e1 e1VarO2 = oVar.o();
                t0.a aVarH2 = q1.v0.h(oVarC);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC, hVar, oVar);
                l0.p.V(e1VarO2, hVar2, oVar);
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                    l.c.r(i10, oVar, i10, hVar3);
                }
                l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                if (eVar != null) {
                    oVar.W(1725997437);
                    l0.p.a(s1.f24544a.a(new d1.u(this.f23987d)), eVar, oVar, 0);
                    oVar.s(false);
                } else {
                    oVar.W(1725997699);
                    oVar.s(false);
                }
                l.c.w(oVar, false, true, false, false);
            }
            oVar.s(false);
            x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.ui.layout.a.c(lVar, "label"), h1.f24174a, 0);
            x.d dVar = x.i.f35174a;
            x0.f fVar = x0.b.F;
            oVar.W(693286680);
            q1.h0 h0VarA = x.a1.a(dVar, fVar, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO3 = oVar.o();
            t0.a aVarH3 = q1.v0.h(oVarK);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, hVar, oVar);
            l0.p.V(e1VarO3, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar3);
            }
            l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
            this.f23988e.invoke(oVar, 0);
            oVar.s(false);
            oVar.s(true);
            oVar.s(false);
            oVar.s(false);
            oVar.W(-313041276);
            oVar.s(false);
            com.google.android.recaptcha.internal.a.t(oVar, false, true, false);
        }
        return vf.r.f34459a;
    }
}
