package pa;

import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends AtomicReference implements Executor, Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f29853e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j7 f29854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f29855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f29856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Thread f29857d;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (get() == f0.f29845b) {
            this.f29855b = null;
            this.f29854a = null;
            return;
        }
        this.f29857d = Thread.currentThread();
        try {
            j7 j7Var = this.f29854a;
            Objects.requireNonNull(j7Var);
            k9.e eVar = (k9.e) j7Var.f16543c;
            if (((Thread) eVar.f25506b) == this.f29857d) {
                this.f29854a = null;
                if (((Runnable) eVar.f25507c) != null) {
                    throw new IllegalStateException();
                }
                eVar.f25507c = runnable;
                Executor executor = this.f29855b;
                Objects.requireNonNull(executor);
                eVar.f25508d = executor;
                this.f29855b = null;
            } else {
                Executor executor2 = this.f29855b;
                Objects.requireNonNull(executor2);
                this.f29855b = null;
                this.f29856c = runnable;
                executor2.execute(this);
            }
            this.f29857d = null;
        } catch (Throwable th2) {
            this.f29857d = null;
            throw th2;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread != this.f29857d) {
            Runnable runnable = this.f29856c;
            Objects.requireNonNull(runnable);
            this.f29856c = null;
            runnable.run();
            return;
        }
        k9.e eVar = new k9.e(12);
        eVar.f25506b = threadCurrentThread;
        j7 j7Var = this.f29854a;
        Objects.requireNonNull(j7Var);
        j7Var.f16543c = eVar;
        this.f29854a = null;
        try {
            Runnable runnable2 = this.f29856c;
            Objects.requireNonNull(runnable2);
            this.f29856c = null;
            runnable2.run();
            while (true) {
                Runnable runnable3 = (Runnable) eVar.f25507c;
                if (runnable3 == null || (executor = (Executor) eVar.f25508d) == null) {
                    break;
                }
                eVar.f25507c = null;
                eVar.f25508d = null;
                executor.execute(runnable3);
            }
            eVar.f25506b = null;
        } catch (Throwable th2) {
            eVar.f25506b = null;
            throw th2;
        }
    }
}
