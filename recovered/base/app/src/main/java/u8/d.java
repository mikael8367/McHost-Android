package u8;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d f33348b = new d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d f33349c = new d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d f33350d = new d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33351a;

    public /* synthetic */ d(int i4) {
        this.f33351a = i4;
    }

    @Override // java.util.concurrent.Executor
    public final /* synthetic */ void execute(Runnable runnable) {
        switch (this.f33351a) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
