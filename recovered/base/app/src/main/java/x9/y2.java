package x9;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g4 f35857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c3 f35858c;

    public y2(c3 c3Var, g4 g4Var, int i4) {
        this.f35856a = i4;
        switch (i4) {
            case 1:
                this.f35857b = g4Var;
                Objects.requireNonNull(c3Var);
                this.f35858c = c3Var;
                break;
            default:
                this.f35857b = g4Var;
                this.f35858c = c3Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f35856a) {
            case 0:
                c3 c3Var = this.f35858c;
                h0 h0Var = c3Var.f35411d;
                j1 j1Var = (j1) c3Var.f20791a;
                if (h0Var == null) {
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.f35750f.e("Discarding data. Failed to send app launch");
                } else {
                    try {
                        g4 g4Var = this.f35857b;
                        g gVar = j1Var.f35597d;
                        d0 d0Var = e0.W0;
                        if (gVar.K(null, d0Var)) {
                            c3Var.R(h0Var, null, g4Var);
                        }
                        h0Var.Y2(g4Var);
                        j1Var.n().D();
                        j1Var.f35597d.K(null, d0Var);
                        c3Var.R(h0Var, null, g4Var);
                        c3Var.M();
                    } catch (RemoteException e10) {
                        t0 t0Var2 = j1Var.f35599f;
                        j1.l(t0Var2);
                        t0Var2.f35750f.f(e10, "Failed to send app launch to the service");
                        return;
                    }
                }
                break;
            default:
                c3 c3Var2 = this.f35858c;
                h0 h0Var2 = c3Var2.f35411d;
                j1 j1Var2 = (j1) c3Var2.f20791a;
                if (h0Var2 == null) {
                    t0 t0Var3 = j1Var2.f35599f;
                    j1.l(t0Var3);
                    t0Var3.f35750f.e("Failed to send consent settings to service");
                } else {
                    try {
                        h0Var2.O1(this.f35857b);
                        c3Var2.M();
                    } catch (RemoteException e11) {
                        t0 t0Var4 = j1Var2.f35599f;
                        j1.l(t0Var4);
                        t0Var4.f35750f.f(e11, "Failed to send consent settings to the service");
                    }
                }
                break;
        }
    }
}
