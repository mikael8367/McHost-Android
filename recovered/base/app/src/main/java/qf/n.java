package qf;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) throws IOException {
        Request request = realInterceptorChain.f29199e;
        try {
            String str = o.f30856a;
            o.b(request.f29015a.f28962i);
            Request.Builder builderB = request.b();
            builderB.d("X-McHost-Version", "113");
            return realInterceptorChain.b(builderB.a());
        } catch (IllegalArgumentException unused) {
            throw new IOException("Unsafe backend endpoint rejected.");
        }
    }
}
