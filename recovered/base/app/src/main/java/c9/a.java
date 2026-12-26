package c9;

import af.x2;
import android.os.Process;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f3076b;

    public /* synthetic */ a(int i4, Runnable runnable) {
        this.f3075a = i4;
        this.f3076b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3075a) {
            case 0:
                Process.setThreadPriority(0);
                this.f3076b.run();
                break;
            case 1:
                this.f3076b.run();
                break;
            case 2:
                try {
                    this.f3076b.run();
                } catch (Exception e10) {
                    x2.g(e10, "Executor", "Background execution failure.");
                    return;
                }
                break;
            case 3:
                try {
                    this.f3076b.run();
                } catch (RuntimeException e11) {
                    Log.e("ServiceConnMgrImpl", "error caused by ", e11);
                    return;
                }
                break;
            default:
                this.f3076b.run();
                break;
        }
    }

    public String toString() {
        switch (this.f3075a) {
            case 1:
                return this.f3076b.toString();
            case 4:
                return this.f3076b.toString();
            default:
                return super.toString();
        }
    }
}
