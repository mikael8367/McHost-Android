package z3;

import cf.n5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.m;
import vf.r;
import wf.a0;
import wf.n;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ y3.e f36894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ a4.c f36895b;

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        i iVar = new i(3, (ag.c) obj3);
        iVar.f36894a = (y3.e) obj;
        iVar.f36895b = (a4.c) obj2;
        return iVar.invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        y3.e eVar = this.f36894a;
        a4.c cVar = this.f36895b;
        Set setKeySet = cVar.a().keySet();
        ArrayList arrayList = new ArrayList(n.T(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((a4.f) it.next()).f176a);
        }
        Map<String, ?> all = eVar.f36481a.getAll();
        m.e(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            Set set = eVar.f36482b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(a0.j0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = wf.m.S0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        a4.c cVar2 = new a4.c(z.z0(cVar.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String name = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                m.f(name, "name");
                cVar2.f(new a4.f(name), value2);
            } else if (value2 instanceof Float) {
                m.f(name, "name");
                cVar2.f(new a4.f(name), value2);
            } else if (value2 instanceof Integer) {
                m.f(name, "name");
                cVar2.f(new a4.f(name), value2);
            } else if (value2 instanceof Long) {
                cVar2.f(n5.v(name), value2);
            } else if (value2 instanceof String) {
                cVar2.f(n5.w(name), value2);
            } else if (value2 instanceof Set) {
                cVar2.f(n5.x(name), (Set) value2);
            }
        }
        return new a4.c(z.z0(cVar2.a()), true);
    }
}
