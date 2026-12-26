package cf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ei {
    public static int a(String a10, String b10) {
        kotlin.jvm.internal.m.f(a10, "a");
        kotlin.jvm.internal.m.f(b10, "b");
        List listG0 = sg.k.G0(a10, new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList(wf.n.T(listG0, 10));
        Iterator it = listG0.iterator();
        while (it.hasNext()) {
            Integer numA0 = sg.r.a0((String) it.next());
            arrayList.add(Integer.valueOf(numA0 != null ? numA0.intValue() : 0));
        }
        List listG1 = sg.k.G0(b10, new char[]{'.'}, 6);
        ArrayList arrayList2 = new ArrayList(wf.n.T(listG1, 10));
        Iterator it2 = listG1.iterator();
        while (it2.hasNext()) {
            Integer numA1 = sg.r.a0((String) it2.next());
            arrayList2.add(Integer.valueOf(numA1 != null ? numA1.intValue() : 0));
        }
        int iMax = Math.max(arrayList.size(), arrayList2.size());
        int i4 = 0;
        while (i4 < iMax) {
            int iG = kotlin.jvm.internal.m.g(((Number) ((i4 < 0 || i4 >= arrayList.size()) ? 0 : arrayList.get(i4))).intValue(), ((Number) ((i4 < 0 || i4 >= arrayList2.size()) ? 0 : arrayList2.get(i4))).intValue());
            if (iG != 0) {
                return iG;
            }
            i4++;
        }
        return 0;
    }
}
