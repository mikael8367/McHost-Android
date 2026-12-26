package okhttp3.internal.connection;

import cf.a5;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.m;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import ph.e;
import wf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RealCall implements Call {
    public final AtomicBoolean C;
    public Object D;
    public ExchangeFinder E;
    public RealConnection F;
    public boolean G;
    public Exchange H;
    public boolean I;
    public boolean J;
    public boolean K;
    public volatile boolean L;
    public volatile Exchange M;
    public volatile RealConnection N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f29136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Request f29137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RealConnectionPool f29139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EventListener f29140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RealCall$timeout$1 f29141f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class AsyncCall implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Callback f29142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile AtomicInteger f29143b = new AtomicInteger(0);

        public AsyncCall(Callback callback) {
            this.f29142a = callback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OkHttpClient okHttpClient;
            String strConcat = "OkHttp ".concat(RealCall.this.f29137b.f29015a.h());
            RealCall realCall = RealCall.this;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(strConcat);
            try {
                realCall.f29141f.i();
                boolean z2 = false;
                try {
                    try {
                        try {
                            this.f29142a.onResponse(realCall, realCall.f());
                            okHttpClient = realCall.f29136a;
                        } catch (IOException e10) {
                            e = e10;
                            z2 = true;
                            if (z2) {
                                Platform.f29412a.getClass();
                                Platform platform = Platform.f29413b;
                                String str = "Callback failure for " + RealCall.b(realCall);
                                platform.getClass();
                                Platform.i(4, str, e);
                            } else {
                                this.f29142a.onFailure(realCall, e);
                            }
                            okHttpClient = realCall.f29136a;
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = true;
                            realCall.cancel();
                            if (!z2) {
                                IOException iOException = new IOException("canceled due to " + th);
                                a5.f(iOException, th);
                                this.f29142a.onFailure(realCall, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        realCall.f29136a.f28978a.b(this);
                        throw th3;
                    }
                } catch (IOException e11) {
                    e = e11;
                } catch (Throwable th4) {
                    th = th4;
                }
                okHttpClient.f28978a.b(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class CallReference extends WeakReference<RealCall> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f29145a;

        public CallReference(RealCall realCall, Object obj) {
            super(realCall);
            this.f29145a = obj;
        }
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [okhttp3.internal.connection.RealCall$timeout$1, ph.j0] */
    public RealCall(OkHttpClient okHttpClient, Request originalRequest, boolean z2) {
        m.f(originalRequest, "originalRequest");
        this.f29136a = okHttpClient;
        this.f29137b = originalRequest;
        this.f29138c = z2;
        this.f29139d = okHttpClient.f28979b.f28907a;
        EventListener this_asFactory = (EventListener) okHttpClient.f28982e.f2180b;
        byte[] bArr = Util.f29067a;
        m.f(this_asFactory, "$this_asFactory");
        this.f29140e = this_asFactory;
        ?? r7 = new e() { // from class: okhttp3.internal.connection.RealCall$timeout$1
            @Override // ph.e
            public final void k() {
                this.f29146m.cancel();
            }
        };
        r7.g(okHttpClient.R, TimeUnit.MILLISECONDS);
        this.f29141f = r7;
        this.C = new AtomicBoolean();
        this.K = true;
    }

    public static final String b(RealCall realCall) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(realCall.L ? "canceled " : "");
        sb2.append(realCall.f29138c ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(realCall.f29137b.f29015a.h());
        return sb2.toString();
    }

    @Override // okhttp3.Call
    public final boolean I() {
        return this.L;
    }

    @Override // okhttp3.Call
    public final Request Q() {
        return this.f29137b;
    }

    @Override // okhttp3.Call
    public final Response a() {
        if (!this.C.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        i();
        Platform.f29412a.getClass();
        this.D = Platform.f29413b.g();
        this.f29140e.getClass();
        try {
            Dispatcher dispatcher = this.f29136a.f28978a;
            synchronized (dispatcher) {
                dispatcher.f28937d.add(this);
            }
            Response responseF = f();
            Dispatcher dispatcher2 = this.f29136a.f28978a;
            dispatcher2.a(dispatcher2.f28937d, this);
            return responseF;
        } catch (Throwable th2) {
            Dispatcher dispatcher3 = this.f29136a.f28978a;
            dispatcher3.a(dispatcher3.f28937d, this);
            throw th2;
        }
    }

    public final void c(RealConnection realConnection) {
        byte[] bArr = Util.f29067a;
        if (this.F != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.F = realConnection;
        realConnection.f29160p.add(new CallReference(this, this.D));
    }

    @Override // okhttp3.Call
    public final void cancel() {
        Socket socket;
        if (this.L) {
            return;
        }
        this.L = true;
        Exchange exchange = this.M;
        if (exchange != null) {
            exchange.f29114d.cancel();
        }
        RealConnection realConnection = this.N;
        if (realConnection != null && (socket = realConnection.f29148c) != null) {
            Util.d(socket);
        }
        this.f29140e.getClass();
    }

    public final Object clone() {
        return new RealCall(this.f29136a, this.f29137b, this.f29138c);
    }

    public final IOException d(IOException iOException) {
        IOException interruptedIOException;
        Socket socketI;
        byte[] bArr = Util.f29067a;
        RealConnection realConnection = this.F;
        if (realConnection != null) {
            synchronized (realConnection) {
                socketI = i();
            }
            if (this.F == null) {
                if (socketI != null) {
                    Util.d(socketI);
                }
                this.f29140e.getClass();
            } else if (socketI != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.G && j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException == null) {
            this.f29140e.getClass();
            return interruptedIOException;
        }
        EventListener eventListener = this.f29140e;
        m.c(interruptedIOException);
        eventListener.getClass();
        return interruptedIOException;
    }

    public final void e(boolean z2) {
        Exchange exchange;
        synchronized (this) {
            if (!this.K) {
                throw new IllegalStateException("released");
            }
        }
        if (z2 && (exchange = this.M) != null) {
            exchange.f29114d.cancel();
            exchange.f29111a.g(exchange, true, true, null);
        }
        this.H = null;
    }

    public final Response f() {
        ArrayList arrayList = new ArrayList();
        r.Y(this.f29136a.f28980c, arrayList);
        arrayList.add(new RetryAndFollowUpInterceptor(this.f29136a));
        arrayList.add(new BridgeInterceptor(this.f29136a.F));
        arrayList.add(new CacheInterceptor());
        arrayList.add(ConnectInterceptor.f29106a);
        if (!this.f29138c) {
            r.Y(this.f29136a.f28981d, arrayList);
        }
        arrayList.add(new CallServerInterceptor(this.f29138c));
        Request request = this.f29137b;
        OkHttpClient okHttpClient = this.f29136a;
        try {
            try {
                Response responseB = new RealInterceptorChain(this, arrayList, 0, null, request, okHttpClient.S, okHttpClient.T, okHttpClient.U).b(this.f29137b);
                if (this.L) {
                    Util.c(responseB);
                    throw new IOException("Canceled");
                }
                h(null);
                return responseB;
            } catch (IOException e10) {
                IOException iOExceptionH = h(e10);
                m.d(iOExceptionH, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionH;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                h(null);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException g(Exchange exchange, boolean z2, boolean z8, IOException iOException) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        m.f(exchange, "exchange");
        if (exchange.equals(this.M)) {
            synchronized (this) {
                z10 = false;
                if (z2) {
                    try {
                        if (this.I) {
                            if (z2) {
                                this.I = false;
                            }
                            if (z8) {
                                this.J = false;
                            }
                            z12 = this.I;
                            if (z12) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (!z12) {
                                z10 = true;
                            }
                            z11 = z10;
                            z10 = z13;
                        } else if (z8 || !this.J) {
                            z11 = false;
                        } else {
                            if (z2) {
                                this.I = false;
                            }
                            if (z8) {
                                this.J = false;
                            }
                            z12 = this.I;
                            if (z12 || this.J) {
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            if (!z12 && !this.J && !this.K) {
                                z10 = true;
                            }
                            z11 = z10;
                            z10 = z13;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    if (z8) {
                    }
                    z11 = false;
                }
            }
            if (z10) {
                this.M = null;
                RealConnection realConnection = this.F;
                if (realConnection != null) {
                    synchronized (realConnection) {
                        realConnection.f29157m++;
                    }
                }
            }
            if (z11) {
                return d(iOException);
            }
        }
        return iOException;
    }

    public final IOException h(IOException iOException) {
        boolean z2;
        synchronized (this) {
            z2 = false;
            if (this.K) {
                this.K = false;
                if (!this.I && !this.J) {
                    z2 = true;
                }
            }
        }
        return z2 ? d(iOException) : iOException;
    }

    public final Socket i() {
        RealConnection realConnection = this.F;
        m.c(realConnection);
        byte[] bArr = Util.f29067a;
        ArrayList arrayList = realConnection.f29160p;
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i4 = -1;
                break;
            }
            Object obj = arrayList.get(i10);
            i10++;
            if (m.a(((Reference) obj).get(), this)) {
                break;
            }
            i4++;
        }
        if (i4 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i4);
        this.F = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        realConnection.f29161q = System.nanoTime();
        RealConnectionPool realConnectionPool = this.f29139d;
        ConcurrentLinkedQueue concurrentLinkedQueue = realConnectionPool.f29171d;
        TaskQueue taskQueue = realConnectionPool.f29169b;
        byte[] bArr2 = Util.f29067a;
        if (!realConnection.j) {
            taskQueue.c(realConnectionPool.f29170c, 0L);
            return null;
        }
        realConnection.j = true;
        concurrentLinkedQueue.remove(realConnection);
        if (concurrentLinkedQueue.isEmpty()) {
            taskQueue.a();
        }
        Socket socket = realConnection.f29149d;
        m.c(socket);
        return socket;
    }

    @Override // okhttp3.Call
    public final void k(Callback callback) {
        AsyncCall asyncCall;
        if (!this.C.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        Platform.f29412a.getClass();
        this.D = Platform.f29413b.g();
        this.f29140e.getClass();
        Dispatcher dispatcher = this.f29136a.f28978a;
        AsyncCall asyncCall2 = new AsyncCall(callback);
        dispatcher.getClass();
        synchronized (dispatcher) {
            dispatcher.f28935b.add(asyncCall2);
            if (!this.f29138c) {
                String str = this.f29137b.f29015a.f28957d;
                Iterator it = dispatcher.f28936c.iterator();
                do {
                    if (!it.hasNext()) {
                        Iterator it2 = dispatcher.f28935b.iterator();
                        do {
                            if (!it2.hasNext()) {
                                asyncCall = null;
                                break;
                            }
                            asyncCall = (AsyncCall) it2.next();
                        } while (!m.a(RealCall.this.f29137b.f29015a.f28957d, str));
                    } else {
                        asyncCall = (AsyncCall) it.next();
                    }
                } while (!m.a(RealCall.this.f29137b.f29015a.f28957d, str));
                if (asyncCall != null) {
                    asyncCall2.f29143b = asyncCall.f29143b;
                }
            }
        }
        dispatcher.c();
    }
}
