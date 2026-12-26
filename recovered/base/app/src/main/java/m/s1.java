package m;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f27974b;

    public /* synthetic */ s1(Toolbar toolbar, int i4) {
        this.f27973a = i4;
        this.f27974b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27973a) {
            case 0:
                u1 u1Var = this.f27974b.f1070j0;
                l.k kVar = u1Var == null ? null : u1Var.f27986b;
                if (kVar != null) {
                    kVar.collapseActionView();
                }
                break;
            default:
                this.f27974b.l();
                break;
        }
    }
}
