package com.google.android.gms.internal.ads;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bn0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f6613d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f6614e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b71 f6615f = b71.n(new Object[]{StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE}, 5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReference f6616g = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f6617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6619c;

    public bn0(byte[] bArr, int i4) {
        this.f6617a = bArr;
        this.f6619c = i4;
    }

    public static int u(Charset charset) {
        iz.L(f6615f.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    public static boolean w(byte b10) {
        return (b10 & 192) == 128;
    }

    public static int x(int i4, int i10, int i11, int i12) {
        return ((iz.a(((i4 & 7) << 2) | ((i10 & 48) >> 4)) & 255) << 16) | ((iz.a(((i10 & 15) << 4) | ((i11 & 60) >> 2)) & 255) << 8) | (iz.a(((i11 & 3) << 6) | (i12 & 63)) & 255);
    }

    public final void A(int i4) {
        byte[] bArr = this.f6617a;
        if (i4 > bArr.length) {
            this.f6617a = Arrays.copyOf(bArr, i4);
        }
    }

    public final int B() {
        return Math.max(this.f6619c - this.f6618b, 0);
    }

    public final void C(int i4) {
        boolean z2 = false;
        if (i4 >= 0 && i4 <= this.f6617a.length) {
            z2 = true;
        }
        iz.l(z2);
        this.f6619c = i4;
    }

    public final int D() {
        return this.f6618b;
    }

    public final void E(int i4) {
        boolean z2 = false;
        if (i4 >= 0 && i4 <= this.f6619c) {
            z2 = true;
        }
        iz.l(z2);
        this.f6618b = i4;
    }

    public final byte[] F() {
        return this.f6617a;
    }

    public final void G(int i4) {
        E(this.f6618b + i4);
    }

    public final void H(byte[] bArr, int i4, int i10) {
        v(i10, k6.f9704k);
        System.arraycopy(this.f6617a, this.f6618b, bArr, i4, i10);
        this.f6618b += i10;
    }

    public final int I() {
        v(1, k6.f9704k);
        return this.f6617a[this.f6618b] & 255;
    }

    public final int J() {
        if (B() >= 4) {
            int iB = b();
            this.f6618b -= 4;
            return iB;
        }
        int i4 = this.f6618b;
        int i10 = this.f6619c;
        throw new IndexOutOfBoundsException(x8.b.b(new StringBuilder(String.valueOf(i4).length() + 17 + String.valueOf(i10).length()), "position=", i4, ", limit=", i10));
    }

    public final int K() {
        v(1, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        this.f6618b = i4 + 1;
        return bArr[i4] & 255;
    }

    public final int L() {
        v(2, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        int i11 = bArr[i4] & 255;
        this.f6618b = i4 + 2;
        return (bArr[i10] & 255) | (i11 << 8);
    }

    public final int M() {
        v(2, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        int i11 = bArr[i4] & 255;
        this.f6618b = i4 + 2;
        return ((bArr[i10] & 255) << 8) | i11;
    }

    public final short N() {
        v(2, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        int i11 = bArr[i4] & 255;
        this.f6618b = i4 + 2;
        return (short) ((bArr[i10] & 255) | (i11 << 8));
    }

    public final int O() {
        v(3, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        int i11 = bArr[i4] & 255;
        int i12 = i4 + 2;
        this.f6618b = i12;
        int i13 = bArr[i10] & 255;
        this.f6618b = i4 + 3;
        return (bArr[i12] & 255) | (i11 << 16) | (i13 << 8);
    }

    public final long P() {
        v(4, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        long j = bArr[i4];
        int i11 = i4 + 2;
        this.f6618b = i11;
        long j10 = bArr[i10];
        int i12 = i4 + 3;
        this.f6618b = i12;
        long j11 = bArr[i11];
        this.f6618b = i4 + 4;
        return (((long) bArr[i12]) & 255) | ((j & 255) << 24) | ((j10 & 255) << 16) | ((j11 & 255) << 8);
    }

    public final long a() {
        v(4, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        long j = bArr[i4];
        int i11 = i4 + 2;
        this.f6618b = i11;
        long j10 = bArr[i10];
        int i12 = i4 + 3;
        this.f6618b = i12;
        long j11 = bArr[i11];
        this.f6618b = i4 + 4;
        return ((((long) bArr[i12]) & 255) << 24) | (255 & j) | ((j10 & 255) << 8) | ((j11 & 255) << 16);
    }

    public final int b() {
        v(4, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        int i11 = bArr[i4] & 255;
        int i12 = i4 + 2;
        this.f6618b = i12;
        int i13 = bArr[i10] & 255;
        int i14 = i4 + 3;
        this.f6618b = i14;
        int i15 = bArr[i12] & 255;
        this.f6618b = i4 + 4;
        return (bArr[i14] & 255) | (i11 << 24) | (i13 << 16) | (i15 << 8);
    }

    public final int c() {
        v(4, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        int i11 = bArr[i4] & 255;
        int i12 = i4 + 2;
        this.f6618b = i12;
        int i13 = bArr[i10] & 255;
        int i14 = i4 + 3;
        this.f6618b = i14;
        int i15 = bArr[i12] & 255;
        this.f6618b = i4 + 4;
        return ((bArr[i14] & 255) << 24) | (i13 << 8) | i11 | (i15 << 16);
    }

    public final long d() {
        v(8, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        long j = bArr[i4];
        int i11 = i4 + 2;
        this.f6618b = i11;
        long j10 = bArr[i10];
        int i12 = i4 + 3;
        this.f6618b = i12;
        long j11 = bArr[i11];
        int i13 = i4 + 4;
        this.f6618b = i13;
        long j12 = bArr[i12];
        int i14 = i4 + 5;
        this.f6618b = i14;
        long j13 = bArr[i13];
        int i15 = i4 + 6;
        this.f6618b = i15;
        long j14 = bArr[i14];
        int i16 = i4 + 7;
        this.f6618b = i16;
        long j15 = bArr[i15];
        this.f6618b = i4 + 8;
        return ((j15 & 255) << 8) | ((j & 255) << 56) | ((j10 & 255) << 48) | ((j11 & 255) << 40) | ((j12 & 255) << 32) | ((j13 & 255) << 24) | ((j14 & 255) << 16) | (bArr[i16] & 255);
    }

    public final long e() {
        v(8, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        long j = bArr[i4];
        int i11 = i4 + 2;
        this.f6618b = i11;
        long j10 = bArr[i10];
        int i12 = i4 + 3;
        this.f6618b = i12;
        long j11 = bArr[i11];
        int i13 = i4 + 4;
        this.f6618b = i13;
        long j12 = bArr[i12];
        int i14 = i4 + 5;
        this.f6618b = i14;
        long j13 = bArr[i13];
        int i15 = i4 + 6;
        this.f6618b = i15;
        long j14 = bArr[i14];
        int i16 = i4 + 7;
        this.f6618b = i16;
        long j15 = bArr[i15];
        this.f6618b = i4 + 8;
        return ((j15 & 255) << 48) | (j & 255) | ((j10 & 255) << 8) | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((j13 & 255) << 32) | ((j14 & 255) << 40) | ((bArr[i16] & 255) << 56);
    }

    public final int f() {
        v(4, k6.f9704k);
        byte[] bArr = this.f6617a;
        int i4 = this.f6618b;
        int i10 = i4 + 1;
        this.f6618b = i10;
        int i11 = bArr[i4] & 255;
        this.f6618b = i4 + 2;
        int i12 = bArr[i10] & 255;
        this.f6618b = i4 + 4;
        return i12 | (i11 << 8);
    }

    public final int g() {
        return (K() << 21) | (K() << 14) | (K() << 7) | K();
    }

    public final int h() {
        int iB = b();
        if (iB >= 0) {
            return iB;
        }
        throw new IllegalStateException(s.f0.m(iB, "Top bit not zero: ", new StringBuilder(String.valueOf(iB).length() + 18)));
    }

    public final int i() {
        int iC = c();
        if (iC >= 0) {
            return iC;
        }
        throw new IllegalStateException(s.f0.m(iC, "Top bit not zero: ", new StringBuilder(String.valueOf(iC).length() + 18)));
    }

    public final long j() {
        long jD = d();
        if (jD >= 0) {
            return jD;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(jD).length() + 18);
        sb2.append("Top bit not zero: ");
        sb2.append(jD);
        throw new IllegalStateException(sb2.toString());
    }

    public final String k(int i4, Charset charset) {
        v(i4, k6.f9706m);
        byte[] bArr = this.f6617a;
        int i10 = this.f6618b;
        String str = new String(bArr, i10, i4, charset);
        this.f6618b = i10 + i4;
        return str;
    }

    public final String l(int i4) {
        v(i4, k6.f9705l);
        if (i4 == 0) {
            return "";
        }
        int i10 = this.f6618b;
        int i11 = (i10 + i4) - 1;
        int i12 = (i11 >= this.f6619c || this.f6617a[i11] != 0) ? i4 : i4 - 1;
        byte[] bArr = this.f6617a;
        String str = zr0.f15760a;
        String str2 = new String(bArr, i10, i12, StandardCharsets.UTF_8);
        this.f6618b += i4;
        return str2;
    }

    public final String m() {
        if (B() == 0) {
            return null;
        }
        int i4 = this.f6618b;
        while (i4 < this.f6619c && this.f6617a[i4] != 0) {
            i4++;
        }
        byte[] bArr = this.f6617a;
        int i10 = this.f6618b;
        String str = zr0.f15760a;
        String str2 = new String(bArr, i10, i4 - i10, StandardCharsets.UTF_8);
        this.f6618b = i4;
        if (i4 < this.f6619c) {
            this.f6618b = i4 + 1;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x00be A[ADDED_TO_REGION, EDGE_INSN: B:63:0x00be->B:54:0x00be BREAK  A[LOOP:0: B:24:0x005a->B:52:0x00bb], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00be A[ADDED_TO_REGION, EDGE_INSN: B:65:0x00be->B:54:0x00be BREAK  A[LOOP:0: B:24:0x005a->B:52:0x00bb], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb A[SYNTHETIC] */
    public final String n(Charset charset) {
        byte[] bArr;
        byte b10;
        byte[] bArr2;
        byte b11;
        iz.L(f6615f.contains(charset), "Unsupported charset: %s", charset);
        if (B() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            q();
        }
        int i4 = 1;
        if (!charset.equals(StandardCharsets.UTF_8) && !charset.equals(charset2)) {
            i4 = 2;
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: ".concat(String.valueOf(charset)));
            }
        }
        int i10 = this.f6618b;
        while (true) {
            int i11 = this.f6619c;
            if (i10 >= i11 - (i4 - 1)) {
                i10 = i11;
                break;
            }
            if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
                byte b12 = this.f6617a[i10];
                String str = zr0.f15760a;
                if (b12 == 10 || b12 == 13) {
                    break;
                }
                if (!charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                    bArr = this.f6617a;
                    if (bArr[i10] == 0) {
                        b10 = bArr[i10 + 1];
                        String str2 = zr0.f15760a;
                        if (b10 != 10 || b10 == 13) {
                            break;
                        }
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr2 = this.f6617a;
                            if (bArr2[i10 + 1] == 0) {
                                b11 = bArr2[i10];
                                String str3 = zr0.f15760a;
                                if (b11 != 10 || b11 == 13) {
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i10 += i4;
                    } else {
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr2 = this.f6617a;
                            if (bArr2[i10 + 1] == 0) {
                                b11 = bArr2[i10];
                                String str4 = zr0.f15760a;
                                if (b11 != 10) {
                                    break;
                                }
                                break;
                                break;
                            }
                            continue;
                        }
                        i10 += i4;
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        bArr2 = this.f6617a;
                        if (bArr2[i10 + 1] == 0) {
                            b11 = bArr2[i10];
                            String str5 = zr0.f15760a;
                            if (b11 != 10) {
                                break;
                                break;
                            }
                            break;
                            break;
                        }
                        continue;
                    }
                    i10 += i4;
                }
            } else if (charset.equals(StandardCharsets.UTF_16)) {
                bArr = this.f6617a;
                if (bArr[i10] == 0) {
                    b10 = bArr[i10 + 1];
                    String str6 = zr0.f15760a;
                    if (b10 != 10) {
                        break;
                    }
                    break;
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr2 = this.f6617a;
                    if (bArr2[i10 + 1] == 0) {
                        b11 = bArr2[i10];
                        String str7 = zr0.f15760a;
                        if (b11 != 10) {
                            break;
                            break;
                        }
                        break;
                        break;
                    }
                    continue;
                }
                i10 += i4;
            } else {
                bArr = this.f6617a;
                if (bArr[i10] == 0) {
                    b10 = bArr[i10 + 1];
                    String str8 = zr0.f15760a;
                    if (b10 != 10) {
                        break;
                        break;
                    }
                    break;
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr2 = this.f6617a;
                    if (bArr2[i10 + 1] == 0) {
                        b11 = bArr2[i10];
                        String str9 = zr0.f15760a;
                        if (b11 != 10) {
                            break;
                            break;
                        }
                        break;
                        break;
                    }
                    continue;
                }
                i10 += i4;
            }
        }
        String strK = k(i10 - this.f6618b, charset);
        if (this.f6618b != this.f6619c && s(charset, f6613d) == '\r') {
            s(charset, f6614e);
        }
        return strK;
    }

    public final long o() {
        int i4;
        k6 k6Var = k6.f9704k;
        v(1, k6Var);
        long j = this.f6617a[this.f6618b];
        int i10 = 7;
        while (true) {
            i4 = 0;
            if (i10 < 0) {
                break;
            }
            int i11 = 1 << i10;
            if ((((long) i11) & j) == 0) {
                if (i10 >= 6) {
                    if (i10 != 7) {
                        break;
                    }
                    i4 = 1;
                    break;
                }
                j &= (long) (i11 - 1);
                i4 = 7 - i10;
                break;
            }
            i10--;
        }
        if (i4 == 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 35);
            sb2.append("Invalid UTF-8 sequence first byte: ");
            sb2.append(j);
            throw new NumberFormatException(sb2.toString());
        }
        v(i4, k6Var);
        for (int i12 = 1; i12 < i4; i12++) {
            byte b10 = this.f6617a[this.f6618b + i12];
            if ((b10 & 192) != 128) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 42);
                sb3.append("Invalid UTF-8 sequence continuation byte: ");
                sb3.append(j);
                throw new NumberFormatException(sb3.toString());
            }
            j = (j << 6) | ((long) (b10 & 63));
        }
        this.f6618b += i4;
        return j;
    }

    public final long p() {
        long j = 0;
        for (int i4 = 0; i4 < 9; i4++) {
            if (this.f6618b == this.f6619c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jK = K();
            j |= (127 & jK) << (i4 * 7);
            if ((jK & 128) == 0) {
                return j;
            }
        }
        return j;
    }

    public final Charset q() {
        if (B() >= 3) {
            byte[] bArr = this.f6617a;
            int i4 = this.f6618b;
            if (bArr[i4] == -17 && bArr[i4 + 1] == -69 && bArr[i4 + 2] == -65) {
                this.f6618b = i4 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (B() < 2) {
            return null;
        }
        byte[] bArr2 = this.f6617a;
        int i10 = this.f6618b;
        byte b10 = bArr2[i10];
        if (b10 == -2) {
            if (bArr2[i10 + 1] != -1) {
                return null;
            }
            this.f6618b = i10 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b10 != -1 || bArr2[i10 + 1] != -2) {
            return null;
        }
        this.f6618b = i10 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final char r(int i4, ByteOrder byteOrder) {
        byte b10;
        byte b11;
        v(2, k6.f9704k);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f6617a;
            int i10 = this.f6618b + i4;
            b10 = bArr[i10];
            b11 = bArr[i10 + 1];
        } else {
            byte[] bArr2 = this.f6617a;
            int i11 = this.f6618b + i4;
            b10 = bArr2[i11 + 1];
            b11 = bArr2[i11];
        }
        return (char) ((b10 << 8) | (b11 & 255));
    }

    public final char s(Charset charset, char[] cArr) {
        int iT;
        if (B() >= u(charset) && (iT = t(charset)) != 0) {
            int i4 = iT >>> 8;
            if (!Character.isSupplementaryCodePoint(i4)) {
                long j = i4;
                char c10 = (char) j;
                iz.G(j, "Out of range: %s", ((long) c10) == j);
                for (char c11 : cArr) {
                    if (c11 == c10) {
                        this.f6618b = bp1.g(iT & 255) + this.f6618b;
                        return c10;
                    }
                }
            }
        }
        return (char) 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    public final int t(Charset charset) {
        int codePoint;
        int i4;
        int unsignedInt;
        iz.L(f6615f.contains(charset), "Unsupported charset: %s", charset);
        if (B() < u(charset)) {
            int i10 = this.f6618b;
            int i11 = this.f6619c;
            throw new IndexOutOfBoundsException(x8.b.b(new StringBuilder(String.valueOf(i10).length() + 17 + String.valueOf(i11).length()), "position=", i10, ", limit=", i11));
        }
        int i12 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b10 = this.f6617a[this.f6618b];
            if ((b10 & 128) == 0) {
                codePoint = Byte.toUnsignedInt(b10);
                return (codePoint << 8) | i12;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b11 = this.f6617a[this.f6618b];
            if ((b11 & 128) == 0) {
                i4 = 1;
            } else if ((b11 & 224) == 192 && B() >= 2 && w(this.f6617a[this.f6618b + 1])) {
                i4 = 2;
            } else if ((this.f6617a[this.f6618b] & 240) == 224 && B() >= 3) {
                byte[] bArr = this.f6617a;
                int i13 = this.f6618b;
                if (w(bArr[i13 + 1]) && w(bArr[i13 + 2])) {
                    i4 = 3;
                } else if ((this.f6617a[this.f6618b] & 248) == 240) {
                    i4 = 0;
                } else {
                    i4 = 0;
                }
            } else if ((this.f6617a[this.f6618b] & 248) == 240 || B() < 4) {
                i4 = 0;
            } else {
                byte[] bArr2 = this.f6617a;
                int i14 = this.f6618b;
                if (w(bArr2[i14 + 1]) && w(bArr2[i14 + 2]) && w(bArr2[i14 + 3])) {
                    i4 = 4;
                } else {
                    i4 = 0;
                }
            }
            if (i4 == 1) {
                unsignedInt = Byte.toUnsignedInt(this.f6617a[this.f6618b]);
            } else if (i4 == 2) {
                byte[] bArr3 = this.f6617a;
                int i15 = this.f6618b;
                unsignedInt = x(0, 0, bArr3[i15], bArr3[i15 + 1]);
            } else {
                if (i4 != 3) {
                    if (i4 == 4) {
                        byte[] bArr4 = this.f6617a;
                        int i16 = this.f6618b;
                        unsignedInt = x(bArr4[i16], bArr4[i16 + 1], bArr4[i16 + 2], bArr4[i16 + 3]);
                    }
                    return 0;
                }
                byte[] bArr5 = this.f6617a;
                int i17 = this.f6618b;
                unsignedInt = x(0, bArr5[i17] & 15, bArr5[i17 + 1], bArr5[i17 + 2]);
            }
            i12 = i4;
            codePoint = unsignedInt;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cR = r(0, byteOrder);
            if (!Character.isHighSurrogate(cR) || B() < 4) {
                codePoint = cR;
                i12 = 2;
            } else {
                codePoint = Character.toCodePoint(cR, r(2, byteOrder));
                i12 = 4;
            }
        }
        return (codePoint << 8) | i12;
    }

    public final void v(int i4, y41 y41Var) {
        Boolean bool = (Boolean) f6616g.get();
        if (!(bool != null ? bool.booleanValue() : wl0.f14236a) || B() >= i4) {
            return;
        }
        int iB = B();
        throw ((RuntimeException) y41Var.apply(x8.b.b(new StringBuilder(String.valueOf(i4).length() + 25 + String.valueOf(iB).length()), "bytesNeeded= ", i4, ", bytesLeft=", iB)));
    }

    public final void y(int i4) {
        byte[] bArr = this.f6617a;
        if (bArr.length < i4) {
            bArr = new byte[i4];
        }
        z(i4, bArr);
    }

    public final void z(int i4, byte[] bArr) {
        this.f6617a = bArr;
        this.f6619c = i4;
        this.f6618b = 0;
    }

    public bn0() {
        this.f6617a = zr0.f15761b;
    }

    public bn0(int i4) {
        this.f6617a = new byte[i4];
        this.f6619c = i4;
    }

    public bn0(byte[] bArr) {
        this.f6617a = bArr;
        this.f6619c = bArr.length;
    }
}
