package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yp0 implements l8.a, b80, n70, k70, r70, k80, op0, v90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er0 f15350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f15351b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f15352c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f15353d = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f15354e = new AtomicReference();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f15355f = new AtomicReference();
    public final AtomicReference C = new AtomicReference();
    public final AtomicReference D = new AtomicReference();
    public final AtomicReference E = new AtomicReference();
    public yp0 F = null;

    public yp0(er0 er0Var) {
        this.f15350a = er0Var;
    }

    @Override // com.google.android.gms.internal.ads.k80
    public final void b(v7.f3 f3Var) {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.b(f3Var);
            return;
        }
        Object obj = this.D.get();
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
        this.F = (yp0) op0Var;
    }

    @Override // com.google.android.gms.internal.ads.r70
    public final void e(v7.z1 z1Var) {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.e(z1Var);
            return;
        }
        AtomicReference atomicReference = this.f15353d;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((mw) obj).y3(z1Var);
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
            ((mw) obj2).zzh(z1Var.f34185a);
        } catch (RemoteException e12) {
            int i11 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e12);
        } catch (NullPointerException e13) {
            int i12 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
        }
    }

    @Override // l8.a
    public final void f() {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.f();
        } else {
            hf1.i(this.f15351b, ap0.E);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void i() {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.i();
            return;
        }
        Object obj = this.f15354e.get();
        if (obj == null) {
            return;
        }
        try {
            yv yvVar = (yv) obj;
            yvVar.G1(yvVar.g1(), 6);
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
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.j();
            return;
        }
        AtomicReference atomicReference = this.f15353d;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((mw) obj).zze();
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = this.f15354e.get();
        if (obj2 != null) {
            try {
                yv yvVar = (yv) obj2;
                yvVar.G1(yvVar.g1(), 2);
            } catch (RemoteException e12) {
                int i11 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e12);
            } catch (NullPointerException e13) {
                int i12 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
            }
        }
        Object obj3 = atomicReference.get();
        if (obj3 == null) {
            return;
        }
        try {
            ((mw) obj3).zzj();
        } catch (RemoteException e14) {
            int i13 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e14);
        } catch (NullPointerException e15) {
            int i14 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e15);
        }
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.m(z1Var);
            return;
        }
        int i4 = z1Var.f34185a;
        AtomicReference atomicReference = this.f15352c;
        Object obj = atomicReference.get();
        if (obj != null) {
            try {
                ((qw) obj).b(z1Var);
            } catch (RemoteException e10) {
                int i10 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i11 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = atomicReference.get();
        if (obj2 != null) {
            try {
                ((qw) obj2).e(i4);
            } catch (RemoteException e12) {
                int i12 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e12);
            } catch (NullPointerException e13) {
                int i13 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
            }
        }
        Object obj3 = this.f15354e.get();
        if (obj3 == null) {
            return;
        }
        try {
            yv yvVar = (yv) obj3;
            Parcel parcelG1 = yvVar.g1();
            parcelG1.writeInt(i4);
            yvVar.G1(parcelG1, 7);
        } catch (RemoteException e14) {
            int i14 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e14);
        } catch (NullPointerException e15) {
            int i15 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e15);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void t() {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.t();
            return;
        }
        tk0 tk0Var = this.f15350a.f7706a;
        if (tk0Var != null) {
            u uVar = (u) tk0Var.f13270b;
            synchronized (uVar) {
                uVar.f13382a = 1;
                uVar.g();
            }
        }
        Object obj = this.f15353d.get();
        if (obj != null) {
            try {
                ((mw) obj).zzf();
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = this.f15354e.get();
        if (obj2 != null) {
            try {
                yv yvVar = (yv) obj2;
                yvVar.G1(yvVar.g1(), 4);
            } catch (RemoteException e12) {
                int i11 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e12);
            } catch (NullPointerException e13) {
                int i12 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
            }
        }
        Object obj3 = this.E.get();
        if (obj3 == null) {
            return;
        }
        try {
            ((fu0) obj3).a();
        } catch (RemoteException e14) {
            int i13 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e14);
        } catch (NullPointerException e15) {
            int i14 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e15);
        }
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void w() {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.w();
        } else {
            hf1.i(this.f15353d, ap0.D);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void y(vv vvVar, String str, String str2) {
        int i4 = vvVar.f13993b;
        String str3 = vvVar.f13992a;
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.y(vvVar, str, str2);
            return;
        }
        Object obj = this.f15353d.get();
        if (obj != null) {
            try {
                ((mw) obj).Y0(new ww(str3, i4));
            } catch (RemoteException e10) {
                int i10 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i11 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = this.f15355f.get();
        if (obj2 != null) {
            try {
                rw rwVar = (rw) obj2;
                ww wwVar = new ww(str3, i4);
                Parcel parcelG1 = rwVar.g1();
                vh.e(parcelG1, wwVar);
                parcelG1.writeString(str);
                parcelG1.writeString(str2);
                rwVar.G1(parcelG1, 2);
            } catch (RemoteException e12) {
                int i12 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e12);
            } catch (NullPointerException e13) {
                int i13 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
            }
        }
        Object obj3 = this.f15354e.get();
        if (obj3 != null) {
            try {
                yv yvVar = (yv) obj3;
                Parcel parcelG2 = yvVar.g1();
                vh.e(parcelG2, vvVar);
                yvVar.G1(parcelG2, 5);
            } catch (RemoteException e14) {
                int i14 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e14);
            } catch (NullPointerException e15) {
                int i15 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e15);
            }
        }
        Object obj4 = this.C.get();
        if (obj4 == null) {
            return;
        }
        try {
            xv xvVar = (xv) obj4;
            Parcel parcelG3 = xvVar.g1();
            vh.e(parcelG3, vvVar);
            parcelG3.writeString(str);
            parcelG3.writeString(str2);
            xvVar.G1(parcelG3, 2);
        } catch (RemoteException e16) {
            int i16 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e16);
        } catch (NullPointerException e17) {
            int i17 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e17);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zze() {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.zze();
            return;
        }
        Object obj = this.f15354e.get();
        if (obj == null) {
            return;
        }
        try {
            yv yvVar = (yv) obj;
            yvVar.G1(yvVar.g1(), 3);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zzf() {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.zzf();
            return;
        }
        Object obj = this.f15354e.get();
        if (obj == null) {
            return;
        }
        try {
            yv yvVar = (yv) obj;
            yvVar.G1(yvVar.g1(), 8);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        yp0 yp0Var = this.F;
        if (yp0Var != null) {
            yp0Var.zzg();
            return;
        }
        Object obj = this.f15352c.get();
        if (obj != null) {
            try {
                ((qw) obj).zze();
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
            } catch (NullPointerException e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
            }
        }
        Object obj2 = this.f15354e.get();
        if (obj2 == null) {
            return;
        }
        try {
            yv yvVar = (yv) obj2;
            yvVar.G1(yvVar.g1(), 1);
        } catch (RemoteException e12) {
            int i11 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e12);
        } catch (NullPointerException e13) {
            int i12 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e13);
        }
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void r() {
    }
}
