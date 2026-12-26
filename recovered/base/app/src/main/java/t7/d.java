package t7;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f32873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CountDownLatch f32875c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32876d = false;

    public d(b bVar, long j) {
        this.f32873a = new WeakReference(bVar);
        this.f32874b = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        b bVar;
        WeakReference weakReference = this.f32873a;
        try {
            if (this.f32875c.await(this.f32874b, TimeUnit.MILLISECONDS) || (bVar = (b) weakReference.get()) == null) {
                return;
            }
            bVar.c();
            this.f32876d = true;
        } catch (InterruptedException unused) {
            b bVar2 = (b) weakReference.get();
            if (bVar2 != null) {
                bVar2.c();
                this.f32876d = true;
            }
        }
    }
}
