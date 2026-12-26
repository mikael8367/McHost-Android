package v0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements z, Map, lg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f33969a = new t(q0.c.f30130c);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f33970b = new n(this, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f33971c = new n(this, 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f33972d = new n(this, 2);

    @Override // v0.z
    public final b0 a() {
        return this.f33969a;
    }

    public final t c() {
        t tVar = this.f33969a;
        kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (t) m.s(tVar, this);
    }

    @Override // java.util.Map
    public final void clear() {
        g gVarJ;
        t tVar = this.f33969a;
        kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        t tVar2 = (t) m.i(tVar);
        q0.c cVar = q0.c.f30130c;
        if (cVar != tVar2.f33967c) {
            t tVar3 = this.f33969a;
            kotlin.jvm.internal.m.d(tVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                t tVar4 = (t) m.v(tVar3, this, gVarJ);
                synchronized (s.f33966b) {
                    tVar4.f33967c = cVar;
                    tVar4.f33968d++;
                }
            }
            m.m(gVarJ, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return c().f33967c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return c().f33967c.containsValue(obj);
    }

    @Override // v0.z
    public final void d(b0 b0Var) {
        kotlin.jvm.internal.m.d(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.f33969a = (t) b0Var;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f33970b;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return c().f33967c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return c().f33967c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f33971c;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        o0.d dVar;
        int i4;
        Object objPut;
        g gVarJ;
        boolean z2;
        do {
            Object obj3 = s.f33966b;
            synchronized (obj3) {
                t tVar = this.f33969a;
                kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                t tVar2 = (t) m.i(tVar);
                dVar = tVar2.f33967c;
                i4 = tVar2.f33968d;
            }
            kotlin.jvm.internal.m.c(dVar);
            q0.e eVar = (q0.e) dVar.builder();
            objPut = eVar.put(obj, obj2);
            o0.d dVarBuild = eVar.build();
            if (kotlin.jvm.internal.m.a(dVarBuild, dVar)) {
                break;
            }
            t tVar3 = this.f33969a;
            kotlin.jvm.internal.m.d(tVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                t tVar4 = (t) m.v(tVar3, this, gVarJ);
                synchronized (obj3) {
                    int i10 = tVar4.f33968d;
                    if (i10 == i4) {
                        tVar4.f33967c = dVarBuild;
                        tVar4.f33968d = i10 + 1;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return objPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0057 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void putAll(java.util.Map r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = v0.s.f33966b
            monitor-enter(r0)
            v0.t r1 = r7.f33969a     // Catch: java.lang.Throwable -> L5e
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.m.d(r1, r2)     // Catch: java.lang.Throwable -> L5e
            v0.b0 r1 = v0.m.i(r1)     // Catch: java.lang.Throwable -> L5e
            v0.t r1 = (v0.t) r1     // Catch: java.lang.Throwable -> L5e
            o0.d r2 = r1.f33967c     // Catch: java.lang.Throwable -> L5e
            int r1 = r1.f33968d     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r0)
            kotlin.jvm.internal.m.c(r2)
            o0.c r3 = r2.builder()
            q0.e r3 = (q0.e) r3
            r3.putAll(r8)
            o0.d r3 = r3.build()
            boolean r2 = kotlin.jvm.internal.m.a(r3, r2)
            if (r2 != 0) goto L5d
            v0.t r2 = r7.f33969a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            kotlin.jvm.internal.m.d(r2, r4)
            java.lang.Object r4 = v0.m.f33947b
            monitor-enter(r4)
            v0.g r5 = v0.m.j()     // Catch: java.lang.Throwable -> L57
            v0.b0 r2 = v0.m.v(r2, r7, r5)     // Catch: java.lang.Throwable -> L57
            v0.t r2 = (v0.t) r2     // Catch: java.lang.Throwable -> L57
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L57
            int r6 = r2.f33968d     // Catch: java.lang.Throwable -> L4c
            if (r6 != r1) goto L4e
            r2.f33967c = r3     // Catch: java.lang.Throwable -> L4c
            int r6 = r6 + 1
            r2.f33968d = r6     // Catch: java.lang.Throwable -> L4c
            r1 = 1
            goto L4f
        L4c:
            r8 = move-exception
            goto L59
        L4e:
            r1 = 0
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)
            v0.m.m(r5, r7)
            if (r1 == 0) goto L0
            goto L5d
        L57:
            r8 = move-exception
            goto L5b
        L59:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L57
            throw r8     // Catch: java.lang.Throwable -> L57
        L5b:
            monitor-exit(r4)
            throw r8
        L5d:
            return
        L5e:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.u.putAll(java.util.Map):void");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        o0.d dVar;
        int i4;
        Object objRemove;
        g gVarJ;
        boolean z2;
        do {
            Object obj2 = s.f33966b;
            synchronized (obj2) {
                t tVar = this.f33969a;
                kotlin.jvm.internal.m.d(tVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                t tVar2 = (t) m.i(tVar);
                dVar = tVar2.f33967c;
                i4 = tVar2.f33968d;
            }
            kotlin.jvm.internal.m.c(dVar);
            o0.c cVarBuilder = dVar.builder();
            objRemove = cVarBuilder.remove(obj);
            o0.d dVarBuild = cVarBuilder.build();
            if (kotlin.jvm.internal.m.a(dVarBuild, dVar)) {
                break;
            }
            t tVar3 = this.f33969a;
            kotlin.jvm.internal.m.d(tVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (m.f33947b) {
                gVarJ = m.j();
                t tVar4 = (t) m.v(tVar3, this, gVarJ);
                synchronized (obj2) {
                    int i10 = tVar4.f33968d;
                    if (i10 == i4) {
                        tVar4.f33967c = dVarBuild;
                        tVar4.f33968d = i10 + 1;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            m.m(gVarJ, this);
        } while (!z2);
        return objRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return c().f33967c.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f33972d;
    }
}
