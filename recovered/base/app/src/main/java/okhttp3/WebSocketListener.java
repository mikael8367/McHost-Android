package okhttp3;

import kotlin.jvm.internal.m;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WebSocketListener {
    public void a(String str, RealWebSocket webSocket) {
        m.f(webSocket, "webSocket");
    }

    public void d(String str, RealWebSocket realWebSocket) {
    }

    public void e(WebSocket webSocket, Response response) {
    }

    public void b(RealWebSocket realWebSocket, int i4, String str) {
    }

    public void c(RealWebSocket realWebSocket, Exception exc, Response response) {
    }
}
