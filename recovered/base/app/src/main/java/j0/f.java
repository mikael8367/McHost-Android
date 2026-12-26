package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24093a = 280;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24094b = 560;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x.u0 f24095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x.u0 f24096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x.u0 f24097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x.u0 f24098f;

    static {
        float f10 = 24;
        f24095c = new x.u0(f10, f10, f10, f10);
        float f11 = 16;
        f24096d = androidx.compose.foundation.layout.a.b(f11);
        f24097e = androidx.compose.foundation.layout.a.b(f11);
        f24098f = androidx.compose.foundation.layout.a.b(f10);
    }

    public static final void a(t0.a aVar, x0.o oVar, kg.e eVar, kg.e eVar2, kg.e eVar3, d1.m0 m0Var, long j, float f10, long j10, long j11, long j12, long j13, l0.o oVar2, int i4) {
        x0.o oVar3;
        oVar2.X(1522575799);
        int i10 = i4 | 48 | (oVar2.i(eVar) ? 256 : 128) | (oVar2.i(eVar2) ? 2048 : 1024) | (oVar2.i(eVar3) ? 16384 : 8192) | (oVar2.g(m0Var) ? 131072 : 65536) | (oVar2.f(j) ? 1048576 : 524288) | (oVar2.d(f10) ? 8388608 : 4194304) | (oVar2.f(j10) ? 67108864 : 33554432) | (oVar2.f(j11) ? 536870912 : 268435456);
        int i11 = (oVar2.f(j12) ? (char) 4 : (char) 2) | (oVar2.f(j13) ? ' ' : (char) 16);
        if ((306783379 & i10) == 306783378 && (i11 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
        } else {
            t0.a aVarB = t0.f.b(oVar2, -2126308228, new c(eVar, eVar2, eVar3, j11, j12, j13, j10, aVar));
            int i12 = i10 >> 12;
            int i13 = (i12 & 896) | (i12 & 112) | 12582918 | ((i10 >> 9) & 57344);
            x0.l lVar = x0.l.f35300a;
            k6.a(lVar, m0Var, j, 0L, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, aVarB, oVar2, i13, 104);
            oVar3 = lVar;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d(aVar, oVar3, eVar, eVar2, eVar3, m0Var, j, f10, j10, j11, j12, j13, i4);
        }
    }

    public static final void b(t0.a aVar, l0.o oVar, int i4) {
        float f10 = w.f24663a;
        float f11 = w.f24663a;
        oVar.X(586821353);
        if ((i4 & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(-1133133582);
            Object objM = oVar.M();
            int i10 = 1;
            if (objM == l0.k.f26310a) {
                objM = new b1(i10);
                oVar.i0(objM);
            }
            q1.h0 h0Var = (q1.h0) objM;
            oVar.s(false);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(x0.l.f35300a);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0Var, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            aVar.invoke(oVar, 6);
            oVar.s(false);
            oVar.s(true);
            oVar.s(false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new e(aVar, i4, 0);
        }
    }
}
