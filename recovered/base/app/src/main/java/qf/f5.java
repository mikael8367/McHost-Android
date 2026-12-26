package qf;

import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.ads.sw;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f5 extends b8.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h5 f30641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f30642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f30643f;

    public f5(h5 h5Var, long j, String str) {
        this.f30641d = h5Var;
        this.f30642e = j;
        this.f30643f = str;
    }

    @Override // p7.u
    public final void a(p7.k kVar) {
        h5 h5Var = this.f30641d;
        h5Var.e(new lf.t4(7, kVar, h5Var, this.f30643f));
    }

    @Override // p7.u
    public final void b(Object obj) {
        final sw loaded = (sw) obj;
        kotlin.jvm.internal.m.f(loaded, "loaded");
        final h5 h5Var = this.f30641d;
        final long j = this.f30642e;
        final String str = this.f30643f;
        h5Var.e(new kg.a() { // from class: qf.e5
            @Override // kg.a
            public final Object invoke() {
                a8.g gVar = ff.f.f21752a;
                ff.f.a(ff.b.f21739b, ff.d.f21746b, ff.a.f21732a);
                h5 h5Var2 = h5Var;
                i5 i5Var = h5Var2.f30685b;
                Handler handler = h5Var2.f30686c;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                i5Var.f30722a = false;
                i5Var.f30728g = Long.valueOf(jElapsedRealtime);
                i5Var.f30729h = 0;
                i5Var.f30730i = 0L;
                xg.h1 h1Var = h5Var2.f30694l;
                Boolean bool = Boolean.FALSE;
                h1Var.getClass();
                h1Var.k(null, bool);
                boolean z2 = i5Var.f30724c;
                long j10 = j;
                String str2 = str;
                if (z2 && i5Var.f30725d && j10 == h5Var2.f30689f) {
                    h5Var2.f30687d = loaded;
                    Log.d("MChostAds", "rewarded_loaded id=".concat(str2));
                    b5 b5Var = h5Var2.f30691h;
                    if (b5Var != null) {
                        handler.removeCallbacks(b5Var);
                    }
                    b5 b5Var2 = new b5(h5Var2, 2);
                    handler.postDelayed(b5Var2, 3300000L);
                    h5Var2.f30691h = b5Var2;
                } else {
                    i5Var.f30728g = null;
                    Log.d("MChostAds", "rewarded_discarded id=" + str2 + " reason=ineligible");
                }
                h5Var2.i();
                h5Var2.h();
                if (j10 != h5Var2.f30689f) {
                    h5Var2.d();
                }
                return vf.r.f34459a;
            }
        });
    }
}
