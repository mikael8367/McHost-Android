package n7;

import a7.d;
import android.util.SparseArray;
import java.util.HashMap;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f28410a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f28411b;

    static {
        HashMap map = new HashMap();
        f28411b = map;
        map.put(d.f270a, 0);
        map.put(d.f271b, 1);
        map.put(d.f272c, 2);
        for (d dVar : map.keySet()) {
            f28410a.append(((Integer) f28411b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f28411b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i4) {
        d dVar = (d) f28410a.get(i4);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException(c.e(i4, "Unknown Priority for value "));
    }
}
