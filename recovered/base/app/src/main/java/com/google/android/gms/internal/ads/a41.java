package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a01 f6139a;

    public a41(xy0 xy0Var, a01 a01Var) {
        this.f6139a = a01Var;
    }

    public final z31 a(int i4) {
        return new z31(i4, this.f6139a);
    }

    public final void b(int i4) {
        ((d01) this.f6139a).a(i4 - 1, -1L, null, null);
    }

    public final void c(int i4, String str) {
        ((d01) this.f6139a).a(i4 - 1, -1L, null, str);
    }

    public final void d(int i4, Throwable th2) {
        ((d01) this.f6139a).a(i4 - 1, -1L, th2, null);
    }

    public final void e(int i4, ga1 ga1Var) {
        z31 z31VarA = a(i4);
        z31VarA.a();
        ga1Var.a(new ka1(0, ga1Var, new ps0(this, z31VarA)), da1.f7227a);
    }

    public final void f(int i4, Runnable runnable) {
        z31 z31VarA = a(i4);
        try {
            z31VarA.a();
            runnable.run();
            z31VarA.c();
        } catch (Throwable th2) {
            try {
                z31VarA.b(th2);
                throw th2;
            } catch (Throwable th3) {
                z31VarA.c();
                throw th3;
            }
        }
    }
}
