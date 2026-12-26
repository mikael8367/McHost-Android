package cb;

import android.os.StrictMode;
import androidx.room.z0;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f3085e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f3086a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f3089d;

    public a(String str, int i4, StrictMode.ThreadPolicy threadPolicy) {
        this.f3087b = str;
        this.f3088c = i4;
        this.f3089d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f3085e.newThread(new z0(this, runnable));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(this.f3087b + " Thread #" + this.f3086a.getAndIncrement());
        return threadNewThread;
    }
}
