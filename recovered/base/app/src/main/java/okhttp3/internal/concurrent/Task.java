package okhttp3.internal.concurrent;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TaskQueue f29085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29086d;

    public Task(String name, boolean z2) {
        m.f(name, "name");
        this.f29083a = name;
        this.f29084b = z2;
        this.f29086d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f29083a;
    }
}
