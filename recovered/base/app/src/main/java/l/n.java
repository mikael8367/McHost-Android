package l;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f26208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f26209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f26211e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f26214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f26215i;
    public PopupWindow.OnDismissListener j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26212f = 8388611;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m f26216k = new m(this);

    public n(Context context, j jVar, View view, boolean z2, int i4, int i10) {
        this.f26207a = context;
        this.f26208b = jVar;
        this.f26211e = view;
        this.f26209c = z2;
        this.f26210d = i4;
    }

    public final l a() {
        l sVar;
        if (this.f26215i == null) {
            Context context = this.f26207a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                sVar = new g(context, this.f26211e, this.f26210d, this.f26209c);
            } else {
                sVar = new s(this.f26207a, this.f26208b, this.f26211e, this.f26210d, this.f26209c);
            }
            sVar.l(this.f26208b);
            sVar.r(this.f26216k);
            sVar.n(this.f26211e);
            sVar.h(this.f26214h);
            sVar.o(this.f26213g);
            sVar.p(this.f26212f);
            this.f26215i = sVar;
        }
        return this.f26215i;
    }

    public final boolean b() {
        l lVar = this.f26215i;
        return lVar != null && lVar.d();
    }

    public void c() {
        this.f26215i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i4, int i10, boolean z2, boolean z8) {
        l lVarA = a();
        lVarA.s(z8);
        if (z2) {
            if ((Gravity.getAbsoluteGravity(this.f26212f, this.f26211e.getLayoutDirection()) & 7) == 5) {
                i4 -= this.f26211e.getWidth();
            }
            lVarA.q(i4);
            lVarA.t(i10);
            int i11 = (int) ((this.f26207a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            lVarA.f26205a = new Rect(i4 - i11, i10 - i11, i4 + i11, i10 + i11);
        }
        lVarA.e();
    }
}
