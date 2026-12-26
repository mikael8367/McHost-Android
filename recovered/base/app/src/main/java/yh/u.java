package yh;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends zh.a {
    public int C;
    public final int[] D;
    public final byte[] E;
    public final byte[] F;
    public int G;
    public final boolean[] H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ci.a f36763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f36766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36767f;

    public u(BufferedInputStream bufferedInputStream) {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        this.f36762a = new byte[1];
        this.f36764c = -1;
        this.f36765d = 9;
        this.f36767f = -1;
        this.f36763b = new ci.a(bufferedInputStream, byteOrder);
        this.f36764c = 256;
        if (this.f36765d > 13) {
            throw new IllegalArgumentException("maxCodeSize 13 is out of bounds.");
        }
        this.D = new int[8192];
        this.E = new byte[8192];
        this.F = new byte[8192];
        this.G = 8192;
        for (int i4 = 0; i4 < 256; i4++) {
            this.D[i4] = -1;
            this.E[i4] = (byte) i4;
        }
        this.H = new boolean[this.D.length];
        for (int i10 = 0; i10 < 256; i10++) {
            this.H[i10] = true;
        }
        this.C = this.f36764c + 1;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f36763b.close();
    }

    public final int k(int i4, byte b10) {
        boolean[] zArr;
        int i10 = this.C;
        while (true) {
            zArr = this.H;
            if (i10 >= 8192 || !zArr[i10]) {
                break;
            }
            i10++;
        }
        this.C = i10;
        if (i10 < 8192) {
            this.D[i10] = i4;
            this.E[i10] = b10;
            this.C = i10 + 1;
        } else {
            i10 = -1;
        }
        if (i10 >= 0) {
            zArr[i10] = true;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = this.f36762a;
        int i4 = read(bArr);
        return i4 < 0 ? i4 : bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int iMin;
        int iMin2;
        int i11;
        boolean z2;
        if (i10 == 0) {
            return 0;
        }
        int length = this.F.length - this.G;
        if (length > 0) {
            iMin = Math.min(length, i10);
            System.arraycopy(this.F, this.G, bArr, i4, iMin);
            this.G += iMin;
        } else {
            iMin = 0;
        }
        while (true) {
            int i12 = i10 - iMin;
            if (i12 <= 0) {
                break;
            }
            int i13 = this.f36765d;
            if (i13 <= 31) {
                ci.a aVar = this.f36763b;
                int iK = (int) aVar.k(i13);
                int i14 = -1;
                if (iK >= 0) {
                    int i15 = this.f36764c;
                    boolean[] zArr = this.H;
                    if (iK != i15) {
                        if (zArr[iK]) {
                            z2 = false;
                        } else {
                            int i16 = this.f36767f;
                            if (i16 != -1) {
                                iK = k(i16, this.f36766e);
                                z2 = true;
                            } else {
                                throw new IOException("The first code can't be a reference to its preceding code");
                            }
                        }
                        int i17 = iK;
                        while (i17 >= 0) {
                            int i18 = this.G - 1;
                            this.G = i18;
                            this.F[i18] = this.E[i17];
                            i17 = this.D[i17];
                        }
                        int i19 = this.f36767f;
                        if (i19 != -1 && !z2) {
                            k(i19, this.F[this.G]);
                        }
                        this.f36767f = iK;
                        i14 = this.G;
                        this.f36766e = this.F[i14];
                    } else {
                        int i20 = this.f36765d;
                        if (i20 <= 31) {
                            int iK2 = (int) aVar.k(i20);
                            if (iK2 < 0) {
                                throw new IOException("Unexpected EOF;");
                            }
                            if (iK2 == 1) {
                                int i21 = this.f36765d;
                                if (i21 < 13) {
                                    this.f36765d = i21 + 1;
                                } else {
                                    throw new IOException("Attempt to increase code size beyond maximum");
                                }
                            } else if (iK2 == 2) {
                                boolean[] zArr2 = new boolean[8192];
                                for (int i22 = 0; i22 < zArr.length; i22++) {
                                    if (zArr[i22] && (i11 = this.D[i22]) != -1) {
                                        zArr2[i11] = true;
                                    }
                                }
                                for (int i23 = this.f36764c + 1; i23 < 8192; i23++) {
                                    if (!zArr2[i23]) {
                                        zArr[i23] = false;
                                        this.D[i23] = -1;
                                    }
                                }
                                this.C = this.f36764c + 1;
                            } else {
                                throw new IOException(l.c.e(iK2, "Invalid clear code subcode "));
                            }
                            i14 = 0;
                        } else {
                            throw new IllegalArgumentException("Code size must not be bigger than 31");
                        }
                    }
                }
                if (i14 < 0) {
                    if (iMin > 0) {
                        break;
                    }
                    return i14;
                }
                int i24 = i4 + iMin;
                int length2 = this.F.length - this.G;
                if (length2 > 0) {
                    iMin2 = Math.min(length2, i12);
                    System.arraycopy(this.F, this.G, bArr, i24, iMin2);
                    this.G += iMin2;
                } else {
                    iMin2 = 0;
                }
                iMin += iMin2;
            } else {
                throw new IllegalArgumentException("Code size must not be bigger than 31");
            }
        }
        return iMin;
    }
}
