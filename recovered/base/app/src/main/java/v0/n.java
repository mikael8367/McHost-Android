package v0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Set, lg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f33956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33957b;

    public n(u uVar, int i4) {
        this.f33957b = i4;
        this.f33956a = uVar;
    }

    private final boolean a(Collection collection) {
        o0.d dVar;
        int i4;
        boolean z2;
        g gVarJ;
        Collection<Map.Entry> collection2 = collection;
        int iJ0 = wf.a0.j0(wf.n.T(collection2, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        for (Map.Entry entry : collection2) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        u uVar = this.f33956a;
        boolean z8 = false;
        do {
            synchronized (s.f33966b) {
                t tVar = uVar.f33969a;
                kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                t tVar2 = (t) m.i(tVar);
                dVar = tVar2.f33967c;
                i4 = tVar2.f33968d;
            }
            kotlin.jvm.internal.m.c(dVar);
            o0.c cVarBuilder = dVar.builder();
            Iterator it = uVar.f33970b.iterator();
            while (true) {
                z2 = true;
                if (!((y) it).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((y) it).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !kotlin.jvm.internal.m.a(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    cVarBuilder.remove(entry2.getKey());
                    z8 = true;
                }
            }
            o0.d dVarBuild = cVarBuilder.build();
            if (kotlin.jvm.internal.m.a(dVarBuild, dVar)) {
                break;
            }
            t tVar3 = uVar.f33969a;
            kotlin.jvm.internal.m.d(tVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                t tVar4 = (t) m.v(tVar3, uVar, gVarJ);
                synchronized (s.f33966b) {
                    int i10 = tVar4.f33968d;
                    if (i10 == i4) {
                        tVar4.f33967c = dVarBuild;
                        tVar4.f33968d = i10 + 1;
                    } else {
                        z2 = false;
                    }
                }
            }
            m.m(gVarJ, uVar);
        } while (!z2);
        return z8;
    }

    private final boolean d(Collection collection) {
        o0.d dVar;
        int i4;
        boolean z2;
        g gVarJ;
        Set setS0 = wf.m.S0(collection);
        u uVar = this.f33956a;
        boolean z8 = false;
        do {
            synchronized (s.f33966b) {
                t tVar = uVar.f33969a;
                kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                t tVar2 = (t) m.i(tVar);
                dVar = tVar2.f33967c;
                i4 = tVar2.f33968d;
            }
            kotlin.jvm.internal.m.c(dVar);
            o0.c cVarBuilder = dVar.builder();
            Iterator it = uVar.f33970b.iterator();
            while (true) {
                z2 = true;
                if (!((y) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((y) it).next();
                if (!setS0.contains(entry.getKey())) {
                    cVarBuilder.remove(entry.getKey());
                    z8 = true;
                }
            }
            o0.d dVarBuild = cVarBuilder.build();
            if (kotlin.jvm.internal.m.a(dVarBuild, dVar)) {
                break;
            }
            t tVar3 = uVar.f33969a;
            kotlin.jvm.internal.m.d(tVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                t tVar4 = (t) m.v(tVar3, uVar, gVarJ);
                synchronized (s.f33966b) {
                    int i10 = tVar4.f33968d;
                    if (i10 == i4) {
                        tVar4.f33967c = dVarBuild;
                        tVar4.f33968d = i10 + 1;
                    } else {
                        z2 = false;
                    }
                }
            }
            m.m(gVarJ, uVar);
        } while (!z2);
        return z8;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f33957b) {
            case 0:
                s.e();
                throw null;
            case 1:
                s.e();
                throw null;
            default:
                s.e();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f33957b) {
            case 0:
                s.e();
                throw null;
            case 1:
                s.e();
                throw null;
            default:
                s.e();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f33956a.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f33957b) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof lg.a) && !(obj instanceof lg.c))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return kotlin.jvm.internal.m.a(this.f33956a.get(entry.getKey()), entry.getValue());
            case 1:
                return this.f33956a.containsKey(obj);
            default:
                return this.f33956a.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f33957b) {
            case 0:
                Collection collection2 = collection;
                if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                    return true;
                }
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (!contains((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if ((collection3 instanceof Collection) && collection3.isEmpty()) {
                    return true;
                }
                Iterator it2 = collection3.iterator();
                while (it2.hasNext()) {
                    if (!this.f33956a.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if ((collection4 instanceof Collection) && collection4.isEmpty()) {
                    return true;
                }
                Iterator it3 = collection4.iterator();
                while (it3.hasNext()) {
                    if (!this.f33956a.containsValue(it3.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f33956a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f33957b) {
            case 0:
                u uVar = this.f33956a;
                return new y(uVar, ((o0.b) uVar.c().f33967c.entrySet()).iterator(), 0);
            case 1:
                u uVar2 = this.f33956a;
                return new y(uVar2, ((o0.b) uVar2.c().f33967c.entrySet()).iterator(), 1);
            default:
                u uVar3 = this.f33956a;
                return new y(uVar3, ((o0.b) uVar3.c().f33967c.entrySet()).iterator(), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:0x0039 A[ORIG_RETURN, RETURN] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v8 java.lang.Object, still in use, count: 2, list:
          (r2v8 java.lang.Object) from 0x002c: PHI (r2 I:??) = (r2v3 java.lang.Object), (r2v8 java.lang.Object) binds: [B:10:0x002b, B:32:0x002c] A[DONT_GENERATE, DONT_INLINE]
          (r2v8 java.lang.Object) from 0x001e: CHECK_CAST (java.util.Map$Entry) (r2v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.f33957b
            switch(r0) {
                case 0: goto L47;
                case 1: goto L3b;
                default: goto L5;
            }
        L5:
            v0.u r0 = r4.f33956a
            v0.n r1 = r0.f33970b
            java.util.Iterator r1 = r1.iterator()
        Ld:
            r2 = r1
            v0.y r2 = (v0.y) r2
            boolean r2 = r2.hasNext()
            if (r2 == 0) goto L2b
            r2 = r1
            v0.y r2 = (v0.y) r2
            java.lang.Object r2 = r2.next()
            r3 = r2
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            boolean r3 = kotlin.jvm.internal.m.a(r3, r5)
            if (r3 == 0) goto Ld
            goto L2c
        L2b:
            r2 = 0
        L2c:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            if (r2 == 0) goto L39
            java.lang.Object r5 = r2.getKey()
            r0.remove(r5)
            r5 = 1
            goto L3a
        L39:
            r5 = 0
        L3a:
            return r5
        L3b:
            v0.u r0 = r4.f33956a
            java.lang.Object r5 = r0.remove(r5)
            if (r5 == 0) goto L45
            r5 = 1
            goto L46
        L45:
            r5 = 0
        L46:
            return r5
        L47:
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L63
            boolean r0 = r5 instanceof lg.a
            if (r0 == 0) goto L54
            boolean r0 = r5 instanceof lg.c
            if (r0 == 0) goto L63
        L54:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            v0.u r0 = r4.f33956a
            java.lang.Object r5 = r5.getKey()
            java.lang.Object r5 = r0.remove(r5)
            if (r5 == 0) goto L63
            r1 = 1
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.n.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        o0.d dVar;
        int i4;
        boolean z2;
        g gVarJ;
        switch (this.f33957b) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z8 = false;
                    while (it.hasNext()) {
                        if (this.f33956a.remove(((Map.Entry) it.next()).getKey()) != null || z8) {
                            z8 = true;
                        }
                    }
                    return z8;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z10 = false;
                    while (it2.hasNext()) {
                        if (this.f33956a.remove(it2.next()) != null || z10) {
                            z10 = true;
                        }
                    }
                    return z10;
                }
            default:
                Set setS0 = wf.m.S0(collection);
                u uVar = this.f33956a;
                boolean z11 = false;
                do {
                    synchronized (s.f33966b) {
                        t tVar = uVar.f33969a;
                        kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        t tVar2 = (t) m.i(tVar);
                        dVar = tVar2.f33967c;
                        i4 = tVar2.f33968d;
                    }
                    kotlin.jvm.internal.m.c(dVar);
                    o0.c cVarBuilder = dVar.builder();
                    Iterator it3 = uVar.f33970b.iterator();
                    while (true) {
                        z2 = true;
                        if (!((y) it3).hasNext()) {
                            o0.d dVarBuild = cVarBuilder.build();
                            if (!kotlin.jvm.internal.m.a(dVarBuild, dVar)) {
                                t tVar3 = uVar.f33969a;
                                kotlin.jvm.internal.m.d(tVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (m.f33947b) {
                                    gVarJ = m.j();
                                    t tVar4 = (t) m.v(tVar3, uVar, gVarJ);
                                    synchronized (s.f33966b) {
                                        int i10 = tVar4.f33968d;
                                        if (i10 == i4) {
                                            tVar4.f33967c = dVarBuild;
                                            tVar4.f33968d = i10 + 1;
                                        } else {
                                            z2 = false;
                                        }
                                        break;
                                    }
                                }
                                m.m(gVarJ, uVar);
                            }
                            return z11;
                        }
                        Map.Entry entry = (Map.Entry) ((y) it3).next();
                        if (setS0.contains(entry.getValue())) {
                            cVarBuilder.remove(entry.getKey());
                            z11 = true;
                        }
                    }
                } while (!z2);
                return z11;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        o0.d dVar;
        int i4;
        boolean z2;
        g gVarJ;
        switch (this.f33957b) {
            case 0:
                return a(collection);
            case 1:
                return d(collection);
            default:
                Set setS0 = wf.m.S0(collection);
                u uVar = this.f33956a;
                boolean z8 = false;
                do {
                    synchronized (s.f33966b) {
                        t tVar = uVar.f33969a;
                        kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        t tVar2 = (t) m.i(tVar);
                        dVar = tVar2.f33967c;
                        i4 = tVar2.f33968d;
                    }
                    kotlin.jvm.internal.m.c(dVar);
                    o0.c cVarBuilder = dVar.builder();
                    Iterator it = uVar.f33970b.iterator();
                    while (true) {
                        z2 = true;
                        if (!((y) it).hasNext()) {
                            o0.d dVarBuild = cVarBuilder.build();
                            if (!kotlin.jvm.internal.m.a(dVarBuild, dVar)) {
                                t tVar3 = uVar.f33969a;
                                kotlin.jvm.internal.m.d(tVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (m.f33947b) {
                                    gVarJ = m.j();
                                    t tVar4 = (t) m.v(tVar3, uVar, gVarJ);
                                    synchronized (s.f33966b) {
                                        int i10 = tVar4.f33968d;
                                        if (i10 == i4) {
                                            tVar4.f33967c = dVarBuild;
                                            tVar4.f33968d = i10 + 1;
                                        } else {
                                            z2 = false;
                                        }
                                        break;
                                    }
                                }
                                m.m(gVarJ, uVar);
                            }
                            return z8;
                        }
                        Map.Entry entry = (Map.Entry) ((y) it).next();
                        if (!setS0.contains(entry.getValue())) {
                            cVarBuilder.remove(entry.getKey());
                            z8 = true;
                        }
                    }
                } while (!z2);
                return z8;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f33956a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.l.b(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.l.c(this, objArr);
    }
}
