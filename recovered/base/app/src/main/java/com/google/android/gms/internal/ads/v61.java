package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class v61 extends q61 implements List, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s61 f13811b = new s61(r71.f12346e, 0);

    public static r71 j(Object obj) {
        Object[] objArr = {obj};
        r41.o(objArr, 1);
        return p(objArr, 1);
    }

    public static r71 k(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        r41.o(objArr, 2);
        return p(objArr, 2);
    }

    public static r71 l(Long l10, Long l11, Long l12, Long l13, Long l14) {
        Object[] objArr = {l10, l11, l12, l13, l14};
        r41.o(objArr, 5);
        return p(objArr, 5);
    }

    public static r71 m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        int length = objArr.length;
        int i4 = length + 12;
        Object[] objArr2 = new Object[i4];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, length);
        r41.o(objArr2, i4);
        return p(objArr2, i4);
    }

    public static v61 n(Collection collection) {
        if (!(collection instanceof q61)) {
            Object[] array = collection.toArray();
            int length = array.length;
            r41.o(array, length);
            return p(array, length);
        }
        v61 v61VarF = ((q61) collection).f();
        if (!v61VarF.g()) {
            return v61VarF;
        }
        Object[] array2 = v61VarF.toArray(q61.f11944a);
        return p(array2, array2.length);
    }

    public static r71 o(Object[] objArr) {
        if (objArr.length == 0) {
            return r71.f12346e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        r41.o(objArr2, length);
        return p(objArr2, length);
    }

    public static r71 p(Object[] objArr, int i4) {
        return i4 == 0 ? r71.f12346e : new r71(objArr, i4);
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final e81 a() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.q61, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i4 = 0; i4 < size; i4++) {
                        if (Objects.equals(get(i4), list.get(i4))) {
                        }
                    }
                    return true;
                }
                s61 s61VarListIterator = listIterator(0);
                Iterator it = list.iterator();
                while (s61VarListIterator.hasNext()) {
                    if (it.hasNext() && Objects.equals(s61VarListIterator.next(), it.next())) {
                    }
                }
                if (!it.hasNext()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public int h(Object[] objArr, int i4) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i4 + i10] = get(i10);
        }
        return i4 + size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i4 = 0; i4 < size; i4++) {
            iHashCode = (iHashCode * 31) + get(i4).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public v61 subList(int i4, int i10) {
        iz.X(i4, i10, size());
        int i11 = i10 - i4;
        if (i11 == size()) {
            return this;
        }
        return i11 == 0 ? r71.f12346e : new u61(this, i4, i11);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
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

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final s61 listIterator(int i4) {
        iz.W(i4, size());
        return isEmpty() ? f13811b : new s61(this, i4);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final v61 f() {
        return this;
    }
}
