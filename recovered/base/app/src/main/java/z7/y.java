package z7;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.google.android.gms.internal.ads.k10;
import com.google.android.gms.internal.ads.mr;
import com.google.android.gms.internal.ads.py;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k10 f37044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f37045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k10 f37049f;

    public y(Activity activity, k10 k10Var, k10 k10Var2) {
        this.f37045b = activity;
        this.f37044a = k10Var;
        this.f37049f = k10Var2;
    }

    public final void a() {
        ViewTreeObserver viewTreeObserver;
        View decorView;
        if (this.f37046c) {
            return;
        }
        Activity activity = this.f37045b;
        ViewTreeObserver viewTreeObserver2 = null;
        k10 k10Var = this.f37049f;
        if (activity != null) {
            Window window = activity.getWindow();
            ViewTreeObserver viewTreeObserver3 = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewTreeObserver();
            if (viewTreeObserver3 != null) {
                viewTreeObserver3.addOnGlobalLayoutListener(k10Var);
            }
        }
        mr mrVar = u7.k.C.B;
        py pyVar = new py(this.f37044a, k10Var);
        View view = (View) ((WeakReference) pyVar.f14613a).get();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            pyVar.A1(viewTreeObserver2);
        }
        this.f37046c = true;
    }
}
