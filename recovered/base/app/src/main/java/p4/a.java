package p4;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.ads.cr0;
import h8.n;
import java.util.concurrent.atomic.AtomicBoolean;
import r8.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Handler f29627f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f29632e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f29629b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f29630c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f29631d = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f29628a = new b(this, new n(this, 1));

    public a(d dVar) {
        this.f29632e = dVar;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (a.class) {
            try {
                if (f29627f == null) {
                    f29627f = new Handler(Looper.getMainLooper());
                }
                handler = f29627f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        handler.post(new cr0(22, this, obj, false));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29632e.b();
    }
}
