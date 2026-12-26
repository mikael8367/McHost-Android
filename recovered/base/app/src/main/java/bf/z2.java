package bf;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p3 f2836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g3 f2837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2839d;

    public z2(p3 p3Var, g3 g3Var, d dVar, l0.t0 t0Var) {
        this.f2836a = p3Var;
        this.f2837b = g3Var;
        this.f2838c = dVar;
        this.f2839d = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0137  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        x.t BlockCard = (x.t) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.m.f(BlockCard, "$this$BlockCard");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            x0.f fVar = x0.b.F;
            d dVar = this.f2838c;
            oVar.W(693286680);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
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
            aVarH.invoke(new l0.r1(oVar), oVar, 0);
            oVar.W(2058660585);
            of.l.e(v6.a.j(), of.k.A, of.k.D, null, 40, oVar, 25008, 8);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 12));
            String str2 = dVar.f2390b;
            long j = of.k.f28743u;
            a2.b0 b0Var = ((c7) oVar.l(d7.f24060a)).f24017l;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            float f10 = 1.0f;
            if (1.0f > Float.MAX_VALUE) {
                f10 = Float.MAX_VALUE;
            }
            a7.b(str2, new LayoutWeightElement(f10, true), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 384, 0, 65528);
            l.c.w(oVar, false, true, false, false);
            we.c.c(oVar, androidx.compose.foundation.layout.c.g(lVar, 10));
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_aa0129eb17);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Revoke invitation";
                }
            } else {
                str = "Revoke invitation";
            }
            oVar.W(-1746271574);
            boolean zI = oVar.i(this.f2836a) | oVar.i(this.f2837b) | oVar.g(this.f2838c);
            p3 p3Var = this.f2836a;
            g3 g3Var = this.f2837b;
            d dVar2 = this.f2838c;
            Object objM = oVar.M();
            if (zI || objM == l0.k.f26310a) {
                objM = new af.l1(4, p3Var, g3Var, dVar2);
                oVar.i0(objM);
            }
            kg.a aVar = (kg.a) objM;
            oVar.s(false);
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            of.a aVar2 = of.a.Stone;
            h1.f fVarB = we.c.f34986d;
            if (fVarB == null) {
                h1.e eVar = new h1.e("Filled.LinkOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i10 = h1.i0.f23008a;
                d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                h1.g gVar = new h1.g(0);
                gVar.j(17.0f, 7.0f);
                gVar.g(-4.0f);
                gVar.o(1.9f);
                gVar.g(4.0f);
                gVar.e(1.71f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.1f, 1.39f, 3.1f, 3.1f);
                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.43f, -0.98f, 2.63f, -2.31f, 2.98f);
                gVar.i(1.46f, 1.46f);
                gVar.d(20.88f, 15.61f, 22.0f, 13.95f, 22.0f, 12.0f);
                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                gVar.c();
                gVar.j(16.0f, 11.0f);
                gVar.g(-2.19f);
                gVar.i(2.0f, 2.0f);
                gVar.h(16.0f, 13.0f);
                gVar.c();
                gVar.j(2.0f, 4.27f);
                gVar.i(3.11f, 3.11f);
                gVar.d(3.29f, 8.12f, 2.0f, 9.91f, 2.0f, 12.0f);
                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
                gVar.g(4.0f);
                gVar.o(-1.9f);
                gVar.h(7.0f, 15.1f);
                gVar.e(-1.71f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.1f, -1.39f, -3.1f, -3.1f);
                gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.59f, 1.21f, -2.9f, 2.76f, -3.07f);
                gVar.h(8.73f, 11.0f);
                gVar.h(8.0f, 11.0f);
                gVar.o(2.0f);
                gVar.g(2.73f);
                gVar.h(13.0f, 15.27f);
                gVar.h(13.0f, 17.0f);
                gVar.g(1.73f);
                gVar.i(4.01f, 4.0f);
                gVar.h(20.0f, 19.74f);
                gVar.h(3.27f, 3.0f);
                gVar.h(2.0f, 4.27f);
                gVar.c();
                h1.e.a(eVar, gVar.f22978a, o0Var);
                fVarB = eVar.b();
                we.c.f34986d = fVarB;
            }
            of.l.b(str, aVar, fillElement, aVar2, fVarB, !((Boolean) this.f2839d.getValue()).booleanValue(), 44, false, false, oVar, 1576320, 384);
        }
        return vf.r.f34459a;
    }
}
