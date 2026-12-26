package x9;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.e6;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f35391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2 f35392c;

    public b2(k2 k2Var, long j, int i4) {
        this.f35390a = i4;
        switch (i4) {
            case 1:
                this.f35391b = j;
                this.f35392c = k2Var;
                break;
            default:
                this.f35391b = j;
                Objects.requireNonNull(k2Var);
                this.f35392c = k2Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35390a) {
            case 0:
                j1 j1Var = (j1) this.f35392c.f20791a;
                a1 a1Var = j1Var.f35598e;
                j1.j(a1Var);
                z0 z0Var = a1Var.G;
                long j = this.f35391b;
                z0Var.b(j);
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.I.f(Long.valueOf(j), "Session timeout duration set");
                break;
            default:
                k2 k2Var = this.f35392c;
                k2Var.x();
                k2Var.y();
                j1 j1Var2 = (j1) k2Var.f20791a;
                t0 t0Var2 = j1Var2.f35599f;
                j1.l(t0Var2);
                t0Var2.I.e("Resetting analytics data (FE)");
                k3 k3Var = j1Var2.D;
                j1.k(k3Var);
                k3Var.x();
                e6 e6Var = k3Var.f35617f;
                ((j3) e6Var.f7565c).c();
                ((j1) ((k3) e6Var.f7566d).f20791a).G.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                e6Var.f7563a = jElapsedRealtime;
                e6Var.f7564b = jElapsedRealtime;
                j1Var2.q().D();
                boolean z2 = !j1Var2.a();
                a1 a1Var2 = j1Var2.f35598e;
                j1.j(a1Var2);
                a1Var2.f35356f.b(this.f35391b);
                j1 j1Var3 = (j1) a1Var2.f20791a;
                a1 a1Var3 = j1Var3.f35598e;
                j1.j(a1Var3);
                if (!TextUtils.isEmpty(a1Var3.R.n())) {
                    a1Var2.R.o(null);
                }
                a1Var2.L.b(0L);
                a1Var2.M.b(0L);
                if (!j1Var3.f35597d.N()) {
                    a1Var2.G(z2);
                }
                a1Var2.S.o(null);
                a1Var2.T.b(0L);
                a1Var2.U.s(null);
                c3 c3VarO = j1Var2.o();
                c3VarO.x();
                c3VarO.y();
                g4 g4VarP = c3VarO.P(false);
                c3VarO.L();
                ((j1) c3VarO.f20791a).n().B();
                c3VarO.N(new x2(c3VarO, g4VarP, 0));
                j1.k(k3Var);
                k3Var.f35616e.n();
                k2Var.N = z2;
                j1Var2.o().B(new AtomicReference());
                break;
        }
    }
}
