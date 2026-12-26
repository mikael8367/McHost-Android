package okhttp3.internal.platform.android;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CloseGuard {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f29432d = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f29433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f29434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f29435c;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    public CloseGuard(Method method, Method method2, Method method3) {
        this.f29433a = method;
        this.f29434b = method2;
        this.f29435c = method3;
    }
}
