package e3;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import com.fatfrog.mchost.R;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f20544a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f20545b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f20546c = new v();

    public static View.AccessibilityDelegate a(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return b0.a(view);
        }
        if (f20545b) {
            return null;
        }
        if (f20544a == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f20544a = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f20545b = true;
                return null;
            }
        }
        try {
            Object obj = f20544a.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f20545b = true;
            return null;
        }
    }

    public static void b(View view, int i4) {
        Object tag;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            int i10 = Build.VERSION.SDK_INT;
            Object objA = null;
            if (i10 >= 28) {
                tag = a0.a(view);
            } else {
                tag = view.getTag(R.id.tag_accessibility_pane_title);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            boolean z2 = ((CharSequence) tag) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z2) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z2 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i4);
                if (z2) {
                    List<CharSequence> text = accessibilityEventObtain.getText();
                    if (i10 >= 28) {
                        objA = a0.a(view);
                    } else {
                        Object tag2 = view.getTag(R.id.tag_accessibility_pane_title);
                        if (CharSequence.class.isInstance(tag2)) {
                            objA = tag2;
                        }
                    }
                    text.add((CharSequence) objA);
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i4 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i4);
                        return;
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e10);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i4);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            List<CharSequence> text2 = accessibilityEventObtain2.getText();
            if (i10 >= 28) {
                objA = a0.a(view);
            } else {
                Object tag3 = view.getTag(R.id.tag_accessibility_pane_title);
                if (CharSequence.class.isInstance(tag3)) {
                    objA = tag3;
                }
            }
            text2.add((CharSequence) objA);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static void c(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i4) {
        if (Build.VERSION.SDK_INT >= 29) {
            b0.b(view, context, iArr, attributeSet, typedArray, i4, 0);
        }
    }

    public static void d(View view, b bVar) {
        if (bVar == null && (a(view) instanceof a)) {
            bVar = new b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(bVar == null ? null : bVar.f20528b);
    }

    public static void e(View view, CharSequence charSequence) {
        Object tag;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            a0.d(view, charSequence);
        } else {
            b bVar = null;
            if (i4 >= 28) {
                tag = a0.a(view);
            } else {
                tag = view.getTag(R.id.tag_accessibility_pane_title);
                if (!CharSequence.class.isInstance(tag)) {
                    tag = null;
                }
            }
            if (!TextUtils.equals((CharSequence) tag, charSequence)) {
                View.AccessibilityDelegate accessibilityDelegateA = a(view);
                if (accessibilityDelegateA != null) {
                    bVar = accessibilityDelegateA instanceof a ? ((a) accessibilityDelegateA).f20523a : new b(accessibilityDelegateA);
                }
                if (bVar == null) {
                    bVar = new b();
                }
                d(view, bVar);
                view.setTag(R.id.tag_accessibility_pane_title, charSequence);
                b(view, 8);
            }
        }
        v vVar = f20546c;
        if (charSequence == null) {
            vVar.f20608a.remove(view);
            view.removeOnAttachStateChangeListener(vVar);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(vVar);
        } else {
            vVar.f20608a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(vVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(vVar);
            }
        }
    }

    public static void f(View view, x.h0 h0Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(h0Var != null ? new k0(h0Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = j0.f20565d;
        Object tag = view.getTag(R.id.tag_on_apply_window_listener);
        if (h0Var == null) {
            view.setTag(R.id.tag_window_insets_animation_callback, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener i0Var = new i0(view, h0Var);
        view.setTag(R.id.tag_window_insets_animation_callback, i0Var);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(i0Var);
        }
    }
}
