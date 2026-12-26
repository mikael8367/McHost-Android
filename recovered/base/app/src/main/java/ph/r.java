package ph;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f30026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f30027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Inflater f30028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f30029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CRC32 f30030e;

    public r(h0 source) {
        kotlin.jvm.internal.m.f(source, "source");
        b0 b0Var = new b0(source);
        this.f30027b = b0Var;
        Inflater inflater = new Inflater(true);
        this.f30028c = inflater;
        this.f30029d = new s(b0Var, inflater);
        this.f30030e = new CRC32();
    }

    public static void k(int i4, int i10, String str) throws IOException {
        if (i10 != i4) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i10), Integer.valueOf(i4)}, 3)));
        }
    }

    public final void I(h hVar, long j, long j10) {
        c0 c0Var = hVar.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        while (true) {
            int i4 = c0Var.f29975c;
            int i10 = c0Var.f29974b;
            if (j < i4 - i10) {
                break;
            }
            j -= (long) (i4 - i10);
            c0Var = c0Var.f29978f;
            kotlin.jvm.internal.m.c(c0Var);
        }
        while (j10 > 0) {
            int i11 = (int) (((long) c0Var.f29974b) + j);
            int iMin = (int) Math.min(c0Var.f29975c - i11, j10);
            this.f30030e.update(c0Var.f29973a, i11, iMin);
            j10 -= (long) iMin;
            c0Var = c0Var.f29978f;
            kotlin.jvm.internal.m.c(c0Var);
            j = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f30029d.close();
    }

    @Override // ph.h0
    public final j0 d() {
        return this.f30027b.f29967a.d();
    }

    @Override // ph.h0
    public final long y(long j, h sink) throws IOException {
        r rVar = this;
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b10 = rVar.f30026a;
        CRC32 crc32 = rVar.f30030e;
        b0 b0Var = rVar.f30027b;
        if (b10 == 0) {
            b0Var.d0(10L);
            h hVar = b0Var.f29968b;
            byte bN0 = hVar.n0(3L);
            boolean z2 = ((bN0 >> 1) & 1) == 1;
            if (z2) {
                rVar.I(hVar, 0L, 10L);
            }
            k(8075, b0Var.readShort(), "ID1ID2");
            b0Var.skip(8L);
            if (((bN0 >> 2) & 1) == 1) {
                b0Var.d0(2L);
                if (z2) {
                    I(hVar, 0L, 2L);
                }
                long jT0 = hVar.t0() & 65535;
                b0Var.d0(jT0);
                if (z2) {
                    I(hVar, 0L, jT0);
                }
                b0Var.skip(jT0);
            }
            if (((bN0 >> 3) & 1) == 1) {
                long jI = b0Var.I((byte) 0, 0L, Long.MAX_VALUE);
                if (jI == -1) {
                    throw new EOFException();
                }
                if (z2) {
                    I(hVar, 0L, jI + 1);
                }
                b0Var.skip(jI + 1);
            }
            if (((bN0 >> 4) & 1) == 1) {
                long jI2 = b0Var.I((byte) 0, 0L, Long.MAX_VALUE);
                if (jI2 == -1) {
                    throw new EOFException();
                }
                if (z2) {
                    rVar = this;
                    rVar.I(hVar, 0L, jI2 + 1);
                } else {
                    rVar = this;
                }
                b0Var.skip(jI2 + 1);
            } else {
                rVar = this;
            }
            if (z2) {
                k(b0Var.l0(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            rVar.f30026a = (byte) 1;
        }
        if (rVar.f30026a == 1) {
            long j10 = sink.f30003b;
            long jY = rVar.f30029d.y(j, sink);
            if (jY != -1) {
                rVar.I(sink, j10, jY);
                return jY;
            }
            rVar.f30026a = (byte) 2;
        }
        if (rVar.f30026a == 2) {
            k(b0Var.Q(), (int) crc32.getValue(), "CRC");
            k(b0Var.Q(), (int) rVar.f30028c.getBytesWritten(), "ISIZE");
            rVar.f30026a = (byte) 3;
            if (!b0Var.k()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
