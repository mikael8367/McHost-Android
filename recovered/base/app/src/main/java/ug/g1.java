package ug;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 extends l1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f33553f = AtomicIntegerFieldUpdater.newUpdater(g1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kg.c f33554e;

    public g1(kg.c cVar) {
        this.f33554e = cVar;
    }

    @Override // ug.l1
    public final boolean j() {
        return true;
    }

    @Override // ug.l1
    public final void k(Throwable th2) {
        if (f33553f.compareAndSet(this, 0, 1)) {
            this.f33554e.invoke(th2);
        }
    }
}
