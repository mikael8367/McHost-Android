package x9;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k2 f35855b;

    public /* synthetic */ y1(k2 k2Var, int i4) {
        this.f35854a = i4;
        this.f35855b = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35854a) {
            case 0:
                this.f35855b.W();
                break;
            case 1:
                n6.a aVar = this.f35855b.M;
                j1 j1Var = (j1) aVar.f28395b;
                h1 h1Var = j1Var.C;
                k2 k2Var = j1Var.I;
                a1 a1Var = j1Var.f35598e;
                j1.l(h1Var);
                h1Var.x();
                if (aVar.A()) {
                    if (aVar.z()) {
                        j1.j(a1Var);
                        a1Var.S.o(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        j1.k(k2Var);
                        k2Var.F("auto", bundle, "_cmpx");
                    } else {
                        j1.j(a1Var);
                        com.google.android.gms.common.api.internal.z zVar = a1Var.S;
                        String strN = zVar.n();
                        if (TextUtils.isEmpty(strN)) {
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.C.e("Cache still valid but referrer not found");
                        } else {
                            long jA = a1Var.T.a() / 3600000;
                            Uri uri = Uri.parse(strN);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", (jA - 1) * 3600000);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            j1.k(k2Var);
                            k2Var.F(str2, (Bundle) pair.second, "_cmp");
                        }
                        zVar.o(null);
                    }
                    j1.j(a1Var);
                    a1Var.T.b(0L);
                    break;
                }
                break;
            case 2:
                k2 k2Var2 = this.f35855b;
                k2Var2.x();
                j1 j1Var2 = (j1) k2Var2.f20791a;
                a1 a1Var2 = j1Var2.f35598e;
                t0 t0Var2 = j1Var2.f35599f;
                j1.j(a1Var2);
                y0 y0Var = a1Var2.P;
                if (y0Var.a()) {
                    j1.l(t0Var2);
                    t0Var2.I.e("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    z0 z0Var = a1Var2.Q;
                    long jA2 = z0Var.a();
                    z0Var.b(1 + jA2);
                    if (jA2 >= 5) {
                        j1.l(t0Var2);
                        t0Var2.E.e("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        y0Var.b(true);
                    } else {
                        if (k2Var2.O == null) {
                            k2Var2.O = new z1(k2Var2, j1Var2, 3);
                        }
                        k2Var2.O.b(0L);
                    }
                }
                break;
            default:
                this.f35855b.W();
                break;
        }
    }
}
