package f0;

import af.y1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 implements q1.h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f21305a = new f1();

    @Override // q1.h0
    public final q1.i0 c(q1.j0 j0Var, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        Integer numValueOf = 0;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((q1.g0) list.get(i4)).B(j));
        }
        int size2 = arrayList.size();
        Integer numValueOf2 = numValueOf;
        for (int i10 = 0; i10 < size2; i10++) {
            numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((q1.q0) arrayList.get(i10)).f30208a));
        }
        int iIntValue = numValueOf2.intValue();
        int size3 = arrayList.size();
        for (int i11 = 0; i11 < size3; i11++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((q1.q0) arrayList.get(i11)).f30209b));
        }
        return j0Var.E(iIntValue, numValueOf.intValue(), wf.u.f35061a, new y1(3, arrayList));
    }
}
