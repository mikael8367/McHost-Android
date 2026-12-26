package q9;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteArrayInputStream f30448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u0 f30449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f30450c = new byte[8];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oj.a f30451d = new oj.a(4, (byte) 0);

    public v0(ByteArrayInputStream byteArrayInputStream) {
        this.f30448a = byteArrayInputStream;
    }

    public final long I() {
        boolean z2;
        X();
        byte b10 = this.f30449b.f30445a;
        if (b10 == 0) {
            z2 = true;
        } else {
            if (b10 != 32) {
                throw new IllegalStateException(l.c.e((this.f30449b.f30445a >> 5) & 7, "expected major type 0 or 1 but found "));
            }
            z2 = false;
        }
        long jM0 = m0();
        if (jM0 >= 0) {
            return z2 ? jM0 : ~jM0;
        }
        throw new UnsupportedOperationException("the maximum supported unsigned/negative integer is 9223372036854775807");
    }

    public final long Q() {
        o0((byte) -96);
        n0();
        long jM0 = m0();
        if (jM0 < 0 || jM0 > 4611686018427387903L) {
            throw new UnsupportedOperationException("the maximum supported map length is 4611686018427387903L");
        }
        if (jM0 > 0) {
            ((ArrayDeque) this.f30451d.f28842b).push(Long.valueOf(jM0 + jM0));
        }
        return jM0;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
    
        if (r0 != (-2)) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final q9.u0 X() {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q9.v0.X():q9.u0");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f30448a.close();
        this.f30451d.p();
    }

    public final long k() {
        o0((byte) -128);
        n0();
        long jM0 = m0();
        if (jM0 < 0) {
            throw new UnsupportedOperationException("the maximum supported array length is 9223372036854775807");
        }
        if (jM0 > 0) {
            ((ArrayDeque) this.f30451d.f28842b).push(Long.valueOf(jM0));
        }
        return jM0;
    }

    public final boolean l0() {
        o0((byte) -32);
        if (this.f30449b.f30446b > 24) {
            throw new IllegalStateException("expected simple value");
        }
        int iM0 = (int) m0();
        if (iM0 == 20) {
            return false;
        }
        if (iM0 == 21) {
            return true;
        }
        throw new IllegalStateException("expected FALSE or TRUE");
    }

    public final long m0() throws IOException {
        byte b10 = this.f30449b.f30446b;
        if (b10 < 24) {
            long j = b10;
            this.f30449b = null;
            return j;
        }
        if (b10 == 24) {
            int i4 = this.f30448a.read();
            if (i4 == -1) {
                throw new EOFException();
            }
            this.f30449b = null;
            return ((long) i4) & 255;
        }
        byte[] bArr = this.f30450c;
        if (b10 == 25) {
            p0(2, bArr);
            return ((((long) bArr[0]) & 255) << 8) | (((long) bArr[1]) & 255);
        }
        if (b10 == 26) {
            p0(4, bArr);
            return ((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16) | ((((long) bArr[2]) & 255) << 8) | (((long) bArr[3]) & 255);
        }
        if (b10 != 27) {
            u0 u0Var = this.f30449b;
            throw new IOException(com.google.android.recaptcha.internal.a.k("invalid additional information ", u0Var.f30446b, (u0Var.f30445a >> 5) & 7, " for major type "));
        }
        p0(8, bArr);
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((((long) bArr[4]) & 255) << 24) | ((((long) bArr[5]) & 255) << 16) | ((((long) bArr[6]) & 255) << 8) | (((long) bArr[7]) & 255);
    }

    public final void n0() {
        X();
        if (this.f30449b.f30446b == 31) {
            throw new IllegalStateException(l.c.e(this.f30449b.f30446b, "expected definite length but found "));
        }
    }

    public final void o0(byte b10) {
        X();
        if (this.f30449b.f30445a != b10) {
            throw new IllegalStateException(com.google.android.recaptcha.internal.a.k("expected major type ", (b10 >> 5) & 7, (this.f30449b.f30445a >> 5) & 7, " but found "));
        }
    }

    public final void p0(int i4, byte[] bArr) throws IOException {
        int i10 = 0;
        while (i10 != i4) {
            int i11 = this.f30448a.read(bArr, i10, i4 - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
        this.f30449b = null;
    }

    public final byte[] q0() {
        n0();
        long jM0 = m0();
        if (jM0 < 0 || jM0 > 2147483647L) {
            throw new UnsupportedOperationException("the maximum supported byte/text string length is 2147483647 bytes");
        }
        if (this.f30448a.available() < jM0) {
            throw new EOFException();
        }
        int i4 = (int) jM0;
        byte[] bArr = new byte[i4];
        p0(i4, bArr);
        return bArr;
    }
}
