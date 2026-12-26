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
public final class d implements List, lg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28278c;

    public d(List list, int i4, int i10) {
        this.f28276a = list;
        this.f28277b = i4;
        this.f28278c = i10;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i4 = this.f28278c;
        this.f28278c = i4 + 1;
        this.f28276a.add(i4, obj);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        this.f28276a.addAll(i4 + this.f28277b, collection);
        this.f28278c = collection.size() + this.f28278c;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i4 = this.f28278c - 1;
        int i10 = this.f28277b;
        if (i10 <= i4) {
            while (true) {
                this.f28276a.remove(i4);
                if (i4 == i10) {
                    break;
                } else {
                    i4--;
                }
            }
        }
        this.f28278c = i10;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i4 = this.f28278c;
        for (int i10 = this.f28277b; i10 < i4; i10++) {
            if (m.a(this.f28276a.get(i10), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i4) {
        rc.a(i4, this);
        return this.f28276a.get(i4 + this.f28277b);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i4 = this.f28278c;
        int i10 = this.f28277b;
        for (int i11 = i10; i11 < i4; i11++) {
            if (m.a(this.f28276a.get(i11), obj)) {
                return i11 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f28278c == this.f28277b;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new e(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i4 = this.f28278c - 1;
        int i10 = this.f28277b;
        if (i10 > i4) {
            return -1;
        }
        while (!m.a(this.f28276a.get(i4), obj)) {
            if (i4 == i10) {
                return -1;
            }
            i4--;
        }
        return i4 - i10;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new e(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i4 = this.f28278c;
        for (int i10 = this.f28277b; i10 < i4; i10++) {
            ?? r7 = this.f28276a;
            if (m.a(r7.get(i10), obj)) {
                r7.remove(i10);
                this.f28278c--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i4 = this.f28278c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i4 != this.f28278c;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i4 = this.f28278c;
        int i10 = i4 - 1;
        int i11 = this.f28277b;
        if (i11 <= i10) {
            while (true) {
                ?? r7 = this.f28276a;
                if (!collection.contains(r7.get(i10))) {
                    r7.remove(i10);
                    this.f28278c--;
                }
                if (i10 == i11) {
                    break;
                }
                i10--;
            }
        }
        return i4 != this.f28278c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        rc.a(i4, this);
        return this.f28276a.set(i4 + this.f28277b, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f28278c - this.f28277b;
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

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i4, Object obj) {
        this.f28276a.add(i4 + this.f28277b, obj);
        this.f28278c++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new e(i4, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return l.c(this, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f28276a.addAll(this.f28278c, collection);
        this.f28278c = collection.size() + this.f28278c;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i4) {
        rc.a(i4, this);
        Object objRemove = this.f28276a.remove(i4 + this.f28277b);
        this.f28278c--;
        return objRemove;
    }
}
