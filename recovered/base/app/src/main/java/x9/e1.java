package x9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f35509b;

    public e1(h1 h1Var, String str) {
        this.f35509b = h1Var;
        this.f35508a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th2) {
        t0 t0Var = ((j1) this.f35509b.f20791a).f35599f;
        j1.l(t0Var);
        t0Var.f35750f.f(th2, this.f35508a);
    }
}
