package ph;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class e extends j0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f29986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Condition f29987i;
    public static final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f29988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static e f29989l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f29991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f29992g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f29986h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.m.e(conditionNewCondition, "newCondition(...)");
        f29987i = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        j = millis;
        f29988k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void i() {
        long j10 = this.f30007c;
        boolean z2 = this.f30005a;
        if (j10 != 0 || z2) {
            ReentrantLock reentrantLock = f29986h;
            reentrantLock.lock();
            try {
                if (this.f29990e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f29990e = 1;
                kj.e.f(this, j10, z2);
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public final boolean j() {
        ReentrantLock reentrantLock = f29986h;
        reentrantLock.lock();
        try {
            int i4 = this.f29990e;
            this.f29990e = 0;
            if (i4 != 1) {
                boolean z2 = i4 == 2;
                reentrantLock.unlock();
                return z2;
            }
            e eVar = f29989l;
            while (eVar != null) {
                e eVar2 = eVar.f29991f;
                if (eVar2 == this) {
                    eVar.f29991f = this.f29991f;
                    this.f29991f = null;
                    reentrantLock.unlock();
                    return false;
                }
                eVar = eVar2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public void k() {
    }
}
