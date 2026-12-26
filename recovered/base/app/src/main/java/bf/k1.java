package bf;

import android.util.Log;
import okhttp3.Response;
import okhttp3.WebSocketListener;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 extends WebSocketListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f2521a;

    public k1(c2 c2Var) {
        this.f2521a = c2Var;
    }

    @Override // okhttp3.WebSocketListener
    public final void a(String str, RealWebSocket ws) {
        kotlin.jvm.internal.m.f(ws, "ws");
        c2 c2Var = this.f2521a;
        if (c2Var.j == ws) {
            c2Var.j = null;
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void b(RealWebSocket realWebSocket, int i4, String str) {
        Log.i("McHostRemote", "Host channel closing: " + i4);
        realWebSocket.e(i4, null);
        c2 c2Var = this.f2521a;
        if (c2Var.j == realWebSocket) {
            c2Var.j = null;
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void c(RealWebSocket realWebSocket, Exception exc, Response response) {
        StringBuilder sb2 = new StringBuilder("Host channel failed: ");
        sb2.append(exc.getClass().getSimpleName());
        sb2.append(", HTTP ");
        sb2.append(response != null ? Integer.valueOf(response.f29035d) : null);
        Log.w("McHostRemote", sb2.toString());
        c2 c2Var = this.f2521a;
        if (c2Var.j == realWebSocket) {
            c2Var.j = null;
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void d(String str, RealWebSocket realWebSocket) {
        if (str.length() > 8192) {
            realWebSocket.e(1009, "Frame too large");
        } else {
            c2 c2Var = this.f2521a;
            ug.e0.D(c2Var.f2372g, null, null, new j1(str, c2Var, (ag.c) null), 3);
        }
    }
}
