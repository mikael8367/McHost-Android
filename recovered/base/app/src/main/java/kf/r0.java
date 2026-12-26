package kf;

import android.content.Context;
import cf.g1;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends s0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r0 f26043d;

    /* JADX WARN: Code duplicated, block: B:18:0x0174  */
    static {
        String str;
        Object objI;
        h1.f fVarB = g1.f3742d;
        if (fVarB == null) {
            h1.e eVar = new h1.e("Filled.ShoppingCart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i4 = h1.i0.f23008a;
            d1.o0 o0Var = new d1.o0(d1.u.f19344b);
            h1.g gVarG = com.google.android.recaptcha.internal.a.g(7.0f, 18.0f);
            gVarG.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
            gVarG.k(5.9f, 22.0f, 7.0f, 22.0f);
            gVarG.l(2.0f, -0.9f, 2.0f, -2.0f);
            gVarG.l(-0.9f, -2.0f, -2.0f, -2.0f);
            gVarG.c();
            gVarG.j(1.0f, 2.0f);
            gVarG.o(2.0f);
            gVarG.g(2.0f);
            gVarG.i(3.6f, 7.59f);
            gVarG.i(-1.35f, 2.45f);
            gVarG.e(-0.16f, 0.28f, -0.25f, 0.61f, -0.25f, 0.96f);
            gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            gVarG.g(12.0f);
            gVarG.o(-2.0f);
            gVarG.h(7.42f, 15.0f);
            gVarG.e(-0.14f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.25f, -0.11f, -0.25f, -0.25f);
            gVarG.i(0.03f, -0.12f);
            gVarG.i(0.9f, -1.63f);
            gVarG.g(7.45f);
            gVarG.e(0.75f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.41f, -0.41f, 1.75f, -1.03f);
            gVarG.i(3.58f, -6.49f);
            gVarG.e(0.08f, -0.14f, 0.12f, -0.31f, 0.12f, -0.48f);
            gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
            gVarG.h(5.21f, 4.0f);
            gVarG.i(-0.94f, -2.0f);
            gVarG.h(1.0f, 2.0f);
            gVarG.c();
            gVarG.j(17.0f, 18.0f);
            gVarG.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.9f, -1.99f, 2.0f);
            gVarG.l(0.89f, 2.0f, 1.99f, 2.0f);
            gVarG.l(2.0f, -0.9f, 2.0f, -2.0f);
            gVarG.l(-0.9f, -2.0f, -2.0f, -2.0f);
            gVarG.c();
            h1.e.a(eVar, gVarG.f22978a, o0Var);
            fVarB = eVar.b();
            g1.f3742d = fVarB;
        }
        h1.f fVar = fVarB;
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.t_55de887092);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str = (String) objI;
            if (str == null) {
                str = "Shop";
            }
        } else {
            str = "Shop";
        }
        f26043d = new r0("shop", fVar, str);
    }
}
