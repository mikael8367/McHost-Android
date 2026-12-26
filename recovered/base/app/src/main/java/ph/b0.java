package ph;

import cf.l3;
import com.google.android.gms.internal.measurement.cc;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f29967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f29968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29969c;

    public b0(h0 source) {
        kotlin.jvm.internal.m.f(source, "source");
        this.f29967a = source;
        this.f29968b = new h();
    }

    @Override // ph.j
    public final String A(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "limit < 0: ").toString());
        }
        long j10 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jI = I((byte) 10, 0L, j10);
        h hVar = this.f29968b;
        if (jI != -1) {
            return qh.a.a(jI, hVar);
        }
        if (j10 < Long.MAX_VALUE && T(j10) && hVar.n0(j10 - 1) == 13 && T(j10 + 1) && hVar.n0(j10) == 10) {
            return qh.a.a(j10, hVar);
        }
        h hVar2 = new h();
        hVar.l0(hVar2, 0L, Math.min(32, hVar.f30003b));
        throw new EOFException("\\n not found: limit=" + Math.min(hVar.f30003b, j) + " content=" + hVar2.l(hVar2.f30003b).e() + (char) 8230);
    }

    public final long I(byte b10, long j, long j10) {
        if (this.f29969c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j10, "fromIndex=0 toIndex=").toString());
        }
        long jMax = 0;
        while (jMax < j10) {
            h hVar = this.f29968b;
            byte b11 = b10;
            long j11 = j10;
            long jO0 = hVar.o0(b11, jMax, j11);
            if (jO0 != -1) {
                return jO0;
            }
            long j12 = hVar.f30003b;
            if (j12 >= j11 || this.f29967a.y(8192L, hVar) == -1) {
                break;
            }
            jMax = Math.max(jMax, j12);
            b10 = b11;
            j10 = j11;
        }
        return -1L;
    }

    @Override // ph.j
    public final String O(Charset charset) {
        h0 h0Var = this.f29967a;
        h hVar = this.f29968b;
        hVar.z0(h0Var);
        return hVar.u0(hVar.f30003b, charset);
    }

    public final int Q() throws EOFException {
        d0(4L);
        int i4 = this.f29968b.readInt();
        return ((i4 & 255) << 24) | (((-16777216) & i4) >>> 24) | ((16711680 & i4) >>> 8) | ((65280 & i4) << 8);
    }

    @Override // ph.j
    public final boolean T(long j) {
        h hVar;
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount < 0: ").toString());
        }
        if (this.f29969c) {
            throw new IllegalStateException("closed");
        }
        do {
            hVar = this.f29968b;
            if (hVar.f30003b >= j) {
                return true;
            }
        } while (this.f29967a.y(8192L, hVar) != -1);
        return false;
    }

    @Override // ph.j
    public final void V(long j, h hVar) throws EOFException {
        h hVar2 = this.f29968b;
        try {
            d0(j);
            hVar2.V(j, hVar);
        } catch (EOFException e10) {
            hVar.z0(hVar2);
            throw e10;
        }
    }

    @Override // ph.j
    public final String W() {
        return A(Long.MAX_VALUE);
    }

    public final long X() throws EOFException {
        d0(8L);
        long j = this.f29968b.readLong();
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    @Override // ph.j
    public final String Z() {
        h0 h0Var = this.f29967a;
        h hVar = this.f29968b;
        hVar.z0(h0Var);
        return hVar.Z();
    }

    @Override // ph.j
    public final h c() {
        return this.f29968b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f29969c) {
            return;
        }
        this.f29969c = true;
        this.f29967a.close();
        h hVar = this.f29968b;
        hVar.skip(hVar.f30003b);
    }

    @Override // ph.h0
    public final j0 d() {
        return this.f29967a.d();
    }

    @Override // ph.j
    public final void d0(long j) throws EOFException {
        if (!T(j)) {
            throw new EOFException();
        }
    }

    @Override // ph.j
    public final long i0() throws EOFException {
        h hVar;
        d0(1L);
        int i4 = 0;
        while (true) {
            int i10 = i4 + 1;
            boolean zT = T(i10);
            hVar = this.f29968b;
            if (!zT) {
                break;
            }
            byte bN0 = hVar.n0(i4);
            if ((bN0 < 48 || bN0 > 57) && ((bN0 < 97 || bN0 > 102) && (bN0 < 65 || bN0 > 70))) {
                if (i4 != 0) {
                    break;
                }
                l3.i(16);
                String string = Integer.toString(bN0, 16);
                kotlin.jvm.internal.m.e(string, "toString(...)");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i4 = i10;
        }
        return hVar.i0();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f29969c;
    }

    public final boolean k() {
        if (this.f29969c) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f29968b;
        return hVar.m0() && this.f29967a.y(8192L, hVar) == -1;
    }

    @Override // ph.j
    public final InputStream k0() {
        return new cc(this, 4);
    }

    @Override // ph.j
    public final k l(long j) throws EOFException {
        d0(j);
        return this.f29968b.l(j);
    }

    public final short l0() throws EOFException {
        d0(2L);
        return this.f29968b.t0();
    }

    public final String m0(long j) throws EOFException {
        d0(j);
        h hVar = this.f29968b;
        hVar.getClass();
        return hVar.u0(j, sg.a.f32172a);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        h hVar = this.f29968b;
        if (hVar.f30003b == 0 && this.f29967a.y(8192L, hVar) == -1) {
            return -1;
        }
        return hVar.read(sink);
    }

    @Override // ph.j
    public final byte readByte() throws EOFException {
        d0(1L);
        return this.f29968b.readByte();
    }

    @Override // ph.j
    public final void readFully(byte[] sink) throws EOFException {
        h hVar = this.f29968b;
        kotlin.jvm.internal.m.f(sink, "sink");
        try {
            d0(sink.length);
            hVar.readFully(sink);
        } catch (EOFException e10) {
            int i4 = 0;
            while (true) {
                long j = hVar.f30003b;
                if (j <= 0) {
                    throw e10;
                }
                int i10 = hVar.read(sink, i4, (int) j);
                if (i10 == -1) {
                    throw new AssertionError();
                }
                i4 += i10;
            }
        }
    }

    @Override // ph.j
    public final int readInt() throws EOFException {
        d0(4L);
        return this.f29968b.readInt();
    }

    @Override // ph.j
    public final long readLong() throws EOFException {
        d0(8L);
        return this.f29968b.readLong();
    }

    @Override // ph.j
    public final short readShort() throws EOFException {
        d0(2L);
        return this.f29968b.readShort();
    }

    @Override // ph.j
    public final void skip(long j) throws EOFException {
        if (this.f29969c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            h hVar = this.f29968b;
            if (hVar.f30003b == 0 && this.f29967a.y(8192L, hVar) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, hVar.f30003b);
            hVar.skip(jMin);
            j -= jMin;
        }
    }

    @Override // ph.j
    public final byte[] t() {
        h0 h0Var = this.f29967a;
        h hVar = this.f29968b;
        hVar.z0(h0Var);
        return hVar.s0(hVar.f30003b);
    }

    public final String toString() {
        return "buffer(" + this.f29967a + ')';
    }

    @Override // ph.j
    public final int w(x options) throws EOFException {
        h hVar;
        kotlin.jvm.internal.m.f(options, "options");
        if (this.f29969c) {
            throw new IllegalStateException("closed");
        }
        do {
            hVar = this.f29968b;
            int iB = qh.a.b(hVar, options, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                hVar.skip(options.f30040a[iB].d());
                return iB;
            }
        } while (this.f29967a.y(8192L, hVar) != -1);
        return -1;
    }

    @Override // ph.h0
    public final long y(long j, h sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount < 0: ").toString());
        }
        if (this.f29969c) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f29968b;
        if (hVar.f30003b == 0 && this.f29967a.y(8192L, hVar) == -1) {
            return -1L;
        }
        return hVar.y(Math.min(j, hVar.f30003b), sink);
    }

    @Override // ph.j
    public final long z(a0 a0Var) {
        h hVar;
        long j = 0;
        while (true) {
            h0 h0Var = this.f29967a;
            hVar = this.f29968b;
            if (h0Var.y(8192L, hVar) == -1) {
                break;
            }
            long jX = hVar.X();
            if (jX > 0) {
                j += jX;
                a0Var.Y(jX, hVar);
            }
        }
        long j10 = hVar.f30003b;
        if (j10 <= 0) {
            return j;
        }
        long j11 = j + j10;
        a0Var.Y(j10, hVar);
        return j11;
    }
}
