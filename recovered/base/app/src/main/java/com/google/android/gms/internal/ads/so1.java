package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class so1 extends bp1 implements Map {
    public final Map M;

    public so1(Map map) {
        this.M = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.M.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.M.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = ((a81) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return bp1.w(this.M.entrySet(), w2.f14039e);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && yv0.j(obj, this);
    }

    @Override // java.util.Map
    public final /* synthetic */ Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.M.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return bp1.E(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.M;
        if (map.isEmpty()) {
            return true;
        }
        return map.size() == 1 && map.containsKey(null);
    }

    @Override // java.util.Map
    public final Set keySet() {
        return bp1.w(this.M.keySet(), w2.f14040f);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.M.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.M.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.M.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.M;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.M.values();
    }

    @Override // com.google.android.gms.internal.ads.bp1
    public final /* synthetic */ Object y() {
        return this.M;
    }
}
