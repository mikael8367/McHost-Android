package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f17885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d5 f17886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e5 f17887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17888d;

    public final void a(Object obj) {
        this.f17888d = true;
        d5 d5Var = this.f17886b;
        if (d5Var != null) {
            c5 c5Var = d5Var.f17974b;
            c5Var.getClass();
            if (obj == null) {
                obj = z4.C;
            }
            if (z4.f18171f.z(c5Var, null, obj)) {
                z4.c(c5Var);
                this.f17885a = null;
                this.f17886b = null;
                this.f17887c = null;
            }
        }
    }

    public final void finalize() {
        e5 e5Var;
        d5 d5Var = this.f17886b;
        if (d5Var != null) {
            c5 c5Var = d5Var.f17974b;
            if (!c5Var.isDone()) {
                if (z4.f18171f.z(c5Var, null, new i2(new v1("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f17885a)), 1)))) {
                    z4.c(c5Var);
                }
            }
        }
        if (this.f17888d || (e5Var = this.f17887c) == null) {
            return;
        }
        e5Var.i(null);
    }
}
