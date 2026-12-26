package okhttp3.internal.http2;

import cf.l3;
import com.google.android.recaptcha.internal.a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import pg.e;
import ph.b0;
import ph.h;
import ph.h0;
import ph.j;
import ph.j0;
import ph.k;
import s.f0;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Http2Reader implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f29329d = new Companion(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f29330e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f29331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContinuationSource f29332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Hpack.Reader f29333c;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static int a(int i4, int i10, int i11) throws IOException {
            if ((i10 & 8) != 0) {
                i4--;
            }
            if (i11 <= i4) {
                return i4 - i11;
            }
            throw new IOException(a.k("PROTOCOL_ERROR padding ", i11, i4, " > remaining length "));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface Handler {
    }

    static {
        Logger logger = Logger.getLogger(Http2.class.getName());
        m.e(logger, "getLogger(Http2::class.java.name)");
        f29330e = logger;
    }

    public Http2Reader(b0 source) {
        m.f(source, "source");
        this.f29331a = source;
        ContinuationSource continuationSource = new ContinuationSource(source);
        this.f29332b = continuationSource;
        this.f29333c = new Hpack.Reader(continuationSource);
    }

    public final List I(int i4, int i10, int i11, int i12) throws IOException {
        ContinuationSource continuationSource = this.f29332b;
        continuationSource.f29338e = i4;
        continuationSource.f29335b = i4;
        continuationSource.f29339f = i10;
        continuationSource.f29336c = i11;
        continuationSource.f29337d = i12;
        Hpack.Reader reader = this.f29333c;
        b0 b0Var = reader.f29258c;
        ArrayList arrayList = reader.f29257b;
        while (!b0Var.k()) {
            byte b10 = b0Var.readByte();
            byte[] bArr = Util.f29067a;
            int i13 = b10 & 255;
            if (i13 == 128) {
                throw new IOException("index == 0");
            }
            if ((b10 & 128) == 128) {
                int iE = reader.e(i13, 127);
                int i14 = iE - 1;
                if (i14 >= 0) {
                    Hpack hpack = Hpack.f29253a;
                    hpack.getClass();
                    Header[] headerArr = Hpack.f29254b;
                    if (i14 <= headerArr.length - 1) {
                        hpack.getClass();
                        arrayList.add(headerArr[i14]);
                    }
                }
                Hpack.f29253a.getClass();
                int length = reader.f29260e + 1 + (i14 - Hpack.f29254b.length);
                if (length >= 0) {
                    Header[] headerArr2 = reader.f29259d;
                    if (length < headerArr2.length) {
                        Header header = headerArr2[length];
                        m.c(header);
                        arrayList.add(header);
                    }
                }
                throw new IOException(c.e(iE, "Header index too large "));
            }
            if (i13 == 64) {
                Hpack hpack2 = Hpack.f29253a;
                k kVarD = reader.d();
                hpack2.getClass();
                Hpack.a(kVarD);
                reader.c(new Header(kVarD, reader.d()));
            } else if ((b10 & 64) == 64) {
                reader.c(new Header(reader.b(reader.e(i13, 63) - 1), reader.d()));
            } else if ((b10 & 32) == 32) {
                int iE2 = reader.e(i13, 31);
                reader.f29256a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + reader.f29256a);
                }
                int i15 = reader.f29262g;
                if (iE2 < i15) {
                    if (iE2 == 0) {
                        Header[] headerArr3 = reader.f29259d;
                        l.E(0, headerArr3.length, null, headerArr3);
                        reader.f29260e = reader.f29259d.length - 1;
                        reader.f29261f = 0;
                        reader.f29262g = 0;
                    } else {
                        reader.a(i15 - iE2);
                    }
                }
            } else if (i13 == 16 || i13 == 0) {
                Hpack hpack3 = Hpack.f29253a;
                k kVarD2 = reader.d();
                hpack3.getClass();
                Hpack.a(kVarD2);
                arrayList.add(new Header(kVarD2, reader.d()));
            } else {
                arrayList.add(new Header(reader.b(reader.e(i13, 15) - 1), reader.d()));
            }
        }
        List listN0 = wf.m.N0(arrayList);
        arrayList.clear();
        return listN0;
    }

    public final void Q(Http2Connection.ReaderRunnable readerRunnable, int i4) {
        j jVar = this.f29331a;
        jVar.readInt();
        jVar.readByte();
        byte[] bArr = Util.f29067a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f29331a.close();
    }

    /* JADX WARN: Code duplicated, block: B:249:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0100  */
    /* JADX WARN: Code duplicated, block: B:61:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x012a  */
    /* JADX WARN: Code duplicated, block: B:78:0x014c  */
    public final boolean k(boolean z2, final Http2Connection.ReaderRunnable readerRunnable) throws IOException {
        final ErrorCode errorCode;
        k debugData;
        Http2Connection http2Connection;
        Http2Stream[] http2StreamArr;
        int length;
        Http2Stream http2Stream;
        Companion companion = f29329d;
        j jVar = this.f29331a;
        int i4 = 0;
        try {
            jVar.d0(9L);
            int iS = Util.s(jVar);
            if (iS > 16384) {
                throw new IOException(c.e(iS, "FRAME_SIZE_ERROR: "));
            }
            int i10 = jVar.readByte() & 255;
            byte b10 = jVar.readByte();
            int i11 = b10 & 255;
            int i12 = jVar.readInt();
            final int i13 = i12 & Integer.MAX_VALUE;
            Logger logger = f29330e;
            if (logger.isLoggable(Level.FINE)) {
                Http2.f29271a.getClass();
                logger.fine(Http2.a(true, i13, iS, i10, i11));
            }
            if (z2 && i10 != 4) {
                StringBuilder sb2 = new StringBuilder("Expected a SETTINGS frame but was ");
                Http2.f29271a.getClass();
                String[] strArr = Http2.f29273c;
                sb2.append(i10 < strArr.length ? strArr[i10] : Util.h("0x%02x", Integer.valueOf(i10)));
                throw new IOException(sb2.toString());
            }
            ErrorCode errorCode2 = null;
            switch (i10) {
                case 0:
                    if (i13 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                    }
                    boolean z8 = (b10 & 1) != 0;
                    if ((b10 & 32) != 0) {
                        throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                    }
                    i4 = (8 & b10) != 0 ? jVar.readByte() & 255 : 0;
                    companion.getClass();
                    readerRunnable.b(z8, i13, jVar, Companion.a(iS, i11, i4));
                    jVar.skip(i4);
                    return true;
                case 1:
                    if (i13 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                    }
                    boolean z10 = (b10 & 1) != 0;
                    i4 = (b10 & 8) != 0 ? jVar.readByte() & 255 : 0;
                    if ((b10 & 32) != 0) {
                        Q(readerRunnable, i13);
                        iS -= 5;
                    }
                    companion.getClass();
                    readerRunnable.c(i13, I(Companion.a(iS, i11, i4), i4, i11, i13), z10);
                    return true;
                case 2:
                    if (iS != 5) {
                        throw new IOException(f0.n("TYPE_PRIORITY length: ", iS, " != 5"));
                    }
                    if (i13 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    Q(readerRunnable, i13);
                    return true;
                case 3:
                    if (iS != 4) {
                        throw new IOException(f0.n("TYPE_RST_STREAM length: ", iS, " != 4"));
                    }
                    if (i13 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int i14 = jVar.readInt();
                    ErrorCode.f29238b.getClass();
                    ErrorCode[] errorCodeArrValues = ErrorCode.values();
                    int length2 = errorCodeArrValues.length;
                    while (true) {
                        if (i4 < length2) {
                            errorCode = errorCodeArrValues[i4];
                            if (errorCode.f29243a != i14) {
                                i4++;
                            }
                        } else {
                            errorCode = null;
                        }
                    }
                    if (errorCode == null) {
                        throw new IOException(c.e(i14, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    final Http2Connection http2Connection2 = Http2Connection.this;
                    Http2Connection.Companion companion2 = Http2Connection.W;
                    if (i13 == 0 || (i12 & 1) != 0) {
                        Http2Stream http2StreamX = http2Connection2.X(i13);
                        if (http2StreamX == null) {
                            return true;
                        }
                        http2StreamX.j(errorCode);
                        return true;
                    }
                    TaskQueue taskQueue = http2Connection2.E;
                    final String str = http2Connection2.f29278c + '[' + i13 + "] onReset";
                    taskQueue.c(new Task(str, http2Connection2, i13, errorCode) { // from class: okhttp3.internal.http2.Http2Connection$pushResetLater$$inlined$execute$default$1

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Http2Connection f29311e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ int f29312f;

                        @Override // okhttp3.internal.concurrent.Task
                        public final long a() {
                            ((PushObserver.Companion.PushObserverCancel) this.f29311e.G).getClass();
                            synchronized (this.f29311e) {
                                this.f29311e.V.remove(Integer.valueOf(this.f29312f));
                            }
                            return -1L;
                        }
                    }, 0L);
                    return true;
                case 4:
                    if (i13 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((b10 & 1) != 0) {
                        if (iS != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                        return true;
                    }
                    if (iS % 6 != 0) {
                        throw new IOException(c.e(iS, "TYPE_SETTINGS length % 6 != 0: "));
                    }
                    final Settings settings = new Settings();
                    e eVarI = l3.I(l3.L(0, iS), 6);
                    int i15 = eVarI.f29947a;
                    int i16 = eVarI.f29948b;
                    int i17 = eVarI.f29949c;
                    if ((i17 > 0 && i15 <= i16) || (i17 < 0 && i16 <= i15)) {
                        while (true) {
                            short s3 = jVar.readShort();
                            byte[] bArr = Util.f29067a;
                            int i18 = s3 & 65535;
                            int i19 = jVar.readInt();
                            if (i18 != 2) {
                                if (i18 == 3) {
                                    i18 = 4;
                                } else if (i18 == 4) {
                                    if (i19 < 0) {
                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    }
                                    i18 = 7;
                                } else if (i18 == 5 && (i19 < 16384 || i19 > 16777215)) {
                                    throw new IOException(c.e(i19, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                }
                            } else if (i19 != 0 && i19 != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            settings.c(i18, i19);
                            if (i15 != i16) {
                                i15 += i17;
                            }
                        }
                    }
                    Http2Connection http2Connection3 = Http2Connection.this;
                    TaskQueue taskQueue2 = http2Connection3.D;
                    final String strN = c.n(new StringBuilder(), http2Connection3.f29278c, " applyAndAckSettings");
                    taskQueue2.c(new Task(strN) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1
                        @Override // okhttp3.internal.concurrent.Task
                        public final long a() {
                            long jA;
                            int i20;
                            Http2Stream[] http2StreamArr2;
                            Http2Connection.ReaderRunnable readerRunnable2 = readerRunnable;
                            Settings settings2 = settings;
                            final c0 c0Var = new c0();
                            final Http2Connection http2Connection4 = Http2Connection.this;
                            synchronized (http2Connection4.T) {
                                try {
                                    synchronized (http2Connection4) {
                                        try {
                                            Settings settings3 = http2Connection4.N;
                                            Settings settings4 = new Settings();
                                            settings4.b(settings3);
                                            settings4.b(settings2);
                                            c0Var.f26126a = settings4;
                                            jA = ((long) settings4.a()) - ((long) settings3.a());
                                            http2StreamArr2 = (jA == 0 || http2Connection4.f29277b.isEmpty()) ? null : (Http2Stream[]) http2Connection4.f29277b.values().toArray(new Http2Stream[0]);
                                            Settings settings5 = (Settings) c0Var.f26126a;
                                            m.f(settings5, "<set-?>");
                                            http2Connection4.N = settings5;
                                            http2Connection4.F.c(new Task(http2Connection4.f29278c + " onSettings") { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1
                                                @Override // okhttp3.internal.concurrent.Task
                                                public final long a() {
                                                    Http2Connection http2Connection5 = http2Connection4;
                                                    http2Connection5.f29276a.a(http2Connection5, (Settings) c0Var.f26126a);
                                                    return -1L;
                                                }
                                            }, 0L);
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    try {
                                        http2Connection4.T.k((Settings) c0Var.f26126a);
                                    } catch (IOException e10) {
                                        http2Connection4.I(e10);
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                            if (http2StreamArr2 == null) {
                                return -1L;
                            }
                            for (Http2Stream http2Stream2 : http2StreamArr2) {
                                synchronized (http2Stream2) {
                                    http2Stream2.f29345f += jA;
                                    if (jA > 0) {
                                        http2Stream2.notifyAll();
                                    }
                                }
                            }
                            return -1L;
                        }
                    }, 0L);
                    return true;
                case 5:
                    if (i13 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                    }
                    i4 = (8 & b10) != 0 ? jVar.readByte() & 255 : 0;
                    int i20 = jVar.readInt() & Integer.MAX_VALUE;
                    companion.getClass();
                    readerRunnable.d(i20, I(Companion.a(iS - 4, i11, i4), i4, i11, i13));
                    return true;
                case 6:
                    if (iS != 8) {
                        throw new IOException(c.e(iS, "TYPE_PING length != 8: "));
                    }
                    if (i13 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    final int i21 = jVar.readInt();
                    final int i22 = jVar.readInt();
                    if (((b10 & 1) != 0 ? 1 : 0) == 0) {
                        TaskQueue taskQueue3 = Http2Connection.this.D;
                        final String strN2 = c.n(new StringBuilder(), Http2Connection.this.f29278c, " ping");
                        final Http2Connection http2Connection4 = Http2Connection.this;
                        taskQueue3.c(new Task(strN2) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1
                            @Override // okhttp3.internal.concurrent.Task
                            public final long a() {
                                Http2Connection http2Connection5 = http2Connection4;
                                try {
                                    http2Connection5.T.m0(i21, i22, true);
                                    return -1L;
                                } catch (IOException e10) {
                                    http2Connection5.I(e10);
                                    return -1L;
                                }
                            }
                        }, 0L);
                        return true;
                    }
                    Http2Connection http2Connection5 = Http2Connection.this;
                    synchronized (http2Connection5) {
                        try {
                            if (i21 == 1) {
                                http2Connection5.I++;
                            } else if (i21 == 2) {
                                http2Connection5.K++;
                            } else if (i21 == 3) {
                                http2Connection5.notifyAll();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return true;
                case 7:
                    if (iS < 8) {
                        throw new IOException(c.e(iS, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i13 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int i23 = jVar.readInt();
                    int i24 = jVar.readInt();
                    int i25 = iS - 8;
                    ErrorCode.f29238b.getClass();
                    for (ErrorCode errorCode3 : ErrorCode.values()) {
                        if (errorCode3.f29243a == i24) {
                            errorCode2 = errorCode3;
                            if (errorCode2 != null) {
                                throw new IOException(c.e(i24, "TYPE_GOAWAY unexpected error code: "));
                            }
                            debugData = k.f30008d;
                            if (i25 > 0) {
                                debugData = jVar.l(i25);
                            }
                            m.f(debugData, "debugData");
                            debugData.d();
                            http2Connection = Http2Connection.this;
                            synchronized (http2Connection) {
                                Object[] array = http2Connection.f29277b.values().toArray(new Http2Stream[0]);
                                http2Connection.f29281f = true;
                            }
                            http2StreamArr = (Http2Stream[]) array;
                            length = http2StreamArr.length;
                            while (i4 < length) {
                                http2Stream = http2StreamArr[i4];
                                if (http2Stream.f29340a <= i23 && http2Stream.g()) {
                                    http2Stream.j(ErrorCode.REFUSED_STREAM);
                                    Http2Connection.this.X(http2Stream.f29340a);
                                }
                                i4++;
                            }
                            return true;
                        }
                    }
                    if (errorCode2 != null) {
                        throw new IOException(c.e(i24, "TYPE_GOAWAY unexpected error code: "));
                    }
                    debugData = k.f30008d;
                    if (i25 > 0) {
                        debugData = jVar.l(i25);
                    }
                    m.f(debugData, "debugData");
                    debugData.d();
                    http2Connection = Http2Connection.this;
                    synchronized (http2Connection) {
                        Object[] array2 = http2Connection.f29277b.values().toArray(new Http2Stream[0]);
                        http2Connection.f29281f = true;
                        http2StreamArr = (Http2Stream[]) array2;
                        length = http2StreamArr.length;
                        while (i4 < length) {
                            http2Stream = http2StreamArr[i4];
                            if (http2Stream.f29340a <= i23) {
                            }
                            i4++;
                        }
                        return true;
                    }
                case 8:
                    if (iS != 4) {
                        throw new IOException(c.e(iS, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long j = ((long) jVar.readInt()) & 2147483647L;
                    if (j == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i13 == 0) {
                        Http2Connection http2Connection6 = Http2Connection.this;
                        synchronized (http2Connection6) {
                            http2Connection6.R += j;
                            http2Connection6.notifyAll();
                        }
                        return true;
                    }
                    Http2Stream http2StreamQ = Http2Connection.this.Q(i13);
                    if (http2StreamQ == null) {
                        return true;
                    }
                    synchronized (http2StreamQ) {
                        http2StreamQ.f29345f += j;
                        if (j > 0) {
                            http2StreamQ.notifyAll();
                        }
                        break;
                    }
                    return true;
                default:
                    jVar.skip(iS);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class ContinuationSource implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f29334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f29336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f29337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f29338e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f29339f;

        public ContinuationSource(j source) {
            m.f(source, "source");
            this.f29334a = source;
        }

        @Override // ph.h0
        public final j0 d() {
            return this.f29334a.d();
        }

        @Override // ph.h0
        public final long y(long j, h sink) throws IOException {
            int i4;
            int i10;
            m.f(sink, "sink");
            do {
                int i11 = this.f29338e;
                j jVar = this.f29334a;
                if (i11 == 0) {
                    jVar.skip(this.f29339f);
                    this.f29339f = 0;
                    if ((this.f29336c & 4) == 0) {
                        i4 = this.f29337d;
                        int iS = Util.s(jVar);
                        this.f29338e = iS;
                        this.f29335b = iS;
                        int i12 = jVar.readByte() & 255;
                        this.f29336c = jVar.readByte() & 255;
                        Http2Reader.f29329d.getClass();
                        Logger logger = Http2Reader.f29330e;
                        if (logger.isLoggable(Level.FINE)) {
                            Http2 http2 = Http2.f29271a;
                            int i13 = this.f29337d;
                            int i14 = this.f29335b;
                            int i15 = this.f29336c;
                            http2.getClass();
                            logger.fine(Http2.a(true, i13, i14, i12, i15));
                        }
                        i10 = jVar.readInt() & Integer.MAX_VALUE;
                        this.f29337d = i10;
                        if (i12 != 9) {
                            throw new IOException(i12 + " != TYPE_CONTINUATION");
                        }
                    }
                } else {
                    long jY = jVar.y(Math.min(j, i11), sink);
                    if (jY != -1) {
                        this.f29338e -= (int) jY;
                        return jY;
                    }
                }
                return -1L;
            } while (i10 == i4);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
