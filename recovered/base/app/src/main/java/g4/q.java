package g4;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.fatfrog.mchost.R;
import e3.z0;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f22043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f22044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f22045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22046d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, AttributeSet attrs, c0 c0Var) {
        super(context, attrs);
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(attrs, "attrs");
        this.f22043a = new ArrayList();
        this.f22044b = new ArrayList();
        this.f22046d = true;
        String classAttribute = attrs.getClassAttribute();
        int i4 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, f4.a.f21590b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id2 = getId();
        m mVarA = c0Var.A(id2);
        if (classAttribute != null && mVarA == null) {
            if (id2 == -1) {
                throw new IllegalStateException(s.f0.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            v vVarD = c0Var.D();
            context.getClassLoader();
            m mVarA2 = vVarD.a(classAttribute);
            kotlin.jvm.internal.m.e(mVarA2, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            mVarA2.Y = true;
            o oVar = mVarA2.O;
            if ((oVar == null ? null : oVar.f22036e) != null) {
                mVarA2.Y = true;
            }
            a aVar = new a(c0Var);
            aVar.f21911o = true;
            mVarA2.Z = this;
            aVar.e(getId(), mVarA2, string);
            if (aVar.f21904g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            c0 c0Var2 = aVar.f21912p;
            if (c0Var2.f21943t != null && !c0Var2.G) {
                c0Var2.x(true);
                aVar.a(c0Var2.I, c0Var2.J);
                c0Var2.f21926b = true;
                try {
                    c0Var2.Q(c0Var2.I, c0Var2.J);
                    c0Var2.d();
                    c0Var2.b0();
                    c0Var2.u();
                    ((HashMap) c0Var2.f21927c.f944b).values().removeAll(Collections.singleton(null));
                } catch (Throwable th2) {
                    c0Var2.d();
                    throw th2;
                }
            }
        }
        ArrayList arrayListF = c0Var.f21927c.f();
        int size = arrayListF.size();
        while (i4 < size) {
            Object obj = arrayListF.get(i4);
            i4++;
            int i10 = ((i0) obj).f21982c.S;
            getId();
        }
    }

    public final void a(View view) {
        if (this.f22044b.contains(view)) {
            this.f22043a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i4, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.m.f(child, "child");
        Object tag = child.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof m ? (m) tag : null) != null) {
            super.addView(child, i4, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        z0 z0VarC;
        kotlin.jvm.internal.m.f(insets, "insets");
        z0 z0VarC2 = z0.c(null, insets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f22045c;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, insets);
            kotlin.jvm.internal.m.e(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            z0VarC = z0.c(null, windowInsetsOnApplyWindowInsets);
        } else {
            Field field = e3.e0.f20544a;
            WindowInsets windowInsetsB = z0VarC2.b();
            if (windowInsetsB != null) {
                WindowInsets windowInsetsB2 = e3.w.b(this, windowInsetsB);
                if (!windowInsetsB2.equals(windowInsetsB)) {
                    z0VarC2 = z0.c(this, windowInsetsB2);
                }
            }
            z0VarC = z0VarC2;
        }
        if (!z0VarC.f20619a.n()) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                Field field2 = e3.e0.f20544a;
                WindowInsets windowInsetsB3 = z0VarC.b();
                if (windowInsetsB3 != null) {
                    WindowInsets windowInsetsA = e3.w.a(childAt, windowInsetsB3);
                    if (!windowInsetsA.equals(windowInsetsB3)) {
                        z0.c(childAt, windowInsetsA);
                    }
                }
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.m.f(canvas, "canvas");
        if (this.f22046d) {
            ArrayList arrayList = this.f22043a;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        kotlin.jvm.internal.m.f(canvas, "canvas");
        kotlin.jvm.internal.m.f(child, "child");
        if (this.f22046d) {
            ArrayList arrayList = this.f22043a;
            if (!arrayList.isEmpty() && arrayList.contains(child)) {
                return false;
            }
        }
        return super.drawChild(canvas, child, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        this.f22044b.remove(view);
        if (this.f22043a.remove(view)) {
            this.f22046d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends m> F getFragment() {
        p pVar;
        m mVar;
        c0 c0VarH;
        View view = this;
        while (true) {
            pVar = null;
            if (view == null) {
                mVar = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            mVar = tag instanceof m ? (m) tag : null;
            if (mVar != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (mVar == null) {
            for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof p) {
                    pVar = (p) context;
                    break;
                }
            }
            if (pVar == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            c0VarH = pVar.h();
        } else {
            if (mVar.O == null || !mVar.G) {
                throw new IllegalStateException("The Fragment " + mVar + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            c0VarH = mVar.g();
        }
        return (F) c0VarH.A(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets insets) {
        kotlin.jvm.internal.m.f(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View view = getChildAt(childCount);
                kotlin.jvm.internal.m.e(view, "view");
                a(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i4) {
        View view = getChildAt(i4);
        kotlin.jvm.internal.m.e(view, "view");
        a(view);
        super.removeViewAt(i4);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i4, int i10) {
        int i11 = i4 + i10;
        for (int i12 = i4; i12 < i11; i12++) {
            View view = getChildAt(i12);
            kotlin.jvm.internal.m.e(view, "view");
            a(view);
        }
        super.removeViews(i4, i10);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i4, int i10) {
        int i11 = i4 + i10;
        for (int i12 = i4; i12 < i11; i12++) {
            View view = getChildAt(i12);
            kotlin.jvm.internal.m.e(view, "view");
            a(view);
        }
        super.removeViewsInLayout(i4, i10);
    }

    public final void setDrawDisappearingViewsLast(boolean z2) {
        this.f22046d = z2;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.f22045c = listener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        if (view.getParent() == this) {
            this.f22044b.add(view);
        }
        super.startViewTransition(view);
    }
}
