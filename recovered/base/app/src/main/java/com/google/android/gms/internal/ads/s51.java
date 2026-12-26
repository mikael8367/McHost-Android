package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class s51 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient q51 f12662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient b61 f12663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Map f12664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n71 f12665d;

    public s51(n71 n71Var, Map map) {
        Objects.requireNonNull(n71Var);
        this.f12665d = n71Var;
        this.f12664c = map;
    }

    public final AbstractMap.SimpleImmutableEntry a(Map.Entry entry) {
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        n71 n71Var = this.f12665d;
        n71Var.getClass();
        List list = (List) collection;
        return new AbstractMap.SimpleImmutableEntry(key, list instanceof RandomAccess ? new w51(n71Var, key, list, null) : new a61(n71Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Map map = this.f12664c;
        n71 n71Var = this.f12665d;
        if (map == n71Var.f10797d) {
            n71Var.e();
            return;
        }
        r51 r51Var = new r51(this);
        while (r51Var.hasNext()) {
            r51Var.next();
            r51Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f12664c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        q51 q51Var = this.f12662a;
        if (q51Var != null) {
            return q51Var;
        }
        q51 q51Var2 = new q51(this);
        this.f12662a = q51Var2;
        return q51Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f12664c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f12664c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        n71 n71Var = this.f12665d;
        n71Var.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new w51(n71Var, obj, list, null) : new a61(n71Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f12664c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set y51Var;
        n71 n71Var = this.f12665d;
        Set set = n71Var.f6812a;
        if (set != null) {
            return set;
        }
        Map map = n71Var.f10797d;
        if (map instanceof NavigableMap) {
            y51Var = new v51(n71Var, (NavigableMap) map);
        } else {
            y51Var = map instanceof SortedMap ? new y51(n71Var, (SortedMap) map) : new t51(n71Var, map);
        }
        n71Var.f6812a = y51Var;
        return y51Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f12664c.remove(obj);
        if (collection == null) {
            return null;
        }
        n71 n71Var = this.f12665d;
        List list = (List) n71Var.f10799f.mo48zza();
        list.addAll(collection);
        n71Var.f10798e -= collection.size();
        collection.clear();
        return list;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f12664c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f12664c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        b61 b61Var = this.f12663b;
        if (b61Var != null) {
            return b61Var;
        }
        b61 b61Var2 = new b61(this);
        this.f12663b = b61Var2;
        return b61Var2;
    }
}
