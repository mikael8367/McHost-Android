package com.google.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z3 extends AbstractMap {
    public static final /* synthetic */ int D = 0;
    public volatile b4 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f18687b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f18688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.c1 f18690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f18691f;

    public z3(int i4) {
        this.f18686a = i4;
        Map map = Collections.EMPTY_MAP;
        this.f18688c = map;
        this.f18691f = map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i4;
        int i10;
        int i11;
        int iCompareTo;
        int size = this.f18687b.size();
        int i12 = size - 1;
        if (i12 < 0) {
            i4 = 0;
            while (i4 <= i12) {
                i11 = (i4 + i12) / 2;
                iCompareTo = comparable.compareTo(((e4) this.f18687b.get(i11)).f18452a);
                if (iCompareTo < 0) {
                    i12 = i11 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i11;
                    }
                    i4 = i11 + 1;
                }
            }
            i10 = i4 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((e4) this.f18687b.get(i12)).f18452a);
            if (iCompareTo2 > 0) {
                i10 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i12;
                }
                i4 = 0;
                while (i4 <= i12) {
                    i11 = (i4 + i12) / 2;
                    iCompareTo = comparable.compareTo(((e4) this.f18687b.get(i11)).f18452a);
                    if (iCompareTo < 0) {
                        i12 = i11 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i11;
                        }
                        i4 = i11 + 1;
                    }
                }
                i10 = i4 + 1;
            }
        }
        return -i10;
    }

    public final void c() {
        if (this.f18689d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        c();
        if (!this.f18687b.isEmpty()) {
            this.f18687b.clear();
        }
        if (this.f18688c.isEmpty()) {
            return;
        }
        this.f18688c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f18688c.containsKey(comparable);
    }

    public final Map.Entry d(int i4) {
        return (Map.Entry) this.f18687b.get(i4);
    }

    public final Iterable e() {
        return this.f18688c.isEmpty() ? z4.f18693c : this.f18688c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f18690e == null) {
            this.f18690e = new androidx.datastore.preferences.protobuf.c1(this, 6);
        }
        return this.f18690e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return super.equals(obj);
        }
        z3 z3Var = (z3) obj;
        int size = size();
        if (size == z3Var.size()) {
            int size2 = this.f18687b.size();
            if (size2 != z3Var.f18687b.size()) {
                return ((AbstractSet) entrySet()).equals(z3Var.entrySet());
            }
            for (int i4 = 0; i4 < size2; i4++) {
                if (d(i4).equals(z3Var.d(i4))) {
                }
            }
            if (size2 != size) {
                return this.f18688c.equals(z3Var.f18688c);
            }
            return true;
        }
        return false;
    }

    public final SortedMap f() {
        c();
        if (this.f18688c.isEmpty() && !(this.f18688c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f18688c = treeMap;
            this.f18691f = treeMap.descendingMap();
        }
        return (SortedMap) this.f18688c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        c();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((e4) this.f18687b.get(iA)).setValue(obj);
        }
        c();
        boolean zIsEmpty = this.f18687b.isEmpty();
        int i4 = this.f18686a;
        if (zIsEmpty && !(this.f18687b instanceof ArrayList)) {
            this.f18687b = new ArrayList(i4);
        }
        int i10 = -(iA + 1);
        if (i10 >= i4) {
            return f().put(comparable, obj);
        }
        if (this.f18687b.size() == i4) {
            e4 e4Var = (e4) this.f18687b.remove(i4 - 1);
            f().put(e4Var.f18452a, e4Var.f18453b);
        }
        this.f18687b.add(i10, new e4(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((e4) this.f18687b.get(iA)).f18453b : this.f18688c.get(comparable);
    }

    public final Object h(int i4) {
        c();
        Object obj = ((e4) this.f18687b.remove(i4)).f18453b;
        if (!this.f18688c.isEmpty()) {
            Iterator it = f().entrySet().iterator();
            List list = this.f18687b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new e4(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f18687b.size();
        int iHashCode = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iHashCode += ((e4) this.f18687b.get(i4)).hashCode();
        }
        return this.f18688c.size() > 0 ? this.f18688c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        c();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.f18688c.isEmpty()) {
            return null;
        }
        return this.f18688c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f18688c.size() + this.f18687b.size();
    }
}
