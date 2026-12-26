package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.jvm.internal.m;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConnectInterceptor f29106a = new ConnectInterceptor();

    private ConnectInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) throws IOException {
        RealCall realCall = realInterceptorChain.f29195a;
        synchronized (realCall) {
            try {
                if (!realCall.K) {
                    throw new IllegalStateException("released");
                }
                if (realCall.J) {
                    throw new IllegalStateException("Check failed.");
                }
                if (realCall.I) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ExchangeFinder exchangeFinder = realCall.E;
        m.c(exchangeFinder);
        OkHttpClient okHttpClient = realCall.f29136a;
        try {
            Exchange exchange = new Exchange(realCall, realCall.f29140e, exchangeFinder, exchangeFinder.a(realInterceptorChain.f29200f, realInterceptorChain.f29201g, realInterceptorChain.f29202h, okHttpClient.f28983f, !m.a(realInterceptorChain.f29199e.f29016b, "GET")).j(okHttpClient, realInterceptorChain));
            realCall.H = exchange;
            realCall.M = exchange;
            synchronized (realCall) {
                realCall.I = true;
                realCall.J = true;
            }
            if (realCall.L) {
                throw new IOException("Canceled");
            }
            return RealInterceptorChain.a(realInterceptorChain, 0, exchange, null, 61).b(realInterceptorChain.f29199e);
        } catch (IOException e10) {
            exchangeFinder.c(e10);
            throw new RouteException(e10);
        } catch (RouteException e11) {
            exchangeFinder.c(e11.f29175b);
            throw e11;
        }
    }
}
