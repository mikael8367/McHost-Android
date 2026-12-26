package n4;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f28389a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f28390b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f28391c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f28392d;

    public static void b(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                l.c.t(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void a(AutoCloseable closeable) {
        m.f(closeable, "closeable");
        if (this.f28392d) {
            b(closeable);
            return;
        }
        synchronized (this.f28389a) {
            this.f28391c.add(closeable);
        }
    }
}
