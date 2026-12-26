package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kg.a;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;
import ph.a0;
import ph.b0;
import ph.h;
import ph.j;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Http2Connection implements Closeable {
    public static final Companion W = new Companion(0);
    public static final Settings X;
    public final TaskRunner C;
    public final TaskQueue D;
    public final TaskQueue E;
    public final TaskQueue F;
    public final PushObserver G;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public final Settings M;
    public Settings N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public final Socket S;
    public final Http2Writer T;
    public final ReaderRunnable U;
    public final LinkedHashSet V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Listener f29276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f29277b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29281f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TaskRunner f29282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Socket f29283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f29284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b0 f29285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public a0 f29286e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Listener f29287f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final PushObserver f29288g;

        public Builder(TaskRunner taskRunner) {
            m.f(taskRunner, "taskRunner");
            this.f29282a = taskRunner;
            this.f29287f = Listener.f29289a;
            this.f29288g = PushObserver.f29377a;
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
    public static abstract class Listener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 f29289a;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(int i4) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [okhttp3.internal.http2.Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1] */
        static {
            new Companion(0);
            f29289a = new Listener() { // from class: okhttp3.internal.http2.Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1
                @Override // okhttp3.internal.http2.Http2Connection.Listener
                public final void b(Http2Stream http2Stream) {
                    http2Stream.c(ErrorCode.REFUSED_STREAM, null);
                }
            };
        }

        public void a(Http2Connection http2Connection, Settings settings) {
            m.f(settings, "settings");
        }

        public abstract void b(Http2Stream http2Stream);
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class ReaderRunnable implements Http2Reader.Handler, a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Http2Reader f29290a;

        public ReaderRunnable(Http2Reader http2Reader) {
            this.f29290a = http2Reader;
        }

        public final void b(final boolean z2, final int i4, j source, final int i10) throws EOFException {
            boolean z8;
            long j;
            boolean z10;
            m.f(source, "source");
            final Http2Connection http2Connection = Http2Connection.this;
            Companion companion = Http2Connection.W;
            long j10 = 0;
            if (i4 != 0 && (i4 & 1) == 0) {
                final h hVar = new h();
                long j11 = i10;
                source.d0(j11);
                source.y(j11, hVar);
                TaskQueue taskQueue = http2Connection.E;
                final String str = http2Connection.f29278c + '[' + i4 + "] onData";
                taskQueue.c(new Task(str, http2Connection, i4, hVar, i10, z2) { // from class: okhttp3.internal.http2.Http2Connection$pushDataLater$$inlined$execute$default$1

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Http2Connection f29301e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f29302f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ h f29303g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ int f29304h;

                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        try {
                            PushObserver pushObserver = this.f29301e.G;
                            h hVar2 = this.f29303g;
                            int i11 = this.f29304h;
                            ((PushObserver.Companion.PushObserverCancel) pushObserver).getClass();
                            hVar2.skip(i11);
                            this.f29301e.T.n0(this.f29302f, ErrorCode.CANCEL);
                            synchronized (this.f29301e) {
                                this.f29301e.V.remove(Integer.valueOf(this.f29302f));
                            }
                            return -1L;
                        } catch (IOException unused) {
                            return -1L;
                        }
                    }
                }, 0L);
                return;
            }
            Http2Stream http2StreamQ = http2Connection.Q(i4);
            if (http2StreamQ == null) {
                Http2Connection.this.o0(i4, ErrorCode.PROTOCOL_ERROR);
                long j12 = i10;
                Http2Connection.this.m0(j12);
                source.skip(j12);
                return;
            }
            byte[] bArr = Util.f29067a;
            Http2Stream.FramingSource framingSource = http2StreamQ.f29348i;
            long j13 = i10;
            framingSource.getClass();
            long j14 = j13;
            while (true) {
                boolean z11 = true;
                if (j14 <= j10) {
                    Http2Stream http2Stream = Http2Stream.this;
                    byte[] bArr2 = Util.f29067a;
                    http2Stream.f29341b.m0(j13);
                    break;
                }
                synchronized (Http2Stream.this) {
                    z8 = framingSource.f29358b;
                    j = j10;
                    z10 = framingSource.f29360d.f30003b + j14 > framingSource.f29357a;
                }
                if (z10) {
                    source.skip(j14);
                    Http2Stream.this.e(ErrorCode.FLOW_CONTROL_ERROR);
                    break;
                }
                if (z8) {
                    source.skip(j14);
                    break;
                }
                long jY = source.y(j14, framingSource.f29359c);
                if (jY == -1) {
                    throw new EOFException();
                }
                j14 -= jY;
                Http2Stream http2Stream2 = Http2Stream.this;
                synchronized (http2Stream2) {
                    try {
                        if (framingSource.f29361e) {
                            h hVar2 = framingSource.f29359c;
                            hVar2.skip(hVar2.f30003b);
                        } else {
                            h hVar3 = framingSource.f29360d;
                            if (hVar3.f30003b != j) {
                                z11 = false;
                            }
                            hVar3.z0(framingSource.f29359c);
                            if (z11) {
                                http2Stream2.notifyAll();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                j10 = j;
            }
            if (z2) {
                http2StreamQ.i(Util.f29068b, true);
            }
        }

        public final void c(final int i4, final List list, final boolean z2) {
            final Http2Connection http2Connection = Http2Connection.this;
            Companion companion = Http2Connection.W;
            if (i4 != 0 && (i4 & 1) == 0) {
                TaskQueue taskQueue = http2Connection.E;
                final String str = http2Connection.f29278c + '[' + i4 + "] onHeaders";
                taskQueue.c(new Task(str, http2Connection, i4, list, z2) { // from class: okhttp3.internal.http2.Http2Connection$pushHeadersLater$$inlined$execute$default$1

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Http2Connection f29305e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f29306f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ List f29307g;

                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        ((PushObserver.Companion.PushObserverCancel) this.f29305e.G).getClass();
                        try {
                            this.f29305e.T.n0(this.f29306f, ErrorCode.CANCEL);
                            synchronized (this.f29305e) {
                                this.f29305e.V.remove(Integer.valueOf(this.f29306f));
                            }
                            return -1L;
                        } catch (IOException unused) {
                            return -1L;
                        }
                    }
                }, 0L);
                return;
            }
            synchronized (http2Connection) {
                Http2Stream http2StreamQ = http2Connection.Q(i4);
                if (http2StreamQ != null) {
                    http2StreamQ.i(Util.v(list), z2);
                    return;
                }
                if (http2Connection.f29281f) {
                    return;
                }
                if (i4 <= http2Connection.f29279d) {
                    return;
                }
                if (i4 % 2 == http2Connection.f29280e % 2) {
                    return;
                }
                final Http2Stream http2Stream = new Http2Stream(i4, http2Connection, false, z2, Util.v(list));
                http2Connection.f29279d = i4;
                http2Connection.f29277b.put(Integer.valueOf(i4), http2Stream);
                TaskQueue taskQueueE = http2Connection.C.e();
                final String str2 = http2Connection.f29278c + '[' + i4 + "] onStream";
                taskQueueE.c(new Task(str2) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$headers$lambda$2$$inlined$execute$default$1
                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        try {
                            http2Connection.f29276a.b(http2Stream);
                            return -1L;
                        } catch (IOException e10) {
                            Platform.f29412a.getClass();
                            Platform platform = Platform.f29413b;
                            String str3 = "Http2Connection.Listener failure for " + http2Connection.f29278c;
                            platform.getClass();
                            Platform.i(4, str3, e10);
                            try {
                                http2Stream.c(ErrorCode.PROTOCOL_ERROR, e10);
                                return -1L;
                            } catch (IOException unused) {
                                return -1L;
                            }
                        }
                    }
                }, 0L);
            }
        }

        public final void d(final int i4, final List list) {
            final Http2Connection http2Connection = Http2Connection.this;
            synchronized (http2Connection) {
                if (http2Connection.V.contains(Integer.valueOf(i4))) {
                    http2Connection.o0(i4, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                http2Connection.V.add(Integer.valueOf(i4));
                TaskQueue taskQueue = http2Connection.E;
                final String str = http2Connection.f29278c + '[' + i4 + "] onRequest";
                taskQueue.c(new Task(str) { // from class: okhttp3.internal.http2.Http2Connection$pushRequestLater$$inlined$execute$default$1
                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        ((PushObserver.Companion.PushObserverCancel) http2Connection.G).getClass();
                        try {
                            http2Connection.T.n0(i4, ErrorCode.CANCEL);
                            synchronized (http2Connection) {
                                http2Connection.V.remove(Integer.valueOf(i4));
                            }
                            return -1L;
                        } catch (IOException unused) {
                            return -1L;
                        }
                    }
                }, 0L);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.Http2Connection] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v15 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v5, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kg.a
        public final Object invoke() throws Throwable {
            Throwable th2;
            ErrorCode errorCode;
            ?? r7 = Http2Connection.this;
            Http2Reader http2Reader = this.f29290a;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            ?? r10 = 1;
            IOException e10 = null;
            try {
                try {
                    try {
                        if (!http2Reader.k(true, this)) {
                            throw new IOException("Required SETTINGS preface not received");
                        }
                        do {
                            try {
                            } catch (Throwable th3) {
                                th2 = th3;
                            }
                        } while (http2Reader.k(false, this));
                        errorCode = ErrorCode.NO_ERROR;
                        try {
                            errorCode2 = ErrorCode.CANCEL;
                            r7.k(errorCode, errorCode2, null);
                            r10 = errorCode;
                        } catch (IOException e11) {
                            e10 = e11;
                            errorCode2 = ErrorCode.PROTOCOL_ERROR;
                            r7.k(errorCode2, errorCode2, e10);
                            r10 = errorCode;
                        }
                        Util.c(http2Reader);
                        return r.f34459a;
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (IOException e12) {
                    e10 = e12;
                    errorCode = errorCode2;
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
            r10 = errorCode2;
            r7.k(r10, errorCode2, e10);
            Util.c(http2Reader);
            throw th2;
        }
    }

    static {
        Settings settings = new Settings();
        settings.c(7, 65535);
        settings.c(5, 16384);
        X = settings;
    }

    public Http2Connection(Builder builder) {
        this.f29276a = builder.f29287f;
        String str = builder.f29284c;
        if (str == null) {
            m.l("connectionName");
            throw null;
        }
        this.f29278c = str;
        this.f29280e = 3;
        TaskRunner taskRunner = builder.f29282a;
        this.C = taskRunner;
        this.D = taskRunner.e();
        this.E = taskRunner.e();
        this.F = taskRunner.e();
        this.G = builder.f29288g;
        Settings settings = new Settings();
        settings.c(7, 16777216);
        this.M = settings;
        Settings settings2 = X;
        this.N = settings2;
        this.R = settings2.a();
        Socket socket = builder.f29283b;
        if (socket == null) {
            m.l("socket");
            throw null;
        }
        this.S = socket;
        a0 a0Var = builder.f29286e;
        if (a0Var == null) {
            m.l("sink");
            throw null;
        }
        this.T = new Http2Writer(a0Var);
        b0 b0Var = builder.f29285d;
        if (b0Var == null) {
            m.l("source");
            throw null;
        }
        this.U = new ReaderRunnable(new Http2Reader(b0Var));
        this.V = new LinkedHashSet();
    }

    public final void I(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        k(errorCode, errorCode, iOException);
    }

    public final synchronized Http2Stream Q(int i4) {
        return (Http2Stream) this.f29277b.get(Integer.valueOf(i4));
    }

    public final synchronized Http2Stream X(int i4) {
        Http2Stream http2Stream;
        http2Stream = (Http2Stream) this.f29277b.remove(Integer.valueOf(i4));
        notifyAll();
        return http2Stream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        k(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void flush() {
        this.T.flush();
    }

    public final void k(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        int i4;
        Object[] array;
        byte[] bArr = Util.f29067a;
        try {
            l0(errorCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f29277b.isEmpty()) {
                array = null;
            } else {
                array = this.f29277b.values().toArray(new Http2Stream[0]);
                this.f29277b.clear();
            }
        }
        Http2Stream[] http2StreamArr = (Http2Stream[]) array;
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.c(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.T.close();
        } catch (IOException unused3) {
        }
        try {
            this.S.close();
        } catch (IOException unused4) {
        }
        this.D.f();
        this.E.f();
        this.F.f();
    }

    public final void l0(ErrorCode errorCode) {
        synchronized (this.T) {
            synchronized (this) {
                if (this.f29281f) {
                    return;
                }
                this.f29281f = true;
                this.T.X(this.f29279d, errorCode, Util.f29067a);
            }
        }
    }

    public final synchronized void m0(long j) {
        long j10 = this.O + j;
        this.O = j10;
        long j11 = j10 - this.P;
        if (j11 >= this.M.a() / 2) {
            p0(0, j11);
            this.P += j11;
        }
    }

    public final void n0(int i4, boolean z2, h hVar, long j) {
        long j10;
        long j11;
        int iMin;
        long j12;
        if (j == 0) {
            this.T.I(z2, i4, hVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j10 = this.Q;
                            j11 = this.R;
                            if (j10 >= j11) {
                                if (!this.f29277b.containsKey(Integer.valueOf(i4))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                iMin = Math.min((int) Math.min(j, j11 - j10), this.T.f29367c);
                j12 = iMin;
                this.Q += j12;
            }
            j -= j12;
            this.T.I(z2 && j == 0, i4, hVar, iMin);
        }
    }

    public final void o0(final int i4, final ErrorCode errorCode) {
        final String str = this.f29278c + '[' + i4 + "] writeSynReset";
        this.D.c(new Task(str) { // from class: okhttp3.internal.http2.Http2Connection$writeSynResetLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                Http2Connection http2Connection = this;
                try {
                    http2Connection.T.n0(i4, errorCode);
                    return -1L;
                } catch (IOException e10) {
                    Http2Connection.Companion companion = Http2Connection.W;
                    http2Connection.I(e10);
                    return -1L;
                }
            }
        }, 0L);
    }

    public final void p0(final int i4, final long j) {
        final String str = this.f29278c + '[' + i4 + "] windowUpdate";
        this.D.c(new Task(str) { // from class: okhttp3.internal.http2.Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                Http2Connection http2Connection = this;
                try {
                    http2Connection.T.o0(i4, j);
                    return -1L;
                } catch (IOException e10) {
                    Http2Connection.Companion companion = Http2Connection.W;
                    http2Connection.I(e10);
                    return -1L;
                }
            }
        }, 0L);
    }
}
