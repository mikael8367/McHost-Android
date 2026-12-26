package ug;

import cf.hj;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends zg.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f33576e = AtomicIntegerFieldUpdater.newUpdater(m0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // zg.q, ug.t1
    public final void j(Object obj) throws l0 {
        l(obj);
    }

    @Override // zg.q, ug.t1
    public final void l(Object obj) throws l0 {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f33576e;
            int i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                zg.b.h(hj.l(this.f37549d), e0.G(obj));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
