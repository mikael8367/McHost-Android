package m;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.cr0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements l.p {
    public ActionMenuView C;
    public i D;
    public Drawable E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public g N;
    public g O;
    public cr0 P;
    public h Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f27902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l.j f27903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutInflater f27904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l.o f27905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27906f = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray M = new SparseBooleanArray();
    public final xc.c R = new xc.c(this, 25);

    public j(Context context) {
        this.f27901a = context;
        this.f27904d = LayoutInflater.from(context);
    }

    @Override // l.p
    public final void a(l.j jVar, boolean z2) {
        e();
        g gVar = this.O;
        if (gVar != null && gVar.b()) {
            gVar.f26215i.dismiss();
        }
        l.o oVar = this.f27905e;
        if (oVar != null) {
            oVar.a(jVar, z2);
        }
    }

    @Override // l.p
    public final boolean b(l.k kVar) {
        return false;
    }

    @Override // l.p
    public final boolean c() {
        int size;
        ArrayList arrayListK;
        int i4;
        boolean z2;
        j jVar = this;
        l.j jVar2 = jVar.f27903c;
        if (jVar2 != null) {
            arrayListK = jVar2.k();
            size = arrayListK.size();
        } else {
            size = 0;
            arrayListK = null;
        }
        int i10 = jVar.K;
        int i11 = jVar.J;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = jVar.C;
        int i12 = 0;
        boolean z8 = false;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i4 = 2;
            z2 = true;
            if (i12 >= size) {
                break;
            }
            l.k kVar = (l.k) arrayListK.get(i12);
            int i15 = kVar.f26203y;
            if ((i15 & 2) == 2) {
                i13++;
            } else if ((i15 & 1) == 1) {
                i14++;
            } else {
                z8 = true;
            }
            if (jVar.L && kVar.B) {
                i10 = 0;
            }
            i12++;
        }
        if (jVar.G && (z8 || i14 + i13 > i10)) {
            i10--;
        }
        int i16 = i10 - i13;
        SparseBooleanArray sparseBooleanArray = jVar.M;
        sparseBooleanArray.clear();
        int i17 = 0;
        int i18 = 0;
        while (i17 < size) {
            l.k kVar2 = (l.k) arrayListK.get(i17);
            int i19 = kVar2.f26203y;
            boolean z10 = (i19 & 2) == i4 ? z2 : false;
            int i20 = kVar2.f26181b;
            if (z10) {
                View viewD = jVar.d(kVar2, null, actionMenuView);
                viewD.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewD.getMeasuredWidth();
                i11 -= measuredWidth;
                if (i18 == 0) {
                    i18 = measuredWidth;
                }
                if (i20 != 0) {
                    sparseBooleanArray.put(i20, z2);
                }
                kVar2.d(z2);
            } else {
                if ((i19 & 1) == z2) {
                    boolean z11 = sparseBooleanArray.get(i20);
                    boolean z12 = ((i16 > 0 || z11) && i11 > 0) ? z2 : false;
                    if (z12) {
                        View viewD2 = jVar.d(kVar2, null, actionMenuView);
                        viewD2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewD2.getMeasuredWidth();
                        i11 -= measuredWidth2;
                        if (i18 == 0) {
                            i18 = measuredWidth2;
                        }
                        z12 &= i11 + i18 > 0;
                    }
                    if (z12 && i20 != 0) {
                        sparseBooleanArray.put(i20, true);
                    } else if (z11) {
                        sparseBooleanArray.put(i20, false);
                        for (int i21 = 0; i21 < i17; i21++) {
                            l.k kVar3 = (l.k) arrayListK.get(i21);
                            if (kVar3.f26181b == i20) {
                                if ((kVar3.f26202x & 32) == 32) {
                                    i16++;
                                }
                                kVar3.d(false);
                            }
                        }
                    }
                    if (z12) {
                        i16--;
                    }
                    kVar2.d(z12);
                } else {
                    kVar2.d(false);
                }
                i17++;
                i4 = 2;
                jVar = this;
                z2 = true;
            }
            i17++;
            i4 = 2;
            jVar = this;
            z2 = true;
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View d(l.k kVar, View view, ActionMenuView actionMenuView) {
        View view2 = kVar.f26204z;
        View view3 = view2 != null ? view2 : null;
        if (view3 == null || ((kVar.f26203y & 8) != 0 && view2 != null)) {
            l.q qVar = view instanceof l.q ? (l.q) view : (l.q) this.f27904d.inflate(this.f27906f, (ViewGroup) actionMenuView, false);
            qVar.b(kVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) qVar;
            actionMenuItemView.setItemInvoker(this.C);
            if (this.Q == null) {
                this.Q = new h(this);
            }
            actionMenuItemView.setPopupCallback(this.Q);
            view3 = (View) qVar;
        }
        view3.setVisibility(kVar.B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof l)) {
            view3.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view3;
    }

    public final boolean e() {
        ActionMenuView actionMenuView;
        cr0 cr0Var = this.P;
        if (cr0Var != null && (actionMenuView = this.C) != null) {
            actionMenuView.removeCallbacks(cr0Var);
            this.P = null;
            return true;
        }
        g gVar = this.N;
        if (gVar == null) {
            return false;
        }
        if (gVar.b()) {
            gVar.f26215i.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l.p
    public final void f() {
        int i4;
        ActionMenuView actionMenuView = this.C;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (actionMenuView != null) {
            l.j jVar = this.f27903c;
            if (jVar != null) {
                jVar.i();
                ArrayList arrayListK = this.f27903c.k();
                int size = arrayListK.size();
                i4 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    l.k kVar = (l.k) arrayListK.get(i10);
                    if ((kVar.f26202x & 32) == 32) {
                        View childAt = actionMenuView.getChildAt(i4);
                        l.k itemData = childAt instanceof l.q ? ((l.q) childAt).getItemData() : null;
                        View viewD = d(kVar, childAt, actionMenuView);
                        if (kVar != itemData) {
                            viewD.setPressed(false);
                            viewD.jumpDrawablesToCurrentState();
                        }
                        if (viewD != childAt) {
                            ViewGroup viewGroup = (ViewGroup) viewD.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewD);
                            }
                            this.C.addView(viewD, i4);
                        }
                        i4++;
                    }
                }
            } else {
                i4 = 0;
            }
            while (i4 < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i4) == this.D) {
                    i4++;
                } else {
                    actionMenuView.removeViewAt(i4);
                }
            }
        }
        this.C.requestLayout();
        l.j jVar2 = this.f27903c;
        if (jVar2 != null) {
            jVar2.i();
            ArrayList arrayList2 = jVar2.f26168i;
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((l.k) arrayList2.get(i11)).getClass();
            }
        }
        l.j jVar3 = this.f27903c;
        if (jVar3 != null) {
            jVar3.i();
            arrayList = jVar3.j;
        }
        if (this.G && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((l.k) arrayList.get(0)).B;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.D == null) {
                this.D = new i(this, this.f27901a);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.D.getParent();
            if (viewGroup2 != this.C) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.D);
                }
                ActionMenuView actionMenuView2 = this.C;
                i iVar = this.D;
                actionMenuView2.getClass();
                l lVarH = ActionMenuView.h();
                lVarH.f27917a = true;
                actionMenuView2.addView(iVar, lVarH);
            }
        } else {
            i iVar2 = this.D;
            if (iVar2 != null) {
                ViewParent parent = iVar2.getParent();
                ActionMenuView actionMenuView3 = this.C;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.D);
                }
            }
        }
        this.C.setOverflowReserved(this.G);
    }

    public final boolean g() {
        l.j jVar;
        if (!this.G) {
            return false;
        }
        g gVar = this.N;
        if ((gVar != null && gVar.b()) || (jVar = this.f27903c) == null || this.C == null || this.P != null) {
            return false;
        }
        jVar.i();
        if (jVar.j.isEmpty()) {
            return false;
        }
        cr0 cr0Var = new cr0(21, this, new g(this, this.f27902b, this.f27903c, this.D), false);
        this.P = cr0Var;
        this.C.post(cr0Var);
        return true;
    }

    @Override // l.p
    public final void h(l.o oVar) {
        throw null;
    }

    @Override // l.p
    public final void i(Context context, l.j jVar) {
        this.f27902b = context;
        LayoutInflater.from(context);
        this.f27903c = jVar;
        Resources resources = context.getResources();
        if (!this.H) {
            this.G = true;
        }
        int i4 = 2;
        this.I = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600 || ((i10 > 960 && i11 > 720) || (i10 > 720 && i11 > 960))) {
            i4 = 5;
        } else if (i10 >= 500 || ((i10 > 640 && i11 > 480) || (i10 > 480 && i11 > 640))) {
            i4 = 4;
        } else if (i10 >= 360) {
            i4 = 3;
        }
        this.K = i4;
        int measuredWidth = this.I;
        if (this.G) {
            if (this.D == null) {
                i iVar = new i(this, this.f27901a);
                this.D = iVar;
                if (this.F) {
                    iVar.setImageDrawable(this.E);
                    this.E = null;
                    this.F = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.D.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.D.getMeasuredWidth();
        } else {
            this.D = null;
        }
        this.J = measuredWidth;
        float f10 = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l.p
    public final boolean j(l.t tVar) {
        boolean z2;
        if (tVar.hasVisibleItems()) {
            l.t tVar2 = tVar;
            while (true) {
                l.j jVar = tVar2.f26222w;
                if (jVar == this.f27903c) {
                    break;
                }
                tVar2 = (l.t) jVar;
            }
            l.k kVar = tVar2.f26223x;
            ActionMenuView actionMenuView = this.C;
            View view = null;
            view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = actionMenuView.getChildAt(i4);
                    if ((childAt instanceof l.q) && ((l.q) childAt).getItemData() == kVar) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                tVar.f26223x.getClass();
                int size = tVar.f26165f.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        z2 = false;
                        break;
                    }
                    MenuItem item = tVar.getItem(i10);
                    if (item.isVisible() && item.getIcon() != null) {
                        z2 = true;
                        break;
                    }
                    i10++;
                }
                g gVar = new g(this, this.f27902b, tVar, view);
                this.O = gVar;
                gVar.f26213g = z2;
                l.l lVar = gVar.f26215i;
                if (lVar != null) {
                    lVar.o(z2);
                }
                g gVar2 = this.O;
                if (!gVar2.b()) {
                    if (gVar2.f26211e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    gVar2.d(0, 0, false, false);
                }
                l.o oVar = this.f27905e;
                if (oVar != null) {
                    oVar.c(tVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // l.p
    public final boolean k(l.k kVar) {
        return false;
    }
}
