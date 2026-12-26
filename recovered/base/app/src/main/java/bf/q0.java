package bf;

import cf.n5;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;
import kotlin.jvm.internal.m;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.EventListener$Companion$NONE$1;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocketListener;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection$newWebSocketStreams$1;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONObject;
import pg.g;
import sg.k;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f2674a;

    public q0(OkHttpClient shared) {
        kotlin.jvm.internal.m.f(shared, "shared");
        this.f2674a = qf.o.a(shared);
    }

    public static String d() {
        ab.d dVar = FirebaseAuth.getInstance().f18329f;
        if (dVar != null) {
            return dVar.f333b.f387a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, JSONObject jSONObject, ag.c cVar) {
        m0 m0Var;
        if (cVar instanceof m0) {
            m0Var = (m0) cVar;
            int i4 = m0Var.f2562c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                m0Var.f2562c = i4 - Integer.MIN_VALUE;
            } else {
                m0Var = new m0(this, cVar);
            }
        } else {
            m0Var = new m0(this, cVar);
        }
        Object objP = m0Var.f2560a;
        bg.a aVar = bg.a.f2840a;
        int i10 = m0Var.f2562c;
        if (i10 == 0) {
            n5.y(objP);
            bh.e eVar = ug.p0.f33590a;
            bh.d dVar = bh.d.f2868b;
            n0 n0Var = new n0(this, str, jSONObject, null);
            m0Var.f2562c = 1;
            objP = ug.e0.P(dVar, n0Var, m0Var);
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objP);
        }
        kotlin.jvm.internal.m.e(objP, "withContext(...)");
        return objP;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String input, cg.c cVar) {
        o0 o0Var;
        if (cVar instanceof o0) {
            o0Var = (o0) cVar;
            int i4 = o0Var.f2613d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o0Var.f2613d = i4 - Integer.MIN_VALUE;
            } else {
                o0Var = new o0(this, cVar);
            }
        } else {
            o0Var = new o0(this, cVar);
        }
        Object objD = o0Var.f2611b;
        bg.a aVar = bg.a.f2840a;
        int i10 = o0Var.f2613d;
        if (i10 == 0) {
            n5.y(objD);
            Pattern patternCompile = Pattern.compile("[a-z/-]+[a-f0-9-]*");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            kotlin.jvm.internal.m.f(input, "input");
            if (!patternCompile.matcher(input).matches()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ab.d dVar = FirebaseAuth.getInstance().f18329f;
            if (dVar == null) {
                throw new b1("SIGN_IN_REQUIRED");
            }
            Task taskE = dVar.e(false);
            kotlin.jvm.internal.m.e(taskE, "getIdToken(...)");
            o0Var.f2610a = input;
            o0Var.f2613d = 1;
            objD = s5.r.d(taskE, o0Var);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            input = o0Var.f2610a;
            n5.y(objD);
        }
        String str = ((za.k) objD).f37080a;
        if (str == null) {
            throw new b1("SIGN_IN_REQUIRED");
        }
        Request.Builder builder = new Request.Builder();
        builder.g(qf.o.f30856a + "/remote/v1/" + input);
        builder.d("Authorization", "Bearer ".concat(str));
        return builder;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(String str, WebSocketListener webSocketListener, cg.c cVar) {
        p0 p0Var;
        WebSocketListener listener;
        OkHttpClient okHttpClient;
        if (cVar instanceof p0) {
            p0Var = (p0) cVar;
            int i4 = p0Var.f2635e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                p0Var.f2635e = i4 - Integer.MIN_VALUE;
            } else {
                p0Var = new p0(this, cVar);
            }
        } else {
            p0Var = new p0(this, cVar);
        }
        Object obj = p0Var.f2633c;
        Object obj2 = bg.a.f2840a;
        int i10 = p0Var.f2635e;
        if (i10 == 0) {
            n5.y(obj);
            p0Var.f2631a = webSocketListener;
            OkHttpClient okHttpClient2 = this.f2674a;
            p0Var.f2632b = okHttpClient2;
            p0Var.f2635e = 1;
            Object objB = b(str, p0Var);
            if (objB == obj2) {
                return obj2;
            }
            listener = webSocketListener;
            obj = objB;
            okHttpClient = okHttpClient2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            okHttpClient = p0Var.f2632b;
            WebSocketListener webSocketListener2 = p0Var.f2631a;
            n5.y(obj);
            listener = webSocketListener2;
        }
        Request requestA = ((Request.Builder) obj).a();
        okHttpClient.getClass();
        kotlin.jvm.internal.m.f(listener, "listener");
        final RealWebSocket realWebSocket = new RealWebSocket(TaskRunner.f29096i, requestA, listener, new Random(), 0, okHttpClient.V);
        if (requestA.f29017c.a("Sec-WebSocket-Extensions") != null) {
            realWebSocket.j(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return realWebSocket;
        }
        OkHttpClient.Builder builderC = okHttpClient.c();
        EventListener$Companion$NONE$1 eventListener = EventListener.f28940a;
        kotlin.jvm.internal.m.f(eventListener, "eventListener");
        builderC.f28988e = new b7.b(eventListener, 24);
        List protocols = RealWebSocket.f29463w;
        kotlin.jvm.internal.m.f(protocols, "protocols");
        ArrayList arrayListP0 = wf.m.P0(protocols);
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (!arrayListP0.contains(protocol) && !arrayListP0.contains(Protocol.HTTP_1_1)) {
            throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayListP0).toString());
        }
        if (arrayListP0.contains(protocol) && arrayListP0.size() > 1) {
            throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayListP0).toString());
        }
        if (arrayListP0.contains(Protocol.HTTP_1_0)) {
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayListP0).toString());
        }
        if (arrayListP0.contains(null)) {
            throw new IllegalArgumentException("protocols must not contain null");
        }
        arrayListP0.remove(Protocol.SPDY_3);
        if (!arrayListP0.equals(builderC.f29000r)) {
            builderC.A = null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayListP0);
        kotlin.jvm.internal.m.e(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
        builderC.f29000r = listUnmodifiableList;
        OkHttpClient okHttpClient3 = new OkHttpClient(builderC);
        Request.Builder builderB = requestA.b();
        builderB.d("Upgrade", "websocket");
        builderB.d("Connection", "Upgrade");
        builderB.d("Sec-WebSocket-Key", realWebSocket.f29469f);
        builderB.d("Sec-WebSocket-Version", "13");
        builderB.d("Sec-WebSocket-Extensions", "permessage-deflate");
        final Request requestA2 = builderB.a();
        RealCall realCall = new RealCall(okHttpClient3, requestA2, true);
        realWebSocket.f29470g = realCall;
        realCall.k(new Callback() { // from class: okhttp3.internal.ws.RealWebSocket$connect$1
            @Override // okhttp3.Callback
            public final void onFailure(Call call, IOException iOException) {
                realWebSocket.j(iOException, null);
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00d0 A[PHI: r11 r13 r15
              0x00d0: PHI (r11v4 java.lang.Integer) = (r11v3 java.lang.Integer), (r11v8 java.lang.Integer) binds: [B:54:0x00ff, B:36:0x00c5] A[DONT_GENERATE, DONT_INLINE]
              0x00d0: PHI (r13v7 java.lang.Integer) = (r13v5 java.lang.Integer), (r13v3 java.lang.Integer) binds: [B:54:0x00ff, B:36:0x00c5] A[DONT_GENERATE, DONT_INLINE]
              0x00d0: PHI (r15v15 boolean) = (r15v9 boolean), (r15v18 boolean) binds: [B:54:0x00ff, B:36:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:77:0x0151  */
            /* JADX WARN: Code duplicated, block: B:95:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // okhttp3.Callback
            public final void onResponse(Call call, Response response) {
                RealWebSocket realWebSocket2;
                String strSubstring;
                Exchange exchange = response.I;
                try {
                    realWebSocket.i(response, exchange);
                    RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1C = exchange.c();
                    WebSocketExtensions.Companion companion = WebSocketExtensions.f29496g;
                    Headers headers = response.f29037f;
                    companion.getClass();
                    int size = headers.size();
                    int i11 = 0;
                    int i12 = 0;
                    boolean z2 = false;
                    boolean z8 = false;
                    boolean z10 = false;
                    boolean z11 = false;
                    Integer numA0 = null;
                    Integer numA1 = null;
                    while (i12 < size) {
                        if (r.R(headers.d(i12), "Sec-WebSocket-Extensions")) {
                            String strG = headers.g(i12);
                            int i13 = i11;
                            while (true) {
                                int i14 = 1;
                                if (i13 >= strG.length()) {
                                    break;
                                }
                                size = size;
                                int iG = Util.g(strG, ',', i13, i11, 4);
                                int iE = Util.e(strG, ';', i13, iG);
                                String strZ = Util.z(i13, iE, strG);
                                int i15 = iE + 1;
                                if (strZ.equalsIgnoreCase("permessage-deflate")) {
                                    if (z2) {
                                        z11 = true;
                                    }
                                    i13 = i15;
                                    while (i13 < iG) {
                                        int iE2 = Util.e(strG, ';', i13, iG);
                                        int iE3 = Util.e(strG, '=', i13, iE2);
                                        String strZ2 = Util.z(i13, iE3, strG);
                                        if (iE3 < iE2) {
                                            String strZ3 = Util.z(iE3 + 1, iE2, strG);
                                            iG = iG;
                                            strG = strG;
                                            if (strZ3.length() >= 2 && k.I0("\"", strZ3) && k.i0(strZ3, "\"")) {
                                                strSubstring = strZ3.substring(i14, strZ3.length() - 1);
                                                m.e(strSubstring, "substring(...)");
                                            } else {
                                                strSubstring = strZ3;
                                            }
                                        } else {
                                            iG = iG;
                                            strG = strG;
                                            strSubstring = null;
                                        }
                                        i13 = iE2 + 1;
                                        if (strZ2.equalsIgnoreCase("client_max_window_bits")) {
                                            if (numA0 != null) {
                                                z11 = true;
                                            }
                                            numA0 = strSubstring != null ? r.a0(strSubstring) : null;
                                            if (numA0 == null) {
                                                z11 = true;
                                            }
                                        } else if (strZ2.equalsIgnoreCase("client_no_context_takeover")) {
                                            if (z8) {
                                                z11 = true;
                                            }
                                            if (strSubstring != null) {
                                                z11 = true;
                                            }
                                            z8 = true;
                                        } else {
                                            if (strZ2.equalsIgnoreCase("server_max_window_bits")) {
                                                if (numA1 != null) {
                                                    z11 = true;
                                                }
                                                numA1 = strSubstring != null ? r.a0(strSubstring) : null;
                                                if (numA1 == null) {
                                                }
                                            } else if (strZ2.equalsIgnoreCase("server_no_context_takeover")) {
                                                if (z10) {
                                                    z11 = true;
                                                }
                                                if (strSubstring != null) {
                                                    z11 = true;
                                                }
                                                z10 = true;
                                            }
                                            z11 = true;
                                        }
                                        i14 = 1;
                                    }
                                    i11 = 0;
                                    z2 = true;
                                } else {
                                    i13 = i15;
                                    i11 = 0;
                                    z11 = true;
                                }
                            }
                        }
                        i12++;
                        size = size;
                        i11 = 0;
                    }
                    realWebSocket.f29467d = new WebSocketExtensions(z2, numA0, z8, numA1, z10, z11);
                    if (z11 || numA0 != null) {
                        realWebSocket2 = realWebSocket;
                        synchronized (realWebSocket2) {
                            realWebSocket2.f29477o.clear();
                            realWebSocket2.e(1010, "unexpected Sec-WebSocket-Extensions in response header");
                        }
                    } else if (numA1 != null) {
                        g gVar = new g(8, 15, 1);
                        int iIntValue = numA1.intValue();
                        if (8 > iIntValue || iIntValue > gVar.f29948b) {
                            realWebSocket2 = realWebSocket;
                            synchronized (realWebSocket2) {
                                realWebSocket2.f29477o.clear();
                                realWebSocket2.e(1010, "unexpected Sec-WebSocket-Extensions in response header");
                            }
                        }
                    }
                    try {
                        realWebSocket.k(Util.f29074h + " WebSocket " + requestA2.f29015a.h(), realConnection$newWebSocketStreams$1C);
                        RealWebSocket realWebSocket3 = realWebSocket;
                        realWebSocket3.f29464a.e(realWebSocket3, response);
                        realWebSocket.l();
                    } catch (Exception e10) {
                        realWebSocket.j(e10, null);
                    }
                } catch (IOException e11) {
                    realWebSocket.j(e11, response);
                    Util.c(response);
                    if (exchange != null) {
                        exchange.a(true, true, null);
                    }
                }
            }
        });
        return realWebSocket;
    }
}
