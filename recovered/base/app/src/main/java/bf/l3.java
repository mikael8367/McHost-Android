package bf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l3 extends WebSocketListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p3 f2550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f2553d;

    public l3(p3 p3Var, long j, String str, g3 g3Var) {
        this.f2550a = p3Var;
        this.f2551b = j;
        this.f2552c = str;
        this.f2553d = g3Var;
    }

    @Override // okhttp3.WebSocketListener
    public final void a(String str, RealWebSocket ws) {
        kotlin.jvm.internal.m.f(ws, "ws");
        p3 p3Var = this.f2550a;
        p3.a(p3Var, this.f2551b, this.f2552c, new k2(p3Var, 9));
    }

    @Override // okhttp3.WebSocketListener
    public final void b(RealWebSocket realWebSocket, int i4, String str) {
        realWebSocket.e(i4, null);
        p3 p3Var = this.f2550a;
        p3.a(p3Var, this.f2551b, this.f2552c, new k2(p3Var, 7));
    }

    @Override // okhttp3.WebSocketListener
    public final void c(RealWebSocket realWebSocket, Exception exc, Response response) {
        p3 p3Var = this.f2550a;
        p3.a(p3Var, this.f2551b, this.f2552c, new k2(p3Var, 8));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    @Override // okhttp3.WebSocketListener
    public final void d(String str, RealWebSocket realWebSocket) {
        String str2;
        Object objI;
        byte[] bytes = str.getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        if (bytes.length <= 65536) {
            p3 p3Var = this.f2550a;
            p3.a(p3Var, this.f2551b, this.f2552c, new af.j0(this, str, this.f2553d, p3Var, realWebSocket, 5));
            return;
        }
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.t_1a3721ccb8);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str2 = (String) objI;
            if (str2 == null) {
                str2 = "Oversized";
            }
        } else {
            str2 = "Oversized";
        }
        realWebSocket.e(1009, str2);
    }

    @Override // okhttp3.WebSocketListener
    public final void e(WebSocket webSocket, Response response) {
        p3 p3Var = this.f2550a;
        p3.a(p3Var, this.f2551b, this.f2552c, new k2(p3Var, 6));
    }
}
