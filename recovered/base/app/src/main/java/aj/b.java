package aj;

import bb.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.logging.Logger;
import r4.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f991n = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zb.d f999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1000i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f1002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c0 f1003m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f992a = new EnumMap(hj.e.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f993b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f994c = new HashMap();
    public boolean j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1001k = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f995d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f996e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f997f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f998g = new ArrayList();

    public b(c0 c0Var) {
        HashMap map = new HashMap();
        this.f1002l = map;
        new HashMap();
        this.f1000i = false;
        map.put(SortedMap.class, new xi.d(SortedMap.class, hj.i.f23497g, TreeMap.class));
        map.put(SortedSet.class, new xi.d(SortedSet.class, hj.i.f23495e, TreeSet.class));
        this.f1003m = c0Var;
    }

    public final Object a(hj.d dVar) {
        boolean zContains;
        c cVar;
        HashMap map = this.f995d;
        if (map.containsKey(dVar)) {
            return map.get(dVar);
        }
        HashSet hashSet = this.f996e;
        if (hashSet.contains(dVar)) {
            throw new d(null, null, "found unconstructable recursive node", dVar.f23478b, null);
        }
        hashSet.add(dVar);
        if (dVar.f23477a.f23510b || !dVar.f23485i || Object.class.equals(dVar.f23480d) || dVar.f23477a.equals(hj.i.f23502m)) {
            hj.i iVar = dVar.f23477a;
            Class cls = dVar.f23480d;
            iVar.getClass();
            Set set = (Set) hj.i.f23508s.get(iVar);
            zContains = set != null ? set.contains(cls) : false;
        } else {
            zContains = true;
        }
        if (zContains) {
            cVar = (c) this.f992a.get(dVar.a());
        } else {
            hj.i iVar2 = dVar.f23477a;
            HashMap map2 = this.f993b;
            c cVar2 = (c) map2.get(iVar2);
            if (cVar2 == null) {
                HashMap map3 = this.f994c;
                Iterator it = map3.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        cVar = (c) map2.get(null);
                        break;
                    }
                    String str = (String) it.next();
                    if (iVar2.f23509a.startsWith(str)) {
                        cVar = (c) map3.get(str);
                        break;
                    }
                }
            } else {
                cVar = cVar2;
            }
        }
        Object objB = map.containsKey(dVar) ? map.get(dVar) : cVar.b(dVar);
        Class cls2 = dVar.f23480d;
        HashMap map4 = this.f1002l;
        if (map4.containsKey(cls2)) {
            ((xi.d) map4.get(cls2)).getClass();
        }
        map.put(dVar, objB);
        hashSet.remove(dVar);
        if (dVar.f23481e) {
            cVar.a(dVar, objB);
        }
        return objB;
    }

    public final void b() {
        ArrayList arrayList = this.f997f;
        int i4 = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                oj.b bVar = (oj.b) obj;
                oj.b bVar2 = (oj.b) bVar.f28844b;
                ((Map) bVar.f28843a).put(bVar2.f28843a, bVar2.f28844b);
            }
            arrayList.clear();
        }
        ArrayList arrayList2 = this.f998g;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            oj.b bVar3 = (oj.b) obj2;
            ((Set) bVar3.f28843a).add(bVar3.f28844b);
        }
        arrayList2.clear();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public final Object c(Class cls, hj.d dVar) {
        Object objNewInstance;
        HashMap map = this.f1002l;
        try {
            Class<?> cls2 = dVar.f23480d;
            if (map.containsKey(cls2)) {
                xi.d dVar2 = (xi.d) map.get(cls2);
                Class cls3 = dVar2.f36263b;
                if (cls3 != null) {
                    try {
                        Constructor declaredConstructor = cls3.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        objNewInstance = declaredConstructor.newInstance(null);
                    } catch (Exception e10) {
                        ((Logger) xi.d.f36261d.f30337b).log(fj.a.WARNING.f21786a, e10.getLocalizedMessage());
                        dVar2.f36263b = null;
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        return objNewInstance;
                    }
                } else {
                    objNewInstance = null;
                    if (objNewInstance != null) {
                        return objNewInstance;
                    }
                }
            }
            if (!cls.isAssignableFrom(cls2) || Modifier.isAbstract(cls2.getModifiers())) {
                return f991n;
            }
            Constructor<?> declaredConstructor2 = cls2.getDeclaredConstructor(null);
            declaredConstructor2.setAccessible(true);
            return declaredConstructor2.newInstance(null);
        } catch (Exception e11) {
            throw new m(1, e11);
        }
    }
}
