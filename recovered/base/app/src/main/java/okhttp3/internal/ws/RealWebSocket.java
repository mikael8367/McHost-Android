package okhttp3.internal.ws;

import a4.a;
import cf.th;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import kj.d;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection$newWebSocketStreams$1;
import ph.h;
import ph.i;
import ph.j;
import ph.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final List f29463w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebSocketListener f29464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Random f29465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WebSocketExtensions f29467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f29468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f29469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RealCall f29470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Task f29471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WebSocketReader f29472i;
    public WebSocketWriter j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TaskQueue f29473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f29474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public RealConnection$newWebSocketStreams$1 f29475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayDeque f29476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayDeque f29477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f29478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f29479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f29480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f29481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f29482t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f29483u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f29484v;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Close {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k f29486b;

        public Close(int i4, k kVar) {
            this.f29485a = i4;
            this.f29486b = kVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Message {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f29487a;

        public Message(k kVar) {
            this.f29487a = kVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static abstract class Streams implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f29488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i f29489b;

        public Streams(j source, i sink) {
            m.f(source, "source");
            m.f(sink, "sink");
            this.f29488a = source;
            this.f29489b = sink;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class WriterTask extends Task {
        public WriterTask() {
            super(c.n(new StringBuilder(), RealWebSocket.this.f29474l, " writer"), true);
        }

        @Override // okhttp3.internal.concurrent.Task
        public final long a() {
            RealWebSocket realWebSocket = RealWebSocket.this;
            try {
                return realWebSocket.n() ? 0L : -1L;
            } catch (IOException e10) {
                realWebSocket.j(e10, null);
                return -1L;
            }
        }
    }

    static {
        new Companion(0);
        f29463w = th.E(Protocol.HTTP_1_1);
    }

    public RealWebSocket(TaskRunner taskRunner, Request request, WebSocketListener webSocketListener, Random random, long j, long j10) {
        m.f(taskRunner, "taskRunner");
        this.f29464a = webSocketListener;
        this.f29465b = random;
        this.f29466c = j;
        this.f29467d = null;
        this.f29468e = j10;
        this.f29473k = taskRunner.e();
        this.f29476n = new ArrayDeque();
        this.f29477o = new ArrayDeque();
        this.f29480r = -1;
        String str = request.f29016b;
        if (!"GET".equals(str)) {
            throw new IllegalArgumentException(c.h("Request must be GET: ", str).toString());
        }
        k kVar = k.f30008d;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f29469f = d.k(bArr).a();
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final synchronized void a(k payload) {
        m.f(payload, "payload");
        this.f29484v = false;
    }

    @Override // okhttp3.WebSocket
    public final boolean b(String str) {
        k kVar = k.f30008d;
        k kVarI = d.i(str);
        synchronized (this) {
            if (!this.f29482t && !this.f29479q) {
                long j = this.f29478p;
                byte[] bArr = kVarI.f30009a;
                if (((long) bArr.length) + j > 16777216) {
                    e(1001, null);
                    return false;
                }
                this.f29478p = j + ((long) bArr.length);
                this.f29477o.add(new Message(kVarI));
                m();
                return true;
            }
            return false;
        }
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void c(String str) {
        this.f29464a.d(str, this);
    }

    @Override // okhttp3.WebSocket
    public final void cancel() {
        RealCall realCall = this.f29470g;
        m.c(realCall);
        realCall.cancel();
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void d(k bytes) {
        m.f(bytes, "bytes");
        this.f29464a.getClass();
    }

    @Override // okhttp3.WebSocket
    public final boolean e(int i4, String str) {
        k kVarI;
        synchronized (this) {
            try {
                WebSocketProtocol.f29503a.getClass();
                String strA = WebSocketProtocol.a(i4);
                if (strA != null) {
                    throw new IllegalArgumentException(strA.toString());
                }
                if (str != null) {
                    k kVar = k.f30008d;
                    kVarI = d.i(str);
                    if (kVarI.f30009a.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                } else {
                    kVarI = null;
                }
                if (!this.f29482t && !this.f29479q) {
                    this.f29479q = true;
                    this.f29477o.add(new Close(i4, kVarI));
                    m();
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // okhttp3.WebSocket
    public final synchronized long f() {
        return this.f29478p;
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final synchronized void g(k payload) {
        try {
            m.f(payload, "payload");
            if (!this.f29482t && (!this.f29479q || !this.f29477o.isEmpty())) {
                this.f29476n.add(payload);
                m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public final void h(int i4, String str) {
        RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1;
        WebSocketReader webSocketReader;
        WebSocketWriter webSocketWriter;
        if (i4 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            if (this.f29480r != -1) {
                throw new IllegalStateException("already closed");
            }
            this.f29480r = i4;
            this.f29481s = str;
            realConnection$newWebSocketStreams$1 = null;
            if (this.f29479q && this.f29477o.isEmpty()) {
                RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$2 = this.f29475m;
                this.f29475m = null;
                webSocketReader = this.f29472i;
                this.f29472i = null;
                webSocketWriter = this.j;
                this.j = null;
                this.f29473k.f();
                realConnection$newWebSocketStreams$1 = realConnection$newWebSocketStreams$2;
            } else {
                webSocketReader = null;
                webSocketWriter = null;
            }
        }
        try {
            this.f29464a.b(this, i4, str);
            if (realConnection$newWebSocketStreams$1 != null) {
                this.f29464a.a(str, this);
            }
        } finally {
            if (realConnection$newWebSocketStreams$1 != null) {
                Util.c(realConnection$newWebSocketStreams$1);
            }
            if (webSocketReader != null) {
                Util.c(webSocketReader);
            }
            if (webSocketWriter != null) {
                Util.c(webSocketWriter);
            }
        }
    }

    public final void i(Response response, Exchange exchange) throws ProtocolException {
        int i4 = response.f29035d;
        if (i4 != 101) {
            StringBuilder sb2 = new StringBuilder("Expected HTTP 101 response but was '");
            sb2.append(i4);
            sb2.append(' ');
            throw new ProtocolException(c.m(sb2, response.f29034c, '\''));
        }
        String strK = Response.k("Connection", response);
        if (!"Upgrade".equalsIgnoreCase(strK)) {
            throw new ProtocolException(a.f('\'', "Expected 'Connection' header value 'Upgrade' but was '", strK));
        }
        String strK2 = Response.k("Upgrade", response);
        if (!"websocket".equalsIgnoreCase(strK2)) {
            throw new ProtocolException(a.f('\'', "Expected 'Upgrade' header value 'websocket' but was '", strK2));
        }
        String strK3 = Response.k("Sec-WebSocket-Accept", response);
        k kVar = k.f30008d;
        String strA = d.i(this.f29469f + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").c(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).a();
        if (m.a(strA, strK3)) {
            if (exchange == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA + "' but was '" + strK3 + '\'');
    }

    public final void j(Exception exc, Response response) {
        synchronized (this) {
            if (this.f29482t) {
                return;
            }
            this.f29482t = true;
            RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1 = this.f29475m;
            this.f29475m = null;
            WebSocketReader webSocketReader = this.f29472i;
            this.f29472i = null;
            WebSocketWriter webSocketWriter = this.j;
            this.j = null;
            this.f29473k.f();
            try {
                this.f29464a.c(this, exc, response);
            } finally {
                if (realConnection$newWebSocketStreams$1 != null) {
                    Util.c(realConnection$newWebSocketStreams$1);
                }
                if (webSocketReader != null) {
                    Util.c(webSocketReader);
                }
                if (webSocketWriter != null) {
                    Util.c(webSocketWriter);
                }
            }
        }
    }

    public final void k(String name, RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1) {
        m.f(name, "name");
        WebSocketExtensions webSocketExtensions = this.f29467d;
        m.c(webSocketExtensions);
        synchronized (this) {
            try {
                this.f29474l = name;
                this.f29475m = realConnection$newWebSocketStreams$1;
                this.j = new WebSocketWriter(realConnection$newWebSocketStreams$1.f29489b, this.f29465b, webSocketExtensions.f29497a, webSocketExtensions.f29499c, this.f29468e);
                this.f29471h = new WriterTask();
                long j = this.f29466c;
                if (j != 0) {
                    final long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    TaskQueue taskQueue = this.f29473k;
                    final String strConcat = name.concat(" ping");
                    taskQueue.c(new Task(strConcat) { // from class: okhttp3.internal.ws.RealWebSocket$initReaderAndWriter$lambda$3$$inlined$schedule$1
                        @Override // okhttp3.internal.concurrent.Task
                        public final long a() {
                            WebSocketWriter webSocketWriter;
                            RealWebSocket realWebSocket = this;
                            synchronized (realWebSocket) {
                                try {
                                    if (!realWebSocket.f29482t && (webSocketWriter = realWebSocket.j) != null) {
                                        int i4 = realWebSocket.f29484v ? realWebSocket.f29483u : -1;
                                        realWebSocket.f29483u++;
                                        realWebSocket.f29484v = true;
                                        if (i4 != -1) {
                                            StringBuilder sb2 = new StringBuilder("sent ping but didn't receive pong within ");
                                            sb2.append(realWebSocket.f29466c);
                                            sb2.append("ms (after ");
                                            realWebSocket.j(new SocketTimeoutException(c.f(i4 - 1, " successful ping/pongs)", sb2)), null);
                                        } else {
                                            try {
                                                k payload = k.f30008d;
                                                m.f(payload, "payload");
                                                webSocketWriter.k(9, payload);
                                            } catch (IOException e10) {
                                                realWebSocket.j(e10, null);
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            return nanos;
                        }
                    }, nanos);
                }
                if (!this.f29477o.isEmpty()) {
                    m();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f29472i = new WebSocketReader(realConnection$newWebSocketStreams$1.f29488a, this, webSocketExtensions.f29497a, webSocketExtensions.f29501e);
    }

    public final void l() throws IOException {
        while (this.f29480r == -1) {
            WebSocketReader webSocketReader = this.f29472i;
            m.c(webSocketReader);
            webSocketReader.I();
            if (webSocketReader.E) {
                webSocketReader.k();
            } else {
                WebSocketReader.FrameCallback frameCallback = webSocketReader.f29505b;
                h hVar = webSocketReader.H;
                int i4 = webSocketReader.f29509f;
                if (i4 != 1 && i4 != 2) {
                    byte[] bArr = Util.f29067a;
                    String hexString = Integer.toHexString(i4);
                    m.e(hexString, "toHexString(this)");
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (true) {
                    if (!webSocketReader.f29508e) {
                        long j = webSocketReader.C;
                        if (j > 0) {
                            webSocketReader.f29504a.V(j, hVar);
                        }
                        if (webSocketReader.D) {
                            if (webSocketReader.F) {
                                MessageInflater messageInflater = webSocketReader.I;
                                if (messageInflater == null) {
                                    messageInflater = new MessageInflater(webSocketReader.f29507d);
                                    webSocketReader.I = messageInflater;
                                }
                                Inflater inflater = messageInflater.f29461c;
                                h hVar2 = messageInflater.f29460b;
                                if (hVar2.f30003b != 0) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                if (messageInflater.f29459a) {
                                    inflater.reset();
                                }
                                hVar2.z0(hVar);
                                hVar2.C0(65535);
                                long bytesRead = inflater.getBytesRead() + hVar2.f30003b;
                                do {
                                    messageInflater.f29462d.k(Long.MAX_VALUE, hVar);
                                } while (inflater.getBytesRead() < bytesRead);
                            }
                            if (i4 != 1) {
                                frameCallback.d(hVar.l(hVar.f30003b));
                                break;
                            } else {
                                frameCallback.c(hVar.Z());
                                break;
                            }
                        }
                        while (!webSocketReader.f29508e) {
                            webSocketReader.I();
                            if (!webSocketReader.E) {
                                break;
                            } else {
                                webSocketReader.k();
                            }
                        }
                        if (webSocketReader.f29509f != 0) {
                            int i10 = webSocketReader.f29509f;
                            byte[] bArr2 = Util.f29067a;
                            String hexString2 = Integer.toHexString(i10);
                            m.e(hexString2, "toHexString(this)");
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    } else {
                        throw new IOException("closed");
                    }
                }
            }
        }
    }

    public final void m() {
        byte[] bArr = Util.f29067a;
        Task task = this.f29471h;
        if (task != null) {
            this.f29473k.c(task, 0L);
        }
    }

    public final boolean n() {
        RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1;
        String str;
        WebSocketReader webSocketReader;
        Closeable closeable;
        synchronized (this) {
            try {
                if (this.f29482t) {
                    return false;
                }
                WebSocketWriter webSocketWriter = this.j;
                Object objPoll = this.f29476n.poll();
                Object obj = null;
                if (objPoll == null) {
                    Object objPoll2 = this.f29477o.poll();
                    if (objPoll2 instanceof Close) {
                        int i4 = this.f29480r;
                        str = this.f29481s;
                        if (i4 != -1) {
                            realConnection$newWebSocketStreams$1 = this.f29475m;
                            this.f29475m = null;
                            webSocketReader = this.f29472i;
                            this.f29472i = null;
                            closeable = this.j;
                            this.j = null;
                            this.f29473k.f();
                        } else {
                            TaskQueue taskQueue = this.f29473k;
                            final String str2 = this.f29474l + " cancel";
                            taskQueue.c(new Task(str2) { // from class: okhttp3.internal.ws.RealWebSocket$writeOneFrame$lambda$8$$inlined$execute$default$1
                                @Override // okhttp3.internal.concurrent.Task
                                public final long a() {
                                    this.cancel();
                                    return -1L;
                                }
                            }, TimeUnit.MILLISECONDS.toNanos(60000L));
                            realConnection$newWebSocketStreams$1 = null;
                            webSocketReader = null;
                        }
                        obj = objPoll2;
                    } else {
                        if (objPoll2 == null) {
                            return false;
                        }
                        realConnection$newWebSocketStreams$1 = null;
                        str = null;
                        webSocketReader = null;
                    }
                    closeable = webSocketReader;
                    obj = objPoll2;
                } else {
                    realConnection$newWebSocketStreams$1 = null;
                    str = null;
                    webSocketReader = null;
                    closeable = null;
                }
                try {
                    if (objPoll != null) {
                        m.c(webSocketWriter);
                        webSocketWriter.k(10, (k) objPoll);
                    } else if (obj instanceof Message) {
                        Message message = (Message) obj;
                        m.c(webSocketWriter);
                        webSocketWriter.I(message.f29487a);
                        synchronized (this) {
                            this.f29478p -= (long) message.f29487a.f30009a.length;
                        }
                    } else {
                        if (!(obj instanceof Close)) {
                            throw new AssertionError();
                        }
                        Close close = (Close) obj;
                        m.c(webSocketWriter);
                        int i10 = close.f29485a;
                        k kVar = close.f29486b;
                        k kVarL = k.f30008d;
                        if (i10 != 0 || kVar != null) {
                            if (i10 != 0) {
                                WebSocketProtocol.f29503a.getClass();
                                String strA = WebSocketProtocol.a(i10);
                                if (strA != null) {
                                    throw new IllegalArgumentException(strA.toString());
                                }
                            }
                            h hVar = new h();
                            hVar.D0(i10);
                            if (kVar != null) {
                                hVar.y0(kVar);
                            }
                            kVarL = hVar.l(hVar.f30003b);
                        }
                        try {
                            webSocketWriter.k(8, kVarL);
                            webSocketWriter.D = true;
                            if (realConnection$newWebSocketStreams$1 != null) {
                                WebSocketListener webSocketListener = this.f29464a;
                                m.c(str);
                                webSocketListener.a(str, this);
                            }
                        } catch (Throwable th2) {
                            webSocketWriter.D = true;
                            throw th2;
                        }
                    }
                    if (realConnection$newWebSocketStreams$1 != null) {
                        Util.c(realConnection$newWebSocketStreams$1);
                    }
                    if (webSocketReader != null) {
                        Util.c(webSocketReader);
                    }
                    if (closeable != null) {
                        Util.c(closeable);
                    }
                    return true;
                } catch (Throwable th3) {
                    if (realConnection$newWebSocketStreams$1 != null) {
                        Util.c(realConnection$newWebSocketStreams$1);
                    }
                    if (webSocketReader != null) {
                        Util.c(webSocketReader);
                    }
                    if (closeable != null) {
                        Util.c(closeable);
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
