package androidx.room;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f1618a;

    public void a(c5.a migration) {
        kotlin.jvm.internal.m.f(migration, "migration");
        int i4 = migration.f2967a;
        int i10 = migration.f2968b;
        LinkedHashMap linkedHashMap = this.f1618a;
        Integer numValueOf = Integer.valueOf(i4);
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(i10))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i10)) + " with " + migration);
        }
        treeMap2.put(Integer.valueOf(i10), migration);
    }

    public Object b(sh.n0 n0Var, sh.n0 n0Var2) {
        Map map = (Map) this.f1618a.get(n0Var);
        if (map == null) {
            return null;
        }
        return map.get(n0Var2);
    }

    public void c(sh.n0 n0Var, sh.n0 n0Var2, sh.n0 n0Var3) {
        LinkedHashMap linkedHashMap = this.f1618a;
        Map linkedHashMap2 = (Map) linkedHashMap.get(n0Var);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(n0Var, linkedHashMap2);
        } else {
            linkedHashMap2.get(n0Var2);
        }
        linkedHashMap2.put(n0Var2, n0Var3);
    }
}
