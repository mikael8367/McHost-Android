package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.a0;
import cf.x5;
import com.fatfrog.mchost.R;
import e3.e0;
import e3.h;
import ea.n;
import g4.u;
import i.a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import k.c;
import k9.e;
import l.k;
import m.a2;
import m.c0;
import m.d2;
import m.g;
import m.j0;
import m.l1;
import m.q;
import m.r;
import m.s1;
import m.t1;
import m.u1;
import m.v1;
import m.w1;
import m.y1;
import m.z1;
import q5.j;
import r8.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public final CharSequence C;
    public q D;
    public View E;
    public Context F;
    public int G;
    public int H;
    public int I;
    public final int J;
    public final int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public l1 P;
    public int Q;
    public int R;
    public final int S;
    public CharSequence T;
    public CharSequence U;
    public ColorStateList V;
    public ColorStateList W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f1057a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f1058a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c0 f1059b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f1060b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f1061c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ArrayList f1062c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f1063d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ArrayList f1064d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f1065e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int[] f1066e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f1067f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final h f1068f0;
    public ArrayList g0;
    public final j h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public z1 f1069i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public u1 f1070j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f1071k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public OnBackInvokedCallback f1072l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public OnBackInvokedDispatcher f1073m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f1074n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final a0 f1075o0;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.S = 8388627;
        this.f1062c0 = new ArrayList();
        this.f1064d0 = new ArrayList();
        this.f1066e0 = new int[2];
        this.f1068f0 = new h(new s1(this, 1));
        this.g0 = new ArrayList();
        this.h0 = new j(this, 27);
        this.f1075o0 = new a0(this, 16);
        Context context2 = getContext();
        int[] iArr = a.f23527r;
        e eVarN = e.n(context2, attributeSet, iArr, R.attr.toolbarStyle);
        e0.c(this, context, iArr, attributeSet, (TypedArray) eVarN.f25507c, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) eVarN.f25507c;
        this.H = typedArray.getResourceId(28, 0);
        this.I = typedArray.getResourceId(19, 0);
        this.S = typedArray.getInteger(0, 8388627);
        this.J = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.O = dimensionPixelOffset;
        this.N = dimensionPixelOffset;
        this.M = dimensionPixelOffset;
        this.L = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.L = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.M = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.N = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.O = dimensionPixelOffset5;
        }
        this.K = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        l1 l1Var = this.P;
        l1Var.f27930h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            l1Var.f27927e = dimensionPixelSize;
            l1Var.f27923a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            l1Var.f27928f = dimensionPixelSize2;
            l1Var.f27924b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            l1Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.Q = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.R = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f1067f = eVarN.i(4);
        this.C = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.F = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableI = eVarN.i(16);
        if (drawableI != null) {
            setNavigationIcon(drawableI);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableI2 = eVarN.i(11);
        if (drawableI2 != null) {
            setLogo(drawableI2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(eVarN.g(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(eVarN.g(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        eVarN.q();
    }

    public static v1 g() {
        v1 v1Var = new v1(-2, -2);
        v1Var.f27990b = 0;
        v1Var.f27989a = 8388627;
        return v1Var;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i4 = 0; i4 < menu.size(); i4++) {
            arrayList.add(menu.getItem(i4));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new c(getContext());
    }

    public static v1 h(ViewGroup.LayoutParams layoutParams) {
        boolean z2 = layoutParams instanceof v1;
        if (z2) {
            v1 v1Var = (v1) layoutParams;
            v1 v1Var2 = new v1(v1Var);
            v1Var2.f27990b = 0;
            v1Var2.f27990b = v1Var.f27990b;
            return v1Var2;
        }
        if (z2) {
            v1 v1Var3 = new v1((v1) layoutParams);
            v1Var3.f27990b = 0;
            return v1Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            v1 v1Var4 = new v1(layoutParams);
            v1Var4.f27990b = 0;
            return v1Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        v1 v1Var5 = new v1(marginLayoutParams);
        v1Var5.f27990b = 0;
        ((ViewGroup.MarginLayoutParams) v1Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) v1Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) v1Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) v1Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return v1Var5;
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i4, ArrayList arrayList) {
        boolean z2 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, getLayoutDirection());
        arrayList.clear();
        if (!z2) {
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                v1 v1Var = (v1) childAt.getLayoutParams();
                if (v1Var.f27990b == 0 && r(childAt)) {
                    int i11 = v1Var.f27989a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i11, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            v1 v1Var2 = (v1) childAt2.getLayoutParams();
            if (v1Var2.f27990b == 0 && r(childAt2)) {
                int i13 = v1Var2.f27989a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i13, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z2) {
        v1 v1VarH;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            v1VarH = g();
        } else {
            v1VarH = !checkLayoutParams(layoutParams) ? h(layoutParams) : (v1) layoutParams;
        }
        v1VarH.f27990b = 1;
        if (!z2 || this.E == null) {
            addView(view, v1VarH);
        } else {
            view.setLayoutParams(v1VarH);
            this.f1064d0.add(view);
        }
    }

    public final void c() {
        if (this.D == null) {
            q qVar = new q(getContext());
            this.D = qVar;
            qVar.setImageDrawable(this.f1067f);
            this.D.setContentDescription(this.C);
            v1 v1VarG = g();
            v1VarG.f27989a = (this.J & 112) | 8388611;
            v1VarG.f27990b = 2;
            this.D.setLayoutParams(v1VarG);
            this.D.setOnClickListener(new n(this, 1));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof v1);
    }

    public final void d() {
        if (this.P == null) {
            l1 l1Var = new l1();
            l1Var.f27923a = 0;
            l1Var.f27924b = 0;
            l1Var.f27925c = Integer.MIN_VALUE;
            l1Var.f27926d = Integer.MIN_VALUE;
            l1Var.f27927e = 0;
            l1Var.f27928f = 0;
            l1Var.f27929g = false;
            l1Var.f27930h = false;
            this.P = l1Var;
        }
    }

    public final void e() {
        if (this.f1057a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f1057a = actionMenuView;
            actionMenuView.setPopupTheme(this.G);
            this.f1057a.setOnMenuItemClickListener(this.h0);
            ActionMenuView actionMenuView2 = this.f1057a;
            i iVar = new i((Object) this);
            actionMenuView2.getClass();
            actionMenuView2.P = iVar;
            v1 v1VarG = g();
            v1VarG.f27989a = (this.J & 112) | 8388613;
            this.f1057a.setLayoutParams(v1VarG);
            b(this.f1057a, false);
        }
        ActionMenuView actionMenuView3 = this.f1057a;
        if (actionMenuView3.L == null) {
            l.j jVar = (l.j) actionMenuView3.getMenu();
            if (this.f1070j0 == null) {
                this.f1070j0 = new u1(this);
            }
            this.f1057a.setExpandedActionViewsExclusive(true);
            jVar.b(this.f1070j0, this.F);
            s();
        }
    }

    public final void f() {
        if (this.f1063d == null) {
            this.f1063d = new q(getContext());
            v1 v1VarG = g();
            v1VarG.f27989a = (this.J & 112) | 8388611;
            this.f1063d.setLayoutParams(v1VarG);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        q qVar = this.D;
        if (qVar != null) {
            return qVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        q qVar = this.D;
        if (qVar != null) {
            return qVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        l1 l1Var = this.P;
        if (l1Var != null) {
            return l1Var.f27929g ? l1Var.f27923a : l1Var.f27924b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i4 = this.R;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        l1 l1Var = this.P;
        if (l1Var != null) {
            return l1Var.f27923a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        l1 l1Var = this.P;
        if (l1Var != null) {
            return l1Var.f27924b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        l1 l1Var = this.P;
        if (l1Var != null) {
            return l1Var.f27929g ? l1Var.f27924b : l1Var.f27923a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i4 = this.Q;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        l.j jVar;
        ActionMenuView actionMenuView = this.f1057a;
        return (actionMenuView == null || (jVar = actionMenuView.L) == null || !jVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.R, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.Q, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        r rVar = this.f1065e;
        if (rVar != null) {
            return rVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        r rVar = this.f1065e;
        if (rVar != null) {
            return rVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f1057a.getMenu();
    }

    public View getNavButtonView() {
        return this.f1063d;
    }

    public CharSequence getNavigationContentDescription() {
        q qVar = this.f1063d;
        if (qVar != null) {
            return qVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        q qVar = this.f1063d;
        if (qVar != null) {
            return qVar.getDrawable();
        }
        return null;
    }

    public m.j getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f1057a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.F;
    }

    public int getPopupTheme() {
        return this.G;
    }

    public CharSequence getSubtitle() {
        return this.U;
    }

    public final TextView getSubtitleTextView() {
        return this.f1061c;
    }

    public CharSequence getTitle() {
        return this.T;
    }

    public int getTitleMarginBottom() {
        return this.O;
    }

    public int getTitleMarginEnd() {
        return this.M;
    }

    public int getTitleMarginStart() {
        return this.L;
    }

    public int getTitleMarginTop() {
        return this.N;
    }

    public final TextView getTitleTextView() {
        return this.f1059b;
    }

    public j0 getWrapper() {
        Drawable drawable;
        if (this.f1069i0 == null) {
            z1 z1Var = new z1();
            z1Var.f28019l = 0;
            z1Var.f28009a = this;
            z1Var.f28016h = getTitle();
            z1Var.f28017i = getSubtitle();
            z1Var.f28015g = z1Var.f28016h != null;
            z1Var.f28014f = getNavigationIcon();
            e eVarN = e.n(getContext(), null, a.f23511a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) eVarN.f25507c;
            z1Var.f28020m = eVarN.i(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                z1Var.f28015g = true;
                z1Var.f28016h = text;
                if ((z1Var.f28010b & 8) != 0) {
                    setTitle(text);
                    if (z1Var.f28015g) {
                        e0.e(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                z1Var.f28017i = text2;
                if ((z1Var.f28010b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableI = eVarN.i(20);
            if (drawableI != null) {
                z1Var.f28013e = drawableI;
                z1Var.c();
            }
            Drawable drawableI2 = eVarN.i(17);
            if (drawableI2 != null) {
                z1Var.f28012d = drawableI2;
                z1Var.c();
            }
            if (z1Var.f28014f == null && (drawable = z1Var.f28020m) != null) {
                z1Var.f28014f = drawable;
                if ((z1Var.f28010b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            z1Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = z1Var.f28011c;
                if (view != null && (z1Var.f28010b & 16) != 0) {
                    removeView(view);
                }
                z1Var.f28011c = viewInflate;
                if (viewInflate != null && (z1Var.f28010b & 16) != 0) {
                    addView(viewInflate);
                }
                z1Var.a(z1Var.f28010b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.P.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.H = resourceId2;
                c0 c0Var = this.f1059b;
                if (c0Var != null) {
                    c0Var.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.I = resourceId3;
                c0 c0Var2 = this.f1061c;
                if (c0Var2 != null) {
                    c0Var2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            eVarN.q();
            if (R.string.abc_action_bar_up_description != z1Var.f28019l) {
                z1Var.f28019l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i4 = z1Var.f28019l;
                    z1Var.j = i4 != 0 ? getContext().getString(i4) : null;
                    z1Var.b();
                }
            }
            z1Var.j = getNavigationContentDescription();
            setNavigationOnClickListener(new n(z1Var));
            this.f1069i0 = z1Var;
        }
        return this.f1069i0;
    }

    public final int i(View view, int i4) {
        v1 v1Var = (v1) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i10 = i4 > 0 ? (measuredHeight - i4) / 2 : 0;
        int i11 = v1Var.f27989a & 112;
        if (i11 != 16 && i11 != 48 && i11 != 80) {
            i11 = this.S & 112;
        }
        if (i11 == 48) {
            return getPaddingTop() - i10;
        }
        if (i11 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) v1Var).bottomMargin) - i10;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) v1Var).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) v1Var).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    public final void l() {
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = this.f1068f0.f20559b.iterator();
        while (it.hasNext()) {
            ((u) ((e3.i) it.next())).f22051a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.g0 = currentMenuItems2;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.f1064d0.contains(view);
    }

    public final int n(View view, int i4, int i10, int[] iArr) {
        v1 v1Var = (v1) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) v1Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i11) + i4;
        iArr[0] = Math.max(0, -i11);
        int i12 = i(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, i12, iMax + measuredWidth, view.getMeasuredHeight() + i12);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) v1Var).rightMargin + iMax;
    }

    public final int o(View view, int i4, int i10, int[] iArr) {
        v1 v1Var = (v1) view.getLayoutParams();
        int i11 = ((ViewGroup.MarginLayoutParams) v1Var).rightMargin - iArr[1];
        int iMax = i4 - Math.max(0, i11);
        iArr[1] = Math.max(0, -i11);
        int i12 = i(view, i10);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, i12, iMax, view.getMeasuredHeight() + i12);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) v1Var).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1075o0);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1060b0 = false;
        }
        if (!this.f1060b0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1060b0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f1060b0 = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027d  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c7 A[LOOP:2: B:108:0x02c5->B:109:0x02c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x030f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x031a A[LOOP:3: B:117:0x0318->B:118:0x031a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0210  */
    /* JADX WARN: Code duplicated, block: B:88:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x027a  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        int iN;
        int iO;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        c0 c0Var;
        c0 c0Var2;
        v1 v1Var;
        v1 v1Var2;
        int i13;
        boolean z8;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iMax2;
        int i22;
        int i23;
        int i24;
        int i25;
        ArrayList arrayList;
        int size;
        int iN2;
        int i26;
        int size2;
        int i27;
        int i28;
        int size3;
        int i29;
        int i30;
        int measuredWidth;
        int i31;
        int i32;
        int i33;
        int size4;
        boolean z10 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i34 = width - paddingRight;
        int[] iArr = this.f1066e0;
        iArr[1] = 0;
        iArr[0] = 0;
        Field field = e0.f20544a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i12 - i10) : 0;
        if (r(this.f1063d)) {
            if (z10) {
                iO = o(this.f1063d, i34, iMin2, iArr);
                iN = paddingLeft;
            } else {
                iN = n(this.f1063d, paddingLeft, iMin2, iArr);
            }
            if (r(this.D)) {
                if (z10) {
                    iO = o(this.D, iO, iMin2, iArr);
                } else {
                    iN = n(this.D, iN, iMin2, iArr);
                }
            }
            if (r(this.f1057a)) {
                if (z10) {
                    iN = n(this.f1057a, iN, iMin2, iArr);
                } else {
                    iO = o(this.f1057a, iO, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iN);
            iArr[1] = Math.max(0, currentContentInsetRight - (i34 - iO));
            iMax = Math.max(iN, currentContentInsetLeft);
            iMin = Math.min(iO, i34 - currentContentInsetRight);
            if (r(this.E)) {
                if (z10) {
                    iMin = o(this.E, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.E, iMax, iMin2, iArr);
                }
            }
            if (r(this.f1065e)) {
                if (z10) {
                    iMin = o(this.f1065e, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.f1065e, iMax, iMin2, iArr);
                }
            }
            zR = r(this.f1059b);
            zR2 = r(this.f1061c);
            if (zR) {
                v1 v1Var3 = (v1) this.f1059b.getLayoutParams();
                measuredHeight = this.f1059b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v1Var3).topMargin + ((ViewGroup.MarginLayoutParams) v1Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                v1 v1Var4 = (v1) this.f1061c.getLayoutParams();
                measuredHeight = this.f1061c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v1Var4).topMargin + ((ViewGroup.MarginLayoutParams) v1Var4).bottomMargin + measuredHeight;
            }
            if (zR || zR2) {
                if (zR) {
                    c0Var = this.f1059b;
                } else {
                    c0Var = this.f1061c;
                }
                if (zR2) {
                    c0Var2 = this.f1061c;
                } else {
                    c0Var2 = this.f1059b;
                }
                v1Var = (v1) c0Var.getLayoutParams();
                v1Var2 = (v1) c0Var2.getLayoutParams();
                i13 = measuredHeight;
                z8 = (!zR && this.f1059b.getMeasuredWidth() > 0) || (zR2 && this.f1061c.getMeasuredWidth() > 0);
                i14 = this.S & 112;
                i15 = iMax;
                if (i14 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) v1Var).topMargin + this.N;
                } else if (i14 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
                    i22 = ((ViewGroup.MarginLayoutParams) v1Var).topMargin + this.N;
                    if (iMax2 < i22) {
                        iMax2 = i22;
                    } else {
                        i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                        i24 = ((ViewGroup.MarginLayoutParams) v1Var).bottomMargin;
                        i25 = this.O;
                        if (i23 < i24 + i25) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) v1Var2).bottomMargin + i25) - i23));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) v1Var2).bottomMargin) - this.O) - i13;
                }
                if (z10) {
                    if (z8) {
                        i19 = this.L;
                    } else {
                        i19 = 0;
                    }
                    int i35 = i19 - iArr[1];
                    iMin -= Math.max(0, i35);
                    iArr[1] = Math.max(0, -i35);
                    if (zR) {
                        v1 v1Var5 = (v1) this.f1059b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f1059b.getMeasuredWidth();
                        int measuredHeight2 = this.f1059b.getMeasuredHeight() + paddingTop;
                        this.f1059b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i20 = measuredWidth2 - this.M;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) v1Var5).bottomMargin;
                    } else {
                        i20 = iMin;
                    }
                    if (zR2) {
                        int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((v1) this.f1061c.getLayoutParams())).topMargin;
                        this.f1061c.layout(iMin - this.f1061c.getMeasuredWidth(), i36, iMin, this.f1061c.getMeasuredHeight() + i36);
                        i21 = iMin - this.M;
                    } else {
                        i21 = iMin;
                    }
                    if (z8) {
                        iMin = Math.min(i20, i21);
                    }
                    iMax = i15;
                } else {
                    if (z8) {
                        i16 = this.L;
                    } else {
                        i16 = 0;
                    }
                    int i37 = i16 - iArr[0];
                    iMax = Math.max(0, i37) + i15;
                    iArr[0] = Math.max(0, -i37);
                    if (zR) {
                        v1 v1Var6 = (v1) this.f1059b.getLayoutParams();
                        int measuredWidth3 = this.f1059b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f1059b.getMeasuredHeight() + paddingTop;
                        this.f1059b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i17 = measuredWidth3 + this.M;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) v1Var6).bottomMargin;
                    } else {
                        i17 = iMax;
                    }
                    if (zR2) {
                        int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((v1) this.f1061c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f1061c.getMeasuredWidth() + iMax;
                        this.f1061c.layout(iMax, i38, measuredWidth4, this.f1061c.getMeasuredHeight() + i38);
                        i18 = measuredWidth4 + this.M;
                    } else {
                        i18 = iMax;
                    }
                    if (z8) {
                        iMax = Math.max(i17, i18);
                    }
                }
            }
            arrayList = this.f1062c0;
            a(3, arrayList);
            size = arrayList.size();
            iN2 = iMax;
            for (i26 = 0; i26 < size; i26++) {
                iN2 = n((View) arrayList.get(i26), iN2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i27 = 0; i27 < size2; i27++) {
                iMin = o((View) arrayList.get(i27), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i39 = iArr[0];
            i28 = iArr[1];
            size3 = arrayList.size();
            i29 = i39;
            i30 = 0;
            measuredWidth = 0;
            while (i30 < size3) {
                View view = (View) arrayList.get(i30);
                v1 v1Var7 = (v1) view.getLayoutParams();
                int i40 = i28;
                int i41 = ((ViewGroup.MarginLayoutParams) v1Var7).leftMargin - i29;
                int i42 = ((ViewGroup.MarginLayoutParams) v1Var7).rightMargin - i40;
                int iMax3 = Math.max(0, i41);
                int iMax4 = Math.max(0, i42);
                int iMax5 = Math.max(0, -i41);
                int iMax6 = Math.max(0, -i42);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i30++;
                i29 = iMax5;
                i28 = iMax6;
            }
            i32 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i33 = measuredWidth + i32;
            if (i32 >= iN2) {
                if (i33 > iMin) {
                    iN2 = i32 - (i33 - iMin);
                } else {
                    iN2 = i32;
                }
            }
            size4 = arrayList.size();
            for (i31 = 0; i31 < size4; i31++) {
                iN2 = n((View) arrayList.get(i31), iN2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iN = paddingLeft;
        iO = i34;
        if (r(this.D)) {
            if (z10) {
                iO = o(this.D, iO, iMin2, iArr);
            } else {
                iN = n(this.D, iN, iMin2, iArr);
            }
        }
        if (r(this.f1057a)) {
            if (z10) {
                iN = n(this.f1057a, iN, iMin2, iArr);
            } else {
                iO = o(this.f1057a, iO, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iN);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i34 - iO));
        iMax = Math.max(iN, currentContentInsetLeft2);
        iMin = Math.min(iO, i34 - currentContentInsetRight2);
        if (r(this.E)) {
            if (z10) {
                iMin = o(this.E, iMin, iMin2, iArr);
            } else {
                iMax = n(this.E, iMax, iMin2, iArr);
            }
        }
        if (r(this.f1065e)) {
            if (z10) {
                iMin = o(this.f1065e, iMin, iMin2, iArr);
            } else {
                iMax = n(this.f1065e, iMax, iMin2, iArr);
            }
        }
        zR = r(this.f1059b);
        zR2 = r(this.f1061c);
        if (zR) {
            v1 v1Var8 = (v1) this.f1059b.getLayoutParams();
            measuredHeight = this.f1059b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v1Var8).topMargin + ((ViewGroup.MarginLayoutParams) v1Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            v1 v1Var9 = (v1) this.f1061c.getLayoutParams();
            measuredHeight = this.f1061c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v1Var9).topMargin + ((ViewGroup.MarginLayoutParams) v1Var9).bottomMargin + measuredHeight;
        }
        if (zR) {
            if (zR) {
                c0Var = this.f1059b;
            } else {
                c0Var = this.f1061c;
            }
            if (zR2) {
                c0Var2 = this.f1061c;
            } else {
                c0Var2 = this.f1059b;
            }
            v1Var = (v1) c0Var.getLayoutParams();
            v1Var2 = (v1) c0Var2.getLayoutParams();
            i13 = measuredHeight;
            if (zR) {
            }
            i14 = this.S & 112;
            i15 = iMax;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) v1Var).topMargin + this.N;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) v1Var).topMargin + this.N;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) v1Var).bottomMargin;
                    i25 = this.O;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) v1Var2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) v1Var2).bottomMargin) - this.O) - i13;
            }
            if (z10) {
                if (z8) {
                    i19 = this.L;
                } else {
                    i19 = 0;
                }
                int i310 = i19 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zR) {
                    v1 v1Var10 = (v1) this.f1059b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f1059b.getMeasuredWidth();
                    int measuredHeight4 = this.f1059b.getMeasuredHeight() + paddingTop;
                    this.f1059b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i20 = measuredWidth5 - this.M;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) v1Var10).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zR2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((v1) this.f1061c.getLayoutParams())).topMargin;
                    this.f1061c.layout(iMin - this.f1061c.getMeasuredWidth(), i311, iMin, this.f1061c.getMeasuredHeight() + i311);
                    i21 = iMin - this.M;
                } else {
                    i21 = iMin;
                }
                if (z8) {
                    iMin = Math.min(i20, i21);
                }
                iMax = i15;
            } else {
                if (z8) {
                    i16 = this.L;
                } else {
                    i16 = 0;
                }
                int i312 = i16 - iArr[0];
                iMax = Math.max(0, i312) + i15;
                iArr[0] = Math.max(0, -i312);
                if (zR) {
                    v1 v1Var11 = (v1) this.f1059b.getLayoutParams();
                    int measuredWidth6 = this.f1059b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f1059b.getMeasuredHeight() + paddingTop;
                    this.f1059b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i17 = measuredWidth6 + this.M;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) v1Var11).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zR2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((v1) this.f1061c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f1061c.getMeasuredWidth() + iMax;
                    this.f1061c.layout(iMax, i313, measuredWidth7, this.f1061c.getMeasuredHeight() + i313);
                    i18 = measuredWidth7 + this.M;
                } else {
                    i18 = iMax;
                }
                if (z8) {
                    iMax = Math.max(i17, i18);
                }
            }
        } else {
            if (zR) {
                c0Var = this.f1059b;
            } else {
                c0Var = this.f1061c;
            }
            if (zR2) {
                c0Var2 = this.f1061c;
            } else {
                c0Var2 = this.f1059b;
            }
            v1Var = (v1) c0Var.getLayoutParams();
            v1Var2 = (v1) c0Var2.getLayoutParams();
            i13 = measuredHeight;
            if (zR) {
            }
            i14 = this.S & 112;
            i15 = iMax;
            if (i14 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) v1Var).topMargin + this.N;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) v1Var).topMargin + this.N;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) v1Var).bottomMargin;
                    i25 = this.O;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) v1Var2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) v1Var2).bottomMargin) - this.O) - i13;
            }
            if (z10) {
                if (z8) {
                    i19 = this.L;
                } else {
                    i19 = 0;
                }
                int i314 = i19 - iArr[1];
                iMin -= Math.max(0, i314);
                iArr[1] = Math.max(0, -i314);
                if (zR) {
                    v1 v1Var12 = (v1) this.f1059b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f1059b.getMeasuredWidth();
                    int measuredHeight6 = this.f1059b.getMeasuredHeight() + paddingTop;
                    this.f1059b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i20 = measuredWidth8 - this.M;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) v1Var12).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zR2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((v1) this.f1061c.getLayoutParams())).topMargin;
                    this.f1061c.layout(iMin - this.f1061c.getMeasuredWidth(), i315, iMin, this.f1061c.getMeasuredHeight() + i315);
                    i21 = iMin - this.M;
                } else {
                    i21 = iMin;
                }
                if (z8) {
                    iMin = Math.min(i20, i21);
                }
                iMax = i15;
            } else {
                if (z8) {
                    i16 = this.L;
                } else {
                    i16 = 0;
                }
                int i316 = i16 - iArr[0];
                iMax = Math.max(0, i316) + i15;
                iArr[0] = Math.max(0, -i316);
                if (zR) {
                    v1 v1Var13 = (v1) this.f1059b.getLayoutParams();
                    int measuredWidth9 = this.f1059b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f1059b.getMeasuredHeight() + paddingTop;
                    this.f1059b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i17 = measuredWidth9 + this.M;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) v1Var13).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zR2) {
                    int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((v1) this.f1061c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f1061c.getMeasuredWidth() + iMax;
                    this.f1061c.layout(iMax, i317, measuredWidth10, this.f1061c.getMeasuredHeight() + i317);
                    i18 = measuredWidth10 + this.M;
                } else {
                    i18 = iMax;
                }
                if (z8) {
                    iMax = Math.max(i17, i18);
                }
            }
        }
        arrayList = this.f1062c0;
        a(3, arrayList);
        size = arrayList.size();
        iN2 = iMax;
        while (i26 < size) {
            iN2 = n((View) arrayList.get(i26), iN2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i27 < size2) {
            iMin = o((View) arrayList.get(i27), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i318 = iArr[0];
        i28 = iArr[1];
        size3 = arrayList.size();
        i29 = i318;
        i30 = 0;
        measuredWidth = 0;
        while (i30 < size3) {
            View view2 = (View) arrayList.get(i30);
            v1 v1Var14 = (v1) view2.getLayoutParams();
            int i43 = i28;
            int i44 = ((ViewGroup.MarginLayoutParams) v1Var14).leftMargin - i29;
            int i45 = ((ViewGroup.MarginLayoutParams) v1Var14).rightMargin - i43;
            int iMax7 = Math.max(0, i44);
            int iMax8 = Math.max(0, i45);
            int iMax9 = Math.max(0, -i44);
            int iMax10 = Math.max(0, -i45);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i30++;
            i29 = iMax9;
            i28 = iMax10;
        }
        i32 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i33 = measuredWidth + i32;
        if (i32 >= iN2) {
            if (i33 > iMin) {
                iN2 = i32 - (i33 - iMin);
            } else {
                iN2 = i32;
            }
        }
        size4 = arrayList.size();
        while (i31 < size4) {
            iN2 = n((View) arrayList.get(i31), iN2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        char c10;
        Object[] objArr;
        int iJ;
        int iMax;
        int iCombineMeasuredStates;
        int iJ2;
        int iK;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z2 = d2.f27884a;
        int i11 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c10 = 0;
        } else {
            c10 = 1;
            objArr = false;
        }
        if (r(this.f1063d)) {
            q(this.f1063d, i4, 0, i10, this.K);
            iJ = j(this.f1063d) + this.f1063d.getMeasuredWidth();
            iMax = Math.max(0, k(this.f1063d) + this.f1063d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1063d.getMeasuredState());
        } else {
            iJ = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (r(this.D)) {
            q(this.D, i4, 0, i10, this.K);
            iJ = j(this.D) + this.D.getMeasuredWidth();
            iMax = Math.max(iMax, k(this.D) + this.D.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.D.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iJ);
        int iMax4 = Math.max(0, currentContentInsetStart - iJ);
        Object[] objArr2 = objArr;
        int[] iArr = this.f1066e0;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (r(this.f1057a)) {
            q(this.f1057a, i4, iMax3, i10, this.K);
            iJ2 = j(this.f1057a) + this.f1057a.getMeasuredWidth();
            iMax = Math.max(iMax, k(this.f1057a) + this.f1057a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1057a.getMeasuredState());
        } else {
            iJ2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iJ2);
        iArr[c10] = Math.max(0, currentContentInsetEnd - iJ2);
        if (r(this.E)) {
            iMax5 += p(this.E, i4, iMax5, i10, 0, iArr);
            iMax = Math.max(iMax, k(this.E) + this.E.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.E.getMeasuredState());
        }
        if (r(this.f1065e)) {
            iMax5 += p(this.f1065e, i4, iMax5, i10, 0, iArr);
            iMax = Math.max(iMax, k(this.f1065e) + this.f1065e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1065e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((v1) childAt.getLayoutParams()).f27990b == 0 && r(childAt)) {
                iMax5 += p(childAt, i4, iMax5, i10, 0, iArr);
                int iMax6 = Math.max(iMax, k(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i13 = iMax5;
        int i14 = this.N + this.O;
        int i15 = this.L + this.M;
        if (r(this.f1059b)) {
            p(this.f1059b, i4, i13 + i15, i10, i14, iArr);
            int iJ3 = j(this.f1059b) + this.f1059b.getMeasuredWidth();
            iK = k(this.f1059b) + this.f1059b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1059b.getMeasuredState());
            iMax2 = iJ3;
        } else {
            iK = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (r(this.f1061c)) {
            iMax2 = Math.max(iMax2, p(this.f1061c, i4, i13 + i15, i10, i14 + iK, iArr));
            iK += k(this.f1061c) + this.f1061c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1061c.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iK);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i13 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i4, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, iCombineMeasuredStates2 << 16);
        if (!this.f1071k0) {
            i11 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i11 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof y1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y1 y1Var = (y1) parcelable;
        super.onRestoreInstanceState(y1Var.f33230a);
        ActionMenuView actionMenuView = this.f1057a;
        l.j jVar = actionMenuView != null ? actionMenuView.L : null;
        int i4 = y1Var.f28006c;
        if (i4 != 0 && this.f1070j0 != null && jVar != null && (menuItemFindItem = jVar.findItem(i4)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (y1Var.f28007d) {
            a0 a0Var = this.f1075o0;
            removeCallbacks(a0Var);
            post(a0Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        d();
        l1 l1Var = this.P;
        boolean z2 = i4 == 1;
        if (z2 == l1Var.f27929g) {
            return;
        }
        l1Var.f27929g = z2;
        if (!l1Var.f27930h) {
            l1Var.f27923a = l1Var.f27927e;
            l1Var.f27924b = l1Var.f27928f;
            return;
        }
        if (z2) {
            int i10 = l1Var.f27926d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = l1Var.f27927e;
            }
            l1Var.f27923a = i10;
            int i11 = l1Var.f27925c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = l1Var.f27928f;
            }
            l1Var.f27924b = i11;
            return;
        }
        int i12 = l1Var.f27925c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = l1Var.f27927e;
        }
        l1Var.f27923a = i12;
        int i13 = l1Var.f27926d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = l1Var.f27928f;
        }
        l1Var.f27924b = i13;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        m.j jVar;
        g gVar;
        k kVar;
        y1 y1Var = new y1(super.onSaveInstanceState());
        u1 u1Var = this.f1070j0;
        if (u1Var != null && (kVar = u1Var.f27986b) != null) {
            y1Var.f28006c = kVar.f26180a;
        }
        ActionMenuView actionMenuView = this.f1057a;
        y1Var.f28007d = (actionMenuView == null || (jVar = actionMenuView.O) == null || (gVar = jVar.N) == null || !gVar.b()) ? false : true;
        return y1Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1058a0 = false;
        }
        if (!this.f1058a0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1058a0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f1058a0 = false;
        return true;
    }

    public final int p(View view, int i4, int i10, int i11, int i12, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i13 = marginLayoutParams.leftMargin - iArr[0];
        int i14 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i13);
        iArr[0] = Math.max(0, -i13);
        iArr[1] = Math.max(0, -i14);
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + iMax + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i12, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void q(View view, int i4, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i12 >= 0) {
            if (mode != 0) {
                i12 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i12);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void s() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = t1.a(this);
            u1 u1Var = this.f1070j0;
            boolean z2 = (u1Var == null || u1Var.f27986b == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.f1074n0) ? false : true;
            if (z2 && this.f1073m0 == null) {
                if (this.f1072l0 == null) {
                    this.f1072l0 = t1.b(new s1(this, 0));
                }
                t1.c(onBackInvokedDispatcherA, this.f1072l0);
                this.f1073m0 = onBackInvokedDispatcherA;
                return;
            }
            if (z2 || (onBackInvokedDispatcher = this.f1073m0) == null) {
                return;
            }
            t1.d(onBackInvokedDispatcher, this.f1072l0);
            this.f1073m0 = null;
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.f1074n0 != z2) {
            this.f1074n0 = z2;
            s();
        }
    }

    public void setCollapseContentDescription(int i4) {
        setCollapseContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setCollapseIcon(int i4) {
        setCollapseIcon(x5.g(getContext(), i4));
    }

    public void setCollapsible(boolean z2) {
        this.f1071k0 = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.R) {
            this.R = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.Q) {
            this.Q = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i4) {
        setLogo(x5.g(getContext(), i4));
    }

    public void setLogoDescription(int i4) {
        setLogoDescription(getContext().getText(i4));
    }

    public void setNavigationContentDescription(int i4) {
        setNavigationContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setNavigationIcon(int i4) {
        setNavigationIcon(x5.g(getContext(), i4));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f1063d.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f1057a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i4) {
        if (this.G != i4) {
            this.G = i4;
            if (i4 == 0) {
                this.F = getContext();
            } else {
                this.F = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setSubtitle(int i4) {
        setSubtitle(getContext().getText(i4));
    }

    public void setSubtitleTextColor(int i4) {
        setSubtitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setTitle(int i4) {
        setTitle(getContext().getText(i4));
    }

    public void setTitleMarginBottom(int i4) {
        this.O = i4;
        requestLayout();
    }

    public void setTitleMarginEnd(int i4) {
        this.M = i4;
        requestLayout();
    }

    public void setTitleMarginStart(int i4) {
        this.L = i4;
        requestLayout();
    }

    public void setTitleMarginTop(int i4) {
        this.N = i4;
        requestLayout();
    }

    public void setTitleTextColor(int i4) {
        setTitleTextColor(ColorStateList.valueOf(i4));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        v1 v1Var = new v1(context, attributeSet);
        v1Var.f27989a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f23512b);
        v1Var.f27989a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        v1Var.f27990b = 0;
        return v1Var;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        q qVar = this.D;
        if (qVar != null) {
            qVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.D.setImageDrawable(drawable);
        } else {
            q qVar = this.D;
            if (qVar != null) {
                qVar.setImageDrawable(this.f1067f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f1065e == null) {
                this.f1065e = new r(getContext(), 0);
            }
            if (!m(this.f1065e)) {
                b(this.f1065e, true);
            }
        } else {
            r rVar = this.f1065e;
            if (rVar != null && m(rVar)) {
                removeView(this.f1065e);
                this.f1064d0.remove(this.f1065e);
            }
        }
        r rVar2 = this.f1065e;
        if (rVar2 != null) {
            rVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f1065e == null) {
            this.f1065e = new r(getContext(), 0);
        }
        r rVar = this.f1065e;
        if (rVar != null) {
            rVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        q qVar = this.f1063d;
        if (qVar != null) {
            qVar.setContentDescription(charSequence);
            a2.a(this.f1063d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.f1063d)) {
                b(this.f1063d, true);
            }
        } else {
            q qVar = this.f1063d;
            if (qVar != null && m(qVar)) {
                removeView(this.f1063d);
                this.f1064d0.remove(this.f1063d);
            }
        }
        q qVar2 = this.f1063d;
        if (qVar2 != null) {
            qVar2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            c0 c0Var = this.f1061c;
            if (c0Var != null && m(c0Var)) {
                removeView(this.f1061c);
                this.f1064d0.remove(this.f1061c);
            }
        } else {
            if (this.f1061c == null) {
                Context context = getContext();
                c0 c0Var2 = new c0(context, null);
                this.f1061c = c0Var2;
                c0Var2.setSingleLine();
                this.f1061c.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.I;
                if (i4 != 0) {
                    this.f1061c.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.W;
                if (colorStateList != null) {
                    this.f1061c.setTextColor(colorStateList);
                }
            }
            if (!m(this.f1061c)) {
                b(this.f1061c, true);
            }
        }
        c0 c0Var3 = this.f1061c;
        if (c0Var3 != null) {
            c0Var3.setText(charSequence);
        }
        this.U = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.W = colorStateList;
        c0 c0Var = this.f1061c;
        if (c0Var != null) {
            c0Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            c0 c0Var = this.f1059b;
            if (c0Var != null && m(c0Var)) {
                removeView(this.f1059b);
                this.f1064d0.remove(this.f1059b);
            }
        } else {
            if (this.f1059b == null) {
                Context context = getContext();
                c0 c0Var2 = new c0(context, null);
                this.f1059b = c0Var2;
                c0Var2.setSingleLine();
                this.f1059b.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.H;
                if (i4 != 0) {
                    this.f1059b.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.V;
                if (colorStateList != null) {
                    this.f1059b.setTextColor(colorStateList);
                }
            }
            if (!m(this.f1059b)) {
                b(this.f1059b, true);
            }
        }
        c0 c0Var3 = this.f1059b;
        if (c0Var3 != null) {
            c0Var3.setText(charSequence);
        }
        this.T = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.V = colorStateList;
        c0 c0Var = this.f1059b;
        if (c0Var != null) {
            c0Var.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(w1 w1Var) {
    }
}
