package ob;

import a7.g;
import android.os.SystemClock;
import android.util.Log;
import androidx.room.z0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import hb.e0;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f28589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f28590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayBlockingQueue f28594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f28595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f28596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j7 f28597i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f28598k;

    public c(d dVar, pb.a aVar, j7 j7Var) {
        double d10 = aVar.f29899d;
        double d11 = aVar.f29900e;
        long j = ((long) aVar.f29901f) * 1000;
        this.f28589a = d10;
        this.f28590b = d11;
        this.f28591c = j;
        this.f28596h = dVar;
        this.f28597i = j7Var;
        this.f28592d = SystemClock.elapsedRealtime();
        int i4 = (int) d10;
        this.f28593e = i4;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i4);
        this.f28594f = arrayBlockingQueue;
        this.f28595g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.j = 0;
        this.f28598k = 0L;
    }

    public final int a() {
        if (this.f28598k == 0) {
            this.f28598k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f28598k) / this.f28591c);
        int iMin = this.f28594f.size() == this.f28593e ? Math.min(100, this.j + iCurrentTimeMillis) : Math.max(0, this.j - iCurrentTimeMillis);
        if (this.j != iMin) {
            this.j = iMin;
            this.f28598k = System.currentTimeMillis();
        }
        return iMin;
    }

    public final void b(final hb.a aVar, final TaskCompletionSource taskCompletionSource) {
        String str = "Sending report through Google DataTransport: " + aVar.f23250b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
        final boolean z2 = SystemClock.elapsedRealtime() - this.f28592d < WebViewScreenCapture.CACHE_TTL_MS;
        this.f28596h.r(new a7.a(aVar.f23249a, a7.d.f272c, null), new g() { // from class: ob.b
            @Override // a7.g
            public final void b(Exception exc) throws Throwable {
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                if (exc != null) {
                    taskCompletionSource2.trySetException(exc);
                    return;
                }
                if (z2) {
                    boolean z8 = true;
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    new Thread(new z0(24, this.f28585a, countDownLatch)).start();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    ExecutorService executorService = e0.f23271a;
                    boolean z10 = false;
                    try {
                        long nanos = timeUnit.toNanos(2L);
                        long jNanoTime = System.nanoTime() + nanos;
                        while (true) {
                            try {
                                try {
                                    countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                                    break;
                                } catch (InterruptedException unused) {
                                    nanos = jNanoTime - System.nanoTime();
                                    z10 = true;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (z8) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (z10) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z8 = z10;
                    }
                }
                taskCompletionSource2.trySetResult(aVar);
            }
        });
    }
}
