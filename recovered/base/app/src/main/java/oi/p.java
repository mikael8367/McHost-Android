package oi;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends InputStream {
    public IOException C;
    public final byte[] D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f28837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f28838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28840f;

    public p(InputStream inputStream) throws IOException {
        a aVar = a.f28803a;
        this.f28840f = false;
        this.C = null;
        this.D = new byte[1];
        this.f28835a = aVar;
        this.f28837c = inputStream;
        this.f28836b = -1;
        this.f28839e = true;
        byte[] bArr = new byte[12];
        new DataInputStream(inputStream).readFully(bArr);
        this.f28838d = new k(inputStream, -1, true, bArr, aVar);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        if (this.f28837c == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.C;
        if (iOException != null) {
            throw iOException;
        }
        k kVar = this.f28838d;
        if (kVar == null) {
            return 0;
        }
        return kVar.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f28837c != null) {
            k kVar = this.f28838d;
            if (kVar != null) {
                kVar.k(false);
                this.f28838d = null;
            }
            try {
                this.f28837c.close();
            } finally {
                this.f28837c = null;
            }
        }
    }

    public final void k() throws IOException {
        DataInputStream dataInputStream = new DataInputStream(this.f28837c);
        byte[] bArr = new byte[12];
        while (dataInputStream.read(bArr, 0, 1) != -1) {
            dataInputStream.readFully(bArr, 1, 3);
            if (bArr[0] != 0 || bArr[1] != 0 || bArr[2] != 0 || bArr[3] != 0) {
                dataInputStream.readFully(bArr, 4, 8);
                try {
                    this.f28838d = new k(this.f28837c, this.f28836b, this.f28839e, bArr, this.f28835a);
                    return;
                } catch (n unused) {
                    throw new c("Garbage after a valid XZ Stream");
                }
            }
        }
        this.f28840f = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.D;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int i11;
        if (i4 < 0 || i10 < 0 || (i11 = i4 + i10) < 0 || i11 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = 0;
        if (i10 == 0) {
            return 0;
        }
        if (this.f28837c == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.C;
        if (iOException != null) {
            throw iOException;
        }
        if (!this.f28840f) {
            while (i10 > 0) {
                try {
                    if (this.f28838d == null) {
                        k();
                        if (this.f28840f) {
                            if (i12 == 0) {
                            }
                        }
                    }
                    int i13 = this.f28838d.read(bArr, i4, i10);
                    if (i13 > 0) {
                        i12 += i13;
                        i4 += i13;
                        i10 -= i13;
                    } else if (i13 == -1) {
                        this.f28838d = null;
                    }
                } catch (IOException e10) {
                    this.C = e10;
                    if (i12 == 0) {
                        throw e10;
                    }
                }
            }
            return i12;
        }
        return -1;
    }
}
