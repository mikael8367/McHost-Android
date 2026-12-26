package wf;

import cf.th;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z extends a0 {
    public static Object m0(Object obj, Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        if (map instanceof y) {
            return ((y) map).b();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap n0(vf.g... gVarArr) {
        HashMap map = new HashMap(a0.j0(gVarArr.length));
        v0(map, gVarArr);
        return map;
    }

    public static LinkedHashMap o0(vf.g... gVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a0.j0(gVarArr.length));
        v0(linkedHashMap, gVarArr);
        return linkedHashMap;
    }

    public static Map p0(vf.g... gVarArr) {
        if (gVarArr.length <= 0) {
            return u.f35061a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a0.j0(gVarArr.length));
        v0(linkedHashMap, gVarArr);
        return linkedHashMap;
    }

    public static Map q0(Object obj, Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        LinkedHashMap linkedHashMapZ0 = z0(map);
        linkedHashMapZ0.remove(obj);
        return s0(linkedHashMapZ0);
    }

    public static LinkedHashMap r0(vf.g... gVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a0.j0(gVarArr.length));
        v0(linkedHashMap, gVarArr);
        return linkedHashMap;
    }

    public static final Map s0(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size != 0) {
            return size != 1 ? linkedHashMap : a0.l0(linkedHashMap);
        }
        return u.f35061a;
    }

    public static LinkedHashMap t0(Map map, Map map2) {
        kotlin.jvm.internal.m.f(map, "<this>");
        kotlin.jvm.internal.m.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map u0(Map map, vf.g gVar) {
        kotlin.jvm.internal.m.f(map, "<this>");
        if (map.isEmpty()) {
            return a0.k0(gVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(gVar.f34445a, gVar.f34446b);
        return linkedHashMap;
    }

    public static final void v0(HashMap map, vf.g[] gVarArr) {
        for (vf.g gVar : gVarArr) {
            map.put(gVar.f34445a, gVar.f34446b);
        }
    }

    public static List w0(Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        int size = map.size();
        t tVar = t.f35060a;
        if (size == 0) {
            return tVar;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return tVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return th.E(new vf.g(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new vf.g(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new vf.g(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    public static Map x0(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return u.f35061a;
        }
        if (size == 1) {
            return a0.k0((vf.g) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a0.j0(arrayList.size()));
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList.get(i4);
            i4++;
            vf.g gVar = (vf.g) obj;
            linkedHashMap.put(gVar.f34445a, gVar.f34446b);
        }
        return linkedHashMap;
    }

    public static Map y0(Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? z0(map) : a0.l0(map);
        }
        return u.f35061a;
    }

    public static LinkedHashMap z0(Map map) {
        kotlin.jvm.internal.m.f(map, "<this>");
        return new LinkedHashMap(map);
    }
}
