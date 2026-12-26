package cf;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class rf {
    public static long a(String str, long j, int i4) throws IOException {
        if (j > 0 && i4 == 206) {
            if (str == null) {
                str = "";
            }
            if (sg.r.Y(str, "bytes " + j + '-', false)) {
                return j;
            }
        }
        if (i4 == 200) {
            return 0L;
        }
        if (i4 == 408 || i4 == 429 || (500 <= i4 && i4 < 600)) {
            throw new tf(l.c.e(i4, "HTTP "));
        }
        throw new IOException(s.f0.n("Download failed (HTTP ", i4, ")."));
    }

    public static pf b(OkHttpClient client, HttpUrl url, String str, kg.c cVar) {
        kotlin.jvm.internal.m.f(client, "client");
        kotlin.jvm.internal.m.f(url, "url");
        return new pf(url, client, cVar, str, 0);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004e A[RETURN] */
    public static boolean d(IOException iOException) {
        if (!(iOException instanceof tf)) {
            if (iOException instanceof InterruptedIOException) {
                if (kotlin.jvm.internal.m.a(iOException.getMessage(), "Canceled")) {
                    return false;
                }
            } else if (!(iOException instanceof SocketException) && !(iOException instanceof UnknownHostException) && !(iOException instanceof SSLException) && !(iOException instanceof EOFException) && !(iOException instanceof ProtocolException) && !sg.r.Y(iOException.getClass().getName(), "okhttp3.internal.http2.", false)) {
                String message = iOException.getMessage();
                if (message == null) {
                    message = "";
                }
                if (!sg.k.e0(message, "unexpected end of stream", true)) {
                    return false;
                }
            }
        }
        return true;
    }
}
