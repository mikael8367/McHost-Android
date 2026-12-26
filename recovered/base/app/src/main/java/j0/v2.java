package j0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2.l f24648a;

    public v2(m2.l lVar) {
        this.f24648a = lVar;
    }

    public final q1.i0 a(q1.j0 j0Var, ArrayList arrayList, long j) {
        char c10;
        int iD0;
        float f10;
        List list = (List) arrayList.get(0);
        List list2 = (List) arrayList.get(1);
        List list3 = (List) arrayList.get(2);
        List list4 = (List) arrayList.get(3);
        List list5 = (List) arrayList.get(4);
        long jA = m2.a.a(j, 0, 0, 0, 0, 10);
        float f11 = x2.f24710c;
        float f12 = x2.f24711d;
        int i4 = -j0Var.d0(f11 + f12);
        float f13 = x2.f24708a;
        long jG = cf.v.G(i4, jA, -j0Var.d0(2 * f13));
        q1.g0 g0Var = (q1.g0) wf.m.m0(list4);
        q1.q0 q0VarB = g0Var != null ? g0Var.B(jG) : null;
        float f14 = u6.f24628b;
        int i10 = q0VarB != null ? q0VarB.f30208a : 0;
        q1.g0 g0Var2 = (q1.g0) wf.m.m0(list5);
        q1.q0 q0VarB2 = g0Var2 != null ? g0Var2.B(cf.v.H(-i10, 0, 2, jG)) : null;
        int i11 = i10 + (q0VarB2 != null ? q0VarB2.f30208a : 0);
        q1.g0 g0Var3 = (q1.g0) wf.m.m0(list);
        q1.q0 q0VarB3 = g0Var3 != null ? g0Var3.B(cf.v.H(-i11, 0, 2, jG)) : null;
        int i12 = q0VarB3 != null ? q0VarB3.f30209b : 0;
        q1.g0 g0Var4 = (q1.g0) wf.m.m0(list3);
        q1.q0 q0VarB4 = g0Var4 != null ? g0Var4.B(cf.v.G(-i11, jG, -i12)) : null;
        int i13 = i12 + (q0VarB4 != null ? q0VarB4.f30209b : 0);
        boolean z2 = (q0VarB4 == null || q0VarB4.T(q1.c.f30167a) == q0VarB4.T(q1.c.f30168b)) ? false : true;
        q1.g0 g0Var5 = (q1.g0) wf.m.m0(list2);
        q1.q0 q0VarB5 = g0Var5 != null ? g0Var5.B(cf.v.G(-i11, jG, -i13)) : null;
        boolean z8 = q0VarB5 != null;
        boolean z10 = q0VarB4 != null;
        if ((z8 && z10) || z2) {
            c10 = 3;
        } else {
            c10 = (z8 || z10) ? (char) 2 : (char) 1;
        }
        boolean z11 = c10 == 3;
        float f15 = z11 ? x2.f24709b : f13;
        if (z11) {
            f13 = x2.f24709b;
        }
        float f16 = f13;
        x.u0 u0Var = new x.u0(f11, f15, f12, f16);
        if (m2.a.d(j)) {
            iD0 = m2.a.h(j);
        } else {
            m2.l lVar = this.f24648a;
            iD0 = j0Var.d0(u0Var.c(lVar) + u0Var.b(lVar)) + (q0VarB != null ? q0VarB.f30208a : 0) + Math.max(q0VarB3 != null ? q0VarB3.f30208a : 0, Math.max(q0VarB5 != null ? q0VarB5.f30208a : 0, q0VarB4 != null ? q0VarB4.f30208a : 0)) + (q0VarB2 != null ? q0VarB2.f30208a : 0);
        }
        int i14 = iD0;
        if (c10 == 1) {
            f10 = k0.p.f25331f;
        } else {
            f10 = c10 == 2 ? k0.p.j : k0.p.f25333h;
        }
        int iMax = Math.max(Math.max(m2.a.i(j), j0Var.d0(f10)), Math.max(q0VarB != null ? q0VarB.f30209b : 0, Math.max((q0VarB3 != null ? q0VarB3.f30209b : 0) + (q0VarB5 != null ? q0VarB5.f30209b : 0) + (q0VarB4 != null ? q0VarB4.f30209b : 0), q0VarB2 != null ? q0VarB2.f30209b : 0)) + j0Var.d0(f16 + f15));
        int iG = m2.a.g(j);
        int i15 = iMax > iG ? iG : iMax;
        return j0Var.E(i14, i15, wf.u.f35061a, new w2(j0Var, u0Var, this.f24648a, q0VarB, q0VarB2, z11, q0VarB3, q0VarB5, q0VarB4, i15, i14));
    }
}
