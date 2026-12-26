package j0;

import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f24297a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f24299c;

    static {
        float f10 = k0.w.f25394a;
        f24298b = k0.w.f25396c;
        f24299c = 640;
    }

    public final void a(x0.o oVar, float f10, float f11, d1.m0 m0Var, long j, l0.o oVar2, int i4) throws Throwable {
        float f12;
        float f13;
        d1.m0 m0Var2;
        long jC;
        x0.o oVar3;
        d1.m0 m0Var3;
        long j10;
        x0.o oVar4;
        float f14;
        float f15;
        oVar2.X(-1364277227);
        if (((i4 | 9654) & 9363) == 9362 && oVar2.E()) {
            oVar2.Q();
            oVar4 = oVar;
            f14 = f10;
            f15 = f11;
            m0Var3 = m0Var;
            j10 = j;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                float f16 = k0.w.f25395b;
                float f17 = k0.w.f25394a;
                c0.d dVar = ((a5) oVar2.l(b5.f23960a)).f23927e;
                f12 = f16;
                f13 = f17;
                m0Var2 = dVar;
                jC = d1.u.c(0.4f, k1.d(19, oVar2));
                oVar3 = x0.l.f35300a;
            } else {
                oVar2.Q();
                oVar3 = oVar;
                f12 = f10;
                f13 = f11;
                m0Var2 = m0Var;
                jC = j;
            }
            oVar2.t();
            String strZ = t1.z(R.string.m3c_bottom_sheet_drag_handle_description, oVar2);
            x0.o oVarL = androidx.compose.foundation.layout.a.l(oVar3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, e5.f24085a, 1);
            oVar2.W(-363350248);
            boolean zG = oVar2.g(strZ);
            Object objM = oVar2.M();
            if (zG || objM == l0.k.f26310a) {
                objM = new f6.w(strZ, 2);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            k6.a(y1.l.a(oVarL, false, (kg.c) objM), m0Var2, jC, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar2, -1039573072, new j0(f12, f13)), oVar2, 12582912, 120);
            m0Var3 = m0Var2;
            j10 = jC;
            oVar4 = oVar3;
            f14 = f12;
            f15 = f13;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new k0(this, oVar4, f14, f15, m0Var3, j10, i4);
        }
    }
}
