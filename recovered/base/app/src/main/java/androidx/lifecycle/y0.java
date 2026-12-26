package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f1528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f1529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1530c;

    public y0(x registry, n event) {
        kotlin.jvm.internal.m.f(registry, "registry");
        kotlin.jvm.internal.m.f(event, "event");
        this.f1528a = registry;
        this.f1529b = event;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1530c) {
            return;
        }
        this.f1528a.f(this.f1529b);
        this.f1530c = true;
    }
}
