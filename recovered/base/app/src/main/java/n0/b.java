package n0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import wf.l;
import wf.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Set, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f28274b = new Object[16];

    public final void a(Collection collection) {
        Object[] objArr;
        int i4;
        Object obj;
        if (collection.isEmpty()) {
            return;
        }
        if (!(collection instanceof b)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return;
        }
        Object[] objArr2 = this.f28274b;
        b bVar = (b) collection;
        Object[] objArr3 = bVar.f28274b;
        int i10 = this.f28273a;
        int i11 = bVar.f28273a;
        int i12 = i10 + i11;
        boolean z2 = objArr2.length < i12;
        boolean z8 = i10 == 0 || System.identityHashCode(objArr2[i10 + (-1)]) < System.identityHashCode(objArr3[0]);
        if (!z2 && z8) {
            l.y(i10, 0, i11, objArr3, objArr2);
            this.f28273a += i11;
            return;
        }
        if (z2) {
            objArr = new Object[i10 > i11 ? i10 * 2 : i11 * 2];
        } else {
            objArr = objArr2;
        }
        int i13 = i10 - 1;
        int i14 = i11 - 1;
        int i15 = i12 - 1;
        while (true) {
            if (i13 < 0 && i14 < 0) {
                break;
            }
            if (i13 < 0) {
                i4 = i14 - 1;
                obj = objArr3[i14];
            } else if (i14 < 0) {
                i4 = i14;
                obj = objArr2[i13];
                i13--;
            } else {
                Object obj2 = objArr2[i13];
                Object obj3 = objArr3[i14];
                int iIdentityHashCode = System.identityHashCode(obj2);
                int iIdentityHashCode2 = System.identityHashCode(obj3);
                if (iIdentityHashCode > iIdentityHashCode2) {
                    i13--;
                } else {
                    if (iIdentityHashCode >= iIdentityHashCode2) {
                        if (obj2 == obj3) {
                            i13--;
                            i14--;
                        } else {
                            int i16 = i13 - 1;
                            while (true) {
                                if (i16 >= 0) {
                                    int i17 = i16 - 1;
                                    Object obj4 = objArr2[i16];
                                    if (System.identityHashCode(obj4) == iIdentityHashCode2) {
                                        if (obj3 == obj4) {
                                            i14--;
                                        } else {
                                            i16 = i17;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i4 = i14 - 1;
                    obj = obj3;
                }
                i4 = i14;
                obj = obj2;
            }
            objArr[i15] = obj;
            i14 = i4;
            i15--;
        }
        if (i15 >= 0) {
            l.y(0, i15 + 1, i12, objArr, objArr);
        }
        int i18 = i12 - (i15 + 1);
        Arrays.fill(objArr, i18, i12, (Object) null);
        this.f28274b = objArr;
        this.f28273a = i18;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int iD;
        int i4 = this.f28273a;
        Object[] objArr = this.f28274b;
        if (i4 > 0) {
            iD = d(obj);
            if (iD >= 0) {
                return false;
            }
        } else {
            iD = -1;
        }
        int i10 = -(iD + 1);
        if (i4 == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            l.y(i10 + 1, i10, i4, objArr, objArr2);
            l.A(0, i10, 6, objArr, objArr2);
            this.f28274b = objArr2;
        } else {
            l.y(i10 + 1, i10, i4, objArr, objArr);
        }
        this.f28274b[i10] = obj;
        this.f28273a++;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        Object[] objArr = this.f28274b;
        l.E(0, objArr.length, null, objArr);
        this.f28273a = 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return obj != null && d(obj) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d(Object obj) {
        Object obj2;
        int i4 = this.f28273a - 1;
        int iIdentityHashCode = System.identityHashCode(obj);
        Object[] objArr = this.f28274b;
        int i10 = 0;
        while (i10 <= i4) {
            int i11 = (i10 + i4) >>> 1;
            Object obj3 = objArr[i11];
            int iIdentityHashCode2 = System.identityHashCode(obj3);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i10 = i11 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj3 == obj) {
                        return i11;
                    }
                    Object[] objArr2 = this.f28274b;
                    int i12 = this.f28273a;
                    for (int i13 = i11 - 1; -1 < i13; i13--) {
                        Object obj4 = objArr2[i13];
                        if (obj4 == obj) {
                            return i13;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            break;
                        }
                    }
                    do {
                        i11++;
                        if (i11 >= i12) {
                            return -(i12 + 1);
                        }
                        obj2 = objArr2[i11];
                        if (obj2 == obj) {
                            return i11;
                        }
                    } while (System.identityHashCode(obj2) == iIdentityHashCode);
                    return -(i11 + 1);
                }
                i4 = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public final boolean e() {
        return this.f28273a > 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f28273a == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new kotlin.jvm.internal.b(this, 1);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        int iD = d(obj);
        Object[] objArr = this.f28274b;
        int i4 = this.f28273a;
        if (iD < 0) {
            return false;
        }
        int i10 = i4 - 1;
        if (iD < i10) {
            l.y(iD, iD + 1, i4, objArr, objArr);
        }
        objArr[i10] = null;
        this.f28273a--;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f28273a;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.l.b(this);
    }

    public final String toString() {
        return m.s0(this, null, "[", "]", a.f28272a, 25);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.l.c(this, objArr);
    }
}
