package pa;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f29840d = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f29841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f29842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f29843c;

    public f(Runnable runnable, Executor executor) {
        this.f29841a = runnable;
        this.f29842b = executor;
    }

    public f() {
        this.f29841a = null;
        this.f29842b = null;
    }
}
