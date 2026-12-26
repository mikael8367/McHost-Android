package androidx.lifecycle;

import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {
    private final n4.c impl = new n4.c();

    public final void addCloseable(String key, AutoCloseable closeable) {
        AutoCloseable autoCloseable;
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(closeable, "closeable");
        n4.c cVar = this.impl;
        if (cVar != null) {
            if (cVar.f28392d) {
                n4.c.b(closeable);
                return;
            }
            synchronized (cVar.f28389a) {
                autoCloseable = (AutoCloseable) cVar.f28390b.put(key, closeable);
            }
            n4.c.b(autoCloseable);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        n4.c cVar = this.impl;
        if (cVar != null && !cVar.f28392d) {
            cVar.f28392d = true;
            synchronized (cVar.f28389a) {
                try {
                    Iterator it = cVar.f28390b.values().iterator();
                    while (it.hasNext()) {
                        n4.c.b((AutoCloseable) it.next());
                    }
                    Iterator it2 = cVar.f28391c.iterator();
                    while (it2.hasNext()) {
                        n4.c.b((AutoCloseable) it2.next());
                    }
                    cVar.f28391c.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String key) {
        T t10;
        kotlin.jvm.internal.m.f(key, "key");
        n4.c cVar = this.impl;
        if (cVar == null) {
            return null;
        }
        synchronized (cVar.f28389a) {
            t10 = (T) cVar.f28390b.get(key);
        }
        return t10;
    }

    public void addCloseable(AutoCloseable closeable) {
        kotlin.jvm.internal.m.f(closeable, "closeable");
        n4.c cVar = this.impl;
        if (cVar != null) {
            cVar.a(closeable);
        }
    }

    public /* synthetic */ void addCloseable(Closeable closeable) {
        kotlin.jvm.internal.m.f(closeable, "closeable");
        n4.c cVar = this.impl;
        if (cVar != null) {
            cVar.a(closeable);
        }
    }

    public void onCleared() {
    }
}
