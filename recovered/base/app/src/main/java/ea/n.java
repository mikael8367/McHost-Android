package ea;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import java.util.Objects;
import m.u1;
import m.z1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20801b;

    public /* synthetic */ n(Object obj, int i4) {
        this.f20800a = i4;
        this.f20801b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f20800a) {
            case 0:
                ((k9.e) this.f20801b).t();
                break;
            case 1:
                u1 u1Var = ((Toolbar) this.f20801b).f1070j0;
                l.k kVar = u1Var == null ? null : u1Var.f27986b;
                if (kVar != null) {
                    kVar.collapseActionView();
                }
                break;
            case 2:
                z1 z1Var = (z1) this.f20801b;
                if (z1Var.f28018k != null) {
                    z1Var.getClass();
                }
                break;
            default:
                y7.d dVar = (y7.d) this.f20801b;
                dVar.T = 2;
                dVar.f36527b.finish();
                break;
        }
    }

    public n(k9.e eVar) {
        this.f20800a = 0;
        Objects.requireNonNull(eVar);
        this.f20801b = eVar;
    }

    public n(z1 z1Var) {
        this.f20800a = 2;
        this.f20801b = z1Var;
        z1Var.f28009a.getContext();
    }
}
