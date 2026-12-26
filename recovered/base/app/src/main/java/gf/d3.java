package gf;

import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f22382b;

    public /* synthetic */ d3(int i4, long j) {
        this.f22381a = i4;
        this.f22382b = j;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f22381a;
        long j = this.f22382b;
        x0.l lVar = x0.l.f35300a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    List list = ef.p1.f21074a;
                    a7.b(qf.c.b(new Object[]{ef.r1.b(j)}, R.string.c109t_ending_text, "It ends on %1$s. Want to keep it? See the options and their terms from Google Play."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(12);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    ef.p1.n("mchostapp.com", oVar2, 0);
                    a7.b(qf.c.b(new Object[]{ef.r1.b(j)}, R.string.c109t_taste_until, "Free until %1$s. No payment needed and nothing renews."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                    l.c.w(oVar2, false, true, false, false);
                }
                break;
            default:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    h1.f fVarB = z7.e0.f36996d;
                    if (fVarB == null) {
                        h1.e eVar = new h1.e("Filled.Router", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i11 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        h1.g gVar = new h1.g(0);
                        gVar.j(20.2f, 5.9f);
                        gVar.i(0.8f, -0.8f);
                        gVar.d(19.6f, 3.7f, 17.8f, 3.0f, 16.0f, 3.0f);
                        gVar.l(-3.6f, 0.7f, -5.0f, 2.1f);
                        gVar.i(0.8f, 0.8f);
                        gVar.d(13.0f, 4.8f, 14.5f, 4.2f, 16.0f, 4.2f);
                        gVar.l(3.0f, 0.6f, 4.2f, 1.7f);
                        gVar.c();
                        gVar.j(19.3f, 6.7f);
                        gVar.e(-0.9f, -0.9f, -2.1f, -1.4f, -3.3f, -1.4f);
                        gVar.l(-2.4f, 0.5f, -3.3f, 1.4f);
                        gVar.i(0.8f, 0.8f);
                        gVar.e(0.7f, -0.7f, 1.6f, -1.0f, 2.5f, -1.0f);
                        gVar.e(0.9f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.8f, 0.3f, 2.5f, 1.0f);
                        gVar.i(0.8f, -0.8f);
                        gVar.c();
                        gVar.j(19.0f, 13.0f);
                        gVar.g(-2.0f);
                        gVar.h(17.0f, 9.0f);
                        gVar.g(-2.0f);
                        gVar.o(4.0f);
                        gVar.h(5.0f, 13.0f);
                        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, 0.9f, -2.0f, 2.0f);
                        gVar.o(4.0f);
                        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        gVar.g(14.0f);
                        gVar.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                        gVar.o(-4.0f);
                        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        gVar.c();
                        gVar.j(8.0f, 18.0f);
                        gVar.h(6.0f, 18.0f);
                        gVar.o(-2.0f);
                        gVar.g(2.0f);
                        gVar.o(2.0f);
                        gVar.c();
                        gVar.j(11.5f, 18.0f);
                        gVar.g(-2.0f);
                        gVar.o(-2.0f);
                        gVar.g(2.0f);
                        gVar.o(2.0f);
                        gVar.c();
                        gVar.j(15.0f, 18.0f);
                        gVar.g(-2.0f);
                        gVar.o(-2.0f);
                        gVar.g(2.0f);
                        gVar.o(2.0f);
                        gVar.c();
                        h1.e.a(eVar, gVar.f22978a, o0Var);
                        fVarB = eVar.b();
                        z7.e0.f36996d = fVarB;
                    }
                    of.f0.g(fVarB, null, androidx.compose.foundation.layout.c.l(lVar, 18), this.f22382b, oVar3, 432, 0);
                }
                break;
        }
        return rVar;
    }
}
