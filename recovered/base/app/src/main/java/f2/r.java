package f2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21560a;

    public r(q... qVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (qVarArr.length > 0) {
            q qVar = qVarArr[0];
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(l.c.m(com.google.android.recaptcha.internal.a.o("'", str, "' must be unique. Actual [ ["), wf.m.s0(list, null, null, null, null, 63), ']').toString());
            }
            wf.r.Y(list, arrayList);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.f21560a = arrayList2;
        if (arrayList2.size() <= 0) {
            return;
        }
        arrayList2.get(0).getClass();
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return kotlin.jvm.internal.m.a(this.f21560a, ((r) obj).f21560a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21560a.hashCode();
    }
}
