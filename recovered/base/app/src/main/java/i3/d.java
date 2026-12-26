package i3;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23620a;

    public /* synthetic */ d(int i4) {
        this.f23620a = i4;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f23620a) {
            case 0:
                runnable.run();
                break;
            default:
                n.a.w().f28268e.f28270f.execute(runnable);
                break;
        }
    }
}
