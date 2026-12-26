package pa;

import com.google.android.gms.internal.ads.yo0;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f29887f = Logger.getLogger(w0.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f29888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f29889b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29890c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29891d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yo0 f29892e = new yo0(this);

    public w0(Executor executor) {
        executor.getClass();
        this.f29888a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f29889b) {
            int i4 = this.f29890c;
            if (i4 != 4 && i4 != 3) {
                long j = this.f29891d;
                c9.a aVar = new c9.a(4, runnable);
                this.f29889b.add(aVar);
                this.f29890c = 2;
                try {
                    this.f29888a.execute(this.f29892e);
                    if (this.f29890c != 2) {
                        return;
                    }
                    synchronized (this.f29889b) {
                        try {
                            if (this.f29891d == j && this.f29890c == 2) {
                                this.f29890c = 3;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f29889b) {
                        try {
                            int i10 = this.f29890c;
                            boolean z2 = true;
                            if ((i10 != 1 && i10 != 2) || !this.f29889b.removeLastOccurrence(aVar)) {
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
            this.f29889b.add(runnable);
        }
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        String strValueOf = String.valueOf(this.f29888a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 32);
        sb2.append("SequentialExecutor@");
        sb2.append(iIdentityHashCode);
        sb2.append("{");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
