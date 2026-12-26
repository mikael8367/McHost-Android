package a4;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import wf.a0;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xc.c f170b;

    public c(LinkedHashMap linkedHashMap, boolean z2) {
        this.f169a = linkedHashMap;
        this.f170b = new xc.c(z2);
    }

    public final Map a() {
        vf.g gVar;
        Set<Map.Entry> setEntrySet = this.f169a.entrySet();
        int iJ0 = a0.j0(n.T(setEntrySet, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                m.e(bArrCopyOf, "copyOf(this, size)");
                gVar = new vf.g(key, bArrCopyOf);
            } else {
                gVar = new vf.g(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(gVar.f34445a, gVar.f34446b);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        m.e(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.f170b.f35910b).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(f key) {
        m.f(key, "key");
        Object obj = this.f169a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        m.e(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public final void d(f key) {
        m.f(key, "key");
        b();
        this.f169a.remove(key);
    }

    public final void e(f key, Object obj) {
        m.f(key, "key");
        f(key, obj);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zA;
        if (obj instanceof c) {
            LinkedHashMap linkedHashMap = ((c) obj).f169a;
            LinkedHashMap linkedHashMap2 = this.f169a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zA = m.a(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zA = true;
                                } else {
                                    zA = false;
                                }
                            } else {
                                zA = false;
                            }
                            if (!zA) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void f(f key, Object obj) {
        m.f(key, "key");
        b();
        if (obj == null) {
            d(key);
            return;
        }
        boolean z2 = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f169a;
        if (z2) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(wf.m.S0((Set) obj));
            m.e(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(key, setUnmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(key, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            m.e(bArrCopyOf, "copyOf(this, size)");
            linkedHashMap.put(key, bArrCopyOf);
        }
    }

    public final int hashCode() {
        Iterator it = this.f169a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return wf.m.s0(this.f169a.entrySet(), ",\n", "{\n", "\n}", b.f168a, 24);
    }

    public /* synthetic */ c(boolean z2) {
        this(new LinkedHashMap(), z2);
    }
}
