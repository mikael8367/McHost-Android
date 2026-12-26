package androidx.work;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import r.b;
import r5.i;
import r5.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends n {
    @Override // r5.n
    public final i a(ArrayList arrayList) {
        b bVar = new b(1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Map mapUnmodifiableMap = Collections.unmodifiableMap(((i) obj).f31462a);
            m.e(mapUnmodifiableMap, "unmodifiableMap(values)");
            linkedHashMap.putAll(mapUnmodifiableMap);
        }
        bVar.c(linkedHashMap);
        return bVar.a();
    }
}
