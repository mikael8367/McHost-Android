package s1;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements ListIterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f31886e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q(s sVar, int i4, int i10) {
        this(sVar, (i10 & 1) != 0 ? 0 : i4, 0, sVar.f31904d);
        this.f31882a = 0;
    }

    public void a() {
        if (((AbstractList) ((xf.a) this.f31886e).f36018e).modCount != this.f31885d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f31882a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                d();
                v0.r rVar = (v0.r) this.f31886e;
                rVar.add(this.f31883b + 1, obj);
                this.f31884c = -1;
                this.f31883b++;
                this.f31885d = rVar.g();
                return;
            case 2:
                a();
                xf.a aVar = (xf.a) this.f31886e;
                int i4 = this.f31883b;
                this.f31883b = i4 + 1;
                aVar.add(i4, obj);
                this.f31884c = -1;
                this.f31885d = ((AbstractList) aVar).modCount;
                return;
            default:
                c();
                xf.b bVar = (xf.b) this.f31886e;
                int i10 = this.f31883b;
                this.f31883b = i10 + 1;
                bVar.add(i10, obj);
                this.f31884c = -1;
                this.f31885d = ((AbstractList) bVar).modCount;
                return;
        }
    }

    public void c() {
        if (((AbstractList) ((xf.b) this.f31886e)).modCount != this.f31885d) {
            throw new ConcurrentModificationException();
        }
    }

    public void d() {
        if (((v0.r) this.f31886e).g() != this.f31885d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f31882a) {
            case 0:
                return this.f31883b < this.f31885d;
            case 1:
                return this.f31883b < ((v0.r) this.f31886e).size() - 1;
            case 2:
                return this.f31883b < ((xf.a) this.f31886e).f36016c;
            default:
                return this.f31883b < ((xf.b) this.f31886e).f36021b;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f31882a) {
            case 0:
                return this.f31883b > this.f31884c;
            case 1:
                return this.f31883b >= 0;
            case 2:
                return this.f31883b > 0;
            default:
                return this.f31883b > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f31882a) {
            case 0:
                Object[] objArr = ((s) this.f31886e).f31901a;
                int i4 = this.f31883b;
                this.f31883b = i4 + 1;
                Object obj = objArr[i4];
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (x0.n) obj;
            case 1:
                d();
                int i10 = this.f31883b + 1;
                this.f31884c = i10;
                v0.r rVar = (v0.r) this.f31886e;
                v0.s.b(i10, rVar.size());
                Object obj2 = rVar.get(i10);
                this.f31883b = i10;
                return obj2;
            case 2:
                a();
                int i11 = this.f31883b;
                xf.a aVar = (xf.a) this.f31886e;
                if (i11 >= aVar.f36016c) {
                    throw new NoSuchElementException();
                }
                this.f31883b = i11 + 1;
                this.f31884c = i11;
                return aVar.f36014a[aVar.f36015b + i11];
            default:
                c();
                int i12 = this.f31883b;
                xf.b bVar = (xf.b) this.f31886e;
                if (i12 >= bVar.f36021b) {
                    throw new NoSuchElementException();
                }
                this.f31883b = i12 + 1;
                this.f31884c = i12;
                return bVar.f36020a[i12];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f31882a) {
            case 0:
                return this.f31883b - this.f31884c;
            case 1:
                return this.f31883b + 1;
            case 2:
                return this.f31883b;
            default:
                return this.f31883b;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f31882a) {
            case 0:
                Object[] objArr = ((s) this.f31886e).f31901a;
                int i4 = this.f31883b - 1;
                this.f31883b = i4;
                Object obj = objArr[i4];
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (x0.n) obj;
            case 1:
                d();
                int i10 = this.f31883b;
                v0.r rVar = (v0.r) this.f31886e;
                v0.s.b(i10, rVar.size());
                int i11 = this.f31883b;
                this.f31884c = i11;
                Object obj2 = rVar.get(i11);
                this.f31883b--;
                return obj2;
            case 2:
                a();
                int i12 = this.f31883b;
                if (i12 <= 0) {
                    throw new NoSuchElementException();
                }
                int i13 = i12 - 1;
                this.f31883b = i13;
                this.f31884c = i13;
                xf.a aVar = (xf.a) this.f31886e;
                return aVar.f36014a[aVar.f36015b + i13];
            default:
                c();
                int i14 = this.f31883b;
                if (i14 <= 0) {
                    throw new NoSuchElementException();
                }
                int i15 = i14 - 1;
                this.f31883b = i15;
                this.f31884c = i15;
                return ((xf.b) this.f31886e).f36020a[i15];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i4;
        switch (this.f31882a) {
            case 0:
                i4 = this.f31883b - this.f31884c;
                break;
            case 1:
                return this.f31883b;
            case 2:
                i4 = this.f31883b;
                break;
            default:
                i4 = this.f31883b;
                break;
        }
        return i4 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f31882a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                d();
                v0.r rVar = (v0.r) this.f31886e;
                rVar.remove(this.f31883b);
                this.f31883b--;
                this.f31884c = -1;
                this.f31885d = rVar.g();
                return;
            case 2:
                xf.a aVar = (xf.a) this.f31886e;
                a();
                int i4 = this.f31884c;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                aVar.d(i4);
                this.f31883b = this.f31884c;
                this.f31884c = -1;
                this.f31885d = ((AbstractList) aVar).modCount;
                return;
            default:
                xf.b bVar = (xf.b) this.f31886e;
                c();
                int i10 = this.f31884c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                bVar.d(i10);
                this.f31883b = this.f31884c;
                this.f31884c = -1;
                this.f31885d = ((AbstractList) bVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f31882a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                v0.r rVar = (v0.r) this.f31886e;
                d();
                int i4 = this.f31884c;
                if (i4 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                rVar.set(i4, obj);
                this.f31885d = rVar.g();
                return;
            case 2:
                a();
                int i10 = this.f31884c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((xf.a) this.f31886e).set(i10, obj);
                return;
            default:
                c();
                int i11 = this.f31884c;
                if (i11 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((xf.b) this.f31886e).set(i11, obj);
                return;
        }
    }

    public q(s sVar, int i4, int i10, int i11) {
        this.f31882a = 0;
        this.f31886e = sVar;
        this.f31883b = i4;
        this.f31884c = i10;
        this.f31885d = i11;
    }

    public q(xf.b bVar, int i4) {
        this.f31882a = 3;
        this.f31886e = bVar;
        this.f31883b = i4;
        this.f31884c = -1;
        this.f31885d = ((AbstractList) bVar).modCount;
    }

    public q(v0.r rVar, int i4) {
        this.f31882a = 1;
        this.f31886e = rVar;
        this.f31883b = i4 - 1;
        this.f31884c = -1;
        this.f31885d = rVar.g();
    }

    public q(xf.a aVar, int i4) {
        this.f31882a = 2;
        this.f31886e = aVar;
        this.f31883b = i4;
        this.f31884c = -1;
        this.f31885d = ((AbstractList) aVar).modCount;
    }
}
