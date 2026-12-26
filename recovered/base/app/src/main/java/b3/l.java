package b3;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f1944b;

    public /* synthetic */ l(Handler handler, int i4) {
        this.f1943a = i4;
        this.f1944b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f1943a) {
            case 0:
                runnable.getClass();
                Handler handler = this.f1944b;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                this.f1944b.post(runnable);
                return;
        }
    }
}
