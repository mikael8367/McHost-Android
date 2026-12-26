package com.google.android.gms.internal.measurement;

import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends u2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f17435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f17436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f17437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReference f17438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicLong f17439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f17440h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile u2 f17441b;

    static {
        String str = Build.FINGERPRINT;
        f17435c = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        f17436d = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        f17437e = "eng".equals(str3) || "userdebug".equals(str3);
        f17438f = new AtomicReference();
        f17439g = new AtomicLong();
        f17440h = new ConcurrentLinkedQueue();
    }

    public static void m() {
        while (true) {
            l lVar = (l) f17440h.poll();
            if (lVar == null) {
                return;
            }
            f17439g.getAndDecrement();
            m mVar = lVar.f17399a;
            tg tgVar = lVar.f17400b;
            xg xgVar = tgVar.f17666c;
            if ((xgVar != null && Boolean.TRUE.equals(xgVar.j(wg.f17773g))) || mVar.e(tgVar.f17664a)) {
                mVar.f(tgVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final boolean e(Level level) {
        return this.f17441b == null || this.f17441b.e(level);
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final void f(tg tgVar) {
        if (this.f17441b != null) {
            this.f17441b.f(tgVar);
            return;
        }
        if (f17439g.incrementAndGet() > 20) {
            f17440h.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        f17440h.offer(new l(this, tgVar));
        if (this.f17441b != null) {
            m();
        }
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final void i(RuntimeException runtimeException, tg tgVar) {
        if (this.f17441b != null) {
            this.f17441b.i(runtimeException, tgVar);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
