package x9;

import android.os.SystemClock;
import com.google.android.gms.internal.ads.e6;
import com.google.android.gms.internal.ads.xs;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f35542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k3 f35543c;

    public g3(k3 k3Var, long j, int i4) {
        this.f35541a = i4;
        switch (i4) {
            case 1:
                this.f35542b = j;
                Objects.requireNonNull(k3Var);
                this.f35543c = k3Var;
                break;
            default:
                this.f35542b = j;
                Objects.requireNonNull(k3Var);
                this.f35543c = k3Var;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00b1  */
    @Override // java.lang.Runnable
    public final void run() {
        long jElapsedRealtime;
        switch (this.f35541a) {
            case 0:
                k3 k3Var = this.f35543c;
                e6 e6Var = k3Var.f35617f;
                k3Var.x();
                k3Var.B();
                j1 j1Var = (j1) k3Var.f20791a;
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                xs xsVar = t0Var.J;
                long j = this.f35542b;
                xsVar.f(Long.valueOf(j), "Activity resumed, time");
                g gVar = j1Var.f35597d;
                if (gVar.K(null, e0.S0)) {
                    if (gVar.O() || k3Var.f35615d) {
                        ((k3) e6Var.f7566d).x();
                        ((j3) e6Var.f7565c).c();
                        e6Var.f7563a = j;
                        e6Var.f7564b = j;
                    }
                } else if (gVar.O()) {
                    ((k3) e6Var.f7566d).x();
                    ((j3) e6Var.f7565c).c();
                    e6Var.f7563a = j;
                    e6Var.f7564b = j;
                } else {
                    a1 a1Var = j1Var.f35598e;
                    j1.j(a1Var);
                    if (a1Var.O.a()) {
                        ((k3) e6Var.f7566d).x();
                        ((j3) e6Var.f7565c).c();
                        e6Var.f7563a = j;
                        e6Var.f7564b = j;
                    }
                }
                s1.v vVar = k3Var.C;
                k3 k3Var2 = (k3) vVar.f31916c;
                k3Var2.x();
                i3 i3Var = (i3) vVar.f31915b;
                if (i3Var != null) {
                    k3Var2.f35614c.removeCallbacks(i3Var);
                }
                a1 a1Var2 = ((j1) k3Var2.f20791a).f35598e;
                j1.j(a1Var2);
                a1Var2.O.b(false);
                k3Var2.x();
                k3Var2.f35615d = false;
                oj.a aVar = k3Var.f35616e;
                k3 k3Var3 = (k3) aVar.f28842b;
                k3Var3.x();
                j1 j1Var2 = (j1) k3Var3.f20791a;
                boolean zA = j1Var2.a();
                b9.a aVar2 = j1Var2.G;
                if (zA) {
                    aVar2.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (j1Var2.f35597d.K(null, e0.f35463e1)) {
                        aVar2.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    } else {
                        jElapsedRealtime = 0;
                    }
                    aVar.q(jCurrentTimeMillis, jElapsedRealtime);
                    break;
                }
                break;
            default:
                k3 k3Var4 = this.f35543c;
                k3Var4.x();
                k3Var4.B();
                j1 j1Var3 = (j1) k3Var4.f20791a;
                t0 t0Var2 = j1Var3.f35599f;
                j1.l(t0Var2);
                xs xsVar2 = t0Var2.J;
                long j10 = this.f35542b;
                xsVar2.f(Long.valueOf(j10), "Activity paused, time");
                s1.v vVar2 = k3Var4.C;
                k3 k3Var5 = (k3) vVar2.f31916c;
                ((j1) k3Var5.f20791a).G.getClass();
                i3 i3Var2 = new i3(vVar2, System.currentTimeMillis(), j10);
                vVar2.f31915b = i3Var2;
                k3Var5.f35614c.postDelayed(i3Var2, WebViewScreenCapture.CACHE_TTL_MS);
                if (j1Var3.f35597d.O()) {
                    ((j3) k3Var4.f35617f.f7565c).c();
                }
                break;
        }
    }
}
