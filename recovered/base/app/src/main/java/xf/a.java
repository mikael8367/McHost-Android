package xf;

import cf.j5;
import cf.jg;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.m;
import s1.q;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends wf.g implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f36014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f36017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f36018e;

    public a(Object[] backing, int i4, int i10, a aVar, b root) {
        m.f(backing, "backing");
        m.f(root, "root");
        this.f36014a = backing;
        this.f36015b = i4;
        this.f36016c = i10;
        this.f36017d = aVar;
        this.f36018e = root;
        ((AbstractList) this).modCount = ((AbstractList) root).modCount;
    }

    @Override // wf.g
    public final int a() {
        h();
        return this.f36016c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i();
        h();
        g(this.f36015b + this.f36016c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        m.f(elements, "elements");
        i();
        h();
        int size = elements.size();
        f(this.f36015b + this.f36016c, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        h();
        k(this.f36015b, this.f36016c);
    }

    @Override // wf.g
    public final Object d(int i4) {
        i();
        h();
        int i10 = this.f36016c;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        return j(this.f36015b + i4);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        h();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f36014a;
            int i4 = this.f36016c;
            if (i4 == list.size()) {
                for (int i10 = 0; i10 < i4; i10++) {
                    if (m.a(objArr[this.f36015b + i10], list.get(i10))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i4, Collection collection, int i10) {
        ((AbstractList) this).modCount++;
        b bVar = this.f36018e;
        a aVar = this.f36017d;
        if (aVar != null) {
            aVar.f(i4, collection, i10);
        } else {
            b bVar2 = b.f36019d;
            bVar.f(i4, collection, i10);
        }
        this.f36014a = bVar.f36020a;
        this.f36016c += i10;
    }

    public final void g(int i4, Object obj) {
        ((AbstractList) this).modCount++;
        b bVar = this.f36018e;
        a aVar = this.f36017d;
        if (aVar != null) {
            aVar.g(i4, obj);
        } else {
            b bVar2 = b.f36019d;
            bVar.g(i4, obj);
        }
        this.f36014a = bVar.f36020a;
        this.f36016c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        h();
        int i10 = this.f36016c;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        return this.f36014a[this.f36015b + i4];
    }

    public final void h() {
        if (((AbstractList) this.f36018e).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        h();
        Object[] objArr = this.f36014a;
        int i4 = this.f36016c;
        int iHashCode = 1;
        for (int i10 = 0; i10 < i4; i10++) {
            Object obj = objArr[this.f36015b + i10];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i() {
        if (this.f36018e.f36022c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        h();
        for (int i4 = 0; i4 < this.f36016c; i4++) {
            if (m.a(this.f36014a[this.f36015b + i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        h();
        return this.f36016c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object j(int i4) {
        Object objJ;
        ((AbstractList) this).modCount++;
        a aVar = this.f36017d;
        if (aVar != null) {
            objJ = aVar.j(i4);
        } else {
            b bVar = b.f36019d;
            objJ = this.f36018e.j(i4);
        }
        this.f36016c--;
        return objJ;
    }

    public final void k(int i4, int i10) {
        if (i10 > 0) {
            ((AbstractList) this).modCount++;
        }
        a aVar = this.f36017d;
        if (aVar != null) {
            aVar.k(i4, i10);
        } else {
            b bVar = b.f36019d;
            this.f36018e.k(i4, i10);
        }
        this.f36016c -= i10;
    }

    public final int l(int i4, int i10, Collection collection, boolean z2) {
        int iL;
        a aVar = this.f36017d;
        if (aVar != null) {
            iL = aVar.l(i4, i10, collection, z2);
        } else {
            b bVar = b.f36019d;
            iL = this.f36018e.l(i4, i10, collection, z2);
        }
        if (iL > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f36016c -= iL;
        return iL;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        h();
        for (int i4 = this.f36016c - 1; i4 >= 0; i4--) {
            if (m.a(this.f36014a[this.f36015b + i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        i();
        h();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            d(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        m.f(elements, "elements");
        i();
        h();
        return l(this.f36015b, this.f36016c, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        m.f(elements, "elements");
        i();
        h();
        return l(this.f36015b, this.f36016c, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        i();
        h();
        int i10 = this.f36016c;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        Object[] objArr = this.f36014a;
        int i11 = this.f36015b;
        Object obj2 = objArr[i11 + i4];
        objArr[i11 + i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i10) {
        jg.g(i4, i10, this.f36016c);
        return new a(this.f36014a, this.f36015b + i4, i10 - i4, this, this.f36018e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        m.f(array, "array");
        h();
        int length = array.length;
        int i4 = this.f36016c;
        int i10 = this.f36015b;
        if (length < i4) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f36014a, i10, i4 + i10, array.getClass());
            m.e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        l.y(0, i10, i4 + i10, this.f36014a, array);
        int i11 = this.f36016c;
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        h();
        return j5.c(this.f36014a, this.f36015b, this.f36016c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        h();
        int i10 = this.f36016c;
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        return new q(this, i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        i();
        h();
        int i10 = this.f36016c;
        if (i4 >= 0 && i4 <= i10) {
            g(this.f36015b + i4, obj);
            return;
        }
        throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection elements) {
        m.f(elements, "elements");
        i();
        h();
        int i10 = this.f36016c;
        if (i4 >= 0 && i4 <= i10) {
            int size = elements.size();
            f(this.f36015b + i4, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        h();
        Object[] objArr = this.f36014a;
        int i4 = this.f36016c;
        int i10 = this.f36015b;
        return l.D(objArr, i10, i4 + i10);
    }
}
