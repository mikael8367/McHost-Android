package bb;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements yb.c, yb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f2263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cb.l f2264c;

    public n() {
        cb.l lVar = cb.l.f3122a;
        this.f2262a = new HashMap();
        this.f2263b = new ArrayDeque();
        this.f2264c = lVar;
    }

    public final synchronized void a(Executor executor, yb.a aVar) {
        try {
            executor.getClass();
            if (!this.f2262a.containsKey(e0.class)) {
                this.f2262a.put(e0.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f2262a.get(e0.class)).put(aVar, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
