package n0;

import cf.rc;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements List, lg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28275a;

    public c(f fVar) {
        this.f28275a = fVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f28275a.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        f fVar = this.f28275a;
        return fVar.d(fVar.f28283c, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f28275a.f();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f28275a.g(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        f fVar = this.f28275a;
        fVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!fVar.g(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        rc.a(i4, this);
        return this.f28275a.f28281a[i4];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f28275a.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f28275a.j();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new e(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        f fVar = this.f28275a;
        int i4 = fVar.f28283c;
        if (i4 <= 0) {
            return -1;
        }
        int i10 = i4 - 1;
        Object[] objArr = fVar.f28281a;
        while (!m.a(obj, objArr[i10])) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
        }
        return i10;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new e(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f28275a.l(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        f fVar = this.f28275a;
        fVar.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i4 = fVar.f28283c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            fVar.l(it.next());
        }
        return i4 != fVar.f28283c;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        f fVar = this.f28275a;
        int i4 = fVar.f28283c;
        for (int i10 = i4 - 1; -1 < i10; i10--) {
            if (!collection.contains(fVar.f28281a[i10])) {
                fVar.m(i10);
            }
        }
        return i4 != fVar.f28283c;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        rc.a(i4, this);
        return this.f28275a.o(i4, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f28275a.f28283c;
    }

    @Override // java.util.List
    public final List subList(int i4, int i10) {
        rc.b(this, i4, i10);
        return new d(this, i4, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return l.b(this);
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        this.f28275a.a(i4, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new e(i4, this);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        rc.a(i4, this);
        return this.f28275a.m(i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return l.c(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        return this.f28275a.d(i4, collection);
    }
}
