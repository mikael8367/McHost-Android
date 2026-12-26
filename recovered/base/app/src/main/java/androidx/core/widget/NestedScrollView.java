package androidx.core.widget;

import a3.b;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.internal.ads.q3;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import e3.c;
import e3.e0;
import e3.k;
import e3.n;
import e3.s;
import e3.t;
import e3.u;
import e3.y;
import h3.e;
import h3.f;
import h3.g;
import h3.h;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements k, n {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final float f1242a0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final e f1243b0 = new e();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int[] f1244c0 = {R.attr.fillViewport};
    public int C;
    public boolean D;
    public boolean E;
    public View F;
    public boolean G;
    public VelocityTracker H;
    public boolean I;
    public boolean J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public final int[] O;
    public final int[] P;
    public int Q;
    public int R;
    public h S;
    public final q3 T;
    public final j U;
    public float V;
    public final c W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OverScroller f1248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f1249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f1250f;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.fatfrog.mchost.R.attr.nestedScrollViewStyle);
        this.f1247c = new Rect();
        this.D = true;
        this.E = false;
        this.F = null;
        this.G = false;
        this.J = true;
        this.N = -1;
        this.O = new int[2];
        this.P = new int[2];
        this.W = new c(getContext(), new xc.c(this, 14));
        int i4 = Build.VERSION.SDK_INT;
        this.f1249e = i4 >= 31 ? h3.c.a(context, attributeSet) : new EdgeEffect(context);
        this.f1250f = i4 >= 31 ? h3.c.a(context, attributeSet) : new EdgeEffect(context);
        this.f1245a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f1248d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.K = viewConfiguration.getScaledTouchSlop();
        this.L = viewConfiguration.getScaledMinimumFlingVelocity();
        this.M = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1244c0, com.fatfrog.mchost.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.T = new q3(5, (byte) 0);
        j jVar = new j();
        jVar.f6010d = this;
        this.U = jVar;
        setNestedScrollingEnabled(true);
        e0.d(this, f1243b0);
    }

    public static boolean k(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && k((View) parent, nestedScrollView);
    }

    @Override // e3.j
    public final void a(NestedScrollView nestedScrollView, int i4, int i10, int i11, int i12, int i13) {
        m(i12, i13, null);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public final boolean b(int i4) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i4);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !l(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i4 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i4 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i4 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            r(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f1247c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            r(c(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i4);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && !l(viewFindFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final int c(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i10 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i4 - verticalFadingEdgeLength : i4;
        int i11 = rect.bottom;
        if (i11 > i10 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i10, (childAt.getBottom() + layoutParams.bottomMargin) - i4);
        }
        if (rect.top >= scrollY || i11 >= i10) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i10 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0087  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i4;
        int scrollRange;
        int overScrollMode;
        if (this.f1248d.isFinished()) {
            return;
        }
        this.f1248d.computeScrollOffset();
        int currY = this.f1248d.getCurrY();
        int i10 = currY - this.R;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f1249e;
        EdgeEffect edgeEffect2 = this.f1250f;
        if (i10 <= 0 || a2.e(edgeEffect) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if (i10 < 0 && a2.e(edgeEffect2) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float f10 = height;
                iRound = Math.round(a2.j(edgeEffect2, (i10 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
                if (iRound != i10) {
                    edgeEffect2.finish();
                }
            }
            int i11 = i10;
            this.R = currY;
            iArr = this.P;
            iArr[1] = 0;
            this.U.b(0, i11, 1, iArr, null);
            i4 = i11 - iArr[1];
            scrollRange = getScrollRange();
            if (b.b()) {
                f.a(this, Math.abs(this.f1248d.getCurrVelocity()));
            }
            if (i4 != 0) {
                int scrollY = getScrollY();
                o(i4, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i12 = i4 - scrollY2;
                iArr[1] = 0;
                this.U.c(0, scrollY2, 0, i12, this.O, 1, iArr);
                i4 = i12 - iArr[1];
            }
            if (i4 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i4 < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) this.f1248d.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.f1248d.getCurrVelocity());
                    }
                }
                this.f1248d.abortAnimation();
                w(1);
            }
            if (this.f1248d.isFinished()) {
                w(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(a2.j(edgeEffect, ((-i10) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i10) {
            edgeEffect.finish();
        }
        i10 -= iRound;
        int i13 = i10;
        this.R = currY;
        iArr = this.P;
        iArr[1] = 0;
        this.U.b(0, i13, 1, iArr, null);
        i4 = i13 - iArr[1];
        scrollRange = getScrollRange();
        if (b.b()) {
            f.a(this, Math.abs(this.f1248d.getCurrVelocity()));
        }
        if (i4 != 0) {
            int scrollY3 = getScrollY();
            o(i4, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i14 = i4 - scrollY4;
            iArr[1] = 0;
            this.U.c(0, scrollY4, 0, i14, this.O, 1, iArr);
            i4 = i14 - iArr[1];
        }
        if (i4 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i4 < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f1248d.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.f1248d.getCurrVelocity());
                }
            } else if (i4 < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.f1248d.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) this.f1248d.getCurrVelocity());
            }
            this.f1248d.abortAnimation();
            w(1);
        }
        if (this.f1248d.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            w(1);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    @Override // e3.j
    public final void d(int i4, int i10, int i11, int[] iArr) {
        this.U.b(i4, i10, i11, iArr, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zJ;
        if (!super.dispatchKeyEvent(keyEvent)) {
            this.f1247c.setEmpty();
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                    if (keyEvent.getAction() != 0) {
                        zJ = false;
                    } else {
                        int keyCode = keyEvent.getKeyCode();
                        if (keyCode == 19) {
                            zJ = keyEvent.isAltPressed() ? j(33) : b(33);
                        } else if (keyCode != 20) {
                            if (keyCode == 62) {
                                p(keyEvent.isShiftPressed() ? 33 : 130);
                            } else if (keyCode == 92) {
                                zJ = j(33);
                            } else if (keyCode == 93) {
                                zJ = j(130);
                            } else if (keyCode == 122) {
                                p(33);
                            } else if (keyCode == 123) {
                                p(130);
                            }
                            zJ = false;
                        } else {
                            zJ = keyEvent.isAltPressed() ? j(130) : b(130);
                        }
                    }
                } else if (isFocused() || keyEvent.getKeyCode() == 4) {
                    zJ = false;
                } else {
                    View viewFindFocus = findFocus();
                    if (viewFindFocus == this) {
                        viewFindFocus = null;
                    }
                    View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                    if (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) {
                        zJ = false;
                    } else {
                        zJ = true;
                    }
                }
            } else if (isFocused()) {
                zJ = false;
            } else {
                zJ = false;
            }
            if (!zJ) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z2) {
        ViewParent viewParentD;
        j jVar = this.U;
        if (jVar.f6007a && (viewParentD = jVar.d(0)) != null) {
            try {
                return viewParentD.onNestedFling((NestedScrollView) jVar.f6010d, f10, f11, z2);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentD + " does not implement interface method onNestedFling", e10);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.U.a(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i4, int i10, int[] iArr, int[] iArr2) {
        return this.U.b(i4, i10, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i4, int i10, int i11, int i12, int[] iArr) {
        return this.U.c(i4, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f1249e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f1250f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // e3.j
    public final boolean e(View view, View view2, int i4, int i10) {
        return (i4 & 2) != 0;
    }

    @Override // e3.j
    public final void f(View view, View view2, int i4, int i10) {
        q3 q3Var = this.T;
        if (i10 == 1) {
            q3Var.f11888c = i4;
        } else {
            q3Var.f11887b = i4;
        }
        u(2, i10);
    }

    @Override // e3.j
    public final void g(View view, int i4) {
        q3 q3Var = this.T;
        if (i4 == 1) {
            q3Var.f11888c = 0;
        } else {
            q3Var.f11887b = 0;
        }
        w(i4);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        q3 q3Var = this.T;
        return q3Var.f11888c | q3Var.f11887b;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.V == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.V = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.V;
    }

    @Override // e3.k
    public final void h(NestedScrollView nestedScrollView, int i4, int i10, int i11, int i12, int i13, int[] iArr) {
        m(i12, i13, iArr);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.U.d(0) != null;
    }

    public final void i(int i4) {
        if (getChildCount() > 0) {
            this.f1248d.fling(getScrollX(), getScrollY(), 0, i4, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            u(2, 1);
            this.R = getScrollY();
            postInvalidateOnAnimation();
            if (b.b()) {
                f.a(this, Math.abs(this.f1248d.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.U.f6007a;
    }

    public final boolean j(int i4) {
        int childCount;
        boolean z2 = i4 == 130;
        int height = getHeight();
        Rect rect = this.f1247c;
        rect.top = 0;
        rect.bottom = height;
        if (z2 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return q(i4, rect.top, rect.bottom);
    }

    public final boolean l(View view, int i4, int i10) {
        Rect rect = this.f1247c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i4 >= getScrollY() && rect.top - i4 <= getScrollY() + i10;
    }

    public final void m(int i4, int i10, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i4);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.U.c(0, scrollY2, 0, i4 - scrollY2, null, i10, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i4, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i4, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.N) {
            int i4 = actionIndex == 0 ? 1 : 0;
            this.C = (int) motionEvent.getY(i4);
            this.N = motionEvent.getPointerId(i4);
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean o(int i4, int i10, int i11, int i12) {
        int i13;
        boolean z2;
        int i14;
        boolean z8;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i15 = i11 + i4;
        if (i10 <= 0 && i10 >= 0) {
            i13 = i10;
            z2 = false;
        } else {
            i13 = 0;
            z2 = true;
        }
        if (i15 <= i12) {
            if (i15 < 0) {
                i14 = 0;
            } else {
                i14 = i15;
                z8 = false;
            }
            if (z8 && this.U.d(1) == null) {
                this.f1248d.springBack(i13, i14, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i13, i14);
            return !z2 || z8;
        }
        i14 = i12;
        z8 = true;
        if (z8) {
            this.f1248d.springBack(i13, i14, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i13, i14);
        if (z2) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E = false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x0120  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int i4;
        int width;
        int i10;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z2;
        int i11;
        float yVelocity;
        float f10;
        long j;
        float fSqrt;
        int i12;
        if (motionEvent.getAction() != 8 || this.G) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            i4 = 9;
            axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            axisValue = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            i4 = 26;
        } else {
            axisValue = 0.0f;
            i4 = 0;
            width = 0;
        }
        if (axisValue == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return false;
        }
        r(-((int) (getVerticalScrollFactorCompat() * axisValue)), width, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i4 == 0) {
            return true;
        }
        c cVar = this.W;
        NestedScrollView nestedScrollView = (NestedScrollView) cVar.f20532b.f35910b;
        int[] iArr = cVar.f20538h;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i13 = 1;
        if (cVar.f20536f == source && cVar.f20537g == deviceId && cVar.f20535e == i4) {
            z2 = false;
            i10 = 0;
        } else {
            Context context = cVar.f20531a;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            i10 = 0;
            int source2 = motionEvent.getSource();
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 34) {
                scaledMinimumFlingVelocity = s.h(viewConfiguration, deviceId2, i4, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device == null || device.getMotionRange(i4, source2) == null) {
                    scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                } else {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i4 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID) : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    }
                }
            }
            iArr[0] = scaledMinimumFlingVelocity;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i14 >= 34) {
                scaledMaximumFlingVelocity = s.g(viewConfiguration, deviceId3, i4, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                if (device2 == null || device2.getMotionRange(i4, source3) == null) {
                    scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                } else {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i4 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID) : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 == -1) {
                        scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                    } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    }
                }
            }
            iArr[1] = scaledMaximumFlingVelocity;
            cVar.f20536f = source;
            cVar.f20537g = deviceId;
            cVar.f20535e = i4;
            z2 = true;
        }
        if (iArr[i10] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = cVar.f20533c;
            if (velocityTracker == null) {
                return true;
            }
            velocityTracker.recycle();
            cVar.f20533c = null;
            return true;
        }
        if (cVar.f20533c == null) {
            cVar.f20533c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = cVar.f20533c;
        Map map = t.f20601a;
        velocityTracker2.addMovement(motionEvent);
        int i15 = 20;
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            Map map2 = t.f20601a;
            if (!map2.containsKey(velocityTracker2)) {
                map2.put(velocityTracker2, new u());
            }
            u uVar = (u) map2.get(velocityTracker2);
            long[] jArr = uVar.f20604b;
            long eventTime = motionEvent.getEventTime();
            if (uVar.f20606d != 0 && eventTime - jArr[uVar.f20607e] > 40) {
                uVar.f20606d = i10;
                uVar.f20605c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            int i16 = (uVar.f20607e + 1) % 20;
            uVar.f20607e = i16;
            int i17 = uVar.f20606d;
            if (i17 != 20) {
                uVar.f20606d = i17 + 1;
            }
            uVar.f20603a[i16] = motionEvent.getAxisValue(26);
            jArr[uVar.f20607e] = eventTime;
        }
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        u uVar2 = (u) t.f20601a.get(velocityTracker2);
        if (uVar2 != null) {
            float[] fArr = uVar2.f20603a;
            long[] jArr2 = uVar2.f20604b;
            int i18 = uVar2.f20606d;
            if (i18 < 2) {
                i11 = i4;
                i12 = 1000;
                fSqrt = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            } else {
                int i19 = uVar2.f20607e;
                int i20 = ((i19 + 20) - (i18 - 1)) % 20;
                long j10 = jArr2[i19];
                while (true) {
                    j = jArr2[i20];
                    if (j10 - j <= 100) {
                        break;
                    }
                    uVar2.f20606d--;
                    i20 = (i20 + 1) % 20;
                }
                int i21 = uVar2.f20606d;
                if (i21 < 2) {
                    i11 = i4;
                    i12 = 1000;
                    fSqrt = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else if (i21 == 2) {
                    int i22 = (i20 + 1) % 20;
                    long j11 = jArr2[i22];
                    if (j == j11) {
                        i11 = i4;
                        i12 = 1000;
                        fSqrt = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    } else {
                        i11 = i4;
                        i12 = 1000;
                        fSqrt = fArr[i22] / (j11 - j);
                    }
                } else {
                    float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    int i23 = 0;
                    int i24 = 0;
                    while (true) {
                        if (i23 >= uVar2.f20606d - 1) {
                            break;
                        }
                        int i25 = i23 + i20;
                        long j12 = jArr2[i25 % 20];
                        int i26 = (i25 + 1) % i15;
                        if (jArr2[i26] != j12) {
                            i24++;
                            float fSqrt2 = (f11 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f11) * 2.0f));
                            float f12 = fArr[i26] / (jArr2[i26] - j12);
                            float fAbs = (Math.abs(f12) * (f12 - fSqrt2)) + f11;
                            if (i24 == i13) {
                                fAbs *= 0.5f;
                            }
                            f11 = fAbs;
                        }
                        i23++;
                        i4 = i4;
                        i15 = 20;
                        i13 = 1;
                    }
                    i11 = i4;
                    fSqrt = ((float) Math.sqrt(Math.abs(f11) * 2.0f)) * (f11 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -1.0f : 1.0f);
                    i12 = 1000;
                }
            }
            float f13 = fSqrt * i12;
            uVar2.f20605c = f13;
            if (f13 < (-Math.abs((float) r3))) {
                uVar2.f20605c = -Math.abs(Float.MAX_VALUE);
            } else if (uVar2.f20605c > Math.abs((float) r3)) {
                uVar2.f20605c = Math.abs((float) r3);
            }
        } else {
            i11 = i4;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            yVelocity = s.d(velocityTracker2, i11);
        } else {
            int i27 = i11;
            if (i27 == 0) {
                yVelocity = velocityTracker2.getXVelocity();
            } else if (i27 == 1) {
                yVelocity = velocityTracker2.getYVelocity();
            } else {
                u uVar3 = (u) t.f20601a.get(velocityTracker2);
                yVelocity = (uVar3 == null || i27 != 26) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : uVar3.f20605c;
            }
        }
        float f14 = yVelocity * (-nestedScrollView.getVerticalScrollFactorCompat());
        float fSignum = Math.signum(f14);
        if (z2 || (fSignum != Math.signum(cVar.f20534d) && fSignum != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
            nestedScrollView.f1248d.abortAnimation();
        }
        if (Math.abs(f14) < iArr[0]) {
            return true;
        }
        int i28 = iArr[1];
        float fMax = Math.max(-i28, Math.min(f14, i28));
        if (fMax == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f10 = 0.0f;
        } else {
            nestedScrollView.f1248d.abortAnimation();
            nestedScrollView.i((int) fMax);
            f10 = fMax;
        }
        cVar.f20534d = f10;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action == 2 && this.G) {
            return true;
        }
        int i4 = action & 255;
        if (i4 == 0) {
            int y2 = (int) motionEvent.getY();
            int x3 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y2 < childAt.getTop() - scrollY || y2 >= childAt.getBottom() - scrollY || x3 < childAt.getLeft() || x3 >= childAt.getRight()) {
                    if (!v(motionEvent) && this.f1248d.isFinished()) {
                        z2 = false;
                    }
                    this.G = z2;
                    velocityTracker = this.H;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.H = null;
                    }
                } else {
                    this.C = y2;
                    this.N = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.H;
                    if (velocityTracker3 == null) {
                        this.H = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.H.addMovement(motionEvent);
                    this.f1248d.computeScrollOffset();
                    if (!v(motionEvent) && this.f1248d.isFinished()) {
                        z2 = false;
                    }
                    this.G = z2;
                    u(2, 0);
                }
            } else {
                if (!v(motionEvent)) {
                    z2 = false;
                }
                this.G = z2;
                velocityTracker = this.H;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.H = null;
                }
            }
        } else if (i4 == 1) {
            this.G = false;
            this.N = -1;
            velocityTracker2 = this.H;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.H = null;
            }
            if (this.f1248d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else if (i4 == 2) {
            int i10 = this.N;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y10 - this.C) > this.K && (2 & getNestedScrollAxes()) == 0) {
                        this.G = true;
                        this.C = y10;
                        if (this.H == null) {
                            this.H = VelocityTracker.obtain();
                        }
                        this.H.addMovement(motionEvent);
                        this.Q = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i4 == 3) {
            this.G = false;
            this.N = -1;
            velocityTracker2 = this.H;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.H = null;
            }
            if (this.f1248d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            w(0);
        } else if (i4 == 6) {
            n(motionEvent);
        }
        return this.G;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        int measuredHeight;
        super.onLayout(z2, i4, i10, i11, i12);
        int i13 = 0;
        this.D = false;
        View view = this.F;
        if (view != null && k(view, this)) {
            View view2 = this.F;
            Rect rect = this.f1247c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iC = c(rect);
            if (iC != 0) {
                scrollBy(0, iC);
            }
        }
        this.F = null;
        if (!this.E) {
            if (this.S != null) {
                scrollTo(getScrollX(), this.S.f23092a);
                this.S = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i13 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i13 != scrollY) {
                scrollTo(getScrollX(), i13);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.E = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i10) {
        super.onMeasure(i4, i10);
        if (this.I && View.MeasureSpec.getMode(i10) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z2) {
        if (z2) {
            return false;
        }
        dispatchNestedFling(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, true);
        i((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return this.U.a(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i4, int i10, int[] iArr) {
        this.U.b(i4, i10, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i4, int i10, int i11, int i12) {
        m(i12, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i4) {
        f(view, view2, i4, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i4, int i10, boolean z2, boolean z8) {
        super.scrollTo(i4, i10);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i4, Rect rect) {
        if (i4 == 2) {
            i4 = 130;
        } else if (i4 == 1) {
            i4 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i4) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i4);
        if (viewFindNextFocus != null && l(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i4, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.getSuperState());
        this.S = hVar;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        hVar.f23092a = getScrollY();
        return hVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i4, int i10, int i11, int i12) {
        super.onScrollChanged(i4, i10, i11, i12);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i10, int i11, int i12) {
        super.onSizeChanged(i4, i10, i11, i12);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !l(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.f1247c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iC = c(rect);
        if (iC != 0) {
            if (this.J) {
                t(0, iC, false);
            } else {
                scrollBy(0, iC);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i4) {
        return e(view, view2, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        g(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0133  */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float fJ;
        int iRound;
        int i4;
        ViewParent parent2;
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Q = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f10 = this.Q;
        float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        motionEventObtain.offsetLocation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f1249e;
            EdgeEffect edgeEffect2 = this.f1250f;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.H;
                velocityTracker.computeCurrentVelocity(1000, this.M);
                int yVelocity = (int) velocityTracker.getYVelocity(this.N);
                if (Math.abs(yVelocity) >= this.L) {
                    if (a2.e(edgeEffect) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        if (s(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            i(-yVelocity);
                        }
                    } else if (a2.e(edgeEffect2) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        int i10 = -yVelocity;
                        if (s(edgeEffect2, i10)) {
                            edgeEffect2.onAbsorb(i10);
                        } else {
                            i(i10);
                        }
                    } else {
                        int i11 = -yVelocity;
                        float f12 = i11;
                        if (!this.U.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12)) {
                            dispatchNestedFling(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12, true);
                            i(i11);
                        }
                    }
                } else if (this.f1248d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.N = -1;
                this.G = false;
                VelocityTracker velocityTracker2 = this.H;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.H = null;
                }
                w(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.N);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.N + " in onTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    int i12 = this.C - y2;
                    float x3 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i12 / getHeight();
                    if (a2.e(edgeEffect) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        fJ = -a2.j(edgeEffect, -height, x3);
                        if (a2.e(edgeEffect) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            edgeEffect.onRelease();
                        }
                    } else if (a2.e(edgeEffect2) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        fJ = a2.j(edgeEffect2, height, 1.0f - x3);
                        if (a2.e(edgeEffect2) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f11 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i4 = i12 - iRound;
                        if (!this.G && Math.abs(i4) > this.K) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.G = true;
                            if (i4 > 0) {
                                i4 -= this.K;
                            } else {
                                i4 += this.K;
                            }
                        }
                        if (this.G) {
                            int iR = r(i4, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.C = y2 - iR;
                            this.Q += iR;
                        }
                    }
                    f11 = fJ;
                    iRound = Math.round(f11 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i4 = i12 - iRound;
                    if (!this.G) {
                        parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.G = true;
                        if (i4 > 0) {
                            i4 -= this.K;
                        } else {
                            i4 += this.K;
                        }
                    }
                    if (this.G) {
                        int iR2 = r(i4, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.C = y2 - iR2;
                        this.Q += iR2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.G && getChildCount() > 0) {
                    if (this.f1248d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.N = -1;
                this.G = false;
                VelocityTracker velocityTracker3 = this.H;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.H = null;
                }
                w(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.C = (int) motionEvent.getY(actionIndex);
                this.N = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                n(motionEvent);
                this.C = (int) motionEvent.getY(motionEvent.findPointerIndex(this.N));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.G && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f1248d.isFinished()) {
                this.f1248d.abortAnimation();
                w(1);
            }
            int y10 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.C = y10;
            this.N = pointerId;
            u(2, 0);
        }
        VelocityTracker velocityTracker4 = this.H;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(int i4) {
        boolean z2 = i4 == 130;
        int height = getHeight();
        Rect rect = this.f1247c;
        if (z2) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i10 = rect.top;
        int i11 = height + i10;
        rect.bottom = i11;
        q(i4, i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean q(int i4, int i10, int i11) {
        boolean z2;
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = height + scrollY;
        boolean z8 = i4 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z10 = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = focusables.get(i13);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z11 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z10 = z11;
                } else {
                    boolean z12 = (z8 && top < view.getTop()) || (!z8 && bottom > view.getBottom());
                    if (z10) {
                        if (z11 && z12) {
                            view = view2;
                        }
                    } else if (z11) {
                        view = view2;
                        z10 = true;
                    } else if (z12) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i10 < scrollY || i11 > i12) {
            r(z8 ? i10 - scrollY : i11 - i12, 0, 1, true);
            z2 = true;
        } else {
            z2 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i4);
        }
        return z2;
    }

    public final int r(int i4, int i10, int i11, boolean z2) {
        int i12;
        int i13;
        boolean z8;
        VelocityTracker velocityTracker;
        if (i11 == 1) {
            u(2, i11);
        }
        boolean zB = this.U.b(0, i4, i11, this.P, this.O);
        int[] iArr = this.O;
        int[] iArr2 = this.P;
        if (zB) {
            i12 = i4 - iArr2[1];
            i13 = iArr[1];
        } else {
            i12 = i4;
            i13 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z10 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z2;
        boolean z11 = o(i12, 0, scrollY, scrollRange) && this.U.d(i11) == null;
        int scrollY2 = getScrollY() - scrollY;
        iArr2[1] = 0;
        this.U.c(0, scrollY2, 0, i12 - scrollY2, this.O, i11, iArr2);
        int i14 = i13 + iArr[1];
        int i15 = i12 - iArr2[1];
        int i16 = scrollY + i15;
        EdgeEffect edgeEffect = this.f1250f;
        EdgeEffect edgeEffect2 = this.f1249e;
        if (i16 < 0) {
            if (z10) {
                a2.j(edgeEffect2, (-i15) / getHeight(), i10 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i16 > scrollRange && z10) {
            a2.j(edgeEffect, i15 / getHeight(), 1.0f - (i10 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z8 = z11;
        } else {
            postInvalidateOnAnimation();
            z8 = false;
        }
        if (z8 && i11 == 0 && (velocityTracker = this.H) != null) {
            velocityTracker.clear();
        }
        if (i11 == 1) {
            w(i11);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i14;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.D) {
            this.F = view2;
        } else {
            Rect rect = this.f1247c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iC = c(rect);
            if (iC != 0) {
                scrollBy(0, iC);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iC = c(rect);
        boolean z8 = iC != 0;
        if (z8) {
            if (z2) {
                scrollBy(0, iC);
                return z8;
            }
            t(0, iC, false);
        }
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        VelocityTracker velocityTracker;
        if (z2 && (velocityTracker = this.H) != null) {
            velocityTracker.recycle();
            this.H = null;
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.D = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect, int i4) {
        if (i4 > 0) {
            return true;
        }
        float fE = a2.e(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i4) * 0.35f;
        float f10 = this.f1245a * 0.015f;
        double dLog = Math.log(fAbs / f10);
        double d10 = f1242a0;
        return ((float) (Math.exp((d10 / (d10 - 1.0d)) * dLog) * ((double) f10))) < fE;
    }

    @Override // android.view.View
    public final void scrollTo(int i4, int i10) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i4 < 0) {
                i4 = 0;
            } else if (width + i4 > width2) {
                i4 = width2 - width;
            }
            if (height >= height2 || i10 < 0) {
                i10 = 0;
            } else if (height + i10 > height2) {
                i10 = height2 - height;
            }
            if (i4 == getScrollX() && i10 == getScrollY()) {
                return;
            }
            super.scrollTo(i4, i10);
        }
    }

    public void setFillViewport(boolean z2) {
        if (z2 != this.I) {
            this.I = z2;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        j jVar = this.U;
        if (jVar.f6007a) {
            NestedScrollView nestedScrollView = (NestedScrollView) jVar.f6010d;
            Field field = e0.f20544a;
            y.h(nestedScrollView);
        }
        jVar.f6007a = z2;
    }

    public void setSmoothScrollingEnabled(boolean z2) {
        this.J = z2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i4) {
        return u(i4, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        w(0);
    }

    public final void t(int i4, int i10, boolean z2) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1246b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i10 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.f1248d.startScroll(getScrollX(), scrollY, 0, iMax, 250);
            if (z2) {
                u(2, 1);
            } else {
                w(1);
            }
            this.R = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f1248d.isFinished()) {
                this.f1248d.abortAnimation();
                w(1);
            }
            scrollBy(i4, i10);
        }
        this.f1246b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean u(int i4, int i10) {
        boolean zOnStartNestedScroll;
        j jVar = this.U;
        View view = (NestedScrollView) jVar.f6010d;
        if (jVar.d(i10) != null) {
            return true;
        }
        if (jVar.f6007a) {
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z2 = parent instanceof e3.j;
                if (z2) {
                    zOnStartNestedScroll = ((e3.j) parent).e(view2, view, i4, i10);
                } else if (i10 == 0) {
                    try {
                        zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i4);
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e10);
                        zOnStartNestedScroll = false;
                    }
                } else {
                    zOnStartNestedScroll = false;
                }
                if (zOnStartNestedScroll) {
                    if (i10 == 0) {
                        jVar.f6008b = parent;
                    } else if (i10 == 1) {
                        jVar.f6009c = parent;
                    }
                    if (z2) {
                        ((e3.j) parent).f(view2, view, i4, i10);
                        return true;
                    }
                    if (i10 != 0) {
                        return true;
                    }
                    try {
                        parent.onNestedScrollAccepted(view2, view, i4);
                        return true;
                    } catch (AbstractMethodError e11) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e11);
                        return true;
                    }
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
        }
        return false;
    }

    public final boolean v(MotionEvent motionEvent) {
        boolean z2;
        EdgeEffect edgeEffect = this.f1249e;
        if (a2.e(edgeEffect) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            a2.j(edgeEffect, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, motionEvent.getX() / getWidth());
            z2 = true;
        } else {
            z2 = false;
        }
        EdgeEffect edgeEffect2 = this.f1250f;
        if (a2.e(edgeEffect2) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return z2;
        }
        a2.j(edgeEffect2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final void w(int i4) {
        j jVar = this.U;
        ViewParent viewParentD = jVar.d(i4);
        if (viewParentD != null) {
            NestedScrollView nestedScrollView = (NestedScrollView) jVar.f6010d;
            if (viewParentD instanceof e3.j) {
                ((e3.j) viewParentD).g(nestedScrollView, i4);
            } else if (i4 == 0) {
                try {
                    viewParentD.onStopNestedScroll(nestedScrollView);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentD + " does not implement interface method onStopNestedScroll", e10);
                }
            }
            if (i4 == 0) {
                jVar.f6008b = null;
            } else {
                if (i4 != 1) {
                    return;
                }
                jVar.f6009c = null;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        if (getChildCount() <= 0) {
            super.addView(view, i4);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i4, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(g gVar) {
    }
}
