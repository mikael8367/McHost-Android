package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p5 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q5 f16058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q5 f16059b;

    public p5(q5 q5Var) {
        this.f16058a = q5Var;
        if (q5Var.e()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f16059b = (q5) q5Var.f(4);
    }

    public final q5 b() {
        q5 q5VarC = c();
        q5VarC.getClass();
        boolean zG = true;
        byte bByteValue = ((Byte) q5VarC.f(1)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                zG = false;
            } else {
                zG = h6.f15962c.a(q5VarC.getClass()).g(q5VarC);
                q5VarC.f(2);
            }
        }
        if (zG) {
            return q5VarC;
        }
        throw new bb.m("Message was missing required fields.  (Lite runtime could not determine which fields were missing).", 8);
    }

    public final q5 c() {
        if (!this.f16059b.e()) {
            return this.f16059b;
        }
        this.f16059b.j();
        return this.f16059b;
    }

    public final Object clone() {
        p5 p5Var = (p5) this.f16058a.f(5);
        p5Var.f16059b = c();
        return p5Var;
    }

    public final void d() {
        if (this.f16059b.e()) {
            return;
        }
        q5 q5Var = (q5) this.f16058a.f(4);
        h6.f15962c.a(q5Var.getClass()).e(q5Var, this.f16059b);
        this.f16059b = q5Var;
    }
}
