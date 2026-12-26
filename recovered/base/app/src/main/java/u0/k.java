package u0;

import bf.x0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f33221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f33222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f33223c;

    /* JADX WARN: Multi-variable type inference failed */
    public k(Map map, kg.c cVar) {
        this.f33221a = (kotlin.jvm.internal.n) cVar;
        this.f33222b = map != null ? z.z0(map) : new LinkedHashMap();
        this.f33223c = new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // u0.j
    public final boolean a(Object obj) {
        return ((Boolean) this.f33221a.invoke(obj)).booleanValue();
    }

    @Override // u0.j
    public final Object b(String str) {
        LinkedHashMap linkedHashMap = this.f33222b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    @Override // u0.j
    public final i c(String str, kg.a aVar) {
        if (sg.k.s0(str)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        LinkedHashMap linkedHashMap = this.f33223c;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(aVar);
        return new x0(this, str, aVar);
    }

    public final Map d() {
        LinkedHashMap linkedHashMapZ0 = z.z0(this.f33222b);
        for (Map.Entry entry : this.f33223c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objInvoke = ((kg.a) list.get(0)).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!a(objInvoke)) {
                        throw new IllegalStateException("item can't be saved");
                    }
                    Object[] objArr = {objInvoke};
                    linkedHashMapZ0.put(str, objArr.length == 0 ? new ArrayList() : new ArrayList(new wf.j(objArr, true)));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i4 = 0; i4 < size; i4++) {
                    Object objInvoke2 = ((kg.a) list.get(i4)).invoke();
                    if (objInvoke2 != null && !a(objInvoke2)) {
                        throw new IllegalStateException("item can't be saved");
                    }
                    arrayList.add(objInvoke2);
                }
                linkedHashMapZ0.put(str, arrayList);
            }
        }
        return linkedHashMapZ0;
    }
}
