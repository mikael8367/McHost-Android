package oi;

import com.google.android.gms.internal.ads.yb1;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DataInputStream f28816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ti.a f28817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public yb1 f28818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ui.a f28819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28820f = 0;
    public boolean C = false;
    public boolean D = true;
    public boolean E = true;
    public boolean F = false;
    public IOException G = null;
    public final byte[] H = new byte[1];

    public i(InputStream inputStream, int i4, a aVar) {
        inputStream.getClass();
        this.f28815a = aVar;
        this.f28816b = new DataInputStream(inputStream);
        this.f28818d = new yb1(aVar);
        this.f28817c = new ti.a(I(i4), aVar);
    }

    public static int I(int i4) {
        if (i4 < 4096 || i4 > 2147483632) {
            throw new IllegalArgumentException(l.c.e(i4, "Unsupported dictionary size "));
        }
        return (i4 + 15) & (-16);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        DataInputStream dataInputStream = this.f28816b;
        if (dataInputStream == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.G;
        if (iOException == null) {
            return this.C ? this.f28820f : Math.min(this.f28820f, dataInputStream.available());
        }
        throw iOException;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f28816b != null) {
            if (this.f28817c != null) {
                this.f28815a.getClass();
                this.f28817c = null;
                this.f28818d.getClass();
                this.f28818d = null;
            }
            try {
                this.f28816b.close();
            } finally {
                this.f28816b = null;
            }
        }
    }

    public final void k() throws IOException {
        int unsignedByte = this.f28816b.readUnsignedByte();
        if (unsignedByte == 0) {
            this.F = true;
            if (this.f28817c != null) {
                this.f28815a.getClass();
                this.f28817c = null;
                this.f28818d.getClass();
                this.f28818d = null;
                return;
            }
            return;
        }
        if (unsignedByte >= 224 || unsignedByte == 1) {
            this.E = true;
            this.D = false;
            ti.a aVar = this.f28817c;
            aVar.f33036c = 0;
            aVar.f33037d = 0;
            aVar.f33038e = 0;
            aVar.f33039f = 0;
            aVar.f33034a[aVar.f33035b - 1] = 0;
        } else if (this.D) {
            throw new c();
        }
        if (unsignedByte < 128) {
            if (unsignedByte > 2) {
                throw new c();
            }
            this.C = false;
            this.f28820f = this.f28816b.readUnsignedShort() + 1;
            return;
        }
        this.C = true;
        int i4 = (unsignedByte & 31) << 16;
        this.f28820f = i4;
        this.f28820f = this.f28816b.readUnsignedShort() + 1 + i4;
        int unsignedShort = this.f28816b.readUnsignedShort();
        int i10 = unsignedShort + 1;
        if (unsignedByte >= 192) {
            this.E = false;
            int unsignedByte2 = this.f28816b.readUnsignedByte();
            if (unsignedByte2 > 224) {
                throw new c();
            }
            int i11 = unsignedByte2 / 45;
            int i12 = unsignedByte2 - (i11 * 45);
            int i13 = i12 / 9;
            int i14 = i12 - (i13 * 9);
            if (i14 + i13 > 4) {
                throw new c();
            }
            this.f28819e = new ui.a(this.f28817c, this.f28818d, i14, i13, i11);
        } else {
            if (this.E) {
                throw new c();
            }
            if (unsignedByte >= 160) {
                this.f28819e.b();
            }
        }
        yb1 yb1Var = this.f28818d;
        DataInputStream dataInputStream = this.f28816b;
        yb1Var.getClass();
        if (i10 < 5) {
            throw new c();
        }
        if (dataInputStream.readUnsignedByte() != 0) {
            throw new c();
        }
        yb1Var.f14828b = dataInputStream.readInt();
        yb1Var.f14827a = -1;
        int i15 = unsignedShort - 4;
        byte[] bArr = yb1Var.f14829c;
        int length = bArr.length - i15;
        yb1Var.f14830d = length;
        dataInputStream.readFully(bArr, length, i15);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.H;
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
        if (i10 == 0) {
            return 0;
        }
        if (this.f28816b == null) {
            throw new o("Stream closed");
        }
        IOException iOException = this.G;
        if (iOException != null) {
            throw iOException;
        }
        if (this.F) {
            return -1;
        }
        int i12 = 0;
        while (i10 > 0) {
            try {
                if (this.f28820f == 0) {
                    k();
                    if (this.F) {
                        if (i12 == 0) {
                            return -1;
                        }
                    }
                }
                int iMin = Math.min(this.f28820f, i10);
                if (this.C) {
                    ti.a aVar = this.f28817c;
                    int i13 = aVar.f33035b;
                    int i14 = aVar.f33037d;
                    if (i13 - i14 <= iMin) {
                        aVar.f33039f = i13;
                    } else {
                        aVar.f33039f = i14 + iMin;
                    }
                    this.f28819e.a();
                } else {
                    ti.a aVar2 = this.f28817c;
                    DataInputStream dataInputStream = this.f28816b;
                    int iMin2 = Math.min(aVar2.f33035b - aVar2.f33037d, iMin);
                    dataInputStream.readFully(aVar2.f33034a, aVar2.f33037d, iMin2);
                    int i15 = aVar2.f33037d + iMin2;
                    aVar2.f33037d = i15;
                    if (aVar2.f33038e < i15) {
                        aVar2.f33038e = i15;
                    }
                }
                ti.a aVar3 = this.f28817c;
                int i16 = aVar3.f33037d;
                int i17 = aVar3.f33036c;
                int i18 = i16 - i17;
                if (i16 == aVar3.f33035b) {
                    aVar3.f33037d = 0;
                }
                System.arraycopy(aVar3.f33034a, i17, bArr, i4, i18);
                aVar3.f33036c = aVar3.f33037d;
                i4 += i18;
                i10 -= i18;
                i12 += i18;
                int i19 = this.f28820f - i18;
                this.f28820f = i19;
                if (i19 == 0) {
                    yb1 yb1Var = this.f28818d;
                    if (yb1Var.f14830d != yb1Var.f14829c.length || yb1Var.f14828b != 0 || this.f28817c.f33040g > 0) {
                        throw new c();
                    }
                }
            } catch (IOException e10) {
                this.G = e10;
                throw e10;
            }
        }
        return i12;
    }
}
