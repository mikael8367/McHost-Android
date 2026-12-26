package androidx.datastore.preferences.protobuf;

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
public final class z0 extends AbstractMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f1412f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f1413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f1414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c1 f1416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f1417e;

    public static z0 g() {
        z0 z0Var = new z0();
        z0Var.f1413a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        z0Var.f1414b = map;
        z0Var.f1417e = map;
        return z0Var;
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
        int size = this.f1413a.size();
        int i12 = size - 1;
        if (i12 < 0) {
            i4 = 0;
            while (i4 <= i12) {
                i11 = (i4 + i12) / 2;
                iCompareTo = comparable.compareTo(((a1) this.f1413a.get(i11)).f1257a);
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
            int iCompareTo2 = comparable.compareTo(((a1) this.f1413a.get(i12)).f1257a);
            if (iCompareTo2 > 0) {
                i10 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i12;
                }
                i4 = 0;
                while (i4 <= i12) {
                    i11 = (i4 + i12) / 2;
                    iCompareTo = comparable.compareTo(((a1) this.f1413a.get(i11)).f1257a);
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
        if (this.f1415c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        c();
        if (!this.f1413a.isEmpty()) {
            this.f1413a.clear();
        }
        if (this.f1414b.isEmpty()) {
            return;
        }
        this.f1414b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f1414b.containsKey(comparable);
    }

    public final Map.Entry d(int i4) {
        return (Map.Entry) this.f1413a.get(i4);
    }

    public final Set e() {
        return this.f1414b.isEmpty() ? Collections.EMPTY_SET : this.f1414b.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f1416d == null) {
            this.f1416d = new c1(this, 0);
        }
        return this.f1416d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return super.equals(obj);
        }
        z0 z0Var = (z0) obj;
        int size = size();
        if (size == z0Var.size()) {
            int size2 = this.f1413a.size();
            if (size2 != z0Var.f1413a.size()) {
                return ((AbstractSet) entrySet()).equals(z0Var.entrySet());
            }
            for (int i4 = 0; i4 < size2; i4++) {
                if (d(i4).equals(z0Var.d(i4))) {
                }
            }
            if (size2 != size) {
                return this.f1414b.equals(z0Var.f1414b);
            }
            return true;
        }
        return false;
    }

    public final SortedMap f() {
        c();
        if (this.f1414b.isEmpty() && !(this.f1414b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f1414b = treeMap;
            this.f1417e = treeMap.descendingMap();
        }
        return (SortedMap) this.f1414b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((a1) this.f1413a.get(iA)).f1258b : this.f1414b.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        c();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((a1) this.f1413a.get(iA)).setValue(obj);
        }
        c();
        if (this.f1413a.isEmpty() && !(this.f1413a instanceof ArrayList)) {
            this.f1413a = new ArrayList(16);
        }
        int i4 = -(iA + 1);
        if (i4 >= 16) {
            return f().put(comparable, obj);
        }
        if (this.f1413a.size() == 16) {
            a1 a1Var = (a1) this.f1413a.remove(15);
            f().put(a1Var.f1257a, a1Var.f1258b);
        }
        this.f1413a.add(i4, new a1(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f1413a.size();
        int iHashCode = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iHashCode += ((a1) this.f1413a.get(i4)).hashCode();
        }
        return this.f1414b.size() > 0 ? this.f1414b.hashCode() + iHashCode : iHashCode;
    }

    public final Object i(int i4) {
        c();
        Object obj = ((a1) this.f1413a.remove(i4)).f1258b;
        if (!this.f1414b.isEmpty()) {
            Iterator it = f().entrySet().iterator();
            List list = this.f1413a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new a1(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        c();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return i(iA);
        }
        if (this.f1414b.isEmpty()) {
            return null;
        }
        return this.f1414b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f1414b.size() + this.f1413a.size();
    }
}
