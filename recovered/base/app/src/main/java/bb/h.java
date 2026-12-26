package bb;

import android.util.Log;
import androidx.room.z0;
import cf.ii;
import cf.th;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements c {
    public static final f D = new f(0);
    public final zb.d C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f2247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f2248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f2249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f2250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f2251f;

    public h(ArrayList arrayList, ArrayList arrayList2, zb.d dVar) {
        cb.l lVar = cb.l.f3122a;
        this.f2246a = new HashMap();
        this.f2247b = new HashMap();
        this.f2248c = new HashMap();
        this.f2249d = new HashSet();
        this.f2251f = new AtomicReference();
        n nVar = new n();
        this.f2250e = nVar;
        this.C = dVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(b.c(nVar, n.class, yb.c.class, yb.b.class));
        int i4 = 0;
        arrayList3.add(b.c(this, h.class, new Class[0]));
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            b bVar = (b) obj;
            if (bVar != null) {
                arrayList3.add(bVar);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList.get(i11);
            i11++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((bc.b) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.C.j(componentRegistrar));
                        it.remove();
                    }
                } catch (o e10) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                for (Object obj3 : ((b) it2.next()).f2234b.toArray()) {
                    if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f2249d.contains(obj3.toString())) {
                            it2.remove();
                            break;
                        }
                        this.f2249d.add(obj3.toString());
                    }
                }
            }
            if (this.f2246a.isEmpty()) {
                th.s(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f2246a.keySet());
                arrayList6.addAll(arrayList3);
                th.s(arrayList6);
            }
            int size3 = arrayList3.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj4 = arrayList3.get(i12);
                i12++;
                b bVar2 = (b) obj4;
                this.f2246a.put(bVar2, new p(new g(i4, this, bVar2)));
            }
            arrayList5.addAll(j(arrayList3));
            arrayList5.addAll(k());
            i();
        }
        int size4 = arrayList5.size();
        while (i4 < size4) {
            Object obj5 = arrayList5.get(i4);
            i4++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) this.f2251f.get();
        if (bool != null) {
            f(this.f2246a, bool.booleanValue());
        }
    }

    @Override // bb.c
    public final synchronized bc.b b(u uVar) {
        q qVar = (q) this.f2248c.get(uVar);
        if (qVar != null) {
            return qVar;
        }
        return D;
    }

    public final void f(HashMap map, boolean z2) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            b bVar = (b) entry.getKey();
            bc.b bVar2 = (bc.b) entry.getValue();
            int i4 = bVar.f2236d;
            if (i4 == 1 || (i4 == 2 && z2)) {
                bVar2.get();
            }
        }
        n nVar = this.f2250e;
        synchronized (nVar) {
            try {
                arrayDeque = nVar.f2263b;
                if (arrayDeque != null) {
                    nVar.f2263b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw f0.l(it);
            }
        }
    }

    @Override // bb.c
    public final synchronized bc.b g(u uVar) {
        ii.e(uVar, "Null interface requested.");
        return (bc.b) this.f2247b.get(uVar);
    }

    @Override // bb.c
    public final s h(u uVar) {
        bc.b bVarG = g(uVar);
        if (bVarG == null) {
            return new s(s.f2273c, s.f2274d);
        }
        return bVarG instanceof s ? (s) bVarG : new s(null, bVarG);
    }

    public final void i() {
        HashMap map = this.f2247b;
        HashMap map2 = this.f2248c;
        for (b bVar : this.f2246a.keySet()) {
            for (k kVar : bVar.f2235c) {
                boolean z2 = kVar.f2258b == 2;
                u uVar = kVar.f2257a;
                if (z2 && !map2.containsKey(uVar)) {
                    Set set = Collections.EMPTY_SET;
                    q qVar = new q();
                    qVar.f2269b = null;
                    qVar.f2268a = Collections.newSetFromMap(new ConcurrentHashMap());
                    qVar.f2268a.addAll(set);
                    map2.put(uVar, qVar);
                } else if (map.containsKey(uVar)) {
                    continue;
                } else {
                    int i4 = kVar.f2258b;
                    if (i4 == 1) {
                        throw new l("Unsatisfied dependency for component " + bVar + ": " + uVar, 0);
                    }
                    if (i4 != 2) {
                        map.put(uVar, new s(s.f2273c, s.f2274d));
                    }
                }
            }
        }
    }

    public final ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            b bVar = (b) obj;
            if (bVar.f2237e == 0) {
                bc.b bVar2 = (bc.b) this.f2246a.get(bVar);
                for (u uVar : bVar.f2234b) {
                    HashMap map = this.f2247b;
                    if (map.containsKey(uVar)) {
                        arrayList2.add(new z0(3, (s) ((bc.b) map.get(uVar)), bVar2));
                    } else {
                        map.put(uVar, bVar2);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList k() {
        HashMap map = this.f2248c;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : this.f2246a.entrySet()) {
            b bVar = (b) entry.getKey();
            if (bVar.f2237e != 0) {
                bc.b bVar2 = (bc.b) entry.getValue();
                for (u uVar : bVar.f2234b) {
                    if (!map2.containsKey(uVar)) {
                        map2.put(uVar, new HashSet());
                    }
                    ((Set) map2.get(uVar)).add(bVar2);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                q qVar = (q) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new z0(4, qVar, (bc.b) it.next()));
                }
            } else {
                u uVar2 = (u) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                q qVar2 = new q();
                qVar2.f2269b = null;
                qVar2.f2268a = Collections.newSetFromMap(new ConcurrentHashMap());
                qVar2.f2268a.addAll(set);
                map.put(uVar2, qVar2);
            }
        }
        return arrayList;
    }
}
