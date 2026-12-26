package okhttp3.internal.http;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HttpMethod f29194a = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean a(String method) {
        m.f(method, "method");
        return (method.equals("GET") || method.equals("HEAD")) ? false : true;
    }
}
