package bi;

import cf.nj;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.Arrays;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Closeable {
    public static final int[] E;
    public static final int[] F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public nj f2911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ci.a f2912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BufferedInputStream f2913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f2914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final short[] f2909f = {96, 128, 160, 192, 224, 256, 288, 320, 353, 417, 481, 545, 610, 738, 866, 994, 1123, 1379, 1635, 1891, 2148, 2660, 3172, 3684, 4197, 5221, 6245, 7269, 112};
    public static final int[] C = {16, 32, 48, 64, 81, 113, 146, 210, 275, 403, 532, 788, 1045, 1557, 2070, 3094, 4119, 6167, 8216, 12312, 16409, 24601, 32794, 49178, 65563, 98331, 131100, 196636, 262173, 393245, 524318, 786462};
    public static final int[] D = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    static {
        int[] iArr = new int[288];
        E = iArr;
        Arrays.fill(iArr, 0, 144, 8);
        Arrays.fill(iArr, 144, 256, 9);
        Arrays.fill(iArr, 256, 280, 7);
        Arrays.fill(iArr, 280, 288, 8);
        int[] iArr2 = new int[32];
        Arrays.fill(iArr2, 5);
        F = iArr2;
    }

    public g(BufferedInputStream bufferedInputStream) {
        c cVar = new c();
        cVar.f2898c = new byte[65536];
        this.f2914e = cVar;
        this.f2912c = new ci.a(bufferedInputStream, ByteOrder.LITTLE_ENDIAN);
        this.f2913d = bufferedInputStream;
        this.f2911b = new e();
    }

    public static int Q(ci.a aVar, b bVar) {
        while (bVar != null && bVar.f2893c == -1) {
            bVar = (b) (X(aVar, 1) == 0 ? bVar.f2894d : bVar.f2895e);
        }
        if (bVar != null) {
            return bVar.f2893c;
        }
        return -1;
    }

    public static long X(ci.a aVar, int i4) throws IOException {
        long jK = aVar.k(i4);
        if (jK != -1) {
            return jK;
        }
        throw new EOFException("Truncated Deflate64 Stream");
    }

    public static b k(int[] iArr) {
        int[] iArr2 = new int[65];
        int iMax = 0;
        for (int i4 : iArr) {
            if (i4 < 0 || i4 > 64) {
                throw new IllegalArgumentException(f0.n("Invalid code ", i4, " in literal table"));
            }
            iMax = Math.max(iMax, i4);
            iArr2[i4] = iArr2[i4] + 1;
        }
        int i10 = iMax + 1;
        int[] iArrCopyOf = Arrays.copyOf(iArr2, i10);
        int[] iArr3 = new int[i10];
        int i11 = 0;
        for (int i12 = 0; i12 <= iMax; i12++) {
            i11 = (i11 + iArrCopyOf[i12]) << 1;
            iArr3[i12] = i11;
        }
        b bVar = new b(0, 0);
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            if (i14 != 0) {
                int i15 = i14 - 1;
                int i16 = iArr3[i15];
                b bVar2 = bVar;
                int i17 = i15;
                while (true) {
                    int i18 = bVar2.f2892b;
                    if (i17 < 0) {
                        bVar2.f2893c = i13;
                        bVar2.f2894d = null;
                        bVar2.f2895e = null;
                        iArr3[i15] = iArr3[i15] + 1;
                        break;
                    }
                    if (((1 << i17) & i16) == 0) {
                        if (((b) bVar2.f2894d) == null && bVar2.f2893c == -1) {
                            bVar2.f2894d = new b(i18 + 1, 0);
                        }
                        bVar2 = (b) bVar2.f2894d;
                    } else {
                        if (((b) bVar2.f2895e) == null && bVar2.f2893c == -1) {
                            bVar2.f2895e = new b(i18 + 1, 0);
                        }
                        bVar2 = (b) bVar2.f2895e;
                    }
                    if (bVar2 == null) {
                        throw new IllegalStateException("node doesn't exist in Huffman tree");
                    }
                    i17--;
                }
            }
        }
        return bVar;
    }

    public final int I(byte[] bArr, int i4, int i10) {
        int iX;
        long jX;
        while (true) {
            if (this.f2910a && !this.f2911b.n()) {
                return -1;
            }
            boolean z2 = true;
            if (this.f2911b.x() == 1) {
                this.f2910a = X(this.f2912c, 1) == 1;
                int i11 = 2;
                int iX2 = (int) X(this.f2912c, 2);
                if (iX2 == 0) {
                    ci.a aVar = this.f2912c;
                    int i12 = aVar.f5502d % 8;
                    if (i12 > 0) {
                        aVar.I(i12);
                    }
                    long jX2 = X(this.f2912c, 16);
                    if ((65535 & (jX2 ^ 65535)) != X(this.f2912c, 16)) {
                        throw new IllegalStateException("Illegal LEN / NLEN values");
                    }
                    this.f2911b = new f(this, jX2);
                } else if (iX2 == 1) {
                    this.f2911b = new d(this, 4, E, F);
                } else {
                    if (iX2 != 2) {
                        throw new IllegalStateException(l.c.e(iX2, "Unsupported compression: "));
                    }
                    int[][] iArr = {new int[(int) (X(this.f2912c, 5) + 257)], new int[(int) (X(this.f2912c, 5) + 1)]};
                    ci.a aVar2 = this.f2912c;
                    int[] iArr2 = iArr[0];
                    int[] iArr3 = iArr[1];
                    int iX3 = (int) (X(aVar2, 4) + 4);
                    int[] iArr4 = new int[19];
                    int i13 = 0;
                    while (i13 < iX3) {
                        iArr4[D[i13]] = (int) X(aVar2, 3);
                        i13++;
                        z2 = z2;
                    }
                    boolean z8 = z2;
                    b bVarK = k(iArr4);
                    int length = iArr2.length + iArr3.length;
                    int[] iArr5 = new int[length];
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = -1;
                    while (i14 < length) {
                        if (i15 > 0) {
                            iArr5[i14] = i16;
                            i15--;
                            i14++;
                        } else {
                            int iQ = Q(aVar2, bVarK);
                            if (iQ >= 16) {
                                long j = 3;
                                switch (iQ) {
                                    case 16:
                                        iX = (int) (X(aVar2, i11) + 3);
                                        break;
                                    case 17:
                                        jX = X(aVar2, 3);
                                        i15 = (int) (jX + j);
                                        i16 = 0;
                                        iX = i15;
                                        break;
                                    case 18:
                                        jX = X(aVar2, 7);
                                        j = 11;
                                        i15 = (int) (jX + j);
                                        i16 = 0;
                                        iX = i15;
                                        break;
                                    default:
                                        iX = i15;
                                        break;
                                }
                            } else {
                                iArr5[i14] = iQ;
                                iX = i15;
                                i14++;
                                i16 = iQ;
                            }
                            i15 = iX;
                            aVar2 = aVar2;
                            i11 = 2;
                        }
                    }
                    System.arraycopy(iArr5, 0, iArr2, 0, iArr2.length);
                    System.arraycopy(iArr5, iArr2.length, iArr3, 0, iArr3.length);
                    this.f2911b = new d(this, 3, iArr[0], iArr[z8 ? 1 : 0]);
                }
            } else {
                int iU = this.f2911b.u(bArr, i4, i10);
                if (iU != 0) {
                    return iU;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2911b = new e();
        this.f2912c = null;
    }
}
