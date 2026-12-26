package e3;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f20553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0 f20554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z0 f20555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f20557e;

    public g0(n0 n0Var, z0 z0Var, z0 z0Var2, int i4, View view) {
        this.f20553a = n0Var;
        this.f20554b = z0Var;
        this.f20555c = z0Var2;
        this.f20556d = i4;
        this.f20557e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        n0 n0Var = this.f20553a;
        m0 m0Var = n0Var.f20579a;
        m0Var.c(animatedFraction);
        z0 z0Var = this.f20554b;
        x0 x0Var = z0Var.f20619a;
        float fB = m0Var.b();
        PathInterpolator pathInterpolator = j0.f20565d;
        int i4 = Build.VERSION.SDK_INT;
        r0 q0Var = i4 >= 30 ? new q0(z0Var) : i4 >= 29 ? new p0(z0Var) : new o0(z0Var);
        for (int i10 = 1; i10 <= 256; i10 <<= 1) {
            if ((this.f20556d & i10) == 0) {
                q0Var.c(i10, x0Var.f(i10));
            } else {
                x2.c cVarF = x0Var.f(i10);
                x2.c cVarF2 = this.f20555c.f20619a.f(i10);
                float f10 = 1.0f - fB;
                q0Var.c(i10, z0.a(cVarF, (int) (((double) ((cVarF.f35314a - cVarF2.f35314a) * f10)) + 0.5d), (int) (((double) ((cVarF.f35315b - cVarF2.f35315b) * f10)) + 0.5d), (int) (((double) ((cVarF.f35316c - cVarF2.f35316c) * f10)) + 0.5d), (int) (((double) ((cVarF.f35317d - cVarF2.f35317d) * f10)) + 0.5d)));
            }
        }
        z0 z0VarB = q0Var.b();
        Collections.singletonList(n0Var);
        j0.f(this.f20557e, z0VarB);
    }
}
