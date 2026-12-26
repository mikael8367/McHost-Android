package x9;

import android.os.Process;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlockingQueue f35535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35536c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f35537d;

    public g1(h1 h1Var, String str, BlockingQueue blockingQueue) {
        this.f35537d = h1Var;
        w8.z.h(blockingQueue);
        this.f35534a = new Object();
        this.f35535b = blockingQueue;
        setName(str);
    }

    public final void a() {
        h1 h1Var = this.f35537d;
        synchronized (h1Var.E) {
            try {
                if (!this.f35536c) {
                    h1Var.F.release();
                    h1Var.E.notifyAll();
                    if (this == h1Var.f35558c) {
                        h1Var.f35558c = null;
                    } else if (this == h1Var.f35559d) {
                        h1Var.f35559d = null;
                    } else {
                        t0 t0Var = ((j1) h1Var.f20791a).f35599f;
                        j1.l(t0Var);
                        t0Var.f35750f.e("Current scheduler thread is neither worker nor network");
                    }
                    this.f35536c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z2 = false;
        while (!z2) {
            try {
                this.f35537d.F.acquire();
                z2 = true;
            } catch (InterruptedException e10) {
                t0 t0Var = ((j1) this.f35537d.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.E.f(e10, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f35535b;
                f1 f1Var = (f1) blockingQueue.poll();
                if (f1Var != null) {
                    Process.setThreadPriority(true != f1Var.f35521b ? 10 : threadPriority);
                    f1Var.run();
                } else {
                    Object obj = this.f35534a;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f35537d.getClass();
                            try {
                                obj.wait(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS);
                            } catch (InterruptedException e11) {
                                t0 t0Var2 = ((j1) this.f35537d.f20791a).f35599f;
                                j1.l(t0Var2);
                                t0Var2.E.f(e11, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.f35537d.E) {
                        if (this.f35535b.peek() == null) {
                            a();
                            a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            a();
            throw th2;
        }
    }
}
