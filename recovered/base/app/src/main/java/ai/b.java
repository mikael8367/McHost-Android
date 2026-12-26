package ai;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.Arrays;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends zh.a {
    public ci.a C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public char P;
    public a Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f987f;

    public b(BufferedInputStream bufferedInputStream) throws IOException {
        c cVar = new c();
        cVar.f989a = -1;
        this.f986e = cVar;
        this.D = 1;
        this.C = new ci.a(bufferedInputStream == System.in ? hi.a.I(bufferedInputStream) : bufferedInputStream, ByteOrder.BIG_ENDIAN);
        ci.a aVar = this.C;
        if (aVar == null) {
            throw new IOException("No InputStream");
        }
        int iK = (int) aVar.k(8);
        int iK2 = (int) this.C.k(8);
        int iK3 = (int) this.C.k(8);
        if (iK != 66 || iK2 != 90 || iK3 != 104) {
            throw new IOException("Stream is not in the BZip2 format");
        }
        int iK4 = (int) this.C.k(8);
        if (iK4 < 49 || iK4 > 57) {
            throw new IOException("BZip2 block size is invalid");
        }
        this.f984c = iK4 - 48;
        this.G = 0;
        X();
    }

    public static void I(int i4, int i10, String str) throws IOException {
        if (i4 < 0) {
            throw new IOException(f0.o("Corrupted input, ", str, " value negative"));
        }
        if (i4 >= i10) {
            throw new IOException(f0.o("Corrupted input, ", str, " value too big"));
        }
    }

    public static int k(ci.a aVar, int i4) throws IOException {
        long jK = aVar.k(i4);
        if (jK >= 0) {
            return (int) jK;
        }
        throw new IOException("Unexpected end of stream");
    }

    public final void Q() throws IOException {
        int i4 = ~this.f986e.f989a;
        int i10 = this.E;
        if (i10 == i4) {
            int i11 = this.G;
            this.G = i4 ^ ((i11 >>> 31) | (i11 << 1));
        } else {
            int i12 = this.F;
            this.G = ((i12 >>> 31) | (i12 << 1)) ^ i10;
            throw new IOException("BZip2 CRC error");
        }
    }

    public final void X() throws IOException {
        char[] cArr;
        char c10;
        int i4;
        ci.a aVar = this.C;
        char cK = (char) k(aVar, 8);
        char cK2 = (char) k(aVar, 8);
        char cK3 = (char) k(aVar, 8);
        char cK4 = (char) k(aVar, 8);
        char cK5 = (char) k(aVar, 8);
        char cK6 = (char) k(aVar, 8);
        char c11 = 0;
        if (cK == 23 && cK2 == 'r' && cK3 == 'E' && cK4 == '8' && cK5 == 'P' && cK6 == 144) {
            int iK = k(this.C, 32);
            this.F = iK;
            this.D = 0;
            this.Q = null;
            if (iK != this.G) {
                throw new IOException("BZip2 CRC error");
            }
            return;
        }
        if (cK != '1' || cK2 != 'A' || cK3 != 'Y' || cK4 != '&' || cK5 != 'S' || cK6 != 'Y') {
            this.D = 0;
            throw new IOException("Bad block header");
        }
        this.E = k(aVar, 32);
        int i10 = 1;
        this.f985d = k(aVar, 1) == 1;
        if (this.Q == null) {
            this.Q = new a(this.f984c);
        }
        ci.a aVar2 = this.C;
        this.f983b = k(aVar2, 24);
        ci.a aVar3 = this.C;
        a aVar4 = this.Q;
        boolean[] zArr = (boolean[]) aVar4.f968a;
        byte[] bArr = (byte[]) aVar4.f972e;
        byte[] bArr2 = (byte[]) aVar4.f970c;
        byte[] bArr3 = (byte[]) aVar4.f971d;
        int i11 = 0;
        for (int i12 = 0; i12 < 16; i12++) {
            if (k(aVar3, 1) != 0) {
                i11 |= 1 << i12;
            }
        }
        Arrays.fill(zArr, false);
        for (int i13 = 0; i13 < 16; i13++) {
            if ((i11 & (1 << i13)) != 0) {
                int i14 = i13 << 4;
                for (int i15 = 0; i15 < 16; i15++) {
                    if (k(aVar3, 1) != 0) {
                        zArr[i14 + i15] = true;
                    }
                }
            }
        }
        a aVar5 = this.Q;
        boolean[] zArr2 = (boolean[]) aVar5.f968a;
        byte[] bArr4 = (byte[]) aVar5.f969b;
        int i16 = 0;
        int i17 = 0;
        while (i16 < 256) {
            if (zArr2[i16]) {
                bArr4[i17] = (byte) i16;
                i17++;
            }
            i16++;
            c11 = c11;
        }
        char c12 = c11;
        this.f987f = i17;
        int i18 = i17 + 2;
        int iK2 = k(aVar3, 3);
        int iK3 = k(aVar3, 15);
        if (iK3 < 0) {
            throw new IOException("Corrupted input, nSelectors value negative");
        }
        I(i18, 259, "alphaSize");
        I(iK2, 7, "nGroups");
        for (int i19 = c12; i19 < iK3; i19++) {
            int i20 = c12;
            while (k(aVar3, 1) != 0) {
                i20++;
            }
            if (i19 < 18002) {
                bArr3[i19] = (byte) i20;
            }
        }
        int iMin = Math.min(iK3, 18002);
        int i21 = iK2;
        while (true) {
            i21--;
            if (i21 < 0) {
                break;
            } else {
                bArr[i21] = (byte) i21;
            }
        }
        for (int i22 = c12; i22 < iMin; i22++) {
            int i23 = bArr3[i22] & 255;
            I(i23, 6, "selectorMtf");
            byte b10 = bArr[i23];
            while (i23 > 0) {
                bArr[i23] = bArr[i23 - 1];
                i23--;
            }
            bArr[c12] = b10;
            bArr2[i22] = b10;
        }
        char[][] cArr2 = (char[][]) aVar4.f981o;
        for (int i24 = c12; i24 < iK2; i24++) {
            int iK4 = k(aVar3, 5);
            char[] cArr3 = cArr2[i24];
            for (int i25 = c12; i25 < i18; i25++) {
                while (k(aVar3, 1) != 0) {
                    iK4 += k(aVar3, 1) != 0 ? -1 : 1;
                }
                cArr3[i25] = (char) iK4;
            }
        }
        a aVar6 = this.Q;
        char[][] cArr4 = (char[][]) aVar6.f981o;
        int[] iArr = (int[]) aVar6.f975h;
        int[][] iArr2 = (int[][]) aVar6.f977k;
        int[][] iArr3 = (int[][]) aVar6.f978l;
        int[][] iArr4 = (int[][]) aVar6.f979m;
        int i26 = c12;
        while (i26 < iK2) {
            char[] cArr5 = cArr4[i26];
            int i27 = i10;
            int i28 = i18;
            char c13 = c12;
            char c14 = ' ';
            while (true) {
                i28--;
                if (i28 < 0) {
                    break;
                }
                char c15 = cArr5[i28];
                if (c15 > c13) {
                    c13 = c15;
                }
                if (c15 < c14) {
                    c14 = c15;
                }
            }
            int[] iArr5 = iArr2[i26];
            int[] iArr6 = iArr3[i26];
            int[] iArr7 = iArr4[i26];
            char[] cArr6 = cArr4[i26];
            int i29 = c12;
            for (int i30 = c14; i30 <= c13; i30++) {
                int i31 = c12;
                while (i31 < i18) {
                    char c16 = c14;
                    if (cArr6[i31] == i30) {
                        iArr7[i29] = i31;
                        i29++;
                    }
                    i31++;
                    c14 = c16;
                }
            }
            char c17 = c14;
            int i32 = 23;
            while (true) {
                i32--;
                if (i32 <= 0) {
                    break;
                }
                iArr6[i32] = c12;
                iArr5[i32] = c12;
            }
            for (int i33 = c12; i33 < i18; i33++) {
                char c18 = cArr6[i33];
                I(c18, 258, "length");
                int i34 = c18 + 1;
                iArr6[i34] = iArr6[i34] + 1;
            }
            int i35 = iArr6[c12];
            for (int i36 = i27; i36 < 23; i36++) {
                i35 += iArr6[i36];
                iArr6[i36] = i35;
            }
            int i37 = iArr6[c17];
            int i38 = c12;
            int i39 = c17;
            while (i39 <= c13) {
                int i40 = i39 + 1;
                int i41 = iArr6[i40];
                int i42 = (i41 - i37) + i38;
                iArr5[i39] = i42 - 1;
                i38 = i42 << 1;
                i39 = i40;
                i37 = i41;
            }
            for (int i43 = c17 + 1; i43 <= c13; i43++) {
                iArr6[i43] = ((iArr5[i43 - 1] + 1) << 1) - iArr6[i43];
            }
            iArr[i26] = c17;
            i26++;
            i10 = i27;
        }
        int i44 = i10;
        a aVar7 = this.Q;
        byte[] bArr5 = (byte[]) aVar7.f973f;
        int[] iArr8 = (int[]) aVar7.f974g;
        byte[] bArr6 = (byte[]) aVar7.f970c;
        byte[] bArr7 = (byte[]) aVar7.f969b;
        char[] cArr7 = (char[]) aVar7.f980n;
        int[] iArr9 = (int[]) aVar7.f975h;
        int[][] iArr10 = (int[][]) aVar7.f977k;
        int[][] iArr11 = (int[][]) aVar7.f978l;
        int[][] iArr12 = (int[][]) aVar7.f979m;
        int i45 = this.f984c * 100000;
        int i46 = 256;
        while (true) {
            i46--;
            if (i46 < 0) {
                break;
            }
            cArr7[i46] = (char) i46;
            iArr8[i46] = c12;
        }
        int i47 = this.f987f + 1;
        a aVar8 = this.Q;
        int i48 = ((byte[]) aVar8.f970c)[c12] & 255;
        I(i48, 6, "zt");
        int[] iArr13 = ((int[][]) aVar8.f977k)[i48];
        int i49 = ((int[]) aVar8.f975h)[i48];
        I(i49, 258, "zn");
        int iK5 = k(this.C, i49);
        int i50 = i49;
        while (iK5 > iArr13[i50]) {
            int i51 = i50 + 1;
            I(i51, 258, "zn");
            i50 = i51;
            iK5 = (iK5 << 1) | k(this.C, i44);
            i44 = 1;
        }
        int i52 = iK5 - ((int[][]) aVar8.f978l)[i48][i50];
        I(i52, 258, "zvec");
        int i53 = ((int[][]) aVar8.f979m)[i48][i52];
        int i54 = bArr6[c12] & 255;
        I(i54, 6, "zt");
        int[] iArr14 = iArr11[i54];
        int[] iArr15 = iArr10[i54];
        int[] iArr16 = iArr12[i54];
        int i55 = iArr9[i54];
        int i56 = -1;
        int[] iArr17 = iArr16;
        int i57 = 49;
        int i58 = c12;
        while (i53 != i47) {
            iArr9 = iArr9;
            iArr10 = iArr10;
            iArr11 = iArr11;
            i47 = i47;
            if (i53 == 0 || i53 == 1) {
                int[] iArr18 = iArr14;
                int i59 = -1;
                int i60 = 1;
                while (true) {
                    if (i53 != 0) {
                        cArr = cArr7;
                        if (i53 != 1) {
                            break;
                        } else {
                            i59 += i60 << 1;
                        }
                    } else {
                        i59 += i60;
                        cArr = cArr7;
                    }
                    if (i57 == 0) {
                        int i61 = i58 + 1;
                        I(i61, 18002, "groupNo");
                        int i62 = bArr6[i61] & 255;
                        I(i62, 6, "zt");
                        iArr18 = iArr11[i62];
                        int[] iArr19 = iArr10[i62];
                        iArr17 = iArr12[i62];
                        i55 = iArr9[i62];
                        i58 = i61;
                        iArr15 = iArr19;
                        i57 = 49;
                    } else {
                        i57--;
                    }
                    int i63 = i55;
                    I(i63, 258, "zn");
                    i55 = i63;
                    int iK6 = k(aVar2, i63);
                    int i64 = i55;
                    while (iK6 > iArr15[i64]) {
                        int i65 = i64 + 1;
                        I(i65, 258, "zn");
                        iK6 = (iK6 << 1) | k(aVar2, 1);
                        i64 = i65;
                    }
                    int i66 = iK6 - iArr18[i64];
                    I(i66, 258, "zvec");
                    i60 <<= 1;
                    i53 = iArr17[i66];
                    cArr7 = cArr;
                }
                I(i59, ((byte[]) this.Q.f973f).length, "s");
                char c19 = cArr[0];
                I(c19, 256, "yy");
                byte b11 = bArr7[c19];
                int i67 = b11 & 255;
                iArr8[i67] = i59 + 1 + iArr8[i67];
                int i68 = i56 + 1;
                int i69 = i68 + i59;
                I(i69, ((byte[]) this.Q.f973f).length, "lastShadow");
                Arrays.fill(bArr5, i68, i69 + 1, b11);
                if (i69 >= i45) {
                    throw new IOException(com.google.android.recaptcha.internal.a.k("Block overrun while expanding RLE in MTF, ", i69, i45, " exceeds "));
                }
                i56 = i69;
                iArr14 = iArr18;
                cArr7 = cArr;
            } else {
                i56++;
                if (i56 >= i45) {
                    throw new IOException(com.google.android.recaptcha.internal.a.k("Block overrun in MTF, ", i56, i45, " exceeds "));
                }
                I(i53, 257, "nextSym");
                int i70 = i53 - 1;
                char c20 = cArr7[i70];
                int[] iArr20 = iArr14;
                I(c20, 256, "yy");
                byte b12 = bArr7[c20];
                int i71 = b12 & 255;
                iArr8[i71] = iArr8[i71] + 1;
                bArr5[i56] = b12;
                if (i53 <= 16) {
                    while (i70 > 0) {
                        int i72 = i70 - 1;
                        cArr7[i70] = cArr7[i72];
                        i70 = i72;
                    }
                    c10 = c12;
                } else {
                    c10 = c12;
                    System.arraycopy(cArr7, c10, cArr7, 1, i70);
                }
                cArr7[c10] = c20;
                if (i57 == 0) {
                    int i73 = i58 + 1;
                    I(i73, 18002, "groupNo");
                    int i74 = bArr6[i73] & 255;
                    I(i74, 6, "zt");
                    int[] iArr21 = iArr11[i74];
                    int[] iArr22 = iArr10[i74];
                    int[] iArr23 = iArr12[i74];
                    i4 = iArr9[i74];
                    i58 = i73;
                    iArr20 = iArr21;
                    iArr15 = iArr22;
                    iArr17 = iArr23;
                    i57 = 49;
                } else {
                    i57--;
                    i4 = i55;
                }
                I(i4, 258, "zn");
                int iK7 = k(aVar2, i4);
                int i75 = i4;
                while (iK7 > iArr15[i75]) {
                    i75++;
                    I(i75, 258, "zn");
                    iK7 = (iK7 << 1) | k(aVar2, 1);
                }
                int i76 = iK7 - iArr20[i75];
                I(i76, 258, "zvec");
                i53 = iArr17[i76];
                i55 = i4;
                iArr14 = iArr20;
            }
            c12 = 0;
        }
        this.f982a = i56;
        this.f986e.f989a = -1;
        this.D = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ci.a aVar = this.C;
        if (aVar != null) {
            try {
                aVar.close();
            } finally {
                this.Q = null;
                this.C = null;
            }
        }
    }

    public final int l0() throws IOException {
        switch (this.D) {
            case 0:
                return -1;
            case 1:
                return m0();
            case 2:
                throw new IllegalStateException();
            case 3:
                if (this.I != this.J) {
                    this.D = 2;
                    this.H = 1;
                    return p0();
                }
                int i4 = this.H + 1;
                this.H = i4;
                if (i4 < 4) {
                    this.D = 2;
                    return p0();
                }
                a aVar = this.Q;
                byte[] bArr = (byte[]) aVar.f973f;
                int i10 = this.O;
                this.P = (char) (bArr[i10] & 255);
                I(i10, ((int[]) aVar.j).length, "su_tPos");
                this.O = ((int[]) this.Q.j)[this.O];
                int i11 = this.M;
                if (i11 == 0) {
                    int i12 = this.N;
                    this.M = d.f990a[i12] - 1;
                    int i13 = i12 + 1;
                    this.N = i13;
                    if (i13 == 512) {
                        this.N = 0;
                    }
                } else {
                    this.M = i11 - 1;
                }
                this.L = 0;
                this.D = 4;
                if (this.M == 1) {
                    this.P = (char) (this.P ^ 1);
                }
                return q0();
            case 4:
                return q0();
            case 5:
                throw new IllegalStateException();
            case 6:
                if (this.I != this.J) {
                    this.H = 1;
                    return n0();
                }
                int i14 = this.H + 1;
                this.H = i14;
                if (i14 < 4) {
                    return n0();
                }
                I(this.O, ((byte[]) this.Q.f973f).length, "su_tPos");
                a aVar2 = this.Q;
                byte[] bArr2 = (byte[]) aVar2.f973f;
                int i15 = this.O;
                this.P = (char) (bArr2[i15] & 255);
                this.O = ((int[]) aVar2.j)[i15];
                this.L = 0;
                return o0();
            case 7:
                return o0();
            default:
                throw new IllegalStateException();
        }
    }

    public final int m0() throws IOException {
        a aVar;
        if (this.D == 0 || (aVar = this.Q) == null) {
            return -1;
        }
        int[] iArr = (int[]) aVar.f976i;
        int i4 = this.f982a + 1;
        int[] iArr2 = (int[]) aVar.j;
        if (iArr2 == null || iArr2.length < i4) {
            iArr2 = new int[i4];
            aVar.j = iArr2;
        }
        byte[] bArr = (byte[]) aVar.f973f;
        iArr[0] = 0;
        System.arraycopy((int[]) aVar.f974g, 0, iArr, 1, 256);
        int i10 = iArr[0];
        for (int i11 = 1; i11 <= 256; i11++) {
            i10 += iArr[i11];
            iArr[i11] = i10;
        }
        int i12 = this.f982a;
        for (int i13 = 0; i13 <= i12; i13++) {
            int i14 = bArr[i13] & 255;
            int i15 = iArr[i14];
            iArr[i14] = i15 + 1;
            I(i15, i4, "tt index");
            iArr2[i15] = i13;
        }
        int i16 = this.f983b;
        if (i16 < 0 || i16 >= iArr2.length) {
            throw new IOException("Stream corrupted");
        }
        this.O = iArr2[i16];
        this.H = 0;
        this.K = 0;
        this.I = 256;
        if (!this.f985d) {
            return n0();
        }
        this.M = 0;
        this.N = 0;
        return p0();
    }

    public final int n0() throws IOException {
        if (this.K > this.f982a) {
            this.D = 5;
            Q();
            X();
            return m0();
        }
        this.J = this.I;
        a aVar = this.Q;
        byte[] bArr = (byte[]) aVar.f973f;
        int i4 = this.O;
        int i10 = bArr[i4] & 255;
        this.I = i10;
        I(i4, ((int[]) aVar.j).length, "su_tPos");
        this.O = ((int[]) this.Q.j)[this.O];
        this.K++;
        this.D = 6;
        this.f986e.a(i10);
        return i10;
    }

    public final int o0() {
        if (this.L >= this.P) {
            this.K++;
            this.H = 0;
            return n0();
        }
        int i4 = this.I;
        this.f986e.a(i4);
        this.L++;
        this.D = 7;
        return i4;
    }

    public final int p0() throws IOException {
        if (this.K > this.f982a) {
            Q();
            X();
            return m0();
        }
        this.J = this.I;
        a aVar = this.Q;
        byte[] bArr = (byte[]) aVar.f973f;
        int i4 = this.O;
        int i10 = bArr[i4] & 255;
        I(i4, ((int[]) aVar.j).length, "su_tPos");
        this.O = ((int[]) this.Q.j)[this.O];
        int i11 = this.M;
        if (i11 == 0) {
            int i12 = this.N;
            this.M = d.f990a[i12] - 1;
            int i13 = i12 + 1;
            this.N = i13;
            if (i13 == 512) {
                this.N = 0;
            }
        } else {
            this.M = i11 - 1;
        }
        int i14 = i10 ^ (this.M == 1 ? 1 : 0);
        this.I = i14;
        this.K++;
        this.D = 3;
        this.f986e.a(i14);
        return i14;
    }

    public final int q0() {
        if (this.L < this.P) {
            this.f986e.a(this.I);
            this.L++;
            return this.I;
        }
        this.D = 2;
        this.K++;
        this.H = 0;
        return p0();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.C != null) {
            return l0();
        }
        throw new IOException("Stream closed");
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(f0.n("offs(", i4, ") < 0."));
        }
        if (i10 >= 0) {
            int i11 = i4 + i10;
            if (i11 <= bArr.length) {
                if (this.C == null) {
                    throw new IOException("Stream closed");
                }
                if (i10 == 0) {
                    return 0;
                }
                int i12 = i4;
                while (i12 < i11) {
                    int iL0 = l0();
                    if (iL0 < 0) {
                        break;
                    }
                    bArr[i12] = (byte) iL0;
                    i12++;
                }
                if (i12 == i4) {
                    return -1;
                }
                return i12 - i4;
            }
            StringBuilder sb2 = new StringBuilder("offs(");
            sb2.append(i4);
            sb2.append(") + len(");
            sb2.append(i10);
            sb2.append(") > dest.length(");
            throw new IndexOutOfBoundsException(l.c.f(bArr.length, ").", sb2));
        }
        throw new IndexOutOfBoundsException(f0.n("len(", i10, ") < 0."));
    }
}
