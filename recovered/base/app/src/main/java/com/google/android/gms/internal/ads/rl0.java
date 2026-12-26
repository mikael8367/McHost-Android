package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.util.Pair;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rl0 implements q7.d, r80, b80, n70, t70, v7.a, k70, k80, r70, v90 {
    public final se0 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f12434a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f12435b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f12436c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f12437d = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f12438e = new AtomicReference();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f12439f = new AtomicBoolean(true);
    public final AtomicBoolean C = new AtomicBoolean(false);
    public final AtomicBoolean D = new AtomicBoolean(false);
    public final AtomicReference E = new AtomicReference();
    public final ArrayBlockingQueue G = new ArrayBlockingQueue(((Integer) v7.r.f34166e.f34169c.a(yl.f15316za)).intValue());

    public rl0(se0 se0Var) {
        this.F = se0Var;
    }

    @Override // com.google.android.gms.internal.ads.k80
    public final void b(v7.f3 f3Var) {
        Object obj = this.f12436c.get();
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

    @Override // q7.d
    public final synchronized void c(String str, String str2) {
        if (!this.f12439f.get()) {
            Object obj = this.f12435b.get();
            if (obj != null) {
                try {
                    ((v7.v0) obj).I(str, str2);
                } catch (RemoteException e10) {
                    int i4 = z7.z.f37050b;
                    a8.m.i("#007 Could not call remote method.", e10);
                } catch (NullPointerException e11) {
                    int i10 = z7.z.f37050b;
                    a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
                }
            }
            return;
        }
        if (!this.G.offer(new Pair(str, str2))) {
            int i11 = z7.z.f37050b;
            a8.m.a("The queue for app events is full, dropping the new event.");
            se0 se0Var = this.F;
            if (se0Var != null) {
                bc0 bc0VarA = se0Var.a();
                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "dae_action");
                bc0VarA.v("dae_name", str);
                bc0VarA.v("dae_data", str2);
                bc0VarA.w();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.r70
    public final void e(v7.z1 z1Var) {
        Object obj = this.f12438e.get();
        if (obj == null) {
            return;
        }
        try {
            ((v7.a1) obj).m3(z1Var);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    public final synchronized v7.x f() {
        return (v7.x) this.f12434a.get();
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
        this.f12439f.set(true);
        this.D.set(false);
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void i() {
        Object obj = this.f12434a.get();
        if (obj == null) {
            return;
        }
        try {
            ((v7.x) obj).zzd();
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void j() {
        hf1.i(this.f12434a, o90.Q);
        o90 o90Var = o90.U;
        AtomicReference atomicReference = this.f12438e;
        hf1.i(atomicReference, o90Var);
        hf1.i(atomicReference, o90.V);
    }

    public final void k(v7.v0 v0Var) {
        this.f12435b.set(v0Var);
        this.C.set(true);
        l();
    }

    public final void l() {
        if (this.C.get() && this.D.get()) {
            ArrayBlockingQueue<Pair> arrayBlockingQueue = this.G;
            for (Pair pair : arrayBlockingQueue) {
                Object obj = this.f12435b.get();
                if (obj != null) {
                    try {
                        ((v7.v0) obj).I((String) pair.first, (String) pair.second);
                    } catch (RemoteException e10) {
                        int i4 = z7.z.f37050b;
                        a8.m.i("#007 Could not call remote method.", e10);
                    } catch (NullPointerException e11) {
                        int i10 = z7.z.f37050b;
                        a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
                    }
                }
            }
            arrayBlockingQueue.clear();
            this.f12439f.set(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        AtomicReference atomicReference = this.f12434a;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((v7.x) obj).j(z1Var);
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((v7.x) obj2).f(z1Var.f34185a);
            } catch (RemoteException e12) {
                int i11 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e12);
            } catch (NullPointerException e13) {
                int i12 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
            }
        }
        Object obj3 = this.f12437d.get();
        if (obj3 != null) {
            try {
                ((v7.a0) obj3).s0(z1Var);
            } catch (RemoteException e14) {
                int i13 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e14);
            } catch (NullPointerException e15) {
                int i14 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e15);
            }
        }
        this.f12439f.set(false);
        this.G.clear();
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void r() {
        Object obj = this.f12434a.get();
        if (obj == null) {
            return;
        }
        try {
            ((v7.x) obj).zzh();
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void t() {
        hf1.i(this.f12434a, o90.S);
        Object obj = this.f12438e.get();
        if (obj != null) {
            try {
                ((v7.a1) obj).l();
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = this.E.get();
        if (obj2 == null) {
            return;
        }
        try {
            ((fu0) obj2).a();
        } catch (RemoteException e12) {
            int i11 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e12);
        } catch (NullPointerException e13) {
            int i12 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
        }
    }

    @Override // v7.a
    public final void u() {
        Object obj;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15302yc)).booleanValue() || (obj = this.f12434a.get()) == null) {
            return;
        }
        try {
            ((v7.x) obj).zzg();
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void w() {
        Object obj;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15302yc)).booleanValue() && (obj = this.f12434a.get()) != null) {
            try {
                ((v7.x) obj).zzg();
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = this.f12438e.get();
        if (obj2 == null) {
            return;
        }
        try {
            ((v7.a1) obj2).zze();
        } catch (RemoteException e12) {
            int i11 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e12);
        } catch (NullPointerException e13) {
            int i12 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
        }
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        hf1.i(this.f12434a, o90.R);
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final synchronized void zzg() {
        hf1.i(this.f12434a, o90.P);
        hf1.i(this.f12437d, o90.T);
        this.D.set(true);
        l();
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void y(vv vvVar, String str, String str2) {
    }
}
