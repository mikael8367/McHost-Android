package bh;

import java.util.concurrent.TimeUnit;
import zg.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f2877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f2879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f2880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f2881f;

    static {
        String property;
        int i4 = t.f37553a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f2876a = property;
        f2877b = zg.b.k("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i10 = t.f37553a;
        if (i10 < 2) {
            i10 = 2;
        }
        f2878c = zg.b.l(i10, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f2879d = zg.b.l(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f2880e = TimeUnit.SECONDS.toNanos(zg.b.k("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f2881f = g.f2871a;
    }
}
