package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.unity3d.services.UnityAdsConstants;
import kj.e;
import l.c;
import l.i;
import l.j;
import l.k;
import m.d2;
import m.g;
import m.l;
import m.m;
import m.t0;
import m.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends u0 implements i {
    public j L;
    public Context M;
    public int N;
    public m.j O;
    public r8.i P;
    public boolean Q;
    public int R;
    public final int S;
    public final int T;
    public m U;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.S = (int) (56.0f * f10);
        this.T = (int) (f10 * 4.0f);
        this.M = context;
        this.N = 0;
    }

    public static l h() {
        l lVar = new l(-2, -2);
        lVar.f27917a = false;
        ((LinearLayout.LayoutParams) lVar).gravity = 16;
        return lVar;
    }

    public static l i(ViewGroup.LayoutParams layoutParams) {
        l lVar;
        if (layoutParams == null) {
            return h();
        }
        if (layoutParams instanceof l) {
            l lVar2 = (l) layoutParams;
            lVar = new l(lVar2);
            lVar.f27917a = lVar2.f27917a;
        } else {
            lVar = new l(layoutParams);
        }
        if (((LinearLayout.LayoutParams) lVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) lVar).gravity = 16;
        }
        return lVar;
    }

    @Override // l.i
    public final boolean a(k kVar) {
        return this.L.p(kVar, null, 0);
    }

    @Override // m.u0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof l;
    }

    @Override // m.u0
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ t0 generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // m.u0
    /* JADX INFO: renamed from: e */
    public final t0 generateLayoutParams(AttributeSet attributeSet) {
        return new l(getContext(), attributeSet);
    }

    @Override // m.u0
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ t0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    @Override // m.u0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // m.u0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.L == null) {
            Context context = getContext();
            j jVar = new j(context);
            this.L = jVar;
            jVar.f26164e = new q5.j(this, 26);
            m.j jVar2 = new m.j(context);
            this.O = jVar2;
            jVar2.G = true;
            jVar2.H = true;
            jVar2.f27905e = new e(4);
            this.L.b(jVar2, this.M);
            m.j jVar3 = this.O;
            jVar3.C = this;
            this.L = jVar3.f27903c;
        }
        return this.L;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        m.j jVar = this.O;
        m.i iVar = jVar.D;
        if (iVar != null) {
            return iVar.getDrawable();
        }
        if (jVar.F) {
            return jVar.E;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.N;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i4) {
        boolean zA = false;
        if (i4 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i4 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i4);
        if (i4 < getChildCount() && (childAt instanceof m.k)) {
            zA = ((m.k) childAt).a();
        }
        return (i4 <= 0 || !(childAt2 instanceof m.k)) ? zA : ((m.k) childAt2).c() | zA;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m.j jVar = this.O;
        if (jVar != null) {
            jVar.f();
            g gVar = this.O.N;
            if (gVar == null || !gVar.b()) {
                return;
            }
            this.O.e();
            this.O.g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m.j jVar = this.O;
        if (jVar != null) {
            jVar.e();
            g gVar = jVar.O;
            if (gVar == null || !gVar.b()) {
                return;
            }
            gVar.f26215i.dismiss();
        }
    }

    @Override // m.u0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        int width;
        int paddingLeft;
        if (!this.Q) {
            super.onLayout(z2, i4, i10, i11, i12);
            return;
        }
        int childCount = getChildCount();
        int i13 = (i12 - i10) / 2;
        int dividerWidth = getDividerWidth();
        int i14 = i11 - i4;
        int paddingRight = (i14 - getPaddingRight()) - getPaddingLeft();
        boolean z8 = d2.f27884a;
        boolean z10 = getLayoutDirection() == 1;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                l lVar = (l) childAt.getLayoutParams();
                if (lVar.f27917a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i17)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z10) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) lVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) lVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i18 = i13 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i18, width, measuredHeight + i18);
                    paddingRight -= measuredWidth;
                    i15 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) lVar).leftMargin) + ((LinearLayout.LayoutParams) lVar).rightMargin;
                    j(i17);
                    i16++;
                }
            }
        }
        if (childCount == 1 && i15 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i19 = (i14 / 2) - (measuredWidth2 / 2);
            int i20 = i13 - (measuredHeight2 / 2);
            childAt2.layout(i19, i20, measuredWidth2 + i19, measuredHeight2 + i20);
            return;
        }
        int i21 = i16 - (i15 ^ 1);
        int iMax = Math.max(0, i21 > 0 ? paddingRight / i21 : 0);
        if (z10) {
            int width2 = getWidth() - getPaddingRight();
            for (int i22 = 0; i22 < childCount; i22++) {
                View childAt3 = getChildAt(i22);
                l lVar2 = (l) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !lVar2.f27917a) {
                    int i23 = width2 - ((LinearLayout.LayoutParams) lVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i24 = i13 - (measuredHeight3 / 2);
                    childAt3.layout(i23 - measuredWidth3, i24, i23, measuredHeight3 + i24);
                    width2 = i23 - ((measuredWidth3 + ((LinearLayout.LayoutParams) lVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt4 = getChildAt(i25);
            l lVar3 = (l) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !lVar3.f27917a) {
                int i26 = paddingLeft2 + ((LinearLayout.LayoutParams) lVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i27 = i13 - (measuredHeight4 / 2);
                childAt4.layout(i26, i27, i26 + measuredWidth4, measuredHeight4 + i27);
                paddingLeft2 = c.b(measuredWidth4, ((LinearLayout.LayoutParams) lVar3).rightMargin, iMax, i26);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // m.u0, android.view.View
    public final void onMeasure(int i4, int i10) {
        int i11;
        int i12;
        ?? r11;
        int i13;
        int i14;
        j jVar;
        boolean z2 = this.Q;
        boolean z8 = View.MeasureSpec.getMode(i4) == 1073741824;
        this.Q = z8;
        if (z2 != z8) {
            this.R = 0;
        }
        int size = View.MeasureSpec.getSize(i4);
        if (this.Q && (jVar = this.L) != null && size != this.R) {
            this.R = size;
            jVar.o(true);
        }
        int childCount = getChildCount();
        if (!this.Q || childCount <= 0) {
            for (int i15 = 0; i15 < childCount; i15++) {
                l lVar = (l) getChildAt(i15).getLayoutParams();
                ((LinearLayout.LayoutParams) lVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) lVar).leftMargin = 0;
            }
            super.onMeasure(i4, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i4);
        int size3 = View.MeasureSpec.getSize(i10);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, paddingBottom, -2);
        int i16 = size2 - paddingRight;
        int i17 = this.S;
        int i18 = i16 / i17;
        int i19 = i16 % i17;
        if (i18 == 0) {
            setMeasuredDimension(i16, 0);
            return;
        }
        int i20 = (i19 / i18) + i17;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i21 = 0;
        int iMax2 = 0;
        int i22 = 0;
        boolean z10 = false;
        int i23 = 0;
        long j = 0;
        while (true) {
            i11 = this.T;
            if (i22 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i22);
            int i24 = size3;
            int i25 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i13 = i20;
            } else {
                boolean z11 = childAt instanceof ActionMenuItemView;
                i21++;
                if (z11) {
                    childAt.setPadding(i11, 0, i11, 0);
                }
                l lVar2 = (l) childAt.getLayoutParams();
                lVar2.f27922f = false;
                lVar2.f27919c = 0;
                lVar2.f27918b = 0;
                lVar2.f27920d = false;
                ((LinearLayout.LayoutParams) lVar2).leftMargin = 0;
                ((LinearLayout.LayoutParams) lVar2).rightMargin = 0;
                lVar2.f27921e = z11 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i26 = lVar2.f27917a ? 1 : i18;
                l lVar3 = (l) childAt.getLayoutParams();
                int i27 = i18;
                i13 = i20;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i25, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z11 ? (ActionMenuItemView) childAt : null;
                boolean z12 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z13 = z12;
                if (i26 <= 0 || (z12 && i26 < 2)) {
                    i14 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i13 * i26, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i14 = measuredWidth / i13;
                    if (measuredWidth % i13 != 0) {
                        i14++;
                    }
                    if (z13 && i14 < 2) {
                        i14 = 2;
                    }
                }
                lVar3.f27920d = !lVar3.f27917a && z13;
                lVar3.f27918b = i14;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i13, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i14);
                if (lVar2.f27920d) {
                    i23++;
                }
                if (lVar2.f27917a) {
                    z10 = true;
                }
                i18 = i27 - i14;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i14 == 1) {
                    j |= (long) (1 << i22);
                }
            }
            i22++;
            size3 = i24;
            paddingBottom = i25;
            i20 = i13;
        }
        int i28 = size3;
        int i29 = i18;
        int i30 = i20;
        boolean z14 = z10 && i21 == 2;
        int i31 = i29;
        boolean z15 = false;
        while (true) {
            if (i23 <= 0 || i31 <= 0) {
                i12 = iMax;
                break;
            }
            int i32 = Integer.MAX_VALUE;
            long j10 = 0;
            int i33 = 0;
            int i34 = 0;
            while (i34 < childCount2) {
                int i35 = iMax;
                l lVar4 = (l) getChildAt(i34).getLayoutParams();
                boolean z16 = z14;
                if (lVar4.f27920d) {
                    int i36 = lVar4.f27918b;
                    if (i36 < i32) {
                        j10 = 1 << i34;
                        i32 = i36;
                        i33 = 1;
                    } else if (i36 == i32) {
                        j10 |= 1 << i34;
                        i33++;
                    }
                }
                i34++;
                z14 = z16;
                iMax = i35;
            }
            i12 = iMax;
            boolean z17 = z14;
            j |= j10;
            if (i33 > i31) {
                break;
            }
            int i37 = i32 + 1;
            int i38 = 0;
            while (i38 < childCount2) {
                View childAt2 = getChildAt(i38);
                l lVar5 = (l) childAt2.getLayoutParams();
                boolean z18 = z10;
                long j11 = 1 << i38;
                if ((j10 & j11) != 0) {
                    if (z17 && lVar5.f27921e) {
                        r11 = 1;
                        r11 = 1;
                        if (i31 == 1) {
                            childAt2.setPadding(i11 + i30, 0, i11, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    lVar5.f27918b += r11;
                    lVar5.f27922f = r11;
                    i31--;
                } else if (lVar5.f27918b == i37) {
                    j |= j11;
                }
                i38++;
                z10 = z18;
            }
            z14 = z17;
            iMax = i12;
            z15 = true;
        }
        boolean z19 = !z10 && i21 == 1;
        if (i31 > 0 && j != 0 && (i31 < i21 - 1 || z19 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z19) {
                if ((j & 1) != 0 && !((l) getChildAt(0).getLayoutParams()).f27921e) {
                    fBitCount -= 0.5f;
                }
                int i39 = childCount2 - 1;
                if ((j & ((long) (1 << i39))) != 0 && !((l) getChildAt(i39).getLayoutParams()).f27921e) {
                    fBitCount -= 0.5f;
                }
            }
            int i40 = fBitCount > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (int) ((i31 * i30) / fBitCount) : 0;
            boolean z20 = z15;
            for (int i41 = 0; i41 < childCount2; i41++) {
                if ((j & ((long) (1 << i41))) != 0) {
                    View childAt3 = getChildAt(i41);
                    l lVar6 = (l) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        lVar6.f27919c = i40;
                        lVar6.f27922f = true;
                        if (i41 == 0 && !lVar6.f27921e) {
                            ((LinearLayout.LayoutParams) lVar6).leftMargin = (-i40) / 2;
                        }
                        z20 = true;
                    } else if (lVar6.f27917a) {
                        lVar6.f27919c = i40;
                        lVar6.f27922f = true;
                        ((LinearLayout.LayoutParams) lVar6).rightMargin = (-i40) / 2;
                        z20 = true;
                    } else {
                        if (i41 != 0) {
                            ((LinearLayout.LayoutParams) lVar6).leftMargin = i40 / 2;
                        }
                        if (i41 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) lVar6).rightMargin = i40 / 2;
                        }
                    }
                }
            }
            z15 = z20;
        }
        if (z15) {
            for (int i42 = 0; i42 < childCount2; i42++) {
                View childAt4 = getChildAt(i42);
                l lVar7 = (l) childAt4.getLayoutParams();
                if (lVar7.f27922f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((lVar7.f27918b * i30) + lVar7.f27919c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i16, mode != 1073741824 ? i12 : i28);
    }

    public void setExpandedActionViewsExclusive(boolean z2) {
        this.O.L = z2;
    }

    public void setOnMenuItemClickListener(m mVar) {
        this.U = mVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        m.j jVar = this.O;
        m.i iVar = jVar.D;
        if (iVar != null) {
            iVar.setImageDrawable(drawable);
        } else {
            jVar.F = true;
            jVar.E = drawable;
        }
    }

    public void setPopupTheme(int i4) {
        if (this.N != i4) {
            this.N = i4;
            if (i4 == 0) {
                this.M = getContext();
            } else {
                this.M = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setPresenter(m.j jVar) {
        this.O = jVar;
        jVar.C = this;
        this.L = jVar.f27903c;
    }

    @Override // m.u0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new l(getContext(), attributeSet);
    }

    public void setOverflowReserved(boolean z2) {
    }
}
