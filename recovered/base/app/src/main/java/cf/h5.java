package cf;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f3850a = th.F("UnknownHostException", "SocketTimeoutException", "SocketException", "ConnectException", "SSLException", "SSLHandshakeException", "Connection reset", "connect timed out", "Read timed out", "failed to download", "These libraries failed to download", "Could not resolve", "Error downloading", "Downloading library failed", "Server returned HTTP response code: 5", "Server returned HTTP response code: 429", "unexpected end of stream", "Premature EOF", "No route to host", "Network is unreachable", "stream was reset", "Failed to validate checksums", "Checksum validation failed", "Failed to download");

    public static boolean a(String str) {
        List list = f3850a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (sg.k.e0(str, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }
}
