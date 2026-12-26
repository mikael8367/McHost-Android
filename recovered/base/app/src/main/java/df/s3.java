package df;

import com.mcdroid.util.NativeProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20176a;

    @Override // java.lang.Runnable
    public final void run() {
        for (int i4 = 0; i4 < 20 && NativeProcess.f18789a.nativeWaitpid(this.f20176a) == Integer.MIN_VALUE; i4++) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }
}
