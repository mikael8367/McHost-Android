package kf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.m7;
import cf.n5;
import cf.nj;
import cf.rc;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import l0.e1;
import l0.i2;
import l0.r1;
import q1.v0;
import x.a1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26067a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f26068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26070d;

    public /* synthetic */ x(long j, String str, String str2) {
        this.f26069c = str;
        this.f26070d = str2;
        this.f26068b = j;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x015e  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar;
        String str;
        Object objI;
        switch (this.f26067a) {
            case 0:
                String str2 = this.f26069c;
                String str3 = (String) this.f26070d;
                long j = this.f26068b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.l lVar = x0.l.f35300a;
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(lVar, 12, 7);
                    x0.f fVar = x0.b.F;
                    oVar2.W(693286680);
                    q1.h0 h0VarA = a1.a(x.i.f35174a, fVar, oVar2);
                    oVar2.W(-1323940314);
                    int i4 = oVar2.P;
                    e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarK);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar2, i4, hVar);
                    }
                    aVarH.invoke(new r1(oVar2), oVar2, 0);
                    oVar2.W(2058660585);
                    of.f0.g(nj.k(), null, androidx.compose.foundation.layout.c.l(lVar, 16), of.k.f28737o, oVar2, 3504, 0);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 6));
                    long j10 = of.k.f28742t;
                    i2 i2Var = d7.f24060a;
                    a7.b(str2, null, j10, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar2.l(i2Var)).f24019n, oVar2, 196992, 3072, 57306);
                    we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, 5));
                    a7.b(str3, null, j, 0L, f2.s.C, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar2.l(i2Var)).f24020o, oVar2, 196608, 3072, 57306);
                    l.c.w(oVar2, false, true, false, false);
                }
                return vf.r.f34459a;
            case 1:
                m7 m7Var = (m7) this.f26070d;
                long j11 = this.f26068b;
                String str4 = this.f26069c;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.l lVar2 = x0.l.f35300a;
                    x0.o oVarK2 = androidx.compose.foundation.layout.a.k(lVar2, 8, 5);
                    x0.f fVar2 = x0.b.F;
                    x.d dVar = x.i.f35174a;
                    x.f fVar3 = new x.f(6);
                    oVar3.W(693286680);
                    q1.h0 h0VarA2 = a1.a(fVar3, fVar2, oVar3);
                    oVar3.W(-1323940314);
                    int i10 = oVar3.P;
                    e1 e1VarO2 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = v0.h(oVarK2);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar3);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar3, i10, hVar2);
                    }
                    l.c.s(0, aVarH2, new r1(oVar3), oVar3, 2058660585);
                    int iOrdinal = m7Var.f4309a.ordinal();
                    if (iOrdinal == 0 || iOrdinal == 1) {
                        oVar = oVar3;
                        oVar.W(-67889368);
                        g1.b bVarJ = a.a.j(R.drawable.mchost_logo, oVar);
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.t_cfcd53c0b3);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "McHost compatibility mark";
                            }
                        } else {
                            str = "McHost compatibility mark";
                        }
                        f9.f.b(bVarJ, str, androidx.compose.foundation.layout.c.l(lVar2, 18), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 384, 120);
                        oVar.s(false);
                        break;
                    } else if (iOrdinal == 2) {
                        oVar = oVar3;
                        oVar.W(-2104407191);
                        of.f0.g(rc.n(), null, androidx.compose.foundation.layout.c.l(lVar2, 18), j11, oVar, 432, 0);
                        oVar.s(false);
                    } else if (iOrdinal != 3) {
                        oVar3.W(-2104186037);
                        of.f0.g(cf.f0.n(), null, androidx.compose.foundation.layout.c.l(lVar2, 18), j11, oVar3, 432, 0);
                        oVar = oVar3;
                        oVar.s(false);
                    } else {
                        oVar = oVar3;
                        oVar.W(-2104293948);
                        of.f0.g(rc.q(), null, androidx.compose.foundation.layout.c.l(lVar2, 18), j11, oVar, 432, 0);
                        oVar.s(false);
                    }
                    a2.b0 b0Var = ((c7) oVar.l(d7.f24060a)).f24020o;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
                    }
                    a7.b(str4, new LayoutWeightElement(1.0f, false), j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 0, 0, 65528);
                    l.c.w(oVar, false, true, false, false);
                }
                return vf.r.f34459a;
            default:
                ((Integer) obj2).getClass();
                lf.x.C((h1.f) this.f26070d, this.f26068b, this.f26069c, (l0.o) obj, l0.p.X(49));
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ x(m7 m7Var, long j, String str) {
        this.f26070d = m7Var;
        this.f26068b = j;
        this.f26069c = str;
    }

    public /* synthetic */ x(h1.f fVar, long j, String str, int i4) {
        this.f26070d = fVar;
        this.f26068b = j;
        this.f26069c = str;
    }
}
