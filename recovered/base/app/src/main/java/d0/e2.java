package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e2 implements q1.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f19020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g2.b0 f19022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f19023d;

    public e2(w1 w1Var, int i4, g2.b0 b0Var, a0 a0Var) {
        this.f19020a = w1Var;
        this.f19021b = i4;
        this.f19022c = b0Var;
        this.f19023d = a0Var;
    }

    @Override // q1.t
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        q1.q0 q0VarB = g0Var.B(m2.a.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(q0VarB.f30209b, m2.a.g(j));
        return j0Var.E(q0VarB.f30208a, iMin, wf.u.f35061a, new u0(j0Var, this, q0VarB, iMin, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return kotlin.jvm.internal.m.a(this.f19020a, e2Var.f19020a) && this.f19021b == e2Var.f19021b && this.f19022c.equals(e2Var.f19022c) && this.f19023d.equals(e2Var.f19023d);
    }

    public final int hashCode() {
        return this.f19023d.hashCode() + ((this.f19022c.hashCode() + com.google.android.recaptcha.internal.a.u(this.f19021b, this.f19020a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f19020a + ", cursorOffset=" + this.f19021b + ", transformedText=" + this.f19022c + ", textLayoutResultProvider=" + this.f19023d + ')';
    }
}
