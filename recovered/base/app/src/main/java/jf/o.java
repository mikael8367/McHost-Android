package jf;

import af.e1;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import com.unity3d.services.UnityAdsConstants;
import l0.i1;
import l0.i2;
import l0.o0;
import l0.t0;
import l0.x0;
import t1.n0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i2 f25047a = new i2(new com.unity3d.services.core.di.k(26));

    public static final void a(final boolean z2, final boolean z8, final t0.a aVar, l0.o oVar, final int i4) throws Throwable {
        d dVar;
        o0 o0Var = o0.f26392e;
        oVar.X(953959996);
        if ((((oVar.h(z2) ? 4 : 2) | i4 | (oVar.h(z8) ? 32 : 16)) & 147) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(n0.f32617b);
            oVar.W(5004770);
            boolean zG = oVar.g(context);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (zG || objM == obj) {
                Object systemService = context.getSystemService("power");
                kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                objM = (PowerManager) systemService;
                oVar.i0(objM);
            }
            PowerManager powerManager = (PowerManager) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == obj) {
                objH = l0.p.M(Boolean.valueOf(powerManager.isPowerSaveMode()), o0Var);
                oVar.i0(objH);
            }
            t0 t0Var = (t0) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH2 == obj) {
                objH2 = l0.p.K(Build.VERSION.SDK_INT >= 29 ? powerManager.getCurrentThermalStatus() : 0);
                oVar.i0(objH2);
            }
            x0 x0Var = (x0) objH2;
            Object objH3 = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH3 == obj) {
                objH3 = l0.p.M(Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), o0Var);
                oVar.i0(objH3);
            }
            t0 t0Var2 = (t0) objH3;
            oVar.s(false);
            oVar.W(-1224400529);
            boolean zI = oVar.i(powerManager) | oVar.i(context);
            Object objM2 = oVar.M();
            if (zI || objM2 == obj) {
                Object e1Var = new e1(context, powerManager, t0Var, t0Var2, x0Var);
                oVar.i0(e1Var);
                objM2 = e1Var;
            }
            oVar.s(false);
            l0.p.e(context, (kg.c) objM2, oVar);
            boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
            boolean z10 = x0Var.h() >= 2;
            boolean zBooleanValue2 = ((Boolean) t0Var2.getValue()).booleanValue();
            if (zBooleanValue2 || zBooleanValue || z10 || z8) {
                dVar = d.f25020c;
            } else {
                dVar = z2 ? d.f25019b : d.f25018a;
            }
            l0.p.a(f25047a.a(new i(dVar, zBooleanValue2)), aVar, oVar, 48);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(z2, z8, aVar, i4) { // from class: jf.k

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f25036a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f25037b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ t0.a f25038c;

                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    ((Integer) obj3).getClass();
                    int iX = l0.p.X(385);
                    o.a(this.f25036a, this.f25037b, this.f25038c, (l0.o) obj2, iX);
                    return r.f34459a;
                }
            };
        }
    }
}
