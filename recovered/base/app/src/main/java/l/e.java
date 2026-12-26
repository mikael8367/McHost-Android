package l;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.contentcapture.ContentCaptureSession;
import com.fatfrog.mchost.R;
import e3.f0;
import java.util.Iterator;
import t1.e0;
import ug.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26144b;

    public /* synthetic */ e(Object obj, int i4) {
        this.f26143a = i4;
        this.f26144b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ContentCaptureSession contentCaptureSessionA;
        switch (this.f26143a) {
            case 2:
                e0 e0Var = (e0) this.f26144b;
                AccessibilityManager accessibilityManager = e0Var.C;
                accessibilityManager.addAccessibilityStateChangeListener(e0Var.D);
                accessibilityManager.addTouchExplorationStateChangeListener(e0Var.E);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 30) {
                    w1.f.a(view, 1);
                }
                e0Var.U = (i4 < 29 || (contentCaptureSessionA = w1.e.a(view)) == null) ? null : new u0.m(contentCaptureSessionA, view);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z2;
        switch (this.f26143a) {
            case 0:
                g gVar = (g) this.f26144b;
                ViewTreeObserver viewTreeObserver = gVar.T;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        gVar.T = view.getViewTreeObserver();
                    }
                    gVar.T.removeGlobalOnLayoutListener(gVar.E);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                s sVar = (s) this.f26144b;
                ViewTreeObserver viewTreeObserver2 = sVar.K;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        sVar.K = view.getViewTreeObserver();
                    }
                    sVar.K.removeGlobalOnLayoutListener(sVar.E);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                e0 e0Var = (e0) this.f26144b;
                e0Var.G.removeCallbacks(e0Var.f32562i0);
                AccessibilityManager accessibilityManager = e0Var.C;
                accessibilityManager.removeAccessibilityStateChangeListener(e0Var.D);
                accessibilityManager.removeTouchExplorationStateChangeListener(e0Var.E);
                e0Var.U = null;
                break;
            case 3:
                t1.a aVar = (t1.a) this.f26144b;
                Iterator it = rg.l.E(f0.f20550a, aVar.getParent()).iterator();
                while (true) {
                    z2 = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            kotlin.jvm.internal.m.f(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z2 = true;
                            }
                        }
                    }
                }
                if (!z2) {
                    aVar.c();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((b2) this.f26144b).cancel(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }
}
