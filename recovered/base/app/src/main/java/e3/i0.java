package e3;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.google.android.gms.internal.ads.yo0;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x.h0 f20563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0 f20564b;

    public i0(View view, x.h0 h0Var) {
        z0 z0VarB;
        this.f20563a = h0Var;
        Field field = e0.f20544a;
        z0 z0VarA = z.a(view);
        if (z0VarA != null) {
            int i4 = Build.VERSION.SDK_INT;
            z0VarB = (i4 >= 30 ? new q0(z0VarA) : i4 >= 29 ? new p0(z0VarA) : new o0(z0VarA)).b();
        } else {
            z0VarB = null;
        }
        this.f20564b = z0VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (!view.isLaidOut()) {
            this.f20564b = z0.c(view, windowInsets);
            return j0.h(view, windowInsets);
        }
        z0 z0VarC = z0.c(view, windowInsets);
        x0 x0Var = z0VarC.f20619a;
        if (this.f20564b == null) {
            Field field = e0.f20544a;
            this.f20564b = z.a(view);
        }
        if (this.f20564b == null) {
            this.f20564b = z0VarC;
            return j0.h(view, windowInsets);
        }
        x.h0 h0VarI = j0.i(view);
        if (h0VarI != null && Objects.equals(h0VarI.f35168a, windowInsets)) {
            return j0.h(view, windowInsets);
        }
        z0 z0Var = this.f20564b;
        int i4 = 0;
        for (int i10 = 1; i10 <= 256; i10 <<= 1) {
            if (!x0Var.f(i10).equals(z0Var.f20619a.f(i10))) {
                i4 |= i10;
            }
        }
        if (i4 == 0) {
            return j0.h(view, windowInsets);
        }
        z0 z0Var2 = this.f20564b;
        n0 n0Var = new n0(i4, (i4 & 8) != 0 ? x0Var.f(8).f35317d > z0Var2.f20619a.f(8).f35317d ? j0.f20565d : j0.f20566e : j0.f20567f, 160L);
        n0Var.f20579a.c(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ValueAnimator duration = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f).setDuration(n0Var.f20579a.a());
        x2.c cVarF = x0Var.f(i4);
        x2.c cVarF2 = z0Var2.f20619a.f(i4);
        int iMin = Math.min(cVarF.f35314a, cVarF2.f35314a);
        int i11 = cVarF.f35315b;
        int i12 = cVarF2.f35315b;
        int iMin2 = Math.min(i11, i12);
        int i13 = cVarF.f35316c;
        int i14 = cVarF2.f35316c;
        int iMin3 = Math.min(i13, i14);
        int i15 = cVarF.f35317d;
        int i16 = i4;
        int i17 = cVarF2.f35317d;
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = new com.google.android.gms.internal.p000firebaseauthapi.f(10, x2.c.b(iMin, iMin2, iMin3, Math.min(i15, i17)), x2.c.b(Math.max(cVarF.f35314a, cVarF2.f35314a), Math.max(i11, i12), Math.max(i13, i14), Math.max(i15, i17)));
        j0.e(view, windowInsets, false);
        duration.addUpdateListener(new g0(n0Var, z0VarC, z0Var2, i16, view));
        duration.addListener(new h0(view, n0Var));
        yo0 yo0Var = new yo0(view, n0Var, fVar, duration);
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        m mVar = new m(view, yo0Var);
        view.getViewTreeObserver().addOnPreDrawListener(mVar);
        view.addOnAttachStateChangeListener(mVar);
        this.f20564b = z0VarC;
        return j0.h(view, windowInsets);
    }
}
