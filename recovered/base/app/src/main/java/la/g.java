package la;

import af.x2;
import cf.nh;
import cf.th;
import com.google.android.gms.internal.play_billing.f0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends b implements List, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f26565b = new d(s.f26582e, 0);

    public static s i(Object[] objArr, int i4) {
        return i4 == 0 ? s.f26582e : new s(objArr, i4);
    }

    public static g j(Iterable iterable) {
        if (iterable instanceof Collection) {
            return k((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return s.f26582e;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            Object[] objArr = {next};
            x2.d(objArr, 1);
            return i(objArr, 1);
        }
        c cVar = new c(4);
        cVar.a(next);
        while (it.hasNext()) {
            cVar.a(it.next());
        }
        return cVar.c();
    }

    public static g k(Collection collection) {
        if (!(collection instanceof b)) {
            Object[] array = collection.toArray();
            x2.d(array, array.length);
            return i(array, array.length);
        }
        g gVarA = ((b) collection).a();
        if (!gVarA.g()) {
            return gVarA;
        }
        Object[] array2 = gVarA.toArray(b.f26557a);
        return i(array2, array2.length);
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // la.b
    public int b(Object[] objArr) {
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            objArr[i4] = get(i4);
        }
        return size;
    }

    @Override // la.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && nh.f(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i4 = 0; i4 < size; i4++) {
                        if (nh.f(get(i4), list.get(i4))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // la.b
    /* JADX INFO: renamed from: h */
    public final f0 iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i4 = 1;
        for (int i10 = 0; i10 < size; i10++) {
            i4 = ~(~(get(i10).hashCode() + (i4 * 31)));
        }
        return i4;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            if (obj.equals(get(i4))) {
                return i4;
            }
        }
        return -1;
    }

    @Override // la.b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final d listIterator(int i4) {
        th.n(i4, size());
        return isEmpty() ? f26565b : new d(this, i4);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public g m() {
        return size() <= 1 ? this : new e(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public g subList(int i4, int i10) {
        th.o(i4, i10, size());
        int i11 = i10 - i4;
        if (i11 == size()) {
            return this;
        }
        return i11 == 0 ? s.f26582e : new f(this, i4, i11);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // la.b
    public final g a() {
        return this;
    }
}
