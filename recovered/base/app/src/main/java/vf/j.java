package vf;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements d, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f34449c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "b");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile kg.a f34450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f34451b;

    @Override // vf.d
    public final Object getValue() {
        Object obj = this.f34451b;
        p pVar = p.f34458a;
        if (obj != pVar) {
            return obj;
        }
        kg.a aVar = this.f34450a;
        if (aVar != null) {
            Object objInvoke = aVar.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34449c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, pVar, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != pVar) {
                }
            }
            this.f34450a = null;
            return objInvoke;
        }
        return this.f34451b;
    }

    public final String toString() {
        return this.f34451b != p.f34458a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
