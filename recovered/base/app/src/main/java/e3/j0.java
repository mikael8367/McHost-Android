package e3;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import x.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends m0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PathInterpolator f20565d = new PathInterpolator(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j4.a f20566e = new j4.a(j4.a.f24819c);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DecelerateInterpolator f20567f = new DecelerateInterpolator();

    public static void d(View view, n0 n0Var) {
        x.h0 h0VarI = i(view);
        if (h0VarI != null) {
            h0VarI.a(n0Var);
            if (h0VarI.f35169b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                d(viewGroup.getChildAt(i4), n0Var);
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z2) {
        x.h0 h0VarI = i(view);
        if (h0VarI != null) {
            h0VarI.f35168a = windowInsets;
            if (!z2) {
                z2 = true;
                h0VarI.f35171d = true;
                h0VarI.f35172e = true;
                if (h0VarI.f35169b != 0) {
                    z2 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                e(viewGroup.getChildAt(i4), windowInsets, z2);
            }
        }
    }

    public static void f(View view, z0 z0Var) {
        x.h0 h0VarI = i(view);
        if (h0VarI != null) {
            i1 i1Var = h0VarI.f35170c;
            i1.a(i1Var, z0Var);
            if (i1Var.f35201s) {
                z0Var = z0.f20618b;
            }
            if (h0VarI.f35169b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                f(viewGroup.getChildAt(i4), z0Var);
            }
        }
    }

    public static void g(View view) {
        x.h0 h0VarI = i(view);
        if (h0VarI != null) {
            h0VarI.f35171d = false;
            if (h0VarI.f35169b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                g(viewGroup.getChildAt(i4));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static x.h0 i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof i0) {
            return ((i0) tag).f20563a;
        }
        return null;
    }
}
