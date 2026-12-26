package m;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import cf.x5;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c1 implements l.r {
    public static final Method S;
    public static final Method T;
    public boolean C;
    public boolean D;
    public boolean E;
    public z0 G;
    public View H;
    public l.l I;
    public final Handler N;
    public Rect P;
    public boolean Q;
    public final s R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f27879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g1 f27880c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27883f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27881d = -2;
    public int F = 0;
    public final y0 J = new y0(this, 1);
    public final b1 K = new b1(this);
    public final a1 L = new a1(this);
    public final y0 M = new y0(this, 0);
    public final Rect O = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                S = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                T = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public c1(Context context, int i4) {
        int resourceId;
        this.f27878a = context;
        this.N = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, i.a.f23520k, i4, 0);
        this.f27882e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f27883f = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.C = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        s sVar = new s(context, null, i4, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, i.a.f23524o, i4, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            sVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        sVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : x5.g(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.R = sVar;
        sVar.setInputMethodMode(1);
    }

    public final void a(ListAdapter listAdapter) {
        z0 z0Var = this.G;
        if (z0Var == null) {
            this.G = new z0(this);
        } else {
            ListAdapter listAdapter2 = this.f27879b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(z0Var);
            }
        }
        this.f27879b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.G);
        }
        g1 g1Var = this.f27880c;
        if (g1Var != null) {
            g1Var.setAdapter(this.f27879b);
        }
    }

    @Override // l.r
    public final boolean d() {
        return this.R.isShowing();
    }

    @Override // l.r
    public final void dismiss() {
        s sVar = this.R;
        sVar.dismiss();
        sVar.setContentView(null);
        this.f27880c = null;
        this.N.removeCallbacks(this.J);
    }

    @Override // l.r
    public final void e() {
        int i4;
        int iMakeMeasureSpec;
        g1 g1Var;
        g1 g1Var2 = this.f27880c;
        Context context = this.f27878a;
        s sVar = this.R;
        if (g1Var2 == null) {
            g1 g1Var3 = new g1(context, !this.Q);
            g1Var3.setHoverListener((h1) this);
            this.f27880c = g1Var3;
            g1Var3.setAdapter(this.f27879b);
            this.f27880c.setOnItemClickListener(this.I);
            this.f27880c.setFocusable(true);
            this.f27880c.setFocusableInTouchMode(true);
            this.f27880c.setOnItemSelectedListener(new v0(this));
            this.f27880c.setOnScrollListener(this.L);
            sVar.setContentView(this.f27880c);
        }
        Drawable background = sVar.getBackground();
        Rect rect = this.O;
        if (background != null) {
            background.getPadding(rect);
            int i10 = rect.top;
            i4 = rect.bottom + i10;
            if (!this.C) {
                this.f27883f = -i10;
            }
        } else {
            rect.setEmpty();
            i4 = 0;
        }
        int iA = w0.a(sVar, this.H, this.f27883f, sVar.getInputMethodMode() == 2);
        int i11 = this.f27881d;
        if (i11 != -2) {
            iMakeMeasureSpec = i11 != -1 ? View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        }
        int iA2 = this.f27880c.a(iMakeMeasureSpec, iA);
        int paddingBottom = iA2 + (iA2 > 0 ? this.f27880c.getPaddingBottom() + this.f27880c.getPaddingTop() + i4 : 0);
        sVar.getInputMethodMode();
        sVar.setWindowLayoutType(1002);
        if (sVar.isShowing()) {
            if (this.H.isAttachedToWindow()) {
                int width = this.f27881d;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.H.getWidth();
                }
                sVar.setOutsideTouchable(true);
                sVar.update(this.H, this.f27882e, this.f27883f, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f27881d;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.H.getWidth();
        }
        sVar.setWidth(width2);
        sVar.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = S;
            if (method != null) {
                try {
                    method.invoke(sVar, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            x0.b(sVar, true);
        }
        sVar.setOutsideTouchable(true);
        sVar.setTouchInterceptor(this.K);
        if (this.E) {
            sVar.setOverlapAnchor(this.D);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = T;
            if (method2 != null) {
                try {
                    method2.invoke(sVar, this.P);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            x0.a(sVar, this.P);
        }
        sVar.showAsDropDown(this.H, this.f27882e, this.f27883f, this.F);
        this.f27880c.setSelection(-1);
        if ((!this.Q || this.f27880c.isInTouchMode()) && (g1Var = this.f27880c) != null) {
            g1Var.setListSelectionHidden(true);
            g1Var.requestLayout();
        }
        if (this.Q) {
            return;
        }
        this.N.post(this.M);
    }

    @Override // l.r
    public final ListView g() {
        return this.f27880c;
    }
}
