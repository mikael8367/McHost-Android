package m;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f27864a;

    public a1(c1 c1Var) {
        this.f27864a = c1Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i4) {
        c1 c1Var = this.f27864a;
        y0 y0Var = c1Var.J;
        s sVar = c1Var.R;
        if (i4 != 1 || sVar.getInputMethodMode() == 2 || sVar.getContentView() == null) {
            return;
        }
        c1Var.N.removeCallbacks(y0Var);
        y0Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i4, int i10, int i11) {
    }
}
