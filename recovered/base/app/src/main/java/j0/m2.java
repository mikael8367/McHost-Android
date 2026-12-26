package j0;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0.o f24354a = androidx.compose.foundation.layout.c.l(x0.l.f35300a, k0.o.f25324a);

    /* JADX WARN: Code duplicated, block: B:83:0x0135  */
    public static final void a(g1.b bVar, String str, x0.o oVar, long j, l0.o oVar2, int i4) {
        g1.b bVar2;
        int i10;
        Object mVar;
        x0.o oVarA;
        oVar2.X(-2142239481);
        if ((i4 & 6) == 0) {
            bVar2 = bVar;
            i10 = (oVar2.i(bVar2) ? 4 : 2) | i4;
        } else {
            bVar2 = bVar;
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.g(str) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.g(oVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.f(j) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.S();
            if ((i4 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            oVar2.W(69356724);
            boolean z2 = (((i10 & 7168) ^ 3072) > 2048 && oVar2.f(j)) || (i10 & 3072) == 2048;
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (z2 || objM == o0Var) {
                if (d1.u.d(j, d1.u.f19349g)) {
                    mVar = null;
                } else {
                    mVar = new d1.m(j, 5, Build.VERSION.SDK_INT >= 29 ? d1.o.f19336a.a(j, 5) : new PorterDuffColorFilter(d1.h0.u(j), d1.h0.w(5)));
                }
                oVar2.i0(mVar);
            } else {
                mVar = objM;
            }
            d1.m mVar2 = (d1.m) mVar;
            oVar2.s(false);
            oVar2.W(69356847);
            x0.o oVar3 = x0.l.f35300a;
            if (str != null) {
                oVar2.W(69356912);
                boolean z8 = (i10 & 112) == 32;
                Object objM2 = oVar2.M();
                if (z8 || objM2 == o0Var) {
                    objM2 = new f6.w(str, 3);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                oVarA = y1.l.a(oVar3, false, (kg.c) objM2);
            } else {
                oVarA = oVar3;
            }
            oVar2.s(false);
            x0.o oVar4 = oVarA;
            if (c1.f.a(bVar2.h(), c1.f.f2955c)) {
                oVar3 = f24354a;
            } else {
                long jH = bVar2.h();
                if (Float.isInfinite(c1.f.d(jH)) && Float.isInfinite(c1.f.b(jH))) {
                    oVar3 = f24354a;
                }
            }
            x.n.a(androidx.compose.ui.draw.a.d(oVar.j(oVar3), bVar2, null, q1.i.f30187b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, mVar2, 22).j(oVar4), oVar2, 0);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l2(bVar, str, oVar, j, i4);
        }
    }
}
