package s5;

import cf.hj;
import com.google.android.gms.internal.ads.yo0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import lf.p3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f31984a;

    static {
        String strG = r5.v.g("WorkerWrapper");
        kotlin.jvm.internal.m.e(strG, "tagWithPrefix(\"WorkerWrapper\")");
        f31984a = strG;
    }

    public static final Object a(ListenableFuture listenableFuture, r5.u uVar, cg.i iVar) {
        Object obj;
        try {
            if (!listenableFuture.isDone()) {
                ug.m mVar = new ug.m(1, hj.l(iVar));
                mVar.s();
                listenableFuture.a(new yo0(28, listenableFuture, mVar), r5.l.f31470a);
                mVar.u(new p3(16, uVar, listenableFuture));
                Object objR = mVar.r();
                bg.a aVar = bg.a.f2840a;
                return objR;
            }
            boolean z2 = false;
            while (true) {
                try {
                    obj = listenableFuture.get();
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
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            kotlin.jvm.internal.m.c(cause);
            throw cause;
        }
    }
}
