package hb;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Number f23357b;

    public x() {
        this.f23356a = 1;
        this.f23357b = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f23356a) {
            case 0:
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(new w(runnable));
                threadNewThread.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) this.f23357b).getAndIncrement());
                return threadNewThread;
            default:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) this.f23357b).getAndIncrement());
                return thread;
        }
    }

    public x(AtomicLong atomicLong) {
        this.f23356a = 0;
        this.f23357b = atomicLong;
    }
}
