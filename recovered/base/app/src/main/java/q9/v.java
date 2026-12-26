package q9;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends o {
    public static final v C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient i f30447f;

    static {
        f fVar = i.f30407b;
        C = new v(t.f30439e, r.f30435b);
    }

    public v(i iVar, Comparator comparator) {
        super(comparator);
        this.f30447f = iVar;
    }

    @Override // q9.e
    public final int a(Object[] objArr) {
        return this.f30447f.a(objArr);
    }

    @Override // q9.e
    public final int b() {
        return this.f30447f.b();
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iM = m(obj, true);
        i iVar = this.f30447f;
        if (iM == iVar.size()) {
            return null;
        }
        return iVar.get(iM);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.f30447f, obj, this.f30428d) >= 0) {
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
        if (collection instanceof q) {
            collection = ((q) collection).zza();
        }
        Comparator comparator = this.f30428d;
        if (!a.i(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        f fVarListIterator = this.f30447f.listIterator(0);
        Iterator it = collection.iterator();
        if (fVarListIterator.hasNext()) {
            Object next = it.next();
            Object next2 = fVarListIterator.next();
            while (true) {
                try {
                    int iCompare = comparator.compare(next2, next);
                    if (iCompare >= 0) {
                        if (iCompare != 0) {
                            break;
                        }
                        if (!it.hasNext()) {
                            return true;
                        }
                        next = it.next();
                    } else {
                        if (!fVarListIterator.hasNext()) {
                            break;
                        }
                        next2 = fVarListIterator.next();
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    @Override // q9.e
    public final int d() {
        return this.f30447f.d();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.f30447f.g().listIterator(0);
    }

    @Override // q9.e
    public final z e() {
        return this.f30447f.listIterator(0);
    }

    @Override // q9.k, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            i iVar = this.f30447f;
            if (iVar.size() == set.size()) {
                if (isEmpty()) {
                    return true;
                }
                Comparator comparator = this.f30428d;
                if (!a.i(comparator, set)) {
                    return containsAll(set);
                }
                Iterator it = set.iterator();
                try {
                    f fVarListIterator = iVar.listIterator(0);
                    while (fVarListIterator.hasNext()) {
                        Object next = fVarListIterator.next();
                        Object next2 = it.next();
                        if (next2 == null || comparator.compare(next, next2) != 0) {
                        }
                    }
                    return true;
                } catch (ClassCastException | NoSuchElementException unused) {
                }
            }
        }
        return false;
    }

    @Override // q9.e
    public final Object[] f() {
        return this.f30447f.f();
    }

    @Override // q9.o, java.util.SortedSet
    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f30447f.get(0);
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iL = l(obj, true) - 1;
        if (iL == -1) {
            return null;
        }
        return this.f30447f.get(iL);
    }

    @Override // q9.k
    public final i g() {
        return this.f30447f;
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iM = m(obj, false);
        i iVar = this.f30447f;
        if (iM == iVar.size()) {
            return null;
        }
        return iVar.get(iM);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return this.f30447f.listIterator(0);
    }

    public final int l(Object obj, boolean z2) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f30447f, obj, this.f30428d);
        if (iBinarySearch >= 0) {
            return z2 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    @Override // q9.o, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        i iVar = this.f30447f;
        return iVar.get(iVar.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iL = l(obj, false) - 1;
        if (iL == -1) {
            return null;
        }
        return this.f30447f.get(iL);
    }

    public final int m(Object obj, boolean z2) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.f30447f, obj, this.f30428d);
        if (iBinarySearch >= 0) {
            return z2 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    public final v n(int i4, int i10) {
        i iVar = this.f30447f;
        if (i4 == 0) {
            if (i10 == iVar.size()) {
                return this;
            }
            i4 = 0;
        }
        Comparator comparator = this.f30428d;
        return i4 < i10 ? new v(iVar.subList(i4, i10), comparator) : o.k(comparator);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f30447f.size();
    }
}
