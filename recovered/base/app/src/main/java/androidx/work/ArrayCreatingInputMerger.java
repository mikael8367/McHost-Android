package androidx.work;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import r.b;
import r5.i;
import r5.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ArrayCreatingInputMerger extends n {
    @Override // r5.n
    public final i a(ArrayList arrayList) {
        Object newArray;
        b bVar = new b(1);
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Map mapUnmodifiableMap = Collections.unmodifiableMap(((i) obj).f31462a);
            m.e(mapUnmodifiableMap, "unmodifiableMap(values)");
            for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                Class<?> cls = value != null ? value.getClass() : String.class;
                Object obj2 = map.get(str);
                if (obj2 != null) {
                    Class<?> cls2 = obj2.getClass();
                    if (cls2.equals(cls)) {
                        m.d(value, "null cannot be cast to non-null type kotlin.Any");
                        int length = Array.getLength(obj2);
                        int length2 = Array.getLength(value);
                        Class<?> componentType = obj2.getClass().getComponentType();
                        m.c(componentType);
                        Object newArray2 = Array.newInstance(componentType, length + length2);
                        System.arraycopy(obj2, 0, newArray2, 0, length);
                        System.arraycopy(value, 0, newArray2, length, length2);
                        m.e(newArray2, "newArray");
                        value = newArray2;
                    } else {
                        if (!m.a(cls2.getComponentType(), cls)) {
                            throw new IllegalArgumentException();
                        }
                        int length3 = Array.getLength(obj2);
                        newArray = Array.newInstance(cls, length3 + 1);
                        System.arraycopy(obj2, 0, newArray, 0, length3);
                        Array.set(newArray, length3, value);
                        m.e(newArray, "newArray");
                        value = newArray;
                    }
                } else if (cls.isArray()) {
                    m.d(value, "null cannot be cast to non-null type kotlin.Any");
                } else {
                    newArray = Array.newInstance(cls, 1);
                    Array.set(newArray, 0, value);
                    m.e(newArray, "newArray");
                    value = newArray;
                }
                map.put(str, value);
            }
        }
        bVar.c(map);
        return bVar.a();
    }
}
