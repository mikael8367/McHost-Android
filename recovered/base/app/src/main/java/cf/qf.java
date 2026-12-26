package cf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class qf extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4707a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpURLConnection f4708b;

    /* JADX WARN: Illegal instructions before constructor call */
    public qf(HttpURLConnection httpURLConnection) {
        InputStream errorStream;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        super(errorStream);
        this.f4708b = httpURLConnection;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f4707a) {
            case 0:
                HttpURLConnection httpURLConnection = this.f4708b;
                try {
                    super.close();
                    return;
                } finally {
                    httpURLConnection.disconnect();
                }
            default:
                super.close();
                this.f4708b.disconnect();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf(HttpURLConnection httpURLConnection, InputStream inputStream) {
        super(inputStream);
        this.f4708b = httpURLConnection;
    }
}
