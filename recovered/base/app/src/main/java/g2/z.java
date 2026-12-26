package g2;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f21897b;

    public /* synthetic */ z(int i4, Runnable runnable) {
        this.f21896a = i4;
        this.f21897b = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.f21896a) {
            case 0:
                this.f21897b.run();
                break;
            default:
                this.f21897b.run();
                break;
        }
    }
}
