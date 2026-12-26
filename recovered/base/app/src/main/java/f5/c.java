package f5;

import android.util.Log;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.v;
import kotlin.jvm.internal.m;
import qf.p;
import qf.q;
import r4.a0;
import r4.k;
import ue.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21595b;

    public /* synthetic */ c(Object obj, int i4) {
        this.f21594a = i4;
        this.f21595b = obj;
    }

    @Override // androidx.lifecycle.t
    public final void onStateChanged(v vVar, n nVar) {
        p pVar;
        switch (this.f21594a) {
            case 0:
                f this$0 = (f) this.f21595b;
                m.f(this$0, "this$0");
                if (nVar == n.ON_START) {
                    this$0.f21601f = true;
                } else if (nVar == n.ON_STOP) {
                    this$0.f21601f = false;
                }
                break;
            case 1:
                a0 a0Var = (a0) this.f21595b;
                a0Var.f31288r = nVar.a();
                if (a0Var.f31274c != null) {
                    for (k kVar : a0Var.f31278g) {
                        kVar.getClass();
                        kVar.f31341d = nVar.a();
                        kVar.c();
                    }
                }
                break;
            default:
                c0 c0Var = (c0) this.f21595b;
                p7.h hVar = c0Var.f33430c;
                int i4 = ue.a0.f33423a[nVar.ordinal()];
                if (i4 == 1) {
                    if (hVar.getParent() != null) {
                        hVar.d();
                    }
                    break;
                } else if (i4 == 2) {
                    hVar.c();
                    q qVar = c0Var.f33432e;
                    if (!qVar.f30942a && (pVar = p.BACKGROUND) != qVar.f30948g) {
                        qVar.f30948g = pVar;
                        Log.i("MChostAds", "banner_not_requested reason=app_in_background");
                        break;
                    }
                }
                break;
        }
    }
}
