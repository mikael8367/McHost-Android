package x;

import j0.p3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0.g f35236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35237b;

    public p(x0.g gVar, boolean z2) {
        this.f35236a = gVar;
        this.f35237b = z2;
    }

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        int iJ;
        int i4;
        q1.q0 q0VarB;
        boolean zIsEmpty = list.isEmpty();
        wf.u uVar = wf.u.f35061a;
        if (zIsEmpty) {
            return j0Var.E(m2.a.j(j), m2.a.i(j), uVar, l.f35214c);
        }
        long jA = this.f35237b ? j : m2.a.a(j, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            q1.g0 g0Var = (q1.g0) list.get(0);
            Object objF = g0Var.F();
            k kVar = objF instanceof k ? (k) objF : null;
            if (kVar != null ? kVar.K : false) {
                iJ = m2.a.j(j);
                i4 = m2.a.i(j);
                q0VarB = g0Var.B(kj.d.j(m2.a.j(j), m2.a.i(j)));
            } else {
                q0VarB = g0Var.B(jA);
                iJ = Math.max(m2.a.j(j), q0VarB.f30208a);
                i4 = Math.max(m2.a.i(j), q0VarB.f30209b);
            }
            int i10 = i4;
            int i11 = iJ;
            return j0Var.E(i11, i10, uVar, new o(q0VarB, g0Var, j0Var, i11, i10, this));
        }
        q1.q0[] q0VarArr = new q1.q0[list.size()];
        kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
        a0Var.f26120a = m2.a.j(j);
        kotlin.jvm.internal.a0 a0Var2 = new kotlin.jvm.internal.a0();
        a0Var2.f26120a = m2.a.i(j);
        int size = list.size();
        boolean z2 = false;
        for (int i12 = 0; i12 < size; i12++) {
            q1.g0 g0Var2 = (q1.g0) list.get(i12);
            Object objF2 = g0Var2.F();
            k kVar2 = objF2 instanceof k ? (k) objF2 : null;
            if (kVar2 != null ? kVar2.K : false) {
                z2 = true;
            } else {
                q1.q0 q0VarB2 = g0Var2.B(jA);
                q0VarArr[i12] = q0VarB2;
                a0Var.f26120a = Math.max(a0Var.f26120a, q0VarB2.f30208a);
                a0Var2.f26120a = Math.max(a0Var2.f26120a, q0VarB2.f30209b);
            }
        }
        if (z2) {
            int i13 = a0Var.f26120a;
            int i14 = i13 != Integer.MAX_VALUE ? i13 : 0;
            int i15 = a0Var2.f26120a;
            long jA2 = cf.v.a(i14, i13, i15 != Integer.MAX_VALUE ? i15 : 0, i15);
            int size2 = list.size();
            for (int i16 = 0; i16 < size2; i16++) {
                q1.g0 g0Var3 = (q1.g0) list.get(i16);
                Object objF3 = g0Var3.F();
                k kVar3 = objF3 instanceof k ? (k) objF3 : null;
                if (kVar3 != null ? kVar3.K : false) {
                    q0VarArr[i16] = g0Var3.B(jA2);
                }
            }
        }
        return j0Var.E(a0Var.f26120a, a0Var2.f26120a, uVar, new p3(q0VarArr, list, j0Var, a0Var, a0Var2, this, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.m.a(this.f35236a, pVar.f35236a) && this.f35237b == pVar.f35237b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35237b) + (this.f35236a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb2.append(this.f35236a);
        sb2.append(", propagateMinConstraints=");
        return l.c.o(sb2, this.f35237b, ')');
    }
}
