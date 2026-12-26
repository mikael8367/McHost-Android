package j0;

import androidx.compose.foundation.BorderModifierNodeElement;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0.e0 f24294a = new l0.e0(j1.E);

    public static final void a(x0.o oVar, d1.m0 m0Var, long j, long j10, float f10, float f11, u.n nVar, t0.a aVar, l0.o oVar2, int i4, int i10) {
        oVar2.W(-513881741);
        if ((i10 & 1) != 0) {
            oVar = x0.l.f35300a;
        }
        if ((i10 & 2) != 0) {
            m0Var = d1.h0.f19312a;
        }
        if ((i10 & 8) != 0) {
            j10 = k1.b(j, oVar2);
        }
        if ((i10 & 16) != 0) {
            f10 = 0;
        }
        if ((i10 & 32) != 0) {
            f11 = 0;
        }
        if ((i10 & 64) != 0) {
            nVar = null;
        }
        l0.e0 e0Var = f24294a;
        float f12 = f10 + ((m2.e) oVar2.l(e0Var)).f28101a;
        l0.p.c(new l0.h1[]{s1.f24544a.a(new d1.u(j10)), e0Var.a(new m2.e(f12))}, t0.f.b(oVar2, -70914509, new h6(oVar, m0Var, j, f12, nVar, f11, aVar)), oVar2, 48);
        oVar2.s(false);
    }

    public static final void b(kg.a aVar, x0.o oVar, boolean z2, d1.m0 m0Var, long j, long j10, float f10, float f11, u.n nVar, w.k kVar, t0.a aVar2, l0.o oVar2, int i4, int i10) {
        w.k kVar2;
        oVar2.W(-789752804);
        x0.o oVar3 = (i10 & 2) != 0 ? x0.l.f35300a : oVar;
        boolean z8 = (i10 & 4) != 0 ? true : z2;
        d1.m0 m0Var2 = (i10 & 8) != 0 ? d1.h0.f19312a : m0Var;
        long jB = (i10 & 32) != 0 ? k1.b(j, oVar2) : j10;
        float f12 = (i10 & 64) != 0 ? 0 : f10;
        float f13 = (i10 & 128) != 0 ? 0 : f11;
        u.n nVar2 = (i10 & 256) != 0 ? null : nVar;
        if ((i10 & 512) != 0) {
            oVar2.W(-746940902);
            Object objM = oVar2.M();
            if (objM == l0.k.f26310a) {
                objM = s.f0.v(oVar2);
            }
            oVar2.s(false);
            kVar2 = (w.k) objM;
        } else {
            kVar2 = kVar;
        }
        l0.e0 e0Var = f24294a;
        float f14 = f12 + ((m2.e) oVar2.l(e0Var)).f28101a;
        l0.p.c(new l0.h1[]{s1.f24544a.a(new d1.u(jB)), e0Var.a(new m2.e(f14))}, t0.f.b(oVar2, 1279702876, new i6(oVar3, m0Var2, j, f14, nVar2, kVar2, z8, aVar, f13, aVar2)), oVar2, 48);
        oVar2.s(false);
    }

    public static final x0.o c(x0.o oVar, d1.m0 m0Var, long j, u.n nVar, float f10) {
        return androidx.room.p0.d(androidx.compose.foundation.a.b(androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, m0Var, false, 124895).j(nVar != null ? new BorderModifierNodeElement(nVar.f33131a, nVar.f33132b, m0Var) : x0.l.f35300a), j, m0Var), m0Var);
    }

    public static final long d(long j, float f10, l0.o oVar) throws Throwable {
        oVar.W(-2079918090);
        i1 i1Var = (i1) oVar.l(k1.f24278a);
        boolean zBooleanValue = ((Boolean) oVar.l(k1.f24279b)).booleanValue();
        if (d1.u.d(j, i1Var.f24215p) && zBooleanValue) {
            j = k1.e(i1Var, f10);
        }
        oVar.s(false);
        return j;
    }
}
