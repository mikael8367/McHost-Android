package q;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Collection, Set, lg.b, lg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f30068a = r.a.f31211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f30069b = r.a.f31213c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30070c;

    public f(int i4) {
        if (i4 > 0) {
            k.b(this, i4);
        }
    }

    public final Object a(int i4) {
        int i10 = this.f30070c;
        Object[] objArr = this.f30069b;
        Object obj = objArr[i4];
        if (i10 <= 1) {
            clear();
            return obj;
        }
        int i11 = i10 - 1;
        int[] iArr = this.f30068a;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            if (i4 < i11) {
                int i12 = i4 + 1;
                wf.l.x(i4, i12, i10, iArr, iArr);
                Object[] objArr2 = this.f30069b;
                wf.l.y(i4, i12, i10, objArr2, objArr2);
            }
            this.f30069b[i11] = null;
        } else {
            int i13 = i10 > 8 ? i10 + (i10 >> 1) : 8;
            int[] iArr2 = new int[i13];
            this.f30068a = iArr2;
            this.f30069b = new Object[i13];
            if (i4 > 0) {
                wf.l.B(i4, 6, iArr, iArr2);
                wf.l.A(0, i4, 6, objArr, this.f30069b);
            }
            if (i4 < i11) {
                int i14 = i4 + 1;
                wf.l.x(i4, i14, i10, iArr, this.f30068a);
                wf.l.y(i4, i14, i10, objArr, this.f30069b);
            }
        }
        if (i10 != this.f30070c) {
            throw new ConcurrentModificationException();
        }
        this.f30070c = i11;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i4;
        int iC;
        int i10 = this.f30070c;
        if (obj == null) {
            iC = k.c(this, null, 0);
            i4 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i4 = iHashCode;
            iC = k.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i11 = ~iC;
        int[] iArr = this.f30068a;
        if (i10 >= iArr.length) {
            int i12 = 8;
            if (i10 >= 8) {
                i12 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i12 = 4;
            }
            Object[] objArr = this.f30069b;
            int[] iArr2 = new int[i12];
            this.f30068a = iArr2;
            this.f30069b = new Object[i12];
            if (i10 != this.f30070c) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                wf.l.B(iArr.length, 6, iArr, iArr2);
                wf.l.A(0, objArr.length, 6, objArr, this.f30069b);
            }
        }
        if (i11 < i10) {
            int[] iArr3 = this.f30068a;
            int i13 = i11 + 1;
            wf.l.x(i13, i11, i10, iArr3, iArr3);
            Object[] objArr2 = this.f30069b;
            wf.l.y(i13, i11, i10, objArr2, objArr2);
        }
        int i14 = this.f30070c;
        if (i10 == i14) {
            int[] iArr4 = this.f30068a;
            if (i11 < iArr4.length) {
                iArr4[i11] = i4;
                this.f30069b[i11] = obj;
                this.f30070c = i14 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        int size = elements.size() + this.f30070c;
        int i4 = this.f30070c;
        int[] iArr = this.f30068a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f30069b;
            int[] iArr2 = new int[size];
            this.f30068a = iArr2;
            this.f30069b = new Object[size];
            if (i4 > 0) {
                wf.l.B(i4, 6, iArr, iArr2);
                wf.l.A(0, this.f30070c, 6, objArr, this.f30069b);
            }
        }
        if (this.f30070c != i4) {
            throw new ConcurrentModificationException();
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f30070c != 0) {
            this.f30068a = r.a.f31211a;
            this.f30069b = r.a.f31213c;
            this.f30070c = 0;
        }
        if (this.f30070c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? k.c(this, null, 0) : k.c(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f30070c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i4 = this.f30070c;
            for (int i10 = 0; i10 < i4; i10++) {
                if (!((Set) obj).contains(this.f30069b[i10])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f30068a;
        int i4 = this.f30070c;
        int i10 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            i10 += iArr[i11];
        }
        return i10;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f30070c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iC = obj == null ? k.c(this, null, 0) : k.c(this, obj, obj.hashCode());
        if (iC < 0) {
            return false;
        }
        a(iC);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        boolean z2 = false;
        for (int i4 = this.f30070c - 1; -1 < i4; i4--) {
            if (!wf.m.e0(elements, this.f30069b[i4])) {
                a(i4);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f30070c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return wf.l.D(this.f30069b, 0, this.f30070c);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f30070c * 14);
        sb2.append('{');
        int i4 = this.f30070c;
        for (int i10 = 0; i10 < i4; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f30069b[i10];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.m.f(array, "array");
        int i4 = this.f30070c;
        if (array.length < i4) {
            array = (Object[]) Array.newInstance(array.getClass().getComponentType(), i4);
        } else if (array.length > i4) {
            array[i4] = null;
        }
        wf.l.y(0, 0, this.f30070c, this.f30069b, array);
        return array;
    }
}
