package x9;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g4 f35838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c3 f35839c;

    public /* synthetic */ x2(c3 c3Var, g4 g4Var, int i4) {
        this.f35837a = i4;
        this.f35838b = g4Var;
        this.f35839c = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35837a) {
            case 0:
                c3 c3Var = this.f35839c;
                h0 h0Var = c3Var.f35411d;
                j1 j1Var = (j1) c3Var.f20791a;
                if (h0Var != null) {
                    try {
                        h0Var.X0(this.f35838b);
                    } catch (RemoteException e10) {
                        t0 t0Var = j1Var.f35599f;
                        j1.l(t0Var);
                        t0Var.f35750f.f(e10, "Failed to reset data on the service: remote exception");
                    }
                    c3Var.M();
                } else {
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.f35750f.e("Failed to reset data on the service: not connected to service");
                }
                break;
            case 1:
                c3 c3Var2 = this.f35839c;
                h0 h0Var2 = c3Var2.f35411d;
                j1 j1Var2 = (j1) c3Var2.f20791a;
                if (h0Var2 == null) {
                    t0 t0Var3 = j1Var2.f35599f;
                    j1.l(t0Var3);
                    t0Var3.E.e("Failed to send app backgrounded");
                } else {
                    try {
                        h0Var2.c1(this.f35838b);
                        c3Var2.M();
                    } catch (RemoteException e11) {
                        t0 t0Var4 = j1Var2.f35599f;
                        j1.l(t0Var4);
                        t0Var4.f35750f.f(e11, "Failed to send app backgrounded to the service");
                        return;
                    }
                }
                break;
            default:
                c3 c3Var3 = this.f35839c;
                h0 h0Var3 = c3Var3.f35411d;
                j1 j1Var3 = (j1) c3Var3.f20791a;
                if (h0Var3 == null) {
                    t0 t0Var5 = j1Var3.f35599f;
                    j1.l(t0Var5);
                    t0Var5.f35750f.e("Failed to send measurementEnabled to service");
                } else {
                    try {
                        h0Var3.g4(this.f35838b);
                        c3Var3.M();
                    } catch (RemoteException e12) {
                        t0 t0Var6 = j1Var3.f35599f;
                        j1.l(t0Var6);
                        t0Var6.f35750f.f(e12, "Failed to send measurementEnabled to the service");
                    }
                }
                break;
        }
    }
}
