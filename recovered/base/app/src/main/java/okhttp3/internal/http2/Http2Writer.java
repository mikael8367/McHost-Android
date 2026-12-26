package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.internal.Util;
import ph.a0;
import ph.h;
import ph.i;
import wf.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Http2Writer implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f29364f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f29365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f29366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Hpack.Writer f29369e;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f29364f = Logger.getLogger(Http2.class.getName());
    }

    public Http2Writer(a0 sink) {
        m.f(sink, "sink");
        this.f29365a = sink;
        h hVar = new h();
        this.f29366b = hVar;
        this.f29367c = 16384;
        this.f29369e = new Hpack.Writer(hVar);
    }

    public final synchronized void I(boolean z2, int i4, h hVar, int i10) {
        if (this.f29368d) {
            throw new IOException("closed");
        }
        Q(i4, i10, 0, z2 ? 1 : 0);
        if (i10 > 0) {
            i iVar = this.f29365a;
            m.c(hVar);
            iVar.Y(i10, hVar);
        }
    }

    public final void Q(int i4, int i10, int i11, int i12) {
        Level level = Level.FINE;
        Logger logger = f29364f;
        if (logger.isLoggable(level)) {
            Http2.f29271a.getClass();
            logger.fine(Http2.a(false, i4, i10, i11, i12));
        }
        if (i10 > this.f29367c) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f29367c + ": " + i10).toString());
        }
        if ((Integer.MIN_VALUE & i4) != 0) {
            throw new IllegalArgumentException(c.e(i4, "reserved bit set: ").toString());
        }
        byte[] bArr = Util.f29067a;
        i iVar = this.f29365a;
        m.f(iVar, "<this>");
        iVar.writeByte((i10 >>> 16) & 255);
        iVar.writeByte((i10 >>> 8) & 255);
        iVar.writeByte(i10 & 255);
        iVar.writeByte(i11 & 255);
        iVar.writeByte(i12 & 255);
        iVar.writeInt(i4 & Integer.MAX_VALUE);
    }

    public final synchronized void X(int i4, ErrorCode errorCode, byte[] bArr) {
        if (this.f29368d) {
            throw new IOException("closed");
        }
        if (errorCode.f29243a == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        Q(0, bArr.length + 8, 7, 0);
        this.f29365a.writeInt(i4);
        this.f29365a.writeInt(errorCode.f29243a);
        if (bArr.length != 0) {
            this.f29365a.write(bArr);
        }
        this.f29365a.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f29368d = true;
        this.f29365a.close();
    }

    public final synchronized void flush() {
        if (this.f29368d) {
            throw new IOException("closed");
        }
        this.f29365a.flush();
    }

    public final synchronized void k(Settings peerSettings) {
        try {
            m.f(peerSettings, "peerSettings");
            if (this.f29368d) {
                throw new IOException("closed");
            }
            int i4 = this.f29367c;
            int i10 = peerSettings.f29379a;
            if ((i10 & 32) != 0) {
                i4 = peerSettings.f29380b[5];
            }
            this.f29367c = i4;
            if (((i10 & 2) != 0 ? peerSettings.f29380b[1] : -1) != -1) {
                Hpack.Writer writer = this.f29369e;
                int i11 = (i10 & 2) != 0 ? peerSettings.f29380b[1] : -1;
                writer.getClass();
                int iMin = Math.min(i11, 16384);
                int i12 = writer.f29266d;
                if (i12 != iMin) {
                    if (iMin < i12) {
                        writer.f29264b = Math.min(writer.f29264b, iMin);
                    }
                    writer.f29265c = true;
                    writer.f29266d = iMin;
                    int i13 = writer.f29270h;
                    if (iMin < i13) {
                        if (iMin == 0) {
                            Header[] headerArr = writer.f29267e;
                            l.E(0, headerArr.length, null, headerArr);
                            writer.f29268f = writer.f29267e.length - 1;
                            writer.f29269g = 0;
                            writer.f29270h = 0;
                        } else {
                            writer.a(i13 - iMin);
                        }
                    }
                }
            }
            Q(0, 0, 4, 1);
            this.f29365a.flush();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void l0(boolean z2, int i4, ArrayList arrayList) {
        if (this.f29368d) {
            throw new IOException("closed");
        }
        this.f29369e.d(arrayList);
        long j = this.f29366b.f30003b;
        long jMin = Math.min(this.f29367c, j);
        int i10 = j == jMin ? 4 : 0;
        if (z2) {
            i10 |= 1;
        }
        Q(i4, (int) jMin, 1, i10);
        this.f29365a.Y(jMin, this.f29366b);
        if (j > jMin) {
            long j10 = j - jMin;
            while (j10 > 0) {
                long jMin2 = Math.min(this.f29367c, j10);
                j10 -= jMin2;
                Q(i4, (int) jMin2, 9, j10 == 0 ? 4 : 0);
                this.f29365a.Y(jMin2, this.f29366b);
            }
        }
    }

    public final synchronized void m0(int i4, int i10, boolean z2) {
        if (this.f29368d) {
            throw new IOException("closed");
        }
        Q(0, 8, 6, z2 ? 1 : 0);
        this.f29365a.writeInt(i4);
        this.f29365a.writeInt(i10);
        this.f29365a.flush();
    }

    public final synchronized void n0(int i4, ErrorCode errorCode) {
        if (this.f29368d) {
            throw new IOException("closed");
        }
        if (errorCode.f29243a == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Q(i4, 4, 3, 0);
        this.f29365a.writeInt(errorCode.f29243a);
        this.f29365a.flush();
    }

    public final synchronized void o0(int i4, long j) {
        if (this.f29368d) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        Q(i4, 4, 8, 0);
        this.f29365a.writeInt((int) j);
        this.f29365a.flush();
    }
}
