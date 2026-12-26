package wf;

import cf.jg;
import cf.th;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f35055d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f35057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35058c;

    public k() {
        this.f35057b = f35055d;
    }

    @Override // wf.g
    public final int a() {
        return this.f35058c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int length;
        int i10 = this.f35058c;
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        if (i4 == i10) {
            addLast(obj);
            return;
        }
        if (i4 == 0) {
            addFirst(obj);
            return;
        }
        l();
        f(this.f35058c + 1);
        int iK = k(this.f35056a + i4);
        int i11 = this.f35058c;
        if (i4 < ((i11 + 1) >> 1)) {
            if (iK == 0) {
                Object[] objArr = this.f35057b;
                kotlin.jvm.internal.m.f(objArr, "<this>");
                iK = objArr.length;
            }
            int i12 = iK - 1;
            int i13 = this.f35056a;
            if (i13 == 0) {
                Object[] objArr2 = this.f35057b;
                kotlin.jvm.internal.m.f(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i13 - 1;
            }
            int i14 = this.f35056a;
            if (i12 >= i14) {
                Object[] objArr3 = this.f35057b;
                objArr3[length] = objArr3[i14];
                l.y(i14, i14 + 1, i12 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f35057b;
                l.y(i14 - 1, i14, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f35057b;
                objArr5[objArr5.length - 1] = objArr5[0];
                l.y(0, 1, i12 + 1, objArr5, objArr5);
            }
            this.f35057b[i12] = obj;
            this.f35056a = length;
        } else {
            int iK2 = k(i11 + this.f35056a);
            if (iK < iK2) {
                Object[] objArr6 = this.f35057b;
                l.y(iK + 1, iK, iK2, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f35057b;
                l.y(1, 0, iK2, objArr7, objArr7);
                Object[] objArr8 = this.f35057b;
                objArr8[0] = objArr8[objArr8.length - 1];
                l.y(iK + 1, iK, objArr8.length - 1, objArr8, objArr8);
            }
            this.f35057b[iK] = obj;
        }
        this.f35058c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        int i10 = this.f35058c;
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        if (elements.isEmpty()) {
            return false;
        }
        if (i4 == this.f35058c) {
            return addAll(elements);
        }
        l();
        f(elements.size() + this.f35058c);
        int iK = k(this.f35058c + this.f35056a);
        int iK2 = k(this.f35056a + i4);
        int size = elements.size();
        if (i4 >= ((this.f35058c + 1) >> 1)) {
            int i11 = iK2 + size;
            if (iK2 < iK) {
                int i12 = size + iK;
                Object[] objArr = this.f35057b;
                if (i12 <= objArr.length) {
                    l.y(i11, iK2, iK, objArr, objArr);
                } else if (i11 >= objArr.length) {
                    l.y(i11 - objArr.length, iK2, iK, objArr, objArr);
                } else {
                    int length = iK - (i12 - objArr.length);
                    l.y(0, length, iK, objArr, objArr);
                    Object[] objArr2 = this.f35057b;
                    l.y(i11, iK2, length, objArr2, objArr2);
                }
            } else {
                Object[] objArr3 = this.f35057b;
                l.y(size, 0, iK, objArr3, objArr3);
                Object[] objArr4 = this.f35057b;
                if (i11 >= objArr4.length) {
                    l.y(i11 - objArr4.length, iK2, objArr4.length, objArr4, objArr4);
                } else {
                    l.y(0, objArr4.length - size, objArr4.length, objArr4, objArr4);
                    Object[] objArr5 = this.f35057b;
                    l.y(i11, iK2, objArr5.length - size, objArr5, objArr5);
                }
            }
            e(iK2, elements);
            return true;
        }
        int i13 = this.f35056a;
        int length2 = i13 - size;
        if (iK2 < i13) {
            Object[] objArr6 = this.f35057b;
            l.y(length2, i13, objArr6.length, objArr6, objArr6);
            if (size >= iK2) {
                Object[] objArr7 = this.f35057b;
                l.y(objArr7.length - size, 0, iK2, objArr7, objArr7);
            } else {
                Object[] objArr8 = this.f35057b;
                l.y(objArr8.length - size, 0, size, objArr8, objArr8);
                Object[] objArr9 = this.f35057b;
                l.y(0, size, iK2, objArr9, objArr9);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f35057b;
            l.y(length2, i13, iK2, objArr10, objArr10);
        } else {
            Object[] objArr11 = this.f35057b;
            length2 += objArr11.length;
            int i14 = iK2 - i13;
            int length3 = objArr11.length - length2;
            if (length3 >= i14) {
                l.y(length2, i13, iK2, objArr11, objArr11);
            } else {
                l.y(length2, i13, i13 + length3, objArr11, objArr11);
                Object[] objArr12 = this.f35057b;
                l.y(0, this.f35056a + length3, iK2, objArr12, objArr12);
            }
        }
        this.f35056a = length2;
        e(i(iK2 - size), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        l();
        f(this.f35058c + 1);
        int length = this.f35056a;
        if (length == 0) {
            Object[] objArr = this.f35057b;
            kotlin.jvm.internal.m.f(objArr, "<this>");
            length = objArr.length;
        }
        int i4 = length - 1;
        this.f35056a = i4;
        this.f35057b[i4] = obj;
        this.f35058c++;
    }

    public final void addLast(Object obj) {
        l();
        f(a() + 1);
        this.f35057b[k(a() + this.f35056a)] = obj;
        this.f35058c = a() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            l();
            j(this.f35056a, k(a() + this.f35056a));
        }
        this.f35056a = 0;
        this.f35058c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // wf.g
    public final Object d(int i4) {
        int i10 = this.f35058c;
        if (i4 < 0 || i4 >= i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, i10, ", size: "));
        }
        if (i4 == th.B(this)) {
            return removeLast();
        }
        if (i4 == 0) {
            return removeFirst();
        }
        l();
        int iK = k(this.f35056a + i4);
        Object[] objArr = this.f35057b;
        Object obj = objArr[iK];
        if (i4 < (this.f35058c >> 1)) {
            int i11 = this.f35056a;
            if (iK >= i11) {
                l.y(i11 + 1, i11, iK, objArr, objArr);
            } else {
                l.y(1, 0, iK, objArr, objArr);
                Object[] objArr2 = this.f35057b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i12 = this.f35056a;
                l.y(i12 + 1, i12, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f35057b;
            int i13 = this.f35056a;
            objArr3[i13] = null;
            this.f35056a = g(i13);
        } else {
            int iK2 = k(th.B(this) + this.f35056a);
            if (iK <= iK2) {
                Object[] objArr4 = this.f35057b;
                l.y(iK, iK + 1, iK2 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f35057b;
                l.y(iK, iK + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f35057b;
                objArr6[objArr6.length - 1] = objArr6[0];
                l.y(0, 1, iK2 + 1, objArr6, objArr6);
            }
            this.f35057b[iK2] = null;
        }
        this.f35058c--;
        return obj;
    }

    public final void e(int i4, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f35057b.length;
        while (i4 < length && it.hasNext()) {
            this.f35057b[i4] = it.next();
            i4++;
        }
        int i10 = this.f35056a;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.f35057b[i11] = it.next();
        }
        this.f35058c = collection.size() + this.f35058c;
    }

    public final void f(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f35057b;
        if (i4 <= objArr.length) {
            return;
        }
        if (objArr == f35055d) {
            if (i4 < 10) {
                i4 = 10;
            }
            this.f35057b = new Object[i4];
            return;
        }
        int length = objArr.length;
        int i10 = length + (length >> 1);
        if (i10 - i4 < 0) {
            i10 = i4;
        }
        if (i10 - 2147483639 > 0) {
            i10 = i4 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i10];
        l.y(0, this.f35056a, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f35057b;
        int length2 = objArr3.length;
        int i11 = this.f35056a;
        l.y(length2 - i11, 0, i11, objArr3, objArr2);
        this.f35056a = 0;
        this.f35057b = objArr2;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f35057b[this.f35056a];
    }

    public final int g(int i4) {
        Object[] objArr = this.f35057b;
        kotlin.jvm.internal.m.f(objArr, "<this>");
        if (i4 == objArr.length - 1) {
            return 0;
        }
        return i4 + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int iA = a();
        if (i4 < 0 || i4 >= iA) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, iA, ", size: "));
        }
        return this.f35057b[k(this.f35056a + i4)];
    }

    public final Object h() {
        if (isEmpty()) {
            return null;
        }
        return this.f35057b[k(th.B(this) + this.f35056a)];
    }

    public final int i(int i4) {
        return i4 < 0 ? i4 + this.f35057b.length : i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i4;
        int iK = k(a() + this.f35056a);
        int length = this.f35056a;
        if (length < iK) {
            while (length < iK) {
                if (kotlin.jvm.internal.m.a(obj, this.f35057b[length])) {
                    i4 = this.f35056a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f35056a) < iK) {
            return -1;
        }
        int length2 = this.f35057b.length;
        while (length < length2) {
            if (kotlin.jvm.internal.m.a(obj, this.f35057b[length])) {
                i4 = this.f35056a;
            } else {
                length++;
            }
        }
        for (int i10 = 0; i10 < iK; i10++) {
            if (kotlin.jvm.internal.m.a(obj, this.f35057b[i10])) {
                length = i10 + this.f35057b.length;
                i4 = this.f35056a;
            }
        }
        return -1;
        return length - i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final void j(int i4, int i10) {
        if (i4 < i10) {
            l.E(i4, i10, null, this.f35057b);
            return;
        }
        Object[] objArr = this.f35057b;
        l.E(i4, objArr.length, null, objArr);
        l.E(0, i10, null, this.f35057b);
    }

    public final int k(int i4) {
        Object[] objArr = this.f35057b;
        return i4 >= objArr.length ? i4 - objArr.length : i4;
    }

    public final void l() {
        ((AbstractList) this).modCount++;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f35057b[k(th.B(this) + this.f35056a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i4;
        int iK = k(this.f35058c + this.f35056a);
        int i10 = this.f35056a;
        if (i10 < iK) {
            length = iK - 1;
            if (i10 <= length) {
                while (!kotlin.jvm.internal.m.a(obj, this.f35057b[length])) {
                    if (length != i10) {
                        length--;
                    }
                }
                i4 = this.f35056a;
                return length - i4;
            }
            return -1;
        }
        if (!isEmpty() && this.f35056a >= iK) {
            for (int i11 = iK - 1; -1 < i11; i11--) {
                if (kotlin.jvm.internal.m.a(obj, this.f35057b[i11])) {
                    length = i11 + this.f35057b.length;
                    i4 = this.f35056a;
                    return length - i4;
                }
            }
            Object[] objArr = this.f35057b;
            kotlin.jvm.internal.m.f(objArr, "<this>");
            length = objArr.length - 1;
            int i12 = this.f35056a;
            if (i12 <= length) {
                while (!kotlin.jvm.internal.m.a(obj, this.f35057b[length])) {
                    if (length != i12) {
                        length--;
                    }
                }
                i4 = this.f35056a;
                return length - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        d(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int iK;
        kotlin.jvm.internal.m.f(elements, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f35057b.length != 0) {
            int iK2 = k(a() + this.f35056a);
            int i4 = this.f35056a;
            if (i4 < iK2) {
                iK = i4;
                while (i4 < iK2) {
                    Object obj = this.f35057b[i4];
                    if (elements.contains(obj)) {
                        z2 = true;
                    } else {
                        this.f35057b[iK] = obj;
                        iK++;
                    }
                    i4++;
                }
                l.E(iK, iK2, null, this.f35057b);
            } else {
                int length = this.f35057b.length;
                boolean z8 = false;
                int i10 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f35057b;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (elements.contains(obj2)) {
                        z8 = true;
                    } else {
                        this.f35057b[i10] = obj2;
                        i10++;
                    }
                    i4++;
                }
                iK = k(i10);
                for (int i11 = 0; i11 < iK2; i11++) {
                    Object[] objArr2 = this.f35057b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        z8 = true;
                    } else {
                        this.f35057b[iK] = obj3;
                        iK = g(iK);
                    }
                }
                z2 = z8;
            }
            if (z2) {
                l();
                this.f35058c = i(iK - this.f35056a);
            }
        }
        return z2;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        l();
        Object[] objArr = this.f35057b;
        int i4 = this.f35056a;
        Object obj = objArr[i4];
        objArr[i4] = null;
        this.f35056a = g(i4);
        this.f35058c = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        l();
        int iK = k(th.B(this) + this.f35056a);
        Object[] objArr = this.f35057b;
        Object obj = objArr[iK];
        objArr[iK] = null;
        this.f35058c = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        jg.g(i4, i10, this.f35058c);
        int i11 = i10 - i4;
        if (i11 == 0) {
            return;
        }
        if (i11 == this.f35058c) {
            clear();
            return;
        }
        if (i11 == 1) {
            d(i4);
            return;
        }
        l();
        if (i4 < this.f35058c - i10) {
            int iK = k(this.f35056a + (i4 - 1));
            int iK2 = k(this.f35056a + (i10 - 1));
            while (i4 > 0) {
                int i12 = iK + 1;
                int iMin = Math.min(i4, Math.min(i12, iK2 + 1));
                Object[] objArr = this.f35057b;
                int i13 = iK2 - iMin;
                int i14 = iK - iMin;
                l.y(i13 + 1, i14 + 1, i12, objArr, objArr);
                iK = i(i14);
                iK2 = i(i13);
                i4 -= iMin;
            }
            int iK3 = k(this.f35056a + i11);
            j(this.f35056a, iK3);
            this.f35056a = iK3;
        } else {
            int iK4 = k(this.f35056a + i10);
            int iK5 = k(this.f35056a + i4);
            int i15 = this.f35058c;
            while (true) {
                i15 -= i10;
                if (i15 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f35057b;
                i10 = Math.min(i15, Math.min(objArr2.length - iK4, objArr2.length - iK5));
                Object[] objArr3 = this.f35057b;
                int i16 = iK4 + i10;
                l.y(iK5, iK4, i16, objArr3, objArr3);
                iK4 = k(i16);
                iK5 = k(iK5 + i10);
            }
            int iK6 = k(this.f35058c + this.f35056a);
            j(i(iK6 - i11), iK6);
        }
        this.f35058c -= i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iK;
        kotlin.jvm.internal.m.f(elements, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f35057b.length != 0) {
            int iK2 = k(a() + this.f35056a);
            int i4 = this.f35056a;
            if (i4 < iK2) {
                iK = i4;
                while (i4 < iK2) {
                    Object obj = this.f35057b[i4];
                    if (elements.contains(obj)) {
                        this.f35057b[iK] = obj;
                        iK++;
                    } else {
                        z2 = true;
                    }
                    i4++;
                }
                l.E(iK, iK2, null, this.f35057b);
            } else {
                int length = this.f35057b.length;
                boolean z8 = false;
                int i10 = i4;
                while (i4 < length) {
                    Object[] objArr = this.f35057b;
                    Object obj2 = objArr[i4];
                    objArr[i4] = null;
                    if (elements.contains(obj2)) {
                        this.f35057b[i10] = obj2;
                        i10++;
                    } else {
                        z8 = true;
                    }
                    i4++;
                }
                iK = k(i10);
                for (int i11 = 0; i11 < iK2; i11++) {
                    Object[] objArr2 = this.f35057b;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        this.f35057b[iK] = obj3;
                        iK = g(iK);
                    } else {
                        z8 = true;
                    }
                }
                z2 = z8;
            }
            if (z2) {
                l();
                this.f35058c = i(iK - this.f35056a);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        int iA = a();
        if (i4 < 0 || i4 >= iA) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, iA, ", size: "));
        }
        int iK = k(this.f35056a + i4);
        Object[] objArr = this.f35057b;
        Object obj2 = objArr[iK];
        objArr[iK] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    public k(int i4) {
        Object[] objArr;
        if (i4 == 0) {
            objArr = f35055d;
        } else if (i4 > 0) {
            objArr = new Object[i4];
        } else {
            throw new IllegalArgumentException(l.c.e(i4, "Illegal Capacity: "));
        }
        this.f35057b = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.m.f(array, "array");
        int length = array.length;
        int i4 = this.f35058c;
        if (length < i4) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i4);
            kotlin.jvm.internal.m.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        int iK = k(this.f35058c + this.f35056a);
        int i10 = this.f35056a;
        if (i10 < iK) {
            l.A(i10, iK, 2, this.f35057b, array);
        } else if (!isEmpty()) {
            Object[] objArr = this.f35057b;
            l.y(0, this.f35056a, objArr.length, objArr, array);
            Object[] objArr2 = this.f35057b;
            l.y(objArr2.length - this.f35056a, 0, iK, objArr2, array);
        }
        int i11 = this.f35058c;
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        l();
        f(elements.size() + a());
        e(k(a() + this.f35056a), elements);
        return true;
    }
}
