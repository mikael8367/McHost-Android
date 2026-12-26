package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d3 f6418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d3 f6419b;

    public b3(d3 d3Var, d3 d3Var2) {
        this.f6418a = d3Var;
        this.f6419b = d3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b3.class == obj.getClass()) {
            b3 b3Var = (b3) obj;
            if (this.f6418a.equals(b3Var.f6418a) && this.f6419b.equals(b3Var.f6419b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6419b.hashCode() + (this.f6418a.hashCode() * 31);
    }

    public final String toString() {
        d3 d3Var = this.f6418a;
        String string = d3Var.toString();
        d3 d3Var2 = this.f6419b;
        String strConcat = d3Var.equals(d3Var2) ? "" : ", ".concat(d3Var2.toString());
        return s.f0.q(new StringBuilder(a4.a.c(string.length() + 1, 1, strConcat)), "[", string, strConcat, "]");
    }
}
