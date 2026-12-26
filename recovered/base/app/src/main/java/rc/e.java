package rc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final oc.a f31567f = oc.a.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpURLConnection f31568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pc.f f31569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f31570c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f31571d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vc.h f31572e;

    public e(HttpURLConnection httpURLConnection, vc.h hVar, pc.f fVar) {
        this.f31568a = httpURLConnection;
        this.f31569b = fVar;
        this.f31572e = hVar;
        fVar.j(httpURLConnection.getURL().toString());
    }

    public final void a() throws IOException {
        long j = this.f31570c;
        pc.f fVar = this.f31569b;
        vc.h hVar = this.f31572e;
        if (j == -1) {
            hVar.d();
            long j10 = hVar.f34281a;
            this.f31570c = j10;
            fVar.f(j10);
        }
        try {
            this.f31568a.connect();
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public final Object b() throws IOException {
        vc.h hVar = this.f31572e;
        i();
        HttpURLConnection httpURLConnection = this.f31568a;
        int responseCode = httpURLConnection.getResponseCode();
        pc.f fVar = this.f31569b;
        fVar.d(responseCode);
        try {
            Object content = httpURLConnection.getContent();
            if (content instanceof InputStream) {
                fVar.g(httpURLConnection.getContentType());
                return new a((InputStream) content, fVar, hVar);
            }
            fVar.g(httpURLConnection.getContentType());
            fVar.h(httpURLConnection.getContentLength());
            fVar.i(hVar.b());
            fVar.b();
            return content;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public final Object c(Class[] clsArr) throws IOException {
        vc.h hVar = this.f31572e;
        i();
        HttpURLConnection httpURLConnection = this.f31568a;
        int responseCode = httpURLConnection.getResponseCode();
        pc.f fVar = this.f31569b;
        fVar.d(responseCode);
        try {
            Object content = httpURLConnection.getContent(clsArr);
            if (content instanceof InputStream) {
                fVar.g(httpURLConnection.getContentType());
                return new a((InputStream) content, fVar, hVar);
            }
            fVar.g(httpURLConnection.getContentType());
            fVar.h(httpURLConnection.getContentLength());
            fVar.i(hVar.b());
            fVar.b();
            return content;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public final InputStream d() {
        HttpURLConnection httpURLConnection = this.f31568a;
        pc.f fVar = this.f31569b;
        i();
        try {
            fVar.d(httpURLConnection.getResponseCode());
        } catch (IOException unused) {
            f31567f.a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = httpURLConnection.getErrorStream();
        return errorStream != null ? new a(errorStream, fVar, this.f31572e) : errorStream;
    }

    public final InputStream e() throws IOException {
        vc.h hVar = this.f31572e;
        i();
        HttpURLConnection httpURLConnection = this.f31568a;
        int responseCode = httpURLConnection.getResponseCode();
        pc.f fVar = this.f31569b;
        fVar.d(responseCode);
        fVar.g(httpURLConnection.getContentType());
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            return inputStream != null ? new a(inputStream, fVar, hVar) : inputStream;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public final boolean equals(Object obj) {
        return this.f31568a.equals(obj);
    }

    public final OutputStream f() throws IOException {
        vc.h hVar = this.f31572e;
        pc.f fVar = this.f31569b;
        try {
            OutputStream outputStream = this.f31568a.getOutputStream();
            return outputStream != null ? new b(outputStream, fVar, hVar) : outputStream;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public final int g() throws IOException {
        i();
        long j = this.f31571d;
        vc.h hVar = this.f31572e;
        pc.f fVar = this.f31569b;
        if (j == -1) {
            long jB = hVar.b();
            this.f31571d = jB;
            fVar.f29925d.x(jB);
        }
        try {
            int responseCode = this.f31568a.getResponseCode();
            fVar.d(responseCode);
            return responseCode;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public final String h() throws IOException {
        HttpURLConnection httpURLConnection = this.f31568a;
        i();
        long j = this.f31571d;
        vc.h hVar = this.f31572e;
        pc.f fVar = this.f31569b;
        if (j == -1) {
            long jB = hVar.b();
            this.f31571d = jB;
            fVar.f29925d.x(jB);
        }
        try {
            String responseMessage = httpURLConnection.getResponseMessage();
            fVar.d(httpURLConnection.getResponseCode());
            return responseMessage;
        } catch (IOException e10) {
            l.c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public final int hashCode() {
        return this.f31568a.hashCode();
    }

    public final void i() {
        long j = this.f31570c;
        pc.f fVar = this.f31569b;
        if (j == -1) {
            vc.h hVar = this.f31572e;
            hVar.d();
            long j10 = hVar.f34281a;
            this.f31570c = j10;
            fVar.f(j10);
        }
        HttpURLConnection httpURLConnection = this.f31568a;
        String requestMethod = httpURLConnection.getRequestMethod();
        if (requestMethod != null) {
            fVar.c(requestMethod);
        } else if (httpURLConnection.getDoOutput()) {
            fVar.c("POST");
        } else {
            fVar.c("GET");
        }
    }

    public final String toString() {
        return this.f31568a.toString();
    }
}
