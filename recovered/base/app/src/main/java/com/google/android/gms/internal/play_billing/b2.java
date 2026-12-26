package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b2 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f17893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c2 f17894b;

    public b2(c2 c2Var) {
        this.f17893a = c2Var;
        if (c2Var.h()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f17894b = (c2) c2Var.j(4);
    }

    public final c2 b() {
        c2 c2VarC = c();
        c2VarC.getClass();
        if (c2.i(c2VarC, true)) {
            return c2VarC;
        }
        throw new j3();
    }

    public final c2 c() {
        if (!this.f17894b.h()) {
            return this.f17894b;
        }
        this.f17894b.p();
        return this.f17894b;
    }

    public final Object clone() {
        b2 b2Var = (b2) this.f17893a.j(5);
        b2Var.f17894b = c();
        return b2Var;
    }

    public final void d() {
        if (this.f17894b.h()) {
            return;
        }
        e();
    }

    public final void e() {
        c2 c2Var = (c2) this.f17893a.j(4);
        z2.f18164c.a(c2Var.getClass()).zzg(c2Var, this.f17894b);
        this.f17894b = c2Var;
    }
}
