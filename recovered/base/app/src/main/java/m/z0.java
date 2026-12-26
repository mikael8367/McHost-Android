package m;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f28008a;

    public z0(c1 c1Var) {
        this.f28008a = c1Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        c1 c1Var = this.f28008a;
        if (c1Var.R.isShowing()) {
            c1Var.e();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f28008a.dismiss();
    }
}
