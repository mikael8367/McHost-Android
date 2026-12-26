package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements q1.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f19227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g2.b0 f19229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f19230d;

    public v0(w1 w1Var, int i4, g2.b0 b0Var, a0 a0Var) {
        this.f19227a = w1Var;
        this.f19228b = i4;
        this.f19229c = b0Var;
        this.f19230d = a0Var;
    }

    @Override // q1.t
    public final q1.i0 e(q1.j0 j0Var, q1.g0 g0Var, long j) {
        long j10;
        if (g0Var.r(m2.a.g(j)) < m2.a.h(j)) {
            j10 = j;
        } else {
            j10 = j;
            j = m2.a.a(j10, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        q1.q0 q0VarB = g0Var.B(j);
        int iMin = Math.min(q0VarB.f30208a, m2.a.h(j10));
        return j0Var.E(iMin, q0VarB.f30209b, wf.u.f35061a, new u0(j0Var, this, q0VarB, iMin, 0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return kotlin.jvm.internal.m.a(this.f19227a, v0Var.f19227a) && this.f19228b == v0Var.f19228b && this.f19229c.equals(v0Var.f19229c) && this.f19230d.equals(v0Var.f19230d);
    }

    public final int hashCode() {
        return this.f19230d.hashCode() + ((this.f19229c.hashCode() + com.google.android.recaptcha.internal.a.u(this.f19228b, this.f19227a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f19227a + ", cursorOffset=" + this.f19228b + ", transformedText=" + this.f19229c + ", textLayoutResultProvider=" + this.f19230d + ')';
    }
}
