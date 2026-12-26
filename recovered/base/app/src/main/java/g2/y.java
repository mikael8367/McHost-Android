package g2;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Choreographer f21895a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f21895a.postFrameCallback(new z(0, runnable));
    }
}
