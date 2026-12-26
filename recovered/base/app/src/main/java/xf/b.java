package xf;

import cf.j5;
import cf.jg;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.m;
import s1.q;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends wf.g implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f36019d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f36020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36022c;

    static {
        b bVar = new b(0);
        bVar.f36022c = true;
        f36019d = bVar;
    }

    public b(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f36020a = new Object[i4];
    }

    @Override // wf.g
    public final int a() {
        return this.f36021b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h();
        int i4 = this.f36021b;
        ((AbstractList) this).modCount++;
        i(i4, 1);
        this.f36020a[i4] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        m.f(elements, "elements");
        h();
        int size = elements.size();
        f(this.f36021b, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        k(0, this.f36021b);
    }

    @Override // wf.g
    public final Object d(int i4) {
        h();
        int i10 = this.f36021b;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        return j(i4);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f36020a;
            int i4 = this.f36021b;
            if (i4 == list.size()) {
                for (int i10 = 0; i10 < i4; i10++) {
                    if (m.a(objArr[i10], list.get(i10))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i4, Collection collection, int i10) {
        ((AbstractList) this).modCount++;
        i(i4, i10);
        Iterator it = collection.iterator();
        for (int i11 = 0; i11 < i10; i11++) {
            this.f36020a[i4 + i11] = it.next();
        }
    }

    public final void g(int i4, Object obj) {
        ((AbstractList) this).modCount++;
        i(i4, 1);
        this.f36020a[i4] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int i10 = this.f36021b;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        return this.f36020a[i4];
    }

    public final void h() {
        if (this.f36022c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f36020a;
        int i4 = this.f36021b;
        int iHashCode = 1;
        for (int i10 = 0; i10 < i4; i10++) {
            Object obj = objArr[i10];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i4, int i10) {
        int i11 = this.f36021b + i10;
        if (i11 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f36020a;
        if (i11 > objArr.length) {
            int length = objArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - 2147483639 > 0) {
                i12 = i11 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i12);
            m.e(objArrCopyOf, "copyOf(...)");
            this.f36020a = objArrCopyOf;
        }
        Object[] objArr2 = this.f36020a;
        l.y(i4 + i10, i4, this.f36021b, objArr2, objArr2);
        this.f36021b += i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i4 = 0; i4 < this.f36021b; i4++) {
            if (m.a(this.f36020a[i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f36021b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object j(int i4) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f36020a;
        Object obj = objArr[i4];
        l.y(i4, i4 + 1, this.f36021b, objArr, objArr);
        Object[] objArr2 = this.f36020a;
        int i10 = this.f36021b - 1;
        m.f(objArr2, "<this>");
        objArr2[i10] = null;
        this.f36021b--;
        return obj;
    }

    public final void k(int i4, int i10) {
        if (i10 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f36020a;
        l.y(i4, i4 + i10, this.f36021b, objArr, objArr);
        Object[] objArr2 = this.f36020a;
        int i11 = this.f36021b;
        j5.B(objArr2, i11 - i10, i11);
        this.f36021b -= i10;
    }

    public final int l(int i4, int i10, Collection collection, boolean z2) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = i4 + i11;
            if (collection.contains(this.f36020a[i13]) == z2) {
                Object[] objArr = this.f36020a;
                i11++;
                objArr[i12 + i4] = objArr[i13];
                i12++;
            } else {
                i11++;
            }
        }
        int i14 = i10 - i12;
        Object[] objArr2 = this.f36020a;
        l.y(i4 + i12, i10 + i4, this.f36021b, objArr2, objArr2);
        Object[] objArr3 = this.f36020a;
        int i15 = this.f36021b;
        j5.B(objArr3, i15 - i14, i15);
        if (i14 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f36021b -= i14;
        return i14;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i4 = this.f36021b - 1; i4 >= 0; i4--) {
            if (m.a(this.f36020a[i4], obj)) {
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
        h();
        return l(0, this.f36021b, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        m.f(elements, "elements");
        h();
        return l(0, this.f36021b, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        h();
        int i10 = this.f36021b;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        Object[] objArr = this.f36020a;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i10) {
        jg.g(i4, i10, this.f36021b);
        return new a(this.f36020a, i4, i10 - i4, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        m.f(array, "array");
        int length = array.length;
        int i4 = this.f36021b;
        if (length < i4) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f36020a, 0, i4, array.getClass());
            m.e(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        l.y(0, 0, i4, this.f36020a, array);
        int i10 = this.f36021b;
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return j5.c(this.f36020a, 0, this.f36021b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        int i10 = this.f36021b;
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        return new q(this, i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection elements) {
        m.f(elements, "elements");
        h();
        int i10 = this.f36021b;
        if (i4 >= 0 && i4 <= i10) {
            int size = elements.size();
            f(i4, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        h();
        int i10 = this.f36021b;
        if (i4 >= 0 && i4 <= i10) {
            ((AbstractList) this).modCount++;
            i(i4, 1);
            this.f36020a[i4] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return l.D(this.f36020a, 0, this.f36021b);
    }
}
