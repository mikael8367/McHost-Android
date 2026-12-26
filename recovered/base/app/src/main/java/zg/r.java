package zg;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ug.z1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends c implements z1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f37550d = AtomicIntegerFieldUpdater.newUpdater(r.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37551c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public r(long j, r rVar, int i4) {
        super(rVar);
        this.f37551c = j;
        this.cleanedAndPointers$volatile = i4 << 16;
    }

    @Override // zg.c
    public final boolean d() {
        return f37550d.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return f37550d.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i4, ag.h hVar);

    public final void i() {
        if (f37550d.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f37550d;
            i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 65536 + i4));
        return true;
    }
}
