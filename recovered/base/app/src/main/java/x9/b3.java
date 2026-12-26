package x9;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b3 implements ServiceConnection, w8.b, w8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f35393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile q0 f35394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c3 f35395c;

    public b3(c3 c3Var) {
        this.f35395c = c3Var;
    }

    @Override // w8.c
    public final void M(v8.b bVar) {
        c3 c3Var = this.f35395c;
        h1 h1Var = ((j1) c3Var.f20791a).C;
        j1.l(h1Var);
        h1Var.D();
        t0 t0Var = ((j1) c3Var.f20791a).f35599f;
        if (t0Var == null || !t0Var.f35695b) {
            t0Var = null;
        }
        if (t0Var != null) {
            t0Var.J.f(bVar, "Service connection failed");
        }
        synchronized (this) {
            this.f35393a = false;
            this.f35394b = null;
        }
        h1 h1Var2 = ((j1) this.f35395c.f20791a).C;
        j1.l(h1Var2);
        h1Var2.H(new f2(6, this, bVar));
    }

    @Override // w8.b
    public final void m(int i4) {
        j1 j1Var = (j1) this.f35395c.f20791a;
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        h1Var.D();
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.I.e("Service connection suspended");
        h1 h1Var2 = j1Var.C;
        j1.l(h1Var2);
        h1Var2.H(new androidx.lifecycle.a0(this, 28));
    }

    @Override // w8.b
    public final void onConnected() {
        h1 h1Var = ((j1) this.f35395c.f20791a).C;
        j1.l(h1Var);
        h1Var.D();
        synchronized (this) {
            try {
                w8.z.h(this.f35394b);
                h0 h0Var = (h0) this.f35394b.m();
                h1 h1Var2 = ((j1) this.f35395c.f20791a).C;
                j1.l(h1Var2);
                h1Var2.H(new u8.j(8, this, h0Var, false));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f35394b = null;
                this.f35393a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        h1 h1Var = ((j1) this.f35395c.f20791a).C;
        j1.l(h1Var);
        h1Var.D();
        synchronized (this) {
            if (iBinder == null) {
                this.f35393a = false;
                t0 t0Var = ((j1) this.f35395c.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.f35750f.e("Service connected with null binder");
                return;
            }
            Object f0Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    f0Var = iInterfaceQueryLocalInterface instanceof h0 ? (h0) iInterfaceQueryLocalInterface : new f0(iBinder);
                    t0 t0Var2 = ((j1) this.f35395c.f20791a).f35599f;
                    j1.l(t0Var2);
                    t0Var2.J.e("Bound to IMeasurementService interface");
                } else {
                    t0 t0Var3 = ((j1) this.f35395c.f20791a).f35599f;
                    j1.l(t0Var3);
                    t0Var3.f35750f.f(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                t0 t0Var4 = ((j1) this.f35395c.f20791a).f35599f;
                j1.l(t0Var4);
                t0Var4.f35750f.e("Service connect failed to get IMeasurementService");
            }
            if (f0Var == null) {
                this.f35393a = false;
                try {
                    a9.b bVarB = a9.b.b();
                    c3 c3Var = this.f35395c;
                    bVarB.c(((j1) c3Var.f20791a).f35593a, c3Var.f35410c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                h1 h1Var2 = ((j1) this.f35395c.f20791a).C;
                j1.l(h1Var2);
                h1Var2.H(new f2(5, this, f0Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        j1 j1Var = (j1) this.f35395c.f20791a;
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        h1Var.D();
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.I.e("Service disconnected");
        h1 h1Var2 = j1Var.C;
        j1.l(h1Var2);
        h1Var2.H(new u8.j(7, this, componentName, false));
    }
}
