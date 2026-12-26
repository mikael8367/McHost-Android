package s1;

import cf.th;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements List, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f31901a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f31902b = new long[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31903c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31904d;

    public final long a() {
        long jA = f.a(Float.POSITIVE_INFINITY, false);
        int i4 = this.f31903c + 1;
        int iB = th.B(this);
        if (i4 <= iB) {
            while (true) {
                long j = this.f31902b[i4];
                if (f.o(j, jA) < 0) {
                    jA = j;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && ((int) (4294967295L & jA)) != 0) {
                    return jA;
                }
                if (i4 != iB) {
                    i4++;
                }
            }
        }
        return jA;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i4, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f31903c = -1;
        e();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof x0.n) && indexOf((x0.n) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((x0.n) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d(x0.n nVar, float f10, boolean z2, kg.a aVar) {
        int i4 = this.f31903c;
        int i10 = i4 + 1;
        this.f31903c = i10;
        Object[] objArr = this.f31901a;
        if (i10 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f31901a = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f31902b, length);
            kotlin.jvm.internal.m.e(jArrCopyOf, "copyOf(this, newSize)");
            this.f31902b = jArrCopyOf;
        }
        Object[] objArr2 = this.f31901a;
        int i11 = this.f31903c;
        objArr2[i11] = nVar;
        this.f31902b[i11] = f.a(f10, z2);
        e();
        aVar.invoke();
        this.f31903c = i4;
    }

    public final void e() {
        int i4 = this.f31903c + 1;
        int iB = th.B(this);
        if (i4 <= iB) {
            while (true) {
                this.f31901a[i4] = null;
                if (i4 == iB) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        this.f31904d = this.f31903c + 1;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Object obj = this.f31901a[i4];
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (x0.n) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof x0.n)) {
            return -1;
        }
        x0.n nVar = (x0.n) obj;
        int iB = th.B(this);
        if (iB >= 0) {
            int i4 = 0;
            while (!kotlin.jvm.internal.m.a(this.f31901a[i4], nVar)) {
                if (i4 != iB) {
                    i4++;
                }
            }
            return i4;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f31904d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new q(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof x0.n)) {
            return -1;
        }
        x0.n nVar = (x0.n) obj;
        for (int iB = th.B(this); -1 < iB; iB--) {
            if (kotlin.jvm.internal.m.a(this.f31901a[iB], nVar)) {
                return iB;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new q(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f31904d;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i4, int i10) {
        return new r(this, i4, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.l.b(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new q(this, i4, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.l.c(this, objArr);
    }
}
