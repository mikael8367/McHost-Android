package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import ph.h;
import ph.j;
import ph.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WebSocketReader implements Closeable {
    public long C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final h G;
    public final h H;
    public MessageInflater I;
    public final byte[] J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f29504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameCallback f29505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29509f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface FrameCallback {
        void a(k kVar);

        void c(String str);

        void d(k kVar);

        void g(k kVar);

        void h(int i4, String str);
    }

    public WebSocketReader(j source, RealWebSocket frameCallback, boolean z2, boolean z8) {
        m.f(source, "source");
        m.f(frameCallback, "frameCallback");
        this.f29504a = source;
        this.f29505b = frameCallback;
        this.f29506c = z2;
        this.f29507d = z8;
        this.G = new h();
        this.H = new h();
        this.J = null;
    }

    public final void I() throws IOException {
        boolean z2;
        if (this.f29508e) {
            throw new IOException("closed");
        }
        j jVar = this.f29504a;
        long jH = jVar.d().h();
        jVar.d().b();
        try {
            byte b10 = jVar.readByte();
            byte[] bArr = Util.f29067a;
            jVar.d().g(jH, TimeUnit.NANOSECONDS);
            int i4 = b10 & 15;
            this.f29509f = i4;
            boolean z8 = (b10 & 128) != 0;
            this.D = z8;
            boolean z10 = (b10 & 8) != 0;
            this.E = z10;
            if (z10 && !z8) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z11 = (b10 & 64) != 0;
            if (i4 == 1 || i4 == 2) {
                if (!z11) {
                    z2 = false;
                } else {
                    if (!this.f29506c) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z2 = true;
                }
                this.F = z2;
            } else if (z11) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b10 & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b10 & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b11 = jVar.readByte();
            boolean z12 = (b11 & 128) != 0;
            if (z12) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = b11 & 127;
            this.C = j;
            if (j == 126) {
                this.C = jVar.readShort() & 65535;
            } else if (j == 127) {
                long j10 = jVar.readLong();
                this.C = j10;
                if (j10 < 0) {
                    StringBuilder sb2 = new StringBuilder("Frame length 0x");
                    String hexString = Long.toHexString(this.C);
                    m.e(hexString, "toHexString(this)");
                    sb2.append(hexString);
                    sb2.append(" > 0x7FFFFFFFFFFFFFFF");
                    throw new ProtocolException(sb2.toString());
                }
            }
            if (this.E && this.C > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z12) {
                byte[] bArr2 = this.J;
                m.c(bArr2);
                jVar.readFully(bArr2);
            }
        } catch (Throwable th2) {
            jVar.d().g(jH, TimeUnit.NANOSECONDS);
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        MessageInflater messageInflater = this.I;
        if (messageInflater != null) {
            messageInflater.close();
        }
    }

    public final void k() throws ProtocolException, EOFException {
        short s3;
        String strZ;
        long j = this.C;
        h hVar = this.G;
        if (j > 0) {
            this.f29504a.V(j, hVar);
        }
        int i4 = this.f29509f;
        FrameCallback frameCallback = this.f29505b;
        switch (i4) {
            case 8:
                long j10 = hVar.f30003b;
                if (j10 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j10 != 0) {
                    s3 = hVar.readShort();
                    strZ = hVar.Z();
                    WebSocketProtocol.f29503a.getClass();
                    String strA = WebSocketProtocol.a(s3);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s3 = 1005;
                    strZ = "";
                }
                frameCallback.h(s3, strZ);
                this.f29508e = true;
                return;
            case 9:
                frameCallback.g(hVar.l(hVar.f30003b));
                return;
            case 10:
                frameCallback.a(hVar.l(hVar.f30003b));
                return;
            default:
                int i10 = this.f29509f;
                byte[] bArr = Util.f29067a;
                String hexString = Integer.toHexString(i10);
                m.e(hexString, "toHexString(this)");
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }
}
