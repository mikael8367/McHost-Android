package cb;

import com.google.android.gms.internal.ads.ka1;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f3116f = Logger.getLogger(k.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f3117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f3118b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3119c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3120d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ka1 f3121e = new ka1(this);

    public k(Executor executor) {
        z.h(executor);
        this.f3117a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        z.h(runnable);
        synchronized (this.f3118b) {
            int i4 = this.f3119c;
            if (i4 != 4 && i4 != 3) {
                long j = this.f3120d;
                c9.a aVar = new c9.a(1, runnable);
                this.f3118b.add(aVar);
                this.f3119c = 2;
                try {
                    this.f3117a.execute(this.f3121e);
                    if (this.f3119c != 2) {
                        return;
                    }
                    synchronized (this.f3118b) {
                        try {
                            if (this.f3120d == j && this.f3119c == 2) {
                                this.f3119c = 3;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f3118b) {
                        try {
                            int i10 = this.f3119c;
                            boolean z2 = true;
                            if ((i10 != 1 && i10 != 2) || !this.f3118b.removeLastOccurrence(aVar)) {
                                z2 = false;
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z2) {
                                throw e10;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                }
            }
            this.f3118b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f3117a + "}";
    }
}
