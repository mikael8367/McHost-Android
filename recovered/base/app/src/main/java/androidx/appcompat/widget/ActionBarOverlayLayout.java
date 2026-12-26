package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import cf.x5;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.q3;
import e3.e0;
import e3.j;
import e3.k;
import e3.o0;
import e3.p0;
import e3.q0;
import e3.r0;
import e3.w;
import e3.x0;
import e3.y;
import e3.z0;
import java.lang.reflect.Field;
import m.b;
import m.c;
import m.d;
import m.e;
import m.f;
import m.j0;
import m.z1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements j, k {
    public static final int[] V = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final z0 W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final Rect f1038a0;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public final Rect G;
    public final Rect H;
    public final Rect I;
    public final Rect J;
    public z0 K;
    public z0 L;
    public z0 M;
    public z0 N;
    public OverScroller O;
    public ViewPropertyAnimator P;
    public final b Q;
    public final c R;
    public final c S;
    public final q3 T;
    public final f U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ContentFrameLayout f1040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarContainer f1041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j0 f1042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f1043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1044f;

    static {
        r0 p0Var;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            p0Var = new q0();
        } else {
            p0Var = i4 >= 29 ? new p0() : new o0();
        }
        p0Var.g(x2.c.b(0, 1, 0, 1));
        W = p0Var.b();
        f1038a0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.G = new Rect();
        this.H = new Rect();
        this.I = new Rect();
        this.J = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        z0 z0Var = z0.f20618b;
        this.K = z0Var;
        this.L = z0Var;
        this.M = z0Var;
        this.N = z0Var;
        this.Q = new b(this, 0);
        this.R = new c(this, 0);
        this.S = new c(this, 1);
        i(context);
        this.T = new q3(5, (byte) 0);
        f fVar = new f(context);
        fVar.setWillNotDraw(true);
        this.U = fVar;
        addView(fVar);
    }

    public static boolean b(View view, Rect rect, boolean z2) {
        boolean z8;
        e eVar = (e) view.getLayoutParams();
        int i4 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int i10 = rect.left;
        if (i4 != i10) {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i10;
            z8 = true;
        } else {
            z8 = false;
        }
        int i11 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int i12 = rect.top;
        if (i11 != i12) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i12;
            z8 = true;
        }
        int i13 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int i14 = rect.right;
        if (i13 != i14) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i14;
            z8 = true;
        }
        if (z2) {
            int i15 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i16 = rect.bottom;
            if (i15 != i16) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i16;
                return true;
            }
        }
        return z8;
    }

    @Override // e3.j
    public final void a(NestedScrollView nestedScrollView, int i4, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            onNestedScroll(nestedScrollView, i4, i10, i11, i12);
        }
    }

    public final void c() {
        removeCallbacks(this.R);
        removeCallbacks(this.S);
        ViewPropertyAnimator viewPropertyAnimator = this.P;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f1043e != null) {
            if (this.f1041c.getVisibility() == 0) {
                translationY = (int) (this.f1041c.getTranslationY() + this.f1041c.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f1043e.setBounds(0, translationY, getWidth(), this.f1043e.getIntrinsicHeight() + translationY);
            this.f1043e.draw(canvas);
        }
    }

    @Override // e3.j
    public final boolean e(View view, View view2, int i4, int i10) {
        return i10 == 0 && onStartNestedScroll(view, view2, i4);
    }

    @Override // e3.j
    public final void f(View view, View view2, int i4, int i10) {
        if (i10 == 0) {
            onNestedScrollAccepted(view, view2, i4);
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // e3.j
    public final void g(View view, int i4) {
        if (i4 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1041c;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        q3 q3Var = this.T;
        return q3Var.f11888c | q3Var.f11887b;
    }

    public CharSequence getTitle() {
        j();
        return ((z1) this.f1042d).f28009a.getTitle();
    }

    @Override // e3.k
    public final void h(NestedScrollView nestedScrollView, int i4, int i10, int i11, int i12, int i13, int[] iArr) {
        a(nestedScrollView, i4, i10, i11, i12, i13);
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(V);
        this.f1039a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1043e = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.O = new OverScroller(context);
    }

    public final void j() {
        j0 wrapper;
        if (this.f1040b == null) {
            this.f1040b = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f1041c = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof j0) {
                wrapper = (j0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f1042d = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        j();
        z0 z0VarC = z0.c(this, windowInsets);
        x0 x0Var = z0VarC.f20619a;
        boolean zB = b(this.f1041c, new Rect(x0Var.k().f35314a, x0Var.k().f35315b, x0Var.k().f35316c, x0Var.k().f35317d), false);
        Field field = e0.f20544a;
        Rect rect = this.G;
        y.b(this, z0VarC, rect);
        z0 z0VarM = x0Var.m(rect.left, rect.top, rect.right, rect.bottom);
        this.K = z0VarM;
        boolean z2 = true;
        if (!this.L.equals(z0VarM)) {
            this.L = this.K;
            zB = true;
        }
        Rect rect2 = this.H;
        if (rect2.equals(rect)) {
            z2 = zB;
        } else {
            rect2.set(rect);
        }
        if (z2) {
            requestLayout();
        }
        return x0Var.a().f20619a.c().f20619a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        Field field = e0.f20544a;
        w.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00df  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ef  */
    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        int measuredHeight;
        z0 z0Var;
        int i11;
        r0 o0Var;
        j();
        measureChildWithMargins(this.f1041c, i4, 0, i10, 0);
        e eVar = (e) this.f1041c.getLayoutParams();
        int iMax = Math.max(0, this.f1041c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f1041c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1041c.getMeasuredState());
        Field field = e0.f20544a;
        boolean z2 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z2) {
            measuredHeight = this.f1039a;
            if (this.C && this.f1041c.getTabContainer() != null) {
                measuredHeight += this.f1039a;
            }
        } else {
            measuredHeight = this.f1041c.getVisibility() != 8 ? this.f1041c.getMeasuredHeight() : 0;
        }
        Rect rect = this.G;
        Rect rect2 = this.I;
        rect2.set(rect);
        this.M = this.K;
        if (this.f1044f || z2) {
            x2.c cVarB = x2.c.b(this.M.f20619a.k().f35314a, this.M.f20619a.k().f35315b + measuredHeight, this.M.f20619a.k().f35316c, this.M.f20619a.k().f35317d);
            z0Var = this.M;
            i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30) {
                o0Var = new q0(z0Var);
            } else if (i11 >= 29) {
                o0Var = new p0(z0Var);
            } else {
                o0Var = new o0(z0Var);
            }
            o0Var.g(cVarB);
            this.M = o0Var.b();
        } else {
            f fVar = this.U;
            z0 z0Var2 = W;
            Rect rect3 = this.J;
            y.b(fVar, z0Var2, rect3);
            if (rect3.equals(f1038a0)) {
                x2.c cVarB2 = x2.c.b(this.M.f20619a.k().f35314a, this.M.f20619a.k().f35315b + measuredHeight, this.M.f20619a.k().f35316c, this.M.f20619a.k().f35317d);
                z0Var = this.M;
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 30) {
                    o0Var = new q0(z0Var);
                } else if (i11 >= 29) {
                    o0Var = new p0(z0Var);
                } else {
                    o0Var = new o0(z0Var);
                }
                o0Var.g(cVarB2);
                this.M = o0Var.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.M = this.M.f20619a.m(0, measuredHeight, 0, 0);
            }
        }
        b(this.f1040b, rect2, true);
        if (!this.N.equals(this.M)) {
            z0 z0Var3 = this.M;
            this.N = z0Var3;
            ContentFrameLayout contentFrameLayout = this.f1040b;
            WindowInsets windowInsetsB = z0Var3.b();
            if (windowInsetsB != null) {
                WindowInsets windowInsetsA = w.a(contentFrameLayout, windowInsetsB);
                if (!windowInsetsA.equals(windowInsetsB)) {
                    z0.c(contentFrameLayout, windowInsetsA);
                }
            }
        }
        measureChildWithMargins(this.f1040b, i4, 0, i10, 0);
        e eVar2 = (e) this.f1040b.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1040b.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1040b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1040b.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i4, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z2) {
        if (!this.D || !z2) {
            return false;
        }
        this.O.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.O.getFinalY() > this.f1041c.getHeight()) {
            c();
            this.S.run();
        } else {
            c();
            this.R.run();
        }
        this.E = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i10, int i11, int i12) {
        int i13 = this.F + i10;
        this.F = i13;
        setActionBarHideOffset(i13);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        this.T.f11887b = i4;
        this.F = getActionBarHideOffset();
        c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        if ((i4 & 2) == 0 || this.f1041c.getVisibility() != 0) {
            return false;
        }
        return this.D;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.D || this.E) {
            return;
        }
        if (this.F <= this.f1041c.getHeight()) {
            c();
            postDelayed(this.R, 600L);
        } else {
            c();
            postDelayed(this.S, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i4) {
        super.onWindowSystemUiVisibilityChanged(i4);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i4) {
        super.onWindowVisibilityChanged(i4);
    }

    public void setActionBarHideOffset(int i4) {
        c();
        this.f1041c.setTranslationY(-Math.max(0, Math.min(i4, this.f1041c.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.C = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.D) {
            this.D = z2;
            if (z2) {
                return;
            }
            c();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i4) {
        j();
        z1 z1Var = (z1) this.f1042d;
        z1Var.f28012d = i4 != 0 ? x5.g(z1Var.f28009a.getContext(), i4) : null;
        z1Var.c();
    }

    public void setLogo(int i4) {
        j();
        z1 z1Var = (z1) this.f1042d;
        z1Var.f28013e = i4 != 0 ? x5.g(z1Var.f28009a.getContext(), i4) : null;
        z1Var.c();
    }

    public void setOverlayMode(boolean z2) {
        this.f1044f = z2;
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((z1) this.f1042d).f28018k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        z1 z1Var = (z1) this.f1042d;
        if (z1Var.f28015g) {
            return;
        }
        Toolbar toolbar = z1Var.f28009a;
        z1Var.f28016h = charSequence;
        if ((z1Var.f28010b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (z1Var.f28015g) {
                e0.e(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        z1 z1Var = (z1) this.f1042d;
        z1Var.f28012d = drawable;
        z1Var.c();
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i4) {
    }

    @Override // e3.j
    public final void d(int i4, int i10, int i11, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i10, int[] iArr) {
    }
}
