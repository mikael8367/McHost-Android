package bi;

import java.io.BufferedInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends zh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BufferedInputStream f2888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f2889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f2890c;

    public a(BufferedInputStream bufferedInputStream) {
        g gVar = new g(bufferedInputStream);
        this.f2890c = new byte[1];
        this.f2889b = gVar;
        this.f2888a = bufferedInputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        g gVar = this.f2889b;
        if (gVar != null) {
            return gVar.f2911b.c();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            g gVar = this.f2889b;
            byte[] bArr = di.c.f20336a;
            if (gVar != null) {
                try {
                    gVar.close();
                } catch (IOException unused) {
                }
            }
            this.f2889b = null;
        } finally {
            BufferedInputStream bufferedInputStream = this.f2888a;
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
                this.f2888a = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr;
        int i4;
        do {
            bArr = this.f2890c;
            i4 = read(bArr);
            if (i4 == -1) {
                return -1;
            }
        } while (i4 == 0);
        if (i4 == 1) {
            return bArr[0] & 255;
        }
        throw new IllegalStateException(l.c.e(i4, "Invalid return value from read: "));
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        if (i10 == 0) {
            return 0;
        }
        g gVar = this.f2889b;
        if (gVar == null) {
            return -1;
        }
        try {
            int I = gVar.I(bArr, i4, i10);
            synchronized (this.f2889b.f2912c.f5499a) {
            }
            if (I == -1) {
                g gVar2 = this.f2889b;
                byte[] bArr2 = di.c.f20336a;
                if (gVar2 != null) {
                    try {
                        gVar2.close();
                    } catch (IOException unused) {
                    }
                }
                this.f2889b = null;
            }
            return I;
        } catch (RuntimeException e10) {
            throw new IOException("Invalid Deflate64 input", e10);
        }
    }
}
