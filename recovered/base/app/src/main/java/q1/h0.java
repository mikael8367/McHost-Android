package q1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface h0 {
    default int a(o oVar, List list, int i4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = 2;
            arrayList.add(new k((g0) list.get(i10), i11, i11, 0));
        }
        return c(new q(oVar, oVar.getLayoutDirection()), arrayList, cf.v.b(i4, 0, 13)).getHeight();
    }

    default int b(o oVar, List list, int i4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = 1;
            arrayList.add(new k((g0) list.get(i10), i11, i11, 0));
        }
        return c(new q(oVar, oVar.getLayoutDirection()), arrayList, cf.v.b(0, i4, 7)).getWidth();
    }

    i0 c(j0 j0Var, List list, long j);

    default int d(o oVar, List list, int i4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new k((g0) list.get(i10), 2, 1, 0));
        }
        return c(new q(oVar, oVar.getLayoutDirection()), arrayList, cf.v.b(0, i4, 7)).getWidth();
    }

    default int e(o oVar, List list, int i4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new k((g0) list.get(i10), 1, 2, 0));
        }
        return c(new q(oVar, oVar.getLayoutDirection()), arrayList, cf.v.b(i4, 0, 13)).getHeight();
    }
}
