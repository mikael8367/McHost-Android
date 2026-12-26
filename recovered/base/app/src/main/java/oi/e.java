package oi;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f28811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final od.c f28812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f28813c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f28814d = new byte[1];

    public e(InputStream inputStream, int i4) {
        inputStream.getClass();
        this.f28811a = inputStream;
        this.f28812b = new od.c(i4);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        InputStream inputStream = this.f28811a;
        if (inputStream == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.f28813c;
        if (iOException == null) {
            return inputStream.available();
        }
        throw iOException;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.f28811a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } finally {
                this.f28811a = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f28814d;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        if (i10 == 0) {
            return 0;
        }
        InputStream inputStream = this.f28811a;
        if (inputStream == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.f28813c;
        if (iOException != null) {
            throw iOException;
        }
        try {
            int i11 = inputStream.read(bArr, i4, i10);
            if (i11 == -1) {
                return -1;
            }
            od.c cVar = this.f28812b;
            cVar.getClass();
            int i12 = i4 + i11;
            while (i4 < i12) {
                byte b10 = bArr[i4];
                byte[] bArr2 = cVar.f28611b;
                int i13 = cVar.f28610a;
                int i14 = cVar.f28612c;
                byte b11 = (byte) (b10 + bArr2[(i13 + i14) & 255]);
                bArr[i4] = b11;
                cVar.f28612c = i14 - 1;
                bArr2[i14 & 255] = b11;
                i4++;
            }
            return i11;
        } catch (IOException e10) {
            this.f28813c = e10;
            throw e10;
        }
    }
}
