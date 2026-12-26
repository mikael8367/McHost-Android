package lf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.pj;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a5 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26675a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f26678d;

    public /* synthetic */ a5(int i4, int i10, kg.a aVar, boolean z2) {
        this.f26676b = i4;
        this.f26677c = z2;
        this.f26678d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0248  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        Object objI;
        switch (this.f26675a) {
            case 0:
                kg.a aVar = this.f26678d;
                int i4 = this.f26676b;
                boolean z2 = this.f26677c;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, 14);
                    x.d dVar = x.i.f35174a;
                    float f10 = 10;
                    x.f fVar = new x.f(f10);
                    oVar.W(-483455358);
                    x0.e eVar = x0.b.H;
                    q1.h0 h0VarA = x.s.a(fVar, eVar, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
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
                    s1.h hVar = s1.j.f31847f;
                    l0.p.V(h0VarA, hVar, oVar);
                    s1.h hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO, hVar2, oVar);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar3);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    x0.f fVar2 = x0.b.F;
                    oVar.W(693286680);
                    q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar2, oVar);
                    oVar.W(-1323940314);
                    int i11 = oVar.P;
                    l0.e1 e1VarO2 = oVar.o();
                    t0.a aVarH2 = q1.v0.h(lVar);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar);
                    l0.p.V(e1VarO2, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar, i11, hVar3);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    x0.o oVarL = androidx.compose.foundation.layout.c.l(lVar, 42);
                    d1.m0 m0VarA = of.h0.a(f10);
                    long j = of.k.f28748z;
                    j0.k6.a(oVarL, m0VarA, d1.u.c(0.12f, j), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.45f, j)), q.D1, oVar, 14156166, 56);
                    float f11 = 12;
                    we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, f11));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar.W(-483455358);
                    q1.h0 h0VarA3 = x.s.a(x.i.f35176c, eVar, oVar);
                    oVar.W(-1323940314);
                    int i12 = oVar.P;
                    l0.e1 e1VarO3 = oVar.o();
                    t0.a aVarH3 = q1.v0.h(layoutWeightElement);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA3, hVar, oVar);
                    l0.p.V(e1VarO3, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar, i12, hVar3);
                    }
                    aVarH3.invoke(new l0.r1(oVar), oVar, 0);
                    oVar.W(2058660585);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i4);
                    sb2.append(" old server entr");
                    sb2.append(i4 == 1 ? "y" : "ies");
                    j0.a7.b(sb2.toString(), null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24015i, oVar, 196992, 0, 65498);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_68897acc3f);
                        } catch (Throwable th2) {
                            objI = cf.n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "These old servers are missing runnable server files.";
                        }
                    } else {
                        str = "These old servers are missing runnable server files.";
                    }
                    j0.a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24020o, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                    l.c.w(oVar, false, true, false, false);
                    of.f0.j(aVar, androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 44), false, of.h0.a(f11), j0.n0.e(0L, j, oVar, 13), pj.b((float) 1.5d, d1.u.c(0.55f, j)), null, null, t0.f.b(oVar, 490312199, new bf.u2(4, z2)), oVar, 806879280, 420);
                    l.c.w(oVar, false, true, false, false);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            default:
                int i13 = this.f26676b;
                boolean z8 = this.f26677c;
                ((Integer) obj2).getClass();
                x.F(i13, l0.p.X(385), this.f26678d, (l0.o) obj, z8);
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ a5(int i4, kg.a aVar, boolean z2) {
        this.f26678d = aVar;
        this.f26676b = i4;
        this.f26677c = z2;
    }
}
