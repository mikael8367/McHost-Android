package ib;

import android.util.Log;
import androidx.room.h0;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f23720d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f23721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f23722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f23723c;

    public d(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        m.f(backgroundExecutorService, "backgroundExecutorService");
        m.f(blockingExecutorService, "blockingExecutorService");
        this.f23721a = new b(backgroundExecutorService);
        this.f23722b = new b(backgroundExecutorService);
        Tasks.forResult(null);
        this.f23723c = new b(blockingExecutorService);
    }

    public static final void a() {
        if (((Boolean) new h0(0, f23720d, c.class, "isBackgroundThread", "isBackgroundThread()Z", 0, 5).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void b() {
        if (((Boolean) new h0(0, f23720d, c.class, "isBlockingThread", "isBlockingThread()Z", 0, 6).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }
}
