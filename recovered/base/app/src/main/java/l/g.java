package l;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.fatfrog.mchost.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import m.e1;
import m.f1;
import m.g1;
import m.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends l implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final d E;
    public final e F;
    public View J;
    public View K;
    public int L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public boolean R;
    public o S;
    public ViewTreeObserver T;
    public PopupWindow.OnDismissListener U;
    public boolean V;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f26148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f26152f;
    public final ArrayList C = new ArrayList();
    public final ArrayList D = new ArrayList();
    public final xc.c G = new xc.c(this, 22);
    public int H = 0;
    public int I = 0;
    public boolean Q = false;

    public g(Context context, View view, int i4, boolean z2) {
        int i10 = 0;
        this.E = new d(this, i10);
        this.F = new e(this, i10);
        this.f26148b = context;
        this.J = view;
        this.f26150d = i4;
        this.f26151e = z2;
        this.L = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f26149c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f26152f = new Handler();
    }

    @Override // l.p
    public final void a(j jVar, boolean z2) {
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (jVar == ((f) arrayList.get(i4)).f26146b) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 < 0) {
            return;
        }
        int i10 = i4 + 1;
        if (i10 < arrayList.size()) {
            ((f) arrayList.get(i10)).f26146b.c(false);
        }
        f fVar = (f) arrayList.remove(i4);
        j jVar2 = fVar.f26146b;
        h1 h1Var = fVar.f26145a;
        m.s sVar = h1Var.R;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = jVar2.f26177s;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            p pVar = (p) weakReference.get();
            if (pVar == null || pVar == this) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        if (this.V) {
            e1.b(sVar, null);
            sVar.setAnimationStyle(0);
        }
        h1Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.L = ((f) arrayList.get(size2 - 1)).f26147c;
        } else {
            this.L = this.J.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z2) {
                ((f) arrayList.get(0)).f26146b.c(false);
                return;
            }
            return;
        }
        dismiss();
        o oVar = this.S;
        if (oVar != null) {
            oVar.a(jVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.T;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.T.removeGlobalOnLayoutListener(this.E);
            }
            this.T = null;
        }
        this.K.removeOnAttachStateChangeListener(this.F);
        this.U.onDismiss();
    }

    @Override // l.p
    public final boolean c() {
        return false;
    }

    @Override // l.r
    public final boolean d() {
        ArrayList arrayList = this.D;
        return arrayList.size() > 0 && ((f) arrayList.get(0)).f26145a.R.isShowing();
    }

    @Override // l.r
    public final void dismiss() {
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        if (size > 0) {
            f[] fVarArr = (f[]) arrayList.toArray(new f[size]);
            for (int i4 = size - 1; i4 >= 0; i4--) {
                f fVar = fVarArr[i4];
                if (fVar.f26145a.R.isShowing()) {
                    fVar.f26145a.dismiss();
                }
            }
        }
    }

    @Override // l.r
    public final void e() {
        if (d()) {
            return;
        }
        ArrayList arrayList = this.C;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            u((j) obj);
        }
        arrayList.clear();
        View view = this.J;
        this.K = view;
        if (view != null) {
            boolean z2 = this.T == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.T = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.E);
            }
            this.K.addOnAttachStateChangeListener(this.F);
        }
    }

    @Override // l.p
    public final void f() {
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ListAdapter adapter = ((f) obj).f26145a.f27880c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((h) adapter).notifyDataSetChanged();
        }
    }

    @Override // l.r
    public final ListView g() {
        ArrayList arrayList = this.D;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((f) c.d(1, arrayList)).f26145a.f27880c;
    }

    @Override // l.p
    public final void h(o oVar) {
        this.S = oVar;
    }

    @Override // l.p
    public final boolean j(t tVar) {
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            f fVar = (f) obj;
            if (tVar == fVar.f26146b) {
                fVar.f26145a.f27880c.requestFocus();
                return true;
            }
        }
        if (!tVar.hasVisibleItems()) {
            return false;
        }
        l(tVar);
        o oVar = this.S;
        if (oVar != null) {
            oVar.c(tVar);
        }
        return true;
    }

    @Override // l.l
    public final void l(j jVar) {
        jVar.b(this, this.f26148b);
        if (d()) {
            u(jVar);
        } else {
            this.C.add(jVar);
        }
    }

    @Override // l.l
    public final void n(View view) {
        if (this.J != view) {
            this.J = view;
            this.I = Gravity.getAbsoluteGravity(this.H, view.getLayoutDirection());
        }
    }

    @Override // l.l
    public final void o(boolean z2) {
        this.Q = z2;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        f fVar;
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                fVar = null;
                break;
            }
            fVar = (f) arrayList.get(i4);
            if (!fVar.f26145a.R.isShowing()) {
                break;
            } else {
                i4++;
            }
        }
        if (fVar != null) {
            fVar.f26146b.c(false);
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
        if (this.H != i4) {
            this.H = i4;
            this.I = Gravity.getAbsoluteGravity(i4, this.J.getLayoutDirection());
        }
    }

    @Override // l.l
    public final void q(int i4) {
        this.M = true;
        this.O = i4;
    }

    @Override // l.l
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.U = onDismissListener;
    }

    @Override // l.l
    public final void s(boolean z2) {
        this.R = z2;
    }

    @Override // l.l
    public final void t(int i4) {
        this.N = true;
        this.P = i4;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x011f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0135  */
    /* JADX WARN: Code duplicated, block: B:69:0x0164  */
    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    /* JADX WARN: Code duplicated, block: B:73:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:82:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0196  */
    /* JADX WARN: Code duplicated, block: B:87:0x019b  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c6  */
    public final void u(j jVar) {
        boolean z2;
        int i4;
        f fVar;
        View childAt;
        Rect rect;
        Rect rect2;
        int i10;
        m.s sVar;
        g1 g1Var;
        int[] iArr;
        Rect rect3;
        int i11;
        boolean z8;
        Method method;
        MenuItem item;
        h hVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f26148b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        h hVar2 = new h(jVar, layoutInflaterFrom, this.f26151e, R.layout.abc_cascading_menu_item_layout);
        if (!d() && this.Q) {
            hVar2.f26155c = true;
        } else if (d()) {
            int size = jVar.f26165f.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    z2 = false;
                    break;
                }
                MenuItem item2 = jVar.getItem(i12);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z2 = true;
                    break;
                }
                i12++;
            }
            hVar2.f26155c = z2;
        }
        int iM = l.m(hVar2, context, this.f26149c);
        h1 h1Var = new h1(context, this.f26150d);
        h1Var.U = this.G;
        h1Var.I = this;
        h1Var.R.setOnDismissListener(this);
        h1Var.H = this.J;
        h1Var.F = this.I;
        h1Var.Q = true;
        h1Var.R.setFocusable(true);
        h1Var.R.setInputMethodMode(2);
        h1Var.a(hVar2);
        Drawable background = h1Var.R.getBackground();
        if (background != null) {
            Rect rect4 = h1Var.O;
            background.getPadding(rect4);
            h1Var.f27881d = rect4.left + rect4.right + iM;
        } else {
            h1Var.f27881d = iM;
        }
        h1Var.F = this.I;
        ArrayList arrayList = this.D;
        if (arrayList.size() > 0) {
            fVar = (f) c.d(1, arrayList);
            j jVar2 = fVar.f26146b;
            int size2 = jVar2.f26165f.size();
            int i13 = 0;
            while (true) {
                if (i13 >= size2) {
                    item = null;
                    break;
                }
                item = jVar2.getItem(i13);
                if (item.hasSubMenu() && jVar == item.getSubMenu()) {
                    break;
                } else {
                    i13++;
                }
            }
            if (item != null) {
                g1 g1Var2 = fVar.f26145a.f27880c;
                ListAdapter adapter = g1Var2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    hVar = (h) headerViewListAdapter.getWrappedAdapter();
                } else {
                    hVar = (h) adapter;
                    headersCount = 0;
                }
                int count = hVar.getCount();
                i4 = 1;
                int i14 = 0;
                while (true) {
                    if (i14 >= count) {
                        i14 = -1;
                        break;
                    } else if (item == hVar.getItem(i14)) {
                        break;
                    } else {
                        i14++;
                    }
                }
                childAt = (i14 != -1 && (firstVisiblePosition = (i14 + headersCount) - g1Var2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < g1Var2.getChildCount()) ? g1Var2.getChildAt(firstVisiblePosition) : null;
                if (childAt != null) {
                    i10 = Build.VERSION.SDK_INT;
                    sVar = h1Var.R;
                    if (i10 <= 28) {
                        method = h1.V;
                        if (method != null) {
                            try {
                                method.invoke(sVar, Boolean.FALSE);
                            } catch (Exception unused) {
                                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                            }
                        }
                    } else {
                        f1.a(sVar, false);
                    }
                    e1.a(h1Var.R, null);
                    g1Var = ((f) arrayList.get(arrayList.size() - 1)).f26145a.f27880c;
                    iArr = new int[2];
                    g1Var.getLocationOnScreen(iArr);
                    rect3 = new Rect();
                    this.K.getWindowVisibleDisplayFrame(rect3);
                    if (this.L == i4) {
                        if (g1Var.getWidth() + iArr[0] + iM > rect3.right) {
                            i11 = 0;
                        } else {
                            i11 = 1;
                        }
                    } else if (iArr[0] - iM < 0) {
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                    if (i11 == 1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.L = i11;
                    h1Var.H = childAt;
                    if ((this.I & 5) == 5) {
                        if (!z8) {
                            iM = 0 - childAt.getWidth();
                        }
                    } else if (z8) {
                        iM = childAt.getWidth();
                    } else {
                        iM = 0 - iM;
                    }
                    h1Var.f27882e = iM;
                    h1Var.E = true;
                    h1Var.D = true;
                    h1Var.f27883f = 0;
                    h1Var.C = true;
                } else {
                    if (this.M) {
                        h1Var.f27882e = this.O;
                    }
                    if (this.N) {
                        h1Var.f27883f = this.P;
                        h1Var.C = true;
                    }
                    rect = this.f26205a;
                    if (rect != null) {
                        rect2 = new Rect(rect);
                    } else {
                        rect2 = null;
                    }
                    h1Var.P = rect2;
                }
                arrayList.add(new f(h1Var, jVar, this.L));
                h1Var.e();
                g1 g1Var3 = h1Var.f27880c;
                g1Var3.setOnKeyListener(this);
                if (fVar == null || !this.R || jVar.f26170l == null) {
                    return;
                }
                FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) g1Var3, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                frameLayout.setEnabled(false);
                textView.setText(jVar.f26170l);
                g1Var3.addHeaderView(frameLayout, null, false);
                h1Var.e();
                return;
            }
            i4 = 1;
        } else {
            i4 = 1;
            fVar = null;
        }
        if (childAt != null) {
            i10 = Build.VERSION.SDK_INT;
            sVar = h1Var.R;
            if (i10 <= 28) {
                method = h1.V;
                if (method != null) {
                    method.invoke(sVar, Boolean.FALSE);
                }
            } else {
                f1.a(sVar, false);
            }
            e1.a(h1Var.R, null);
            g1Var = ((f) arrayList.get(arrayList.size() - 1)).f26145a.f27880c;
            iArr = new int[2];
            g1Var.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.K.getWindowVisibleDisplayFrame(rect3);
            if (this.L == i4) {
                if (g1Var.getWidth() + iArr[0] + iM > rect3.right) {
                    i11 = 0;
                } else {
                    i11 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            if (i11 == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.L = i11;
            h1Var.H = childAt;
            if ((this.I & 5) == 5) {
                if (!z8) {
                    iM = 0 - childAt.getWidth();
                }
            } else if (z8) {
                iM = childAt.getWidth();
            } else {
                iM = 0 - iM;
            }
            h1Var.f27882e = iM;
            h1Var.E = true;
            h1Var.D = true;
            h1Var.f27883f = 0;
            h1Var.C = true;
        } else {
            if (this.M) {
                h1Var.f27882e = this.O;
            }
            if (this.N) {
                h1Var.f27883f = this.P;
                h1Var.C = true;
            }
            rect = this.f26205a;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            h1Var.P = rect2;
        }
        arrayList.add(new f(h1Var, jVar, this.L));
        h1Var.e();
        g1 g1Var4 = h1Var.f27880c;
        g1Var4.setOnKeyListener(this);
        if (fVar == null) {
        }
    }
}
