package bh;

import java.util.concurrent.Executor;
import ug.a1;
import ug.y;
import zg.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends a1 implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f2868b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f2869c;

    static {
        l lVar = l.f2882b;
        int i4 = t.f37553a;
        if (64 >= i4) {
            i4 = 64;
        }
        f2869c = lVar.o0(zg.b.l(i4, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        l0(ag.i.f965a, runnable);
    }

    @Override // ug.y
    public final void l0(ag.h hVar, Runnable runnable) {
        f2869c.l0(hVar, runnable);
    }

    @Override // ug.y
    public final void m0(ag.h hVar, Runnable runnable) {
        f2869c.m0(hVar, runnable);
    }

    @Override // ug.y
    public final y o0(int i4) {
        return l.f2882b.o0(1);
    }

    @Override // ug.y
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // ug.a1
    public final Executor p0() {
        return this;
    }
}
