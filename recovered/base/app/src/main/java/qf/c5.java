package qf;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import android.util.Log;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c5 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h5 f30572b;

    public /* synthetic */ c5(h5 h5Var, int i4) {
        this.f30571a = i4;
        this.f30572b = h5Var;
    }

    @Override // kg.a
    public final Object invoke() {
        NetworkCapabilities networkCapabilities;
        switch (this.f30571a) {
            case 0:
                h5 h5Var = this.f30572b;
                h5Var.f30685b.f30723b = false;
                h5Var.a();
                b5 b5Var = h5Var.f30690g;
                if (b5Var != null) {
                    h5Var.f30686c.removeCallbacks(b5Var);
                }
                h5Var.f30690g = null;
                break;
            case 1:
                h5 h5Var2 = this.f30572b;
                h5Var2.f30685b.f30723b = true;
                h5Var2.i();
                h5Var2.d();
                break;
            case 2:
                this.f30572b.d();
                break;
            default:
                h5 h5Var3 = this.f30572b;
                h5Var3.i();
                Context context = h5Var3.f30684a;
                i5 i5Var = h5Var3.f30685b;
                boolean z2 = false;
                i5Var.f30727f = (h5Var3.f30693k.isEmpty() && h5Var3.j == null) ? false : true;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12)) {
                    z2 = true;
                }
                if (i5Var.f30727f && i5Var.f30723b && i5Var.f30724c && i5Var.f30725d && !i5Var.f30726e && !i5Var.f30722a && !i5Var.b(jElapsedRealtime) && z2 && i5Var.f30729h <= 3 && jElapsedRealtime >= i5Var.f30730i) {
                    i5Var.f30722a = true;
                    xg.h1 h1Var = h5Var3.f30694l;
                    Boolean bool = Boolean.TRUE;
                    h1Var.getClass();
                    h1Var.k(null, bool);
                    String string = UUID.randomUUID().toString();
                    kotlin.jvm.internal.m.e(string, "toString(...)");
                    h5Var3.f30688e = string;
                    long j = h5Var3.f30689f;
                    Log.d("MChostAds", "rewarded_load_queued id=".concat(string));
                    g.a(context, new a5(h5Var3, string, j, 1));
                } else if (h5Var3.f30690g == null && i5Var.f30727f) {
                    long jElapsedRealtime2 = i5Var.f30730i - SystemClock.elapsedRealtime();
                    Long lValueOf = jElapsedRealtime2 > 0 ? Long.valueOf(jElapsedRealtime2) : null;
                    if (lValueOf != null) {
                        h5Var3.f(lValueOf);
                    }
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }
}
