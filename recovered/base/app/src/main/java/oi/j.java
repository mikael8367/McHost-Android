package oi;

import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends InputStream {
    public static final /* synthetic */ int F = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f28821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wi.b f28822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28823c = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28824d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28825e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28826f = 0;
    public boolean C = false;
    public IOException D = null;
    public final byte[] E = new byte[1];

    public j(InputStream inputStream, wi.b bVar) {
        inputStream.getClass();
        this.f28821a = inputStream;
        this.f28822b = bVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        if (this.f28821a == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.D;
        if (iOException == null) {
            return this.f28825e;
        }
        throw iOException;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.f28821a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } finally {
                this.f28821a = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.E;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int i11;
        byte[] bArr2 = this.f28823c;
        if (i4 < 0 || i10 < 0 || (i11 = i4 + i10) < 0 || i11 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == 0) {
            return 0;
        }
        if (this.f28821a == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.D;
        if (iOException != null) {
            throw iOException;
        }
        int i12 = 0;
        while (true) {
            try {
                int iMin = Math.min(this.f28825e, i10);
                System.arraycopy(bArr2, this.f28824d, bArr, i4, iMin);
                int i13 = this.f28824d + iMin;
                this.f28824d = i13;
                int i14 = this.f28825e - iMin;
                this.f28825e = i14;
                i4 += iMin;
                i10 -= iMin;
                i12 += iMin;
                int i15 = this.f28826f;
                if (i13 + i14 + i15 == 4096) {
                    System.arraycopy(bArr2, i13, bArr2, 0, i14 + i15);
                    this.f28824d = 0;
                }
                if (i10 == 0 || this.C) {
                    break;
                    break;
                }
                int i16 = this.f28824d + this.f28825e + this.f28826f;
                int i17 = this.f28821a.read(bArr2, i16, 4096 - i16);
                if (i17 == -1) {
                    this.C = true;
                    this.f28825e = this.f28826f;
                    this.f28826f = 0;
                } else {
                    int i18 = this.f28826f + i17;
                    this.f28826f = i18;
                    int iA = this.f28822b.a(bArr2, this.f28824d, i18);
                    this.f28825e = iA;
                    this.f28826f -= iA;
                }
            } catch (IOException e10) {
                this.D = e10;
                throw e10;
            }
        }
        if (i12 > 0) {
            return i12;
        }
        return -1;
    }
}
