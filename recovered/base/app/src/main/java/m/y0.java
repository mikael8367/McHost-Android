package m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f28005b;

    public /* synthetic */ y0(c1 c1Var, int i4) {
        this.f28004a = i4;
        this.f28005b = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28004a) {
            case 0:
                g1 g1Var = this.f28005b.f27880c;
                if (g1Var != null) {
                    g1Var.setListSelectionHidden(true);
                    g1Var.requestLayout();
                }
                break;
            default:
                c1 c1Var = this.f28005b;
                g1 g1Var2 = c1Var.f27880c;
                if (g1Var2 != null && g1Var2.isAttachedToWindow() && c1Var.f27880c.getCount() > c1Var.f27880c.getChildCount() && c1Var.f27880c.getChildCount() <= Integer.MAX_VALUE) {
                    c1Var.R.setInputMethodMode(2);
                    c1Var.e();
                    break;
                }
                break;
        }
    }
}
