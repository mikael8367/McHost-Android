package dh;

import bf.l2;
import cf.hj;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.sync.Mutex;
import ug.e0;
import ug.m;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends g implements Mutex {
    public static final /* synthetic */ AtomicReferenceFieldUpdater D = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public b() {
        super(1);
        this.owner$volatile = c.f20317a;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final Object I(ag.c cVar) {
        boolean zTryLock = tryLock();
        r rVar = r.f34459a;
        if (!zTryLock) {
            m mVarV = e0.v(hj.l(cVar));
            try {
                a aVar = new a(this, mVarV);
                while (true) {
                    int andDecrement = g.C.getAndDecrement(this);
                    if (andDecrement <= this.f20324a) {
                        if (andDecrement > 0) {
                            b bVar = aVar.f20316b;
                            D.set(bVar, null);
                            m mVar = aVar.f20315a;
                            mVar.A(rVar, mVar.f33580c, new l2(new af.i(bVar, aVar), 10));
                            break;
                        }
                        if (b(aVar)) {
                            break;
                        }
                    }
                }
                Object objR = mVarV.r();
                bg.a aVar2 = bg.a.f2840a;
                if (objR != aVar2) {
                    objR = rVar;
                }
                if (objR == aVar2) {
                    return objR;
                }
            } catch (Throwable th2) {
                mVarV.z();
                throw th2;
            }
        }
        return rVar;
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final void Q(Object obj) {
        while (k()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = D;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            ea.r rVar = c.f20317a;
            if (obj2 != rVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, rVar)) {
                        c();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final boolean k() {
        return Math.max(g.C.get(this), 0) == 0;
    }

    public final String toString() {
        return "Mutex@" + e0.t(this) + "[isLocked=" + k() + ",owner=" + D.get(this) + ']';
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final boolean tryLock() {
        int i4;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g.C;
            int i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = this.f20324a;
            if (i10 > i11) {
                do {
                    i4 = atomicIntegerFieldUpdater.get(this);
                    if (i4 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, i11));
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 - 1)) {
                    D.set(this, null);
                    return true;
                }
            }
        }
    }
}
