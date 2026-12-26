package lf;

import androidx.compose.foundation.layout.LayoutWeightElement;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27581a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27586f;

    public /* synthetic */ u3(h1.f fVar, String str, String str2, String str3, x0.o oVar, int i4) {
        this.f27582b = fVar;
        this.f27583c = str;
        this.f27584d = str2;
        this.f27585e = str3;
        this.f27586f = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0207  */
    /* JADX WARN: Code duplicated, block: B:48:0x020b  */
    /* JADX WARN: Code duplicated, block: B:55:0x022b  */
    /* JADX WARN: Code duplicated, block: B:58:0x025c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0265  */
    /* JADX WARN: Code duplicated, block: B:63:0x0288  */
    /* JADX WARN: Code duplicated, block: B:64:0x028c  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:75:0x0356  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        int i4;
        int i10;
        boolean z2;
        kg.a aVar;
        t0.a aVar2;
        int i11;
        int i12;
        switch (this.f27581a) {
            case 0:
                String str2 = (String) this.f27583c;
                kg.a aVar3 = (kg.a) this.f27586f;
                h1.f fVar = (h1.f) this.f27582b;
                String str3 = (String) this.f27584d;
                String str4 = (String) this.f27585e;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    float f10 = 14;
                    float f11 = 10;
                    x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.i(lVar, 56, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), f10, f11, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8);
                    oVar.W(-483455358);
                    x.b bVar = x.i.f35176c;
                    x0.e eVar = x0.b.H;
                    q1.h0 h0VarA = x.s.a(bVar, eVar, oVar);
                    oVar.W(-1323940314);
                    int i13 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarN);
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
                    if (oVar.O) {
                        str = str2;
                    } else {
                        str = str2;
                        if (!kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i13))) {
                        }
                        l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                        x0.f fVar2 = x0.b.F;
                        x.f fVar3 = new x.f(f11);
                        oVar.W(693286680);
                        q1.h0 h0VarA2 = x.a1.a(fVar3, fVar2, oVar);
                        oVar.W(-1323940314);
                        i4 = oVar.P;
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
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                            l.c.r(i4, oVar, i4, hVar3);
                        }
                        l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                        of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), of.k.f28729f, oVar, 3504, 0);
                        if (1.0f > 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        oVar.W(-483455358);
                        q1.h0 h0VarA3 = x.s.a(bVar, eVar, oVar);
                        oVar.W(-1323940314);
                        i10 = oVar.P;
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
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                            l.c.r(i10, oVar, i10, hVar3);
                        }
                        l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                        long j = d1.u.f19345c;
                        l0.i2 i2Var = j0.d7.f24060a;
                        j0.a7.b(str3, null, j, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24015i, oVar, 196992, 0, 65498);
                        long j10 = of.k.A;
                        j0.a7.b(str4, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                        oVar.s(false);
                        oVar.s(true);
                        oVar.s(false);
                        oVar.s(false);
                        of.f0.g(cf.j5.r(), null, androidx.compose.foundation.layout.c.l(lVar, 18), j10, oVar, 3504, 0);
                        l.c.w(oVar, false, true, false, false);
                        x.n0(str, aVar3, androidx.compose.foundation.layout.a.n(lVar, 30, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), oVar, 384, 0);
                        l.c.w(oVar, false, true, false, false);
                    }
                    l.c.r(i13, oVar, i13, hVar3);
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    x0.f fVar4 = x0.b.F;
                    x.f fVar5 = new x.f(f11);
                    oVar.W(693286680);
                    q1.h0 h0VarA4 = x.a1.a(fVar5, fVar4, oVar);
                    oVar.W(-1323940314);
                    i4 = oVar.P;
                    l0.e1 e1VarO4 = oVar.o();
                    t0.a aVarH4 = q1.v0.h(lVar);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA4, hVar, oVar);
                    l0.p.V(e1VarO4, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i4, oVar, i4, hVar3);
                    } else {
                        l.c.r(i4, oVar, i4, hVar3);
                    }
                    l.c.v(oVar, aVarH4, oVar, 0, 2058660585);
                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 20), of.k.f28729f, oVar, 3504, 0);
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar.W(-483455358);
                    q1.h0 h0VarA5 = x.s.a(bVar, eVar, oVar);
                    oVar.W(-1323940314);
                    i10 = oVar.P;
                    l0.e1 e1VarO5 = oVar.o();
                    t0.a aVarH5 = q1.v0.h(layoutWeightElement2);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA5, hVar, oVar);
                    l0.p.V(e1VarO5, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i10, oVar, i10, hVar3);
                    } else {
                        l.c.r(i10, oVar, i10, hVar3);
                    }
                    l.c.v(oVar, aVarH5, oVar, 0, 2058660585);
                    long j11 = d1.u.f19345c;
                    l0.i2 i2Var2 = j0.d7.f24060a;
                    j0.a7.b(str3, null, j11, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var2)).f24015i, oVar, 196992, 0, 65498);
                    long j12 = of.k.A;
                    j0.a7.b(str4, null, j12, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var2)).f24017l, oVar, 384, 0, 65530);
                    oVar.s(false);
                    oVar.s(true);
                    oVar.s(false);
                    oVar.s(false);
                    of.f0.g(cf.j5.r(), null, androidx.compose.foundation.layout.c.l(lVar, 18), j12, oVar, 3504, 0);
                    l.c.w(oVar, false, true, false, false);
                    x.n0(str, aVar3, androidx.compose.foundation.layout.a.n(lVar, 30, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), oVar, 384, 0);
                    l.c.w(oVar, false, true, false, false);
                }
                return vf.r.f34459a;
            case 1:
                ((Integer) obj2).getClass();
                x.C0((h1.f) this.f27582b, (String) this.f27583c, (String) this.f27584d, (String) this.f27585e, (x0.o) this.f27586f, (l0.o) obj, l0.p.X(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                x6.k((String) this.f27583c, (String) this.f27584d, (kg.a) this.f27586f, (kg.a) this.f27585e, (gf.z) this.f27582b, (l0.o) obj, l0.p.X(385));
                break;
            default:
                ze.l lVar2 = (ze.l) this.f27583c;
                zg.d dVar = (zg.d) this.f27584d;
                ze.u uVar = (ze.u) this.f27585e;
                l0.t0 t0Var = (l0.t0) this.f27586f;
                l0.t0 t0Var2 = (l0.t0) this.f27582b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    boolean zContains = wf.l.W(new String[]{"LOCAL", "FAILED"}).contains(lVar2.f37355i);
                    l0.o0 o0Var = l0.k.f26310a;
                    if (zContains) {
                        oVar2.W(852690855);
                        oVar2.W(-1224400529);
                        boolean zI = oVar2.i(dVar) | oVar2.i(uVar) | oVar2.g(lVar2) | oVar2.g(t0Var);
                        Object objM = oVar2.M();
                        if (zI || objM == o0Var) {
                            af.h3 h3Var = new af.h3(t0Var, t0Var2, lVar2, uVar, dVar);
                            oVar2.i0(h3Var);
                            objM = h3Var;
                        }
                        aVar = (kg.a) objM;
                        oVar2.s(false);
                        aVar2 = ze.c.f37267p;
                        i11 = 805306368;
                        i12 = 510;
                        z2 = false;
                    } else {
                        z2 = false;
                        Object objC = t.f.c(852695928, 5004770, oVar2);
                        if (objC == o0Var) {
                            objC = new z4(t0Var2, 28);
                            oVar2.i0(objC);
                        }
                        aVar = (kg.a) objC;
                        oVar2.s(false);
                        aVar2 = ze.c.f37268q;
                        i11 = 805306374;
                        i12 = 510;
                    }
                    of.f0.o(aVar, null, false, null, null, null, null, aVar2, oVar2, i11, i12);
                    oVar2.s(z2);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ u3(String str, String str2, kg.a aVar, kg.a aVar2, gf.z zVar, int i4) {
        this.f27583c = str;
        this.f27584d = str2;
        this.f27586f = aVar;
        this.f27585e = aVar2;
        this.f27582b = zVar;
    }

    public /* synthetic */ u3(String str, kg.a aVar, h1.f fVar, String str2, String str3) {
        this.f27583c = str;
        this.f27586f = aVar;
        this.f27582b = fVar;
        this.f27584d = str2;
        this.f27585e = str3;
    }

    public /* synthetic */ u3(l0.t0 t0Var, l0.t0 t0Var2, ze.l lVar, ze.u uVar, zg.d dVar) {
        this.f27583c = lVar;
        this.f27584d = dVar;
        this.f27585e = uVar;
        this.f27586f = t0Var;
        this.f27582b = t0Var2;
    }
}
