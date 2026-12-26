package v0;

import cf.l3;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements List, lg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f33914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33917d;

    public d0(r rVar, int i4, int i10) {
        this.f33914a = rVar;
        this.f33915b = i4;
        this.f33916c = rVar.g();
        this.f33917d = i10 - i4;
    }

    public final void a() {
        if (this.f33914a.g() != this.f33916c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i4 = this.f33915b + this.f33917d;
        r rVar = this.f33914a;
        rVar.add(i4, obj);
        this.f33917d++;
        this.f33916c = rVar.g();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f33917d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i4;
        p0.c cVar;
        g gVarJ;
        boolean z2;
        if (this.f33917d > 0) {
            a();
            r rVar = this.f33914a;
            int i10 = this.f33915b;
            int i11 = this.f33917d + i10;
            do {
                Object obj = s.f33965a;
                synchronized (obj) {
                    p pVar = rVar.f33964a;
                    kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    p pVar2 = (p) m.i(pVar);
                    i4 = pVar2.f33959d;
                    cVar = pVar2.f33958c;
                }
                kotlin.jvm.internal.m.c(cVar);
                p0.f fVarG = cVar.g();
                fVarG.subList(i10, i11).clear();
                p0.c cVarE = fVarG.e();
                if (kotlin.jvm.internal.m.a(cVarE, cVar)) {
                    break;
                }
                p pVar3 = rVar.f33964a;
                kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (m.f33947b) {
                    gVarJ = m.j();
                    p pVar4 = (p) m.v(pVar3, rVar, gVarJ);
                    synchronized (obj) {
                        int i12 = pVar4.f33959d;
                        if (i12 == i4) {
                            pVar4.f33958c = cVarE;
                            pVar4.f33959d = i12 + 1;
                            z2 = true;
                            pVar4.f33960e++;
                        } else {
                            z2 = false;
                        }
                    }
                }
                m.m(gVarJ, rVar);
            } while (!z2);
            this.f33917d = 0;
            this.f33916c = this.f33914a.g();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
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

    @Override // java.util.List
    public final Object get(int i4) {
        a();
        s.b(i4, this.f33917d);
        return this.f33914a.get(this.f33915b + i4);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i4 = this.f33917d;
        int i10 = this.f33915b;
        Iterator it = l3.L(i10, i4 + i10).iterator();
        while (it.hasNext()) {
            int iNextInt = ((wf.x) it).nextInt();
            if (kotlin.jvm.internal.m.a(obj, this.f33914a.get(iNextInt))) {
                return iNextInt - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f33917d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i4 = this.f33917d;
        int i10 = this.f33915b;
        for (int i11 = (i4 + i10) - 1; i11 >= i10; i11--) {
            if (kotlin.jvm.internal.m.a(obj, this.f33914a.get(i11))) {
                return i11 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z2 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z2) {
                    z2 = true;
                }
            }
            return z2;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i4;
        p0.c cVar;
        g gVarJ;
        boolean z2;
        a();
        r rVar = this.f33914a;
        int i10 = this.f33915b;
        int i11 = this.f33917d + i10;
        int size = rVar.size();
        do {
            Object obj = s.f33965a;
            synchronized (obj) {
                p pVar = rVar.f33964a;
                kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) m.i(pVar);
                i4 = pVar2.f33959d;
                cVar = pVar2.f33958c;
            }
            kotlin.jvm.internal.m.c(cVar);
            p0.f fVarG = cVar.g();
            fVarG.subList(i10, i11).retainAll(collection);
            p0.c cVarE = fVarG.e();
            if (kotlin.jvm.internal.m.a(cVarE, cVar)) {
                break;
            }
            p pVar3 = rVar.f33964a;
            kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                p pVar4 = (p) m.v(pVar3, rVar, gVarJ);
                synchronized (obj) {
                    int i12 = pVar4.f33959d;
                    if (i12 == i4) {
                        pVar4.f33958c = cVarE;
                        pVar4.f33959d = i12 + 1;
                        pVar4.f33960e++;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            m.m(gVarJ, rVar);
        } while (!z2);
        int size2 = size - rVar.size();
        if (size2 > 0) {
            this.f33916c = this.f33914a.g();
            this.f33917d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        s.b(i4, this.f33917d);
        a();
        int i10 = i4 + this.f33915b;
        r rVar = this.f33914a;
        Object obj2 = rVar.set(i10, obj);
        this.f33916c = rVar.g();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f33917d;
    }

    @Override // java.util.List
    public final List subList(int i4, int i10) {
        if (i4 < 0 || i4 > i10 || i10 > this.f33917d) {
            throw new IllegalArgumentException("fromIndex or toIndex are out of bounds");
        }
        a();
        int i11 = this.f33915b;
        return new d0(this.f33914a, i4 + i11, i10 + i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.l.b(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        a();
        kotlin.jvm.internal.a0 a0Var = new kotlin.jvm.internal.a0();
        a0Var.f26120a = i4 - 1;
        return new c0(a0Var, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.l.c(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        a();
        int i10 = i4 + this.f33915b;
        r rVar = this.f33914a;
        boolean zAddAll = rVar.addAll(i10, collection);
        if (zAddAll) {
            this.f33917d = collection.size() + this.f33917d;
            this.f33916c = rVar.g();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        a();
        int i10 = this.f33915b + i4;
        r rVar = this.f33914a;
        Object objRemove = rVar.remove(i10);
        this.f33917d--;
        this.f33916c = rVar.g();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        a();
        int i10 = this.f33915b + i4;
        r rVar = this.f33914a;
        rVar.add(i10, obj);
        this.f33917d++;
        this.f33916c = rVar.g();
    }
}
