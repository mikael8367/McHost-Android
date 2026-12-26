package yh;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends InputStream {
    public c C;
    public c D;
    public final od.c E = new od.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedInputStream f36684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f36685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f36689f;

    public e(int i4, int i10, BufferedInputStream bufferedInputStream) {
        if (i4 != 4096 && i4 != 8192) {
            throw new IllegalArgumentException("The dictionary size must be 4096 or 8192");
        }
        if (i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException("The number of trees must be 2 or 3");
        }
        this.f36686c = i4;
        this.f36687d = i10;
        this.f36688e = i10;
        this.f36684a = bufferedInputStream;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f36684a.close();
    }

    public final void k() throws IOException {
        od.c cVar = this.E;
        BufferedInputStream bufferedInputStream = this.f36684a;
        if (this.f36685b == null) {
            hi.c cVar2 = new hi.c(hi.a.I(bufferedInputStream));
            try {
                if (this.f36687d == 3) {
                    this.f36689f = c.b(cVar2, 256);
                }
                this.C = c.b(cVar2, 64);
                this.D = c.b(cVar2, 64);
                synchronized (cVar2) {
                }
                cVar2.close();
                this.f36685b = new d(bufferedInputStream, ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th2) {
                try {
                    cVar2.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        int iK = (int) this.f36685b.k(1);
        if (iK == -1) {
            return;
        }
        if (iK == 1) {
            c cVar3 = this.f36689f;
            int iC = cVar3 != null ? cVar3.c(this.f36685b) : (int) this.f36685b.k(8);
            if (iC == -1) {
                return;
            }
            byte[] bArr = cVar.f28611b;
            int i4 = cVar.f28612c;
            bArr[i4] = (byte) iC;
            cVar.f28612c = (i4 + 1) % 32768;
            return;
        }
        int i10 = this.f36686c == 4096 ? 6 : 7;
        int iQ = (int) this.f36685b.Q(i10);
        int iC2 = this.D.c(this.f36685b);
        if (iC2 != -1 || iQ > 0) {
            int i11 = (iC2 << i10) | iQ;
            int iC3 = this.C.c(this.f36685b);
            if (iC3 == 63) {
                long jQ = this.f36685b.Q(8);
                if (jQ == -1) {
                    return;
                } else {
                    iC3 = ci.d.a(iC3, jQ);
                }
            }
            int i12 = iC3 + this.f36688e;
            int i13 = cVar.f28612c - (i11 + 1);
            int i14 = i12 + i13;
            while (i13 < i14) {
                byte[] bArr2 = cVar.f28611b;
                int i15 = cVar.f28612c;
                bArr2[i15] = bArr2[(i13 + 32768) % 32768];
                cVar.f28612c = (i15 + 1) % 32768;
                i13++;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        od.c cVar = this.E;
        if (cVar.f28610a == cVar.f28612c) {
            try {
                k();
            } catch (IllegalArgumentException e10) {
                throw new IOException("bad IMPLODE stream", e10);
            }
        }
        int i4 = cVar.f28610a;
        if (i4 == cVar.f28612c) {
            return -1;
        }
        byte b10 = cVar.f28611b[i4];
        cVar.f28610a = (i4 + 1) % 32768;
        return b10 & 255;
    }
}
