package la;

import com.google.android.gms.internal.play_billing.f0;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends k {
    public static final z D;
    public final transient g C;

    static {
        d dVar = g.f26565b;
        D = new z(s.f26582e, q.f26581a);
    }

    public z(g gVar, Comparator comparator) {
        super(comparator);
        this.C = gVar;
    }

    @Override // la.i, la.b
    public final g a() {
        return this.C;
    }

    @Override // la.b
    public final int b(Object[] objArr) {
        return this.C.b(objArr);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iP = p(obj, true);
        g gVar = this.C;
        if (iP == gVar.size()) {
            return null;
        }
        return gVar.get(iP);
    }

    @Override // la.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.C, obj, this.f26573d) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof p) {
            collection = ((p) collection).c();
        }
        Comparator comparator = this.f26573d;
        if (!s5.r.m(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        f0 it = iterator();
        Iterator it2 = collection.iterator();
        d dVar = (d) it;
        if (!dVar.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = dVar.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!dVar.hasNext()) {
                        return false;
                    }
                    next2 = dVar.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // la.b
    public final Object[] d() {
        return this.C.d();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.C.m().listIterator(0);
    }

    @Override // la.b
    public final int e() {
        return this.C.e();
    }

    @Override // la.i, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.C.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.f26573d;
        if (!s5.r.m(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            f0 it2 = iterator();
            do {
                d dVar = (d) it2;
                if (!dVar.hasNext()) {
                    return true;
                }
                next = dVar.next();
                next2 = it.next();
                if (next2 == null) {
                    return false;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // la.b
    public final int f() {
        return this.C.f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.C.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iO = o(obj, true) - 1;
        if (iO == -1) {
            return null;
        }
        return this.C.get(iO);
    }

    @Override // la.b
    public final boolean g() {
        return this.C.g();
    }

    @Override // la.b
    /* JADX INFO: renamed from: h */
    public final f0 iterator() {
        return this.C.listIterator(0);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iP = p(obj, false);
        g gVar = this.C;
        if (iP == gVar.size()) {
            return null;
        }
        return gVar.get(iP);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        g gVar = this.C;
        return gVar.get(gVar.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iO = o(obj, false) - 1;
        if (iO == -1) {
            return null;
        }
        return this.C.get(iO);
    }

    public final z n(int i4, int i10) {
        g gVar = this.C;
        if (i4 == 0 && i10 == gVar.size()) {
            return this;
        }
        Comparator comparator = this.f26573d;
        return i4 < i10 ? new z(gVar.subList(i4, i10), comparator) : k.l(comparator);
    }

    public final int o(Object obj, boolean z2) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.C, obj, this.f26573d);
        if (iBinarySearch >= 0) {
            return z2 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    public final int p(Object obj, boolean z2) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.C, obj, this.f26573d);
        if (iBinarySearch >= 0) {
            return z2 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.C.size();
    }
}
