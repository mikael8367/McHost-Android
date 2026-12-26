package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kg0 extends p7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9826d;

    public kg0(og0 og0Var, String str, p7.j jVar) {
        this.f9823a = 0;
        this.f9824b = str;
        this.f9825c = jVar;
        Objects.requireNonNull(og0Var);
        this.f9826d = og0Var;
    }

    @Override // p7.b
    public void b() {
        switch (this.f9823a) {
            case 1:
                synchronized (this.f9824b) {
                    try {
                        p7.b bVar = (p7.b) this.f9825c;
                        if (bVar != null) {
                            bVar.b();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    @Override // p7.b
    public final void e(p7.k kVar) {
        switch (this.f9823a) {
            case 0:
                ((og0) this.f9826d).j4(og0.m4(kVar));
                return;
            default:
                v7.f2 f2Var = (v7.f2) this.f9826d;
                p7.s sVar = f2Var.f34075c;
                v7.k0 k0Var = f2Var.f34081i;
                v7.a2 a2VarB = null;
                if (k0Var != null) {
                    try {
                        a2VarB = k0Var.B();
                    } catch (RemoteException e10) {
                        a8.m.i("#007 Could not call remote method.", e10);
                    }
                    break;
                }
                sVar.a(a2VarB);
                synchronized (this.f9824b) {
                    try {
                        p7.b bVar = (p7.b) this.f9825c;
                        if (bVar != null) {
                            bVar.e(kVar);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    @Override // p7.b
    public void f() {
        switch (this.f9823a) {
            case 1:
                synchronized (this.f9824b) {
                    try {
                        p7.b bVar = (p7.b) this.f9825c;
                        if (bVar != null) {
                            bVar.f();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    @Override // p7.b
    public final void g() {
        switch (this.f9823a) {
            case 0:
                ((og0) this.f9826d).i4((p7.j) this.f9825c, (String) this.f9824b);
                return;
            default:
                v7.f2 f2Var = (v7.f2) this.f9826d;
                p7.s sVar = f2Var.f34075c;
                v7.k0 k0Var = f2Var.f34081i;
                v7.a2 a2VarB = null;
                if (k0Var != null) {
                    try {
                        a2VarB = k0Var.B();
                    } catch (RemoteException e10) {
                        a8.m.i("#007 Could not call remote method.", e10);
                    }
                    break;
                }
                sVar.a(a2VarB);
                synchronized (this.f9824b) {
                    try {
                        p7.b bVar = (p7.b) this.f9825c;
                        if (bVar != null) {
                            bVar.g();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    @Override // p7.b
    public void h() {
        switch (this.f9823a) {
            case 1:
                synchronized (this.f9824b) {
                    try {
                        p7.b bVar = (p7.b) this.f9825c;
                        if (bVar != null) {
                            bVar.h();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    @Override // p7.b, v7.a
    public void u() {
        switch (this.f9823a) {
            case 1:
                synchronized (this.f9824b) {
                    try {
                        p7.b bVar = (p7.b) this.f9825c;
                        if (bVar != null) {
                            bVar.u();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                return;
        }
    }

    public kg0(v7.f2 f2Var) {
        this.f9823a = 1;
        this.f9826d = f2Var;
        this.f9824b = new Object();
    }
}
