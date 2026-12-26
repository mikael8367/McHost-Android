package wf;

import cf.ii;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 extends ii {
    public static int j0(int i4) {
        if (i4 < 0) {
            return i4;
        }
        if (i4 < 3) {
            return i4 + 1;
        }
        if (i4 < 1073741824) {
            return (int) ((i4 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map k0(vf.g pair) {
        kotlin.jvm.internal.m.f(pair, "pair");
        Map mapSingletonMap = Collections.singletonMap(pair.f34445a, pair.f34446b);
        kotlin.jvm.internal.m.e(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static final Map l0(Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        kotlin.jvm.internal.m.e(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
