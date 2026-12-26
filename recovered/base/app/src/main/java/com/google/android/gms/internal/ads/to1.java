package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class to1 extends uo1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InputStream f13292d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13295g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13297i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13298k = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f13293e = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13294f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13296h = 0;
    public int j = 0;

    public /* synthetic */ to1(InputStream inputStream) {
        this.f13292d = inputStream;
    }

    public static boolean z0(int i4, int i10, int i11) {
        return i11 < i4 || i10 > i11 - i4;
    }

    public final long A0() throws qp1 {
        long j = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            if (this.f13296h == this.f13294f) {
                u0(1);
            }
            int i10 = this.f13296h;
            this.f13296h = i10 + 1;
            byte b10 = this.f13293e[i10];
            j |= ((long) (b10 & 127)) << i4;
            if ((b10 & 128) == 0) {
                return j;
            }
        }
        throw new qp1("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean B(int i4) throws qp1 {
        int i10 = i4 & 7;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                s0(8);
                return true;
            }
            if (i10 == 2) {
                s0(n0());
                return true;
            }
            if (i10 == 3) {
                o();
                y(((i4 >>> 3) << 3) | 4);
                return true;
            }
            if (i10 == 4) {
                if (this.f13653b == 0) {
                    y(0);
                }
                return false;
            }
            if (i10 != 5) {
                throw new pp1();
            }
            s0(4);
            return true;
        }
        int i12 = this.f13294f - this.f13296h;
        byte[] bArr = this.f13293e;
        if (i12 >= 10) {
            while (i11 < 10) {
                int i13 = this.f13296h;
                this.f13296h = i13 + 1;
                if (bArr[i13] < 0) {
                    i11++;
                }
            }
            throw new qp1("CodedInputStream encountered a malformed varint.");
        }
        while (i11 < 10) {
            if (this.f13296h == this.f13294f) {
                u0(1);
            }
            int i14 = this.f13296h;
            this.f13296h = i14 + 1;
            if (bArr[i14] < 0) {
                i11++;
            }
        }
        throw new qp1("CodedInputStream encountered a malformed varint.");
        return true;
    }

    public final long B0() throws qp1 {
        int i4 = this.f13296h;
        if (this.f13294f - i4 < 8) {
            u0(8);
            i4 = this.f13296h;
        }
        this.f13296h = i4 + 8;
        byte[] bArr = this.f13293e;
        long j = bArr[i4];
        long j10 = (((long) bArr[i4 + 1]) & 255) << 8;
        long j11 = bArr[i4 + 2];
        long j12 = bArr[i4 + 3];
        return ((((long) bArr[i4 + 6]) & 255) << 48) | (j & 255) | j10 | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((bArr[i4 + 4] & 255) << 32) | ((bArr[i4 + 5] & 255) << 40) | ((((long) bArr[i4 + 7]) & 255) << 56);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final double C() {
        return Double.longBitsToDouble(B0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final float F() {
        return Float.intBitsToFloat(p0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long I() {
        return m0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long K() {
        return m0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int L() {
        return n0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long N() {
        return B0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int O() {
        return p0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean Q() {
        return m0() != 0;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String S() throws qp1 {
        int iN0 = n0();
        byte[] bArr = this.f13293e;
        if (iN0 > 0) {
            int i4 = this.f13294f;
            int i10 = this.f13296h;
            if (iN0 <= i4 - i10) {
                String str = new String(bArr, i10, iN0, StandardCharsets.UTF_8);
                this.f13296h += iN0;
                return str;
            }
        }
        if (iN0 == 0) {
            return "";
        }
        if (iN0 < 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iN0 > this.f13294f) {
            return new String(w0(iN0), StandardCharsets.UTF_8);
        }
        u0(iN0);
        String str2 = new String(bArr, this.f13296h, iN0, StandardCharsets.UTF_8);
        this.f13296h += iN0;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String T() throws IOException {
        int iN0 = n0();
        int i4 = this.f13296h;
        int i10 = this.f13294f;
        int i11 = i10 - i4;
        byte[] bArrW0 = this.f13293e;
        if (iN0 <= i11 && iN0 > 0) {
            this.f13296h = i4 + iN0;
        } else {
            if (iN0 == 0) {
                return "";
            }
            if (iN0 < 0) {
                throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i4 = 0;
            if (iN0 <= i10) {
                u0(iN0);
                this.f13296h = iN0;
            } else {
                bArrW0 = w0(iN0);
            }
        }
        return wq1.d(bArrW0, i4, iN0);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final oo1 V() throws IOException {
        int iN0 = n0();
        int i4 = this.f13294f;
        int i10 = this.f13296h;
        int i11 = i4 - i10;
        byte[] bArr = this.f13293e;
        if (iN0 <= i11 && iN0 > 0) {
            oo1 oo1VarU = qo1.u(bArr, i10, iN0);
            this.f13296h += iN0;
            return oo1VarU;
        }
        if (iN0 == 0) {
            return qo1.f12119b;
        }
        if (iN0 < 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrX0 = x0(iN0);
        if (bArrX0 != null) {
            return qo1.u(bArrX0, 0, bArrX0.length);
        }
        int i12 = this.f13296h;
        int i13 = this.f13294f;
        int i14 = i13 - i12;
        this.j += i13;
        this.f13296h = 0;
        this.f13294f = 0;
        ArrayList arrayListY0 = y0(iN0 - i14);
        byte[] bArr2 = new byte[iN0];
        System.arraycopy(bArr, i12, bArr2, 0, i14);
        int size = arrayListY0.size();
        int i15 = 0;
        while (i15 < size) {
            Object obj = arrayListY0.get(i15);
            i15++;
            byte[] bArr3 = (byte[]) obj;
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i14, length);
            i14 += length;
        }
        oo1 oo1Var = qo1.f12119b;
        try {
            return iN0 == 0 ? qo1.f12119b : new oo1(bArr2);
        } catch (qp1 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int X() {
        return n0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int a(int i4) throws qp1 {
        if (i4 < 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i10 = this.j + this.f13296h;
        if (i4 > Integer.MAX_VALUE - i10) {
            throw new qp1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i11 = this.f13298k;
        if (z0(i10, i4, i11)) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f13298k = i10 + i4;
        t0();
        return i11;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int a0() {
        return n0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void b(int i4) {
        this.f13298k = i4;
        t0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int c() {
        int i4 = this.f13298k;
        if (i4 == Integer.MAX_VALUE) {
            return -1;
        }
        return i4 - (this.j + this.f13296h);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int c0() {
        return p0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean f() {
        return this.f13296h == this.f13294f && !v0(1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long f0() {
        return B0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int g() {
        return this.j + this.f13296h;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int h0() {
        int iN0 = n0();
        return (-(iN0 & 1)) ^ (iN0 >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long l0() {
        long jM0 = m0();
        return (-(jM0 & 1)) ^ (jM0 >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long m0() {
        long j;
        long j10;
        long j11;
        int i4 = this.f13296h;
        int i10 = this.f13294f;
        if (i10 != i4) {
            int i11 = i4 + 1;
            byte[] bArr = this.f13293e;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                this.f13296h = i11;
                return b10;
            }
            if (i10 - i11 >= 9) {
                int i12 = i4 + 2;
                int i13 = (bArr[i11] << 7) ^ b10;
                if (i13 < 0) {
                    j = i13 ^ (-128);
                } else {
                    int i14 = i4 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        j = i15 ^ 16256;
                    } else {
                        int i16 = i4 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            long j12 = (-2080896) ^ i17;
                            i12 = i16;
                            j = j12;
                        } else {
                            i14 = i4 + 5;
                            long j13 = ((long) i17) ^ (((long) bArr[i16]) << 28);
                            if (j13 >= 0) {
                                j10 = 266354560;
                            } else {
                                int i18 = i4 + 6;
                                long j14 = j13 ^ (((long) bArr[i14]) << 35);
                                if (j14 < 0) {
                                    j11 = -34093383808L;
                                } else {
                                    i14 = i4 + 7;
                                    j13 = j14 ^ (((long) bArr[i18]) << 42);
                                    if (j13 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i18 = i4 + 8;
                                        j14 = j13 ^ (((long) bArr[i14]) << 49);
                                        if (j14 < 0) {
                                            j11 = -558586000294016L;
                                        } else {
                                            i14 = i4 + 9;
                                            j13 = j14 ^ (((long) bArr[i18]) << 56);
                                            if (j13 >= 0) {
                                                j10 = 71499008037633920L;
                                            } else {
                                                int i19 = i4 + 10;
                                                long j15 = j13 ^ (((long) bArr[i14]) << 63);
                                                if (j15 >= 0) {
                                                    j = j15 ^ (-9151873028817141888L);
                                                    i12 = i19;
                                                }
                                            }
                                        }
                                    }
                                }
                                j = j14 ^ j11;
                                i12 = i18;
                            }
                            j = j13 ^ j10;
                        }
                    }
                    i12 = i14;
                }
                this.f13296h = i12;
                return j;
            }
        }
        return A0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int n0() {
        int i4;
        int i10 = this.f13296h;
        int i11 = this.f13294f;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f13293e;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f13296h = i12;
                return b10;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b10;
                if (i14 < 0) {
                    i4 = i14 ^ (-128);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    if (i16 >= 0) {
                        i4 = i16 ^ 16256;
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            i4 = (-2080896) ^ i18;
                        } else {
                            i15 = i10 + 5;
                            byte b11 = bArr[i17];
                            int i19 = (i18 ^ (b11 << 28)) ^ 266354560;
                            if (b11 < 0) {
                                i17 = i10 + 6;
                                if (bArr[i15] < 0) {
                                    i15 = i10 + 7;
                                    if (bArr[i17] < 0) {
                                        i17 = i10 + 8;
                                        if (bArr[i15] < 0) {
                                            i15 = i10 + 9;
                                            if (bArr[i17] < 0) {
                                                int i20 = i10 + 10;
                                                if (bArr[i15] >= 0) {
                                                    i13 = i20;
                                                    i4 = i19;
                                                }
                                            }
                                        }
                                    }
                                }
                                i4 = i19;
                            }
                            i4 = i19;
                        }
                        i13 = i17;
                    }
                    i13 = i15;
                }
                this.f13296h = i13;
                return i4;
            }
        }
        return (int) A0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int p0() throws qp1 {
        int i4 = this.f13296h;
        if (this.f13294f - i4 < 4) {
            u0(4);
            i4 = this.f13296h;
        }
        this.f13296h = i4 + 4;
        byte[] bArr = this.f13293e;
        int i10 = bArr[i4] & 255;
        int i11 = bArr[i4 + 1] & 255;
        int i12 = bArr[i4 + 2] & 255;
        return ((bArr[i4 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16);
    }

    public final void s0(int i4) throws qp1 {
        InputStream inputStream = this.f13292d;
        int i10 = this.f13294f;
        int i11 = this.f13296h;
        int i12 = i10 - i11;
        if (i4 <= i12 && i4 >= 0) {
            this.f13296h = i11 + i4;
            return;
        }
        if (i4 < 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i13 = this.j + i11;
        if (z0(i13, i4, Integer.MAX_VALUE)) {
            throw new qp1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i14 = this.f13298k;
        if (z0(i13, i4, i14)) {
            if (i14 >= i13) {
                s0(i14 - i13);
            }
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.j = i13;
        this.f13294f = 0;
        this.f13296h = 0;
        while (i12 < i4) {
            long j = i4 - i12;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        String strValueOf = String.valueOf(inputStream.getClass());
                        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb2.append(strValueOf);
                        sb2.append("#skip returned invalid result: ");
                        sb2.append(jSkip);
                        sb2.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb2.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i12 += (int) jSkip;
                    }
                } catch (qp1 e10) {
                    e10.f12124a = true;
                    throw e10;
                }
            } catch (Throwable th2) {
                this.j += i12;
                t0();
                throw th2;
            }
        }
        this.j += i12;
        t0();
        if (i12 >= i4) {
            return;
        }
        int i15 = this.f13294f;
        int i16 = i15 - this.f13296h;
        this.f13296h = i15;
        u0(1);
        while (true) {
            int i17 = i4 - i16;
            int i18 = this.f13294f;
            if (i17 <= i18) {
                this.f13296h = i17;
                return;
            } else {
                i16 += i18;
                this.f13296h = i18;
                u0(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int t() throws qp1 {
        if (f()) {
            this.f13297i = 0;
            return 0;
        }
        int iN0 = n0();
        this.f13297i = iN0;
        if ((iN0 >>> 3) != 0) {
            return iN0;
        }
        throw new qp1("Protocol message contained an invalid tag (zero).");
    }

    public final void t0() {
        int i4 = this.f13294f + this.f13295g;
        this.f13294f = i4;
        int i10 = this.j + i4;
        int i11 = this.f13298k;
        if (i10 <= i11) {
            this.f13295g = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f13295g = i12;
        this.f13294f = i4 - i12;
    }

    public final void u0(int i4) throws qp1 {
        if (v0(i4)) {
            return;
        }
        if (i4 <= (Integer.MAX_VALUE - this.j) - this.f13296h) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new qp1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    public final boolean v0(int i4) throws IOException {
        InputStream inputStream = this.f13292d;
        int i10 = this.f13296h;
        int i11 = i10 + i4;
        int i12 = this.f13294f;
        if (i11 <= i12) {
            throw new IllegalStateException(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 66), "refillBuffer() called when ", i4, " bytes were already available in buffer"));
        }
        int i13 = this.j;
        int i14 = i13 + i10;
        if (z0(i14, i4, Integer.MAX_VALUE) || z0(i14, i4, this.f13298k)) {
            return false;
        }
        byte[] bArr = this.f13293e;
        if (i10 > 0) {
            if (i12 > i10) {
                System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
            }
            i13 = this.j + i10;
            this.j = i13;
            i12 = this.f13294f - i10;
            this.f13294f = i12;
            this.f13296h = 0;
        }
        try {
            int i15 = inputStream.read(bArr, i12, Math.min(4096 - i12, (Integer.MAX_VALUE - i13) - i12));
            if (i15 != 0 && i15 >= -1 && i15 <= 4096) {
                if (i15 <= 0) {
                    return false;
                }
                this.f13294f += i15;
                t0();
                return this.f13294f >= i4 || v0(i4);
            }
            String strValueOf = String.valueOf(inputStream.getClass());
            StringBuilder sb2 = new StringBuilder(String.valueOf(i15).length() + strValueOf.length() + 39 + 41);
            sb2.append(strValueOf);
            sb2.append("#read(byte[]) returned invalid result: ");
            sb2.append(i15);
            sb2.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb2.toString());
        } catch (qp1 e10) {
            e10.f12124a = true;
            throw e10;
        }
    }

    public final byte[] w0(int i4) throws IOException {
        byte[] bArrX0 = x0(i4);
        if (bArrX0 != null) {
            return bArrX0;
        }
        int i10 = this.f13296h;
        int i11 = this.f13294f;
        int i12 = i11 - i10;
        this.j += i11;
        this.f13296h = 0;
        this.f13294f = 0;
        ArrayList arrayListY0 = y0(i4 - i12);
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f13293e, i10, bArr, 0, i12);
        int size = arrayListY0.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayListY0.get(i13);
            i13++;
            byte[] bArr2 = (byte[]) obj;
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i12, length);
            i12 += length;
        }
        return bArr;
    }

    public final byte[] x0(int i4) throws IOException {
        if (i4 == 0) {
            return np1.f10964a;
        }
        int i10 = this.j;
        int i11 = this.f13296h;
        int i12 = i10 + i11;
        if (z0(i12, i4, Integer.MAX_VALUE)) {
            throw new qp1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i13 = this.f13298k;
        if (z0(i12, i4, i13)) {
            if (i13 >= i12) {
                s0(i13 - i12);
            }
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = this.f13294f - i11;
        int i15 = i4 - i14;
        InputStream inputStream = this.f13292d;
        if (i15 >= 4096) {
            try {
                if (i15 > inputStream.available()) {
                    return null;
                }
            } catch (qp1 e10) {
                e10.f12124a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f13293e, this.f13296h, bArr, 0, i14);
        this.j += this.f13294f;
        this.f13296h = 0;
        this.f13294f = 0;
        while (i14 < i4) {
            try {
                int i16 = inputStream.read(bArr, i14, i4 - i14);
                if (i16 == -1) {
                    throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.j += i16;
                i14 += i16;
            } catch (qp1 e11) {
                e11.f12124a = true;
                throw e11;
            }
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void y(int i4) {
        if (this.f13297i != i4) {
            throw new qp1("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final ArrayList y0(int i4) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i4 > 0) {
            int iMin = Math.min(i4, CodedOutputStream.DEFAULT_BUFFER_SIZE);
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                try {
                    int i11 = this.f13292d.read(bArr, i10, iMin - i10);
                    if (i11 == -1) {
                        throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.j += i11;
                    i10 += i11;
                } catch (qp1 e10) {
                    e10.f12124a = true;
                    throw e10;
                }
            }
            i4 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }
}
