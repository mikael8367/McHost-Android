package pa;

import cf.c1;
import cf.ii;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 {
    public static a a(ListenableFuture listenableFuture, Class cls, z zVar, Executor executor) {
        int i4 = c.H;
        a aVar = new a(listenableFuture, cls, zVar);
        listenableFuture.a(aVar, c1.n(executor, aVar));
        return aVar;
    }

    public static Object b(Future future) {
        Object obj;
        if (!future.isDone()) {
            throw new IllegalStateException(ii.s("Future was expected to be done: %s", future));
        }
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th2) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static o0 c(Exception exc) {
        o0 o0Var = new o0();
        o0Var.o(exc);
        return o0Var;
    }

    public static p0 d(Object obj) {
        return obj == null ? p0.f29868b : new p0(obj);
    }

    public static ListenableFuture e(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        l0 l0Var = new l0();
        l0Var.D = listenableFuture;
        listenableFuture.a(l0Var, d0.f29830a);
        return l0Var;
    }

    public static t f(ListenableFuture listenableFuture, ka.d dVar, Executor executor) {
        int i4 = u.G;
        t tVar = new t(listenableFuture, dVar);
        listenableFuture.a(tVar, c1.n(executor, tVar));
        return tVar;
    }

    public static s g(ListenableFuture listenableFuture, z zVar, Executor executor) {
        int i4 = u.G;
        executor.getClass();
        s sVar = new s(listenableFuture, zVar);
        listenableFuture.a(sVar, c1.n(executor, sVar));
        return sVar;
    }
}
