package ag;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements c, cg.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f966b = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "result");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f967a;
    private volatile Object result;

    public j(c cVar, bg.a aVar) {
        this.f967a = cVar;
        this.result = aVar;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        bg.a aVar = bg.a.f2841b;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f966b;
            bg.a aVar2 = bg.a.f2840a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return bg.a.f2840a;
        }
        if (obj == bg.a.f2842c) {
            return bg.a.f2840a;
        }
        if (obj instanceof vf.h) {
            throw ((vf.h) obj).f34447a;
        }
        return obj;
    }

    @Override // cg.d
    public final cg.d getCallerFrame() {
        c cVar = this.f967a;
        if (cVar instanceof cg.d) {
            return (cg.d) cVar;
        }
        return null;
    }

    @Override // ag.c
    public final h getContext() {
        return this.f967a.getContext();
    }

    @Override // ag.c
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            bg.a aVar = bg.a.f2841b;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f966b;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
                return;
            }
            bg.a aVar2 = bg.a.f2840a;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f966b;
            bg.a aVar3 = bg.a.f2842c;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    this.f967a.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == aVar2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f967a;
    }

    public j(c cVar) {
        bg.a aVar = bg.a.f2841b;
        this.f967a = cVar;
        this.result = aVar;
    }
}
