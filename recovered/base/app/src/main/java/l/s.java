package l;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.fatfrog.mchost.R;
import m.g1;
import m.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends l implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final int C;
    public final h1 D;
    public final d E;
    public final e F;
    public PopupWindow.OnDismissListener G;
    public View H;
    public View I;
    public o J;
    public ViewTreeObserver K;
    public boolean L;
    public boolean M;
    public int N;
    public int O = 0;
    public boolean P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f26217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f26218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f26219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26221f;

    public s(Context context, j jVar, View view, int i4, boolean z2) {
        int i10 = 1;
        this.E = new d(this, i10);
        this.F = new e(this, i10);
        this.f26217b = context;
        this.f26218c = jVar;
        this.f26220e = z2;
        this.f26219d = new h(jVar, LayoutInflater.from(context), z2, R.layout.abc_popup_menu_item_layout);
        this.C = i4;
        Resources resources = context.getResources();
        this.f26221f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.H = view;
        this.D = new h1(context, i4);
        jVar.b(this, context);
    }

    @Override // l.p
    public final void a(j jVar, boolean z2) {
        if (jVar != this.f26218c) {
            return;
        }
        dismiss();
        o oVar = this.J;
        if (oVar != null) {
            oVar.a(jVar, z2);
        }
    }

    @Override // l.p
    public final boolean c() {
        return false;
    }

    @Override // l.r
    public final boolean d() {
        return !this.L && this.D.R.isShowing();
    }

    @Override // l.r
    public final void dismiss() {
        if (d()) {
            this.D.dismiss();
        }
    }

    @Override // l.r
    public final void e() {
        View view;
        if (d()) {
            return;
        }
        if (this.L || (view = this.H) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.I = view;
        h1 h1Var = this.D;
        m.s sVar = h1Var.R;
        m.s sVar2 = h1Var.R;
        sVar.setOnDismissListener(this);
        h1Var.I = this;
        h1Var.Q = true;
        sVar2.setFocusable(true);
        View view2 = this.I;
        boolean z2 = this.K == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.K = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.E);
        }
        view2.addOnAttachStateChangeListener(this.F);
        h1Var.H = view2;
        h1Var.F = this.O;
        boolean z8 = this.M;
        Context context = this.f26217b;
        h hVar = this.f26219d;
        if (!z8) {
            this.N = l.m(hVar, context, this.f26221f);
            this.M = true;
        }
        int i4 = this.N;
        Rect rect = h1Var.O;
        Drawable background = sVar2.getBackground();
        if (background != null) {
            background.getPadding(rect);
            h1Var.f27881d = rect.left + rect.right + i4;
        } else {
            h1Var.f27881d = i4;
        }
        sVar2.setInputMethodMode(2);
        Rect rect2 = this.f26205a;
        h1Var.P = rect2 != null ? new Rect(rect2) : null;
        h1Var.e();
        g1 g1Var = h1Var.f27880c;
        g1Var.setOnKeyListener(this);
        if (this.P) {
            j jVar = this.f26218c;
            if (jVar.f26170l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) g1Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(jVar.f26170l);
                }
                frameLayout.setEnabled(false);
                g1Var.addHeaderView(frameLayout, null, false);
            }
        }
        h1Var.a(hVar);
        h1Var.e();
    }

    @Override // l.p
    public final void f() {
        this.M = false;
        h hVar = this.f26219d;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    @Override // l.r
    public final ListView g() {
        return this.D.f27880c;
    }

    @Override // l.p
    public final void h(o oVar) {
        this.J = oVar;
    }

    @Override // l.p
    public final boolean j(t tVar) {
        boolean z2;
        if (tVar.hasVisibleItems()) {
            n nVar = new n(this.f26217b, tVar, this.I, this.f26220e, this.C, 0);
            o oVar = this.J;
            nVar.f26214h = oVar;
            l lVar = nVar.f26215i;
            if (lVar != null) {
                lVar.h(oVar);
            }
            int size = tVar.f26165f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z2 = false;
                    break;
                }
                MenuItem item = tVar.getItem(i4);
                if (item.isVisible() && item.getIcon() != null) {
                    z2 = true;
                    break;
                }
                i4++;
            }
            nVar.f26213g = z2;
            l lVar2 = nVar.f26215i;
            if (lVar2 != null) {
                lVar2.o(z2);
            }
            nVar.j = this.G;
            this.G = null;
            this.f26218c.c(false);
            h1 h1Var = this.D;
            int width = h1Var.f27882e;
            int i10 = !h1Var.C ? 0 : h1Var.f27883f;
            if ((Gravity.getAbsoluteGravity(this.O, this.H.getLayoutDirection()) & 7) == 5) {
                width += this.H.getWidth();
            }
            if (!nVar.b()) {
                if (nVar.f26211e != null) {
                    nVar.d(width, i10, true, true);
                }
            }
            o oVar2 = this.J;
            if (oVar2 != null) {
                oVar2.c(tVar);
            }
            return true;
        }
        return false;
    }

    @Override // l.l
    public final void n(View view) {
        this.H = view;
    }

    @Override // l.l
    public final void o(boolean z2) {
        this.f26219d.f26155c = z2;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.L = true;
        this.f26218c.c(true);
        ViewTreeObserver viewTreeObserver = this.K;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.K = this.I.getViewTreeObserver();
            }
            this.K.removeGlobalOnLayoutListener(this.E);
            this.K = null;
        }
        this.I.removeOnAttachStateChangeListener(this.F);
        PopupWindow.OnDismissListener onDismissListener = this.G;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i4 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // l.l
    public final void p(int i4) {
        this.O = i4;
    }

    @Override // l.l
    public final void q(int i4) {
        this.D.f27882e = i4;
    }

    @Override // l.l
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.G = onDismissListener;
    }

    @Override // l.l
    public final void s(boolean z2) {
        this.P = z2;
    }

    @Override // l.l
    public final void t(int i4) {
        h1 h1Var = this.D;
        h1Var.f27883f = i4;
        h1Var.C = true;
    }

    @Override // l.l
    public final void l(j jVar) {
    }
}
