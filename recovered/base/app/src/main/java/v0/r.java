package v0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements z, List, RandomAccess, lg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f33964a = new p(p0.i.f29566b);

    @Override // v0.z
    public final b0 a() {
        return this.f33964a;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i4;
        p0.c cVar;
        boolean z2;
        g gVarJ;
        do {
            Object obj2 = s.f33965a;
            synchronized (obj2) {
                p pVar = this.f33964a;
                kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) m.i(pVar);
                i4 = pVar2.f33959d;
                cVar = pVar2.f33958c;
            }
            kotlin.jvm.internal.m.c(cVar);
            p0.c cVarE = cVar.e(obj);
            z2 = false;
            if (cVarE.equals(cVar)) {
                return false;
            }
            p pVar3 = this.f33964a;
            kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                p pVar4 = (p) m.v(pVar3, this, gVarJ);
                synchronized (obj2) {
                    int i10 = pVar4.f33959d;
                    if (i10 == i4) {
                        pVar4.f33958c = cVarE;
                        pVar4.f33960e++;
                        pVar4.f33959d = i10 + 1;
                        z2 = true;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        return h(new q(i4, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        g gVarJ;
        p pVar = this.f33964a;
        kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (m.f33947b) {
            gVarJ = m.j();
            p pVar2 = (p) m.v(pVar, this, gVarJ);
            synchronized (s.f33965a) {
                pVar2.f33958c = p0.i.f29566b;
                pVar2.f33959d++;
                pVar2.f33960e++;
            }
        }
        m.m(gVarJ, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return f().f33958c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return f().f33958c.containsAll(collection);
    }

    @Override // v0.z
    public final void d(b0 b0Var) {
        b0Var.f33899b = this.f33964a;
        this.f33964a = (p) b0Var;
    }

    public final p f() {
        p pVar = this.f33964a;
        kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (p) m.s(pVar, this);
    }

    public final int g() {
        p pVar = this.f33964a;
        kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((p) m.i(pVar)).f33960e;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        return f().f33958c.get(i4);
    }

    public final boolean h(kg.c cVar) {
        int i4;
        p0.c cVar2;
        Object objInvoke;
        g gVarJ;
        boolean z2;
        do {
            Object obj = s.f33965a;
            synchronized (obj) {
                p pVar = this.f33964a;
                kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) m.i(pVar);
                i4 = pVar2.f33959d;
                cVar2 = pVar2.f33958c;
            }
            kotlin.jvm.internal.m.c(cVar2);
            p0.f fVarG = cVar2.g();
            objInvoke = cVar.invoke(fVarG);
            p0.c cVarE = fVarG.e();
            if (kotlin.jvm.internal.m.a(cVarE, cVar2)) {
                break;
            }
            p pVar3 = this.f33964a;
            kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                p pVar4 = (p) m.v(pVar3, this, gVarJ);
                synchronized (obj) {
                    int i10 = pVar4.f33959d;
                    if (i10 == i4) {
                        pVar4.f33958c = cVarE;
                        pVar4.f33959d = i10 + 1;
                        z2 = true;
                        pVar4.f33960e++;
                    } else {
                        z2 = false;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return f().f33958c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return f().f33958c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return f().f33958c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new s1.q(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        int i10;
        p0.c cVar;
        g gVarJ;
        boolean z2;
        Object obj = get(i4);
        do {
            Object obj2 = s.f33965a;
            synchronized (obj2) {
                p pVar = this.f33964a;
                kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) m.i(pVar);
                i10 = pVar2.f33959d;
                cVar = pVar2.f33958c;
            }
            kotlin.jvm.internal.m.c(cVar);
            p0.c cVarI = cVar.i(i4);
            if (cVarI.equals(cVar)) {
                break;
            }
            p pVar3 = this.f33964a;
            kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                p pVar4 = (p) m.v(pVar3, this, gVarJ);
                synchronized (obj2) {
                    int i11 = pVar4.f33959d;
                    if (i11 == i10) {
                        pVar4.f33958c = cVarI;
                        z2 = true;
                        pVar4.f33960e++;
                        pVar4.f33959d = i11 + 1;
                    } else {
                        z2 = false;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i4;
        p0.c cVar;
        boolean z2;
        g gVarJ;
        do {
            Object obj = s.f33965a;
            synchronized (obj) {
                p pVar = this.f33964a;
                kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) m.i(pVar);
                i4 = pVar2.f33959d;
                cVar = pVar2.f33958c;
            }
            kotlin.jvm.internal.m.c(cVar);
            z2 = false;
            p0.c cVarH = cVar.h(new p0.b(0, collection));
            if (kotlin.jvm.internal.m.a(cVarH, cVar)) {
                return false;
            }
            p pVar3 = this.f33964a;
            kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                p pVar4 = (p) m.v(pVar3, this, gVarJ);
                synchronized (obj) {
                    int i10 = pVar4.f33959d;
                    if (i10 == i4) {
                        pVar4.f33958c = cVarH;
                        pVar4.f33960e++;
                        pVar4.f33959d = i10 + 1;
                        z2 = true;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return h(new p0.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        int i10;
        p0.c cVar;
        g gVarJ;
        boolean z2;
        Object obj2 = get(i4);
        do {
            Object obj3 = s.f33965a;
            synchronized (obj3) {
                p pVar = this.f33964a;
                kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) m.i(pVar);
                i10 = pVar2.f33959d;
                cVar = pVar2.f33958c;
            }
            kotlin.jvm.internal.m.c(cVar);
            p0.c cVarJ = cVar.j(i4, obj);
            if (cVarJ.equals(cVar)) {
                break;
            }
            p pVar3 = this.f33964a;
            kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                p pVar4 = (p) m.v(pVar3, this, gVarJ);
                synchronized (obj3) {
                    int i11 = pVar4.f33959d;
                    if (i11 == i10) {
                        pVar4.f33958c = cVarJ;
                        pVar4.f33959d = i11 + 1;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return f().f33958c.a();
    }

    @Override // java.util.List
    public final List subList(int i4, int i10) {
        if (i4 < 0 || i4 > i10 || i10 > size()) {
            throw new IllegalArgumentException("fromIndex or toIndex are out of bounds");
        }
        return new d0(this, i4, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.l.b(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i4;
        p0.c cVar;
        boolean z2;
        g gVarJ;
        do {
            Object obj = s.f33965a;
            synchronized (obj) {
                p pVar = this.f33964a;
                kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) m.i(pVar);
                i4 = pVar2.f33959d;
                cVar = pVar2.f33958c;
            }
            kotlin.jvm.internal.m.c(cVar);
            p0.c cVarF = cVar.f(collection);
            z2 = false;
            if (kotlin.jvm.internal.m.a(cVarF, cVar)) {
                return false;
            }
            p pVar3 = this.f33964a;
            kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                p pVar4 = (p) m.v(pVar3, this, gVarJ);
                synchronized (obj) {
                    int i10 = pVar4.f33959d;
                    if (i10 == i4) {
                        pVar4.f33958c = cVarF;
                        pVar4.f33960e++;
                        pVar4.f33959d = i10 + 1;
                        z2 = true;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new s1.q(this, i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.l.c(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = v0.s.f33965a
            monitor-enter(r0)
            v0.p r1 = r7.f33964a     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.m.d(r1, r2)     // Catch: java.lang.Throwable -> L5a
            v0.b0 r1 = v0.m.i(r1)     // Catch: java.lang.Throwable -> L5a
            v0.p r1 = (v0.p) r1     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.f33959d     // Catch: java.lang.Throwable -> L5a
            p0.c r1 = r1.f33958c     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            kotlin.jvm.internal.m.c(r1)
            p0.c r3 = r1.d(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L53
        L23:
            v0.p r1 = r7.f33964a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            kotlin.jvm.internal.m.d(r1, r4)
            java.lang.Object r4 = v0.m.f33947b
            monitor-enter(r4)
            v0.g r5 = v0.m.j()     // Catch: java.lang.Throwable -> L54
            v0.b0 r1 = v0.m.v(r1, r7, r5)     // Catch: java.lang.Throwable -> L54
            v0.p r1 = (v0.p) r1     // Catch: java.lang.Throwable -> L54
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L54
            int r6 = r1.f33959d     // Catch: java.lang.Throwable -> L49
            if (r6 != r2) goto L4b
            r1.f33958c = r3     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f33960e     // Catch: java.lang.Throwable -> L49
            r3 = 1
            int r2 = r2 + r3
            r1.f33960e = r2     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            r1.f33959d = r6     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r8 = move-exception
            goto L56
        L4b:
            r3 = 0
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)
            v0.m.m(r5, r7)
            if (r3 == 0) goto L0
        L53:
            return
        L54:
            r8 = move-exception
            goto L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r8     // Catch: java.lang.Throwable -> L54
        L58:
            monitor-exit(r4)
            throw r8
        L5a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.r.add(int, java.lang.Object):void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i4;
        p0.c cVar;
        boolean z2;
        g gVarJ;
        do {
            Object obj2 = s.f33965a;
            synchronized (obj2) {
                p pVar = this.f33964a;
                kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                p pVar2 = (p) m.i(pVar);
                i4 = pVar2.f33959d;
                cVar = pVar2.f33958c;
            }
            kotlin.jvm.internal.m.c(cVar);
            int iIndexOf = cVar.indexOf(obj);
            p0.c cVarI = iIndexOf != -1 ? cVar.i(iIndexOf) : cVar;
            z2 = false;
            if (cVarI.equals(cVar)) {
                return false;
            }
            p pVar3 = this.f33964a;
            kotlin.jvm.internal.m.d(pVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                p pVar4 = (p) m.v(pVar3, this, gVarJ);
                synchronized (obj2) {
                    int i10 = pVar4.f33959d;
                    if (i10 == i4) {
                        pVar4.f33958c = cVarI;
                        pVar4.f33960e++;
                        pVar4.f33959d = i10 + 1;
                        z2 = true;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return true;
    }
}
