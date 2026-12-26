package rc;

import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ResponseHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ResponseHandler f31573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vc.h f31574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pc.f f31575c;

    public f(ResponseHandler responseHandler, vc.h hVar, pc.f fVar) {
        this.f31573a = responseHandler;
        this.f31574b = hVar;
        this.f31575c = fVar;
    }

    @Override // org.apache.http.client.ResponseHandler
    public final Object handleResponse(HttpResponse httpResponse) {
        this.f31575c.i(this.f31574b.b());
        this.f31575c.d(httpResponse.getStatusLine().getStatusCode());
        Long lA = h.a(httpResponse);
        if (lA != null) {
            this.f31575c.h(lA.longValue());
        }
        String strB = h.b(httpResponse);
        if (strB != null) {
            this.f31575c.g(strB);
        }
        this.f31575c.b();
        return this.f31573a.handleResponse(httpResponse);
    }
}
