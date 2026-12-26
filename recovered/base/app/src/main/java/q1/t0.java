package q1;

import af.y1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends s1.d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0 f30218b = new t0("Undefined intrinsics block and it is required");

    @Override // q1.h0
    public final i0 c(j0 j0Var, List list, long j) {
        boolean zIsEmpty = list.isEmpty();
        wf.u uVar = wf.u.f35061a;
        if (zIsEmpty) {
            return j0Var.E(m2.a.j(j), m2.a.i(j), uVar, r0.f30214c);
        }
        if (list.size() == 1) {
            q0 q0VarB = ((g0) list.get(0)).B(j);
            return j0Var.E(cf.v.n(q0VarB.f30208a, j), cf.v.m(q0VarB.f30209b, j), uVar, new a1.h(q0VarB, 6));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((g0) list.get(i4)).B(j));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            q0 q0Var = (q0) arrayList.get(i10);
            iMax = Math.max(q0Var.f30208a, iMax);
            iMax2 = Math.max(q0Var.f30209b, iMax2);
        }
        return j0Var.E(cf.v.n(iMax, j), cf.v.m(iMax2, j), uVar, new y1(6, arrayList));
    }
}
