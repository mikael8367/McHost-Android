package q2;

import af.x2;
import android.content.Context;
import android.view.View;
import android.view.Window;
import l0.a1;
import l0.i1;
import l0.o0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends t1.a implements q {
    public final Window E;
    public final a1 F;
    public boolean G;
    public boolean H;

    public o(Context context, Window window) {
        super(context);
        this.E = window;
        this.F = l0.p.M(m.f30291a, o0.f26392e);
    }

    @Override // t1.a
    public final void a(int i4, l0.o oVar) throws Throwable {
        oVar.X(1735448596);
        ((kg.e) this.F.getValue()).invoke(oVar, 0);
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.s(this, i4, 9);
        }
    }

    @Override // t1.a
    public final void e(boolean z2, int i4, int i10, int i11, int i12) {
        View childAt;
        super.e(z2, i4, i10, i11, i12);
        if (this.G || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.E.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // t1.a
    public final void f(int i4, int i10) {
        if (this.G) {
            super.f(i4, i10);
            return;
        }
        super.f(View.MeasureSpec.makeMeasureSpec(x2.q(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(x2.q(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // t1.a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.H;
    }
}
