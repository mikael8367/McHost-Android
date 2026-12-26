package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bp0 implements n70, h80, op0, y7.k, k80, r70, v90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er0 f6641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f6642b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f6643c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f6644d = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f6645e = new AtomicReference();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f6646f = new AtomicReference();
    public final AtomicReference C = new AtomicReference();
    public final AtomicReference D = new AtomicReference();
    public bp0 E = null;

    public bp0(er0 er0Var) {
        this.f6641a = er0Var;
    }

    @Override // com.google.android.gms.internal.ads.k80
    public final void b(v7.f3 f3Var) {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.b(f3Var);
            return;
        }
        Object obj = this.C.get();
        if (obj == null) {
            return;
        }
        try {
            ((v7.r1) obj).X(f3Var);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.op0
    public final void c(op0 op0Var) {
        this.E = (bp0) op0Var;
    }

    @Override // com.google.android.gms.internal.ads.r70
    public final void e(v7.z1 z1Var) {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.e(z1Var);
            return;
        }
        Object obj = this.f6644d.get();
        if (obj == null) {
            return;
        }
        try {
            ((dj) obj).A1(z1Var);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    public final void f(u40 u40Var) {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.f(u40Var);
            return;
        }
        Object obj = this.f6642b.get();
        if (obj == null) {
            return;
        }
        try {
            ((bj) obj).L0(u40Var);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    public final void g() {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.g();
            return;
        }
        tk0 tk0Var = this.f6641a.f7706a;
        if (tk0Var != null) {
            u uVar = (u) tk0Var.f13270b;
            synchronized (uVar) {
                uVar.f13382a = 1;
                uVar.g();
            }
        }
        if (this.f6643c.get() != null) {
            try {
                throw new ClassCastException();
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj = this.f6644d.get();
        if (obj != null) {
            try {
                ((dj) obj).l();
            } catch (RemoteException e12) {
                int i11 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e12);
            } catch (NullPointerException e13) {
                int i12 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
            }
        }
        Object obj2 = this.D.get();
        if (obj2 == null) {
            return;
        }
        try {
            ((fu0) obj2).a();
        } catch (RemoteException e14) {
            int i13 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e14);
        } catch (NullPointerException e15) {
            int i14 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e15);
        }
    }

    @Override // y7.k
    public final void g1() {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.g1();
        } else {
            hf1.i(this.f6646f, ap0.f6299d);
        }
    }

    @Override // y7.k
    public final void i0() {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.i0();
        } else {
            hf1.i(this.f6646f, ap0.f6298c);
        }
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.m(z1Var);
            return;
        }
        AtomicReference atomicReference = this.f6642b;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((bj) obj).j(z1Var);
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 == null) {
            return;
        }
        try {
            ((bj) obj2).f(z1Var.f34185a);
        } catch (RemoteException e12) {
            int i11 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e12);
        } catch (NullPointerException e13) {
            int i12 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
        }
    }

    @Override // y7.k
    public final void t2(int i4) {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.t2(i4);
            return;
        }
        Object obj = this.f6646f.get();
        if (obj == null) {
            return;
        }
        try {
            ((y7.k) obj).t2(i4);
        } catch (RemoteException e10) {
            int i10 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i11 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void w() {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.w();
            return;
        }
        Object obj = this.f6644d.get();
        if (obj == null) {
            return;
        }
        try {
            ((dj) obj).zzf();
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    @Override // y7.k
    public final void zzh() {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.zzh();
            return;
        }
        hf1.i(this.f6646f, ap0.f6300e);
        ap0 ap0Var = ap0.f6301f;
        AtomicReference atomicReference = this.f6644d;
        hf1.i(atomicReference, ap0Var);
        hf1.i(atomicReference, ap0.C);
    }

    @Override // com.google.android.gms.internal.ads.h80
    public final void zzl() {
        bp0 bp0Var = this.E;
        if (bp0Var != null) {
            bp0Var.zzl();
        } else {
            hf1.i(this.f6645e, ap0.f6297b);
        }
    }

    @Override // y7.k
    public final void J0() {
    }

    @Override // y7.k
    public final void M1() {
    }

    @Override // y7.k
    public final void O3() {
    }

    @Override // y7.k
    public final void Z() {
    }

    @Override // y7.k
    public final void m0() {
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void r() {
    }

    @Override // y7.k
    public final void u0() {
    }

    @Override // y7.k
    public final void z1() {
    }
}
