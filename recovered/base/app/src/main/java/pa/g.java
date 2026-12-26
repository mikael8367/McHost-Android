package pa;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends cf.v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f29848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f29849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f29850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f29851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f29852i;

    public g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f29848e = atomicReferenceFieldUpdater;
        this.f29849f = atomicReferenceFieldUpdater2;
        this.f29850g = atomicReferenceFieldUpdater3;
        this.f29851h = atomicReferenceFieldUpdater4;
        this.f29852i = atomicReferenceFieldUpdater5;
    }

    @Override // cf.v
    public final q A(r rVar) {
        return (q) this.f29850g.getAndSet(rVar, q.f29871c);
    }

    @Override // cf.v
    public final void K(q qVar, q qVar2) {
        this.f29849f.lazySet(qVar, qVar2);
    }

    @Override // cf.v
    public final void L(q qVar, Thread thread) {
        this.f29848e.lazySet(qVar, thread);
    }

    @Override // cf.v
    public final boolean f(r rVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f29851h;
            if (atomicReferenceFieldUpdater.compareAndSet(rVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(rVar) == fVar);
        return false;
    }

    @Override // cf.v
    public final boolean g(r rVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f29852i;
            if (atomicReferenceFieldUpdater.compareAndSet(rVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(rVar) == obj);
        return false;
    }

    @Override // cf.v
    public final boolean h(r rVar, q qVar, q qVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f29850g;
            if (atomicReferenceFieldUpdater.compareAndSet(rVar, qVar, qVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(rVar) == qVar);
        return false;
    }

    @Override // cf.v
    public final f z(r rVar) {
        return (f) this.f29851h.getAndSet(rVar, f.f29840d);
    }
}
