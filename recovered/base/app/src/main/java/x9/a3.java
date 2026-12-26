package x9;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3 f35364b;

    public /* synthetic */ a3(c3 c3Var, int i4) {
        this.f35363a = i4;
        this.f35364b = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35363a) {
            case 0:
                this.f35364b.E();
                break;
            case 1:
                c3 c3Var = this.f35364b;
                j1 j1Var = (j1) c3Var.f20791a;
                h0 h0Var = c3Var.f35411d;
                if (h0Var == null) {
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.f35750f.e("Failed to send Dma consent settings to service");
                } else {
                    try {
                        h0Var.d4(c3Var.P(false));
                        c3Var.M();
                    } catch (RemoteException e10) {
                        t0 t0Var2 = j1Var.f35599f;
                        j1.l(t0Var2);
                        t0Var2.f35750f.f(e10, "Failed to send Dma consent settings to the service");
                        return;
                    }
                }
                break;
            default:
                c3 c3Var2 = this.f35364b;
                j1 j1Var2 = (j1) c3Var2.f20791a;
                h0 h0Var2 = c3Var2.f35411d;
                if (h0Var2 == null) {
                    t0 t0Var3 = j1Var2.f35599f;
                    j1.l(t0Var3);
                    t0Var3.f35750f.e("Failed to send storage consent settings to service");
                } else {
                    try {
                        h0Var2.F3(c3Var2.P(false));
                        c3Var2.M();
                    } catch (RemoteException e11) {
                        t0 t0Var4 = j1Var2.f35599f;
                        j1.l(t0Var4);
                        t0Var4.f35750f.f(e11, "Failed to send storage consent settings to the service");
                    }
                }
                break;
        }
    }
}
