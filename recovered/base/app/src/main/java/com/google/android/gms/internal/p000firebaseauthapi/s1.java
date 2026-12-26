package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s1 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f16797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u1 f16798b;

    public s1(u1 u1Var) {
        this.f16797a = u1Var;
        if (u1Var.r()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f16798b = u1Var.p();
    }

    public static void c(u1 u1Var, u1 u1Var2) {
        k2 k2Var = k2.f16567c;
        k2Var.getClass();
        k2Var.a(u1Var.getClass()).h(u1Var, u1Var2);
    }

    public final void b(u1 u1Var) {
        u1 u1Var2 = this.f16797a;
        if (u1Var != null && !u1Var2.getClass().isInstance(u1Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (u1Var2.equals(u1Var)) {
            return;
        }
        if (!this.f16798b.r()) {
            g();
        }
        c(this.f16798b, u1Var);
    }

    public final /* synthetic */ Object clone() {
        s1 s1Var = (s1) this.f16797a.h(5);
        s1Var.f16798b = e();
        return s1Var;
    }

    public final u1 d() {
        u1 u1VarE = e();
        u1VarE.getClass();
        if (u1.n(u1VarE, true)) {
            return u1VarE;
        }
        throw new q2();
    }

    public final u1 e() {
        if (!this.f16798b.r()) {
            return this.f16798b;
        }
        u1 u1Var = this.f16798b;
        u1Var.getClass();
        k2 k2Var = k2.f16567c;
        k2Var.getClass();
        k2Var.a(u1Var.getClass()).a(u1Var);
        u1Var.q();
        return this.f16798b;
    }

    public final void f() {
        if (this.f16798b.r()) {
            return;
        }
        g();
    }

    public final void g() {
        u1 u1VarP = this.f16797a.p();
        c(u1VarP, this.f16798b);
        this.f16798b = u1VarP;
    }
}
