package ug;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l1 extends zg.j implements r0, e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t1 f33572d;

    @Override // ug.r0
    public final void a() {
        t1 t1VarI = i();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t1.f33601a;
            Object obj = atomicReferenceFieldUpdater.get(t1VarI);
            if (obj instanceof l1) {
                if (obj != this) {
                    return;
                }
                t0 t0Var = e0.j;
                while (!atomicReferenceFieldUpdater.compareAndSet(t1VarI, obj, t0Var)) {
                    if (atomicReferenceFieldUpdater.get(t1VarI) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof e1) || ((e1) obj).c() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = zg.j.f37535a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof zg.o) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                zg.j jVar = (zg.j) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = zg.j.f37537c;
                zg.o oVar = (zg.o) atomicReferenceFieldUpdater3.get(jVar);
                if (oVar == null) {
                    oVar = new zg.o(jVar);
                    atomicReferenceFieldUpdater3.set(jVar, oVar);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, oVar)) {
                        jVar.e();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    @Override // ug.e1
    public final w1 c() {
        return null;
    }

    public i1 getParent() {
        return i();
    }

    public final t1 i() {
        t1 t1Var = this.f33572d;
        if (t1Var != null) {
            return t1Var;
        }
        kotlin.jvm.internal.m.l("job");
        throw null;
    }

    @Override // ug.e1
    public final boolean isActive() {
        return true;
    }

    public abstract boolean j();

    public abstract void k(Throwable th2);

    @Override // zg.j
    public final String toString() {
        return getClass().getSimpleName() + '@' + e0.t(this) + "[job@" + e0.t(i()) + ']';
    }
}
