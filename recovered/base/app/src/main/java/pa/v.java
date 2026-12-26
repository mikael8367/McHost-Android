package pa;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends cf.f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f29883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f29884g;

    public v(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        super(13);
        this.f29883f = atomicReferenceFieldUpdater;
        this.f29884g = atomicIntegerFieldUpdater;
    }

    @Override // cf.f0
    public final void i(c0 c0Var, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f29883f;
            if (atomicReferenceFieldUpdater.compareAndSet(c0Var, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(c0Var) == null);
    }

    @Override // cf.f0
    public final int l(c0 c0Var) {
        return this.f29884g.decrementAndGet(c0Var);
    }
}
