package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;
import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends uo1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InputStream f17648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17653i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17654k = Integer.MAX_VALUE;

    public /* synthetic */ t0(InputStream inputStream, int i4) {
        this.f17648d = inputStream;
        this.f17649e = new byte[i4 < 8 ? 8 : i4];
        this.f17650f = 0;
        this.f17652h = 0;
        this.j = 0;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean B(int i4) throws r1 {
        int i10 = i4 & 7;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                m(8);
                return true;
            }
            if (i10 == 2) {
                m(p0());
                return true;
            }
            if (i10 == 3) {
                p();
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
                throw new q1();
            }
            m(4);
            return true;
        }
        int i12 = this.f17650f - this.f17652h;
        byte[] bArr = this.f17649e;
        if (i12 >= 10) {
            while (i11 < 10) {
                int i13 = this.f17652h;
                this.f17652h = i13 + 1;
                if (bArr[i13] < 0) {
                    i11++;
                }
            }
            throw new r1("CodedInputStream encountered a malformed varint.");
        }
        while (i11 < 10) {
            if (this.f17652h == this.f17650f) {
                b(1);
            }
            int i14 = this.f17652h;
            this.f17652h = i14 + 1;
            if (bArr[i14] < 0) {
                i11++;
            }
        }
        throw new r1("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final double C() {
        return Double.longBitsToDouble(y0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final float F() {
        return Float.intBitsToFloat(n0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long I() {
        return r0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long K() {
        return r0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int L() {
        return p0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long N() {
        return y0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int O() {
        return n0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean Q() {
        return r0() != 0;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String S() throws r1 {
        int iP0 = p0();
        byte[] bArr = this.f17649e;
        if (iP0 > 0) {
            int i4 = this.f17650f;
            int i10 = this.f17652h;
            if (iP0 <= i4 - i10) {
                String str = new String(bArr, i10, iP0, StandardCharsets.UTF_8);
                this.f17652h += iP0;
                return str;
            }
        }
        if (iP0 == 0) {
            return "";
        }
        if (iP0 < 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iP0 > this.f17650f) {
            return new String(u0(iP0), StandardCharsets.UTF_8);
        }
        b(iP0);
        String str2 = new String(bArr, this.f17652h, iP0, StandardCharsets.UTF_8);
        this.f17652h += iP0;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String T() throws IOException {
        int iP0 = p0();
        int i4 = this.f17652h;
        int i10 = this.f17650f;
        int i11 = i10 - i4;
        byte[] bArrU0 = this.f17649e;
        if (iP0 <= i11 && iP0 > 0) {
            this.f17652h = i4 + iP0;
        } else {
            if (iP0 == 0) {
                return "";
            }
            if (iP0 < 0) {
                throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i4 = 0;
            if (iP0 <= i10) {
                b(iP0);
                this.f17652h = iP0;
            } else {
                bArrU0 = u0(iP0);
            }
        }
        return x2.d(bArrU0, i4, iP0);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final q0 W() throws IOException {
        int iP0 = p0();
        int i4 = this.f17650f;
        int i10 = this.f17652h;
        int i11 = i4 - i10;
        byte[] bArr = this.f17649e;
        if (iP0 <= i11 && iP0 > 0) {
            q0 q0VarJ = r0.j(bArr, i10, iP0);
            this.f17652h += iP0;
            return q0VarJ;
        }
        if (iP0 == 0) {
            return r0.f17593b;
        }
        if (iP0 < 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrV0 = v0(iP0);
        if (bArrV0 != null) {
            return r0.j(bArrV0, 0, bArrV0.length);
        }
        int i12 = this.f17652h;
        int i13 = this.f17650f;
        int i14 = i13 - i12;
        this.j += i13;
        this.f17652h = 0;
        this.f17650f = 0;
        ArrayList arrayListW0 = w0(iP0 - i14);
        byte[] bArr2 = new byte[iP0];
        System.arraycopy(bArr, i12, bArr2, 0, i14);
        int size = arrayListW0.size();
        int i15 = 0;
        while (i15 < size) {
            Object obj = arrayListW0.get(i15);
            i15++;
            byte[] bArr3 = (byte[]) obj;
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i14, length);
            i14 += length;
        }
        try {
            q0 q0Var = r0.f17593b;
            return iP0 == 0 ? r0.f17593b : new q0(bArr2);
        } catch (r1 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final byte[] Z() throws r1 {
        int iP0 = p0();
        int i4 = this.f17650f;
        int i10 = this.f17652h;
        if (iP0 > i4 - i10 || iP0 <= 0) {
            if (iP0 >= 0) {
                return u0(iP0);
            }
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f17649e, i10, i10 + iP0);
        this.f17652h += iP0;
        return bArrCopyOfRange;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int a0() {
        return p0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void b(int i4) throws r1 {
        if (t0(i4)) {
            return;
        }
        if (i4 <= (Integer.MAX_VALUE - this.j) - this.f17652h) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new r1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int c0() {
        return p0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int d(int i4) throws r1 {
        if (i4 < 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i10 = this.j + this.f17652h + i4;
        if (i10 < 0) {
            throw new r1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i11 = this.f17654k;
        if (i10 > i11) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f17654k = i10;
        s0();
        return i11;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void e(int i4) {
        this.f17654k = i4;
        s0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int e0() {
        return n0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int g() {
        int i4 = this.f17654k;
        if (i4 == Integer.MAX_VALUE) {
            return -1;
        }
        return i4 - (this.j + this.f17652h);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean h() {
        return this.f17652h == this.f17650f && !t0(1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int i() {
        return this.j + this.f17652h;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long i0() {
        return y0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int k(byte[] bArr, int i4, int i10) throws IOException {
        if ((bArr.length - i4) - i10 < 0 || (i4 | i10) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.f17650f;
        int i12 = this.f17652h;
        int i13 = i11 - i12;
        if (i13 > 0) {
            int iMin = Math.min(i10, i13);
            System.arraycopy(this.f17649e, this.f17652h, bArr, i4, iMin);
            this.f17652h += iMin;
            return iMin;
        }
        int iMin2 = Math.min(i10, (this.f17654k - this.j) - i12);
        if (iMin2 <= 0) {
            return -1;
        }
        try {
            int i14 = this.f17648d.read(bArr, i4, iMin2);
            if (i14 != -1) {
                this.j += i14;
            }
            return i14;
        } catch (r1 e10) {
            e10.f17595a = true;
            throw e10;
        }
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int k0() {
        return uo1.q(p0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void m(int i4) throws r1 {
        InputStream inputStream = this.f17648d;
        int i10 = this.f17650f;
        int i11 = this.f17652h;
        int i12 = i10 - i11;
        if (i4 <= i12 && i4 >= 0) {
            this.f17652h = i11 + i4;
            return;
        }
        if (i4 < 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i13 = this.j;
        int i14 = i13 + i11;
        int i15 = this.f17654k;
        if (i14 + i4 > i15) {
            m((i15 - i13) - i11);
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.j = i14;
        this.f17650f = 0;
        this.f17652h = 0;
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
                } catch (r1 e10) {
                    e10.f17595a = true;
                    throw e10;
                }
            } catch (Throwable th2) {
                this.j += i12;
                s0();
                throw th2;
            }
        }
        this.j += i12;
        s0();
        if (i12 >= i4) {
            return;
        }
        int i16 = this.f17650f;
        int i17 = i16 - this.f17652h;
        this.f17652h = i16;
        b(1);
        while (true) {
            int i18 = i4 - i17;
            int i19 = this.f17650f;
            if (i18 <= i19) {
                this.f17652h = i18;
                return;
            } else {
                i17 += i19;
                this.f17652h = i19;
                b(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long m0() {
        return uo1.r(r0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int n0() throws r1 {
        int i4 = this.f17652h;
        if (this.f17650f - i4 < 4) {
            b(4);
            i4 = this.f17652h;
        }
        this.f17652h = i4 + 4;
        byte[] bArr = this.f17649e;
        int i10 = bArr[i4] & 255;
        int i11 = bArr[i4 + 1] & 255;
        int i12 = bArr[i4 + 2] & 255;
        return ((bArr[i4 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int p0() {
        int i4;
        int i10 = this.f17652h;
        int i11 = this.f17650f;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f17649e;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f17652h = i12;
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
                this.f17652h = i13;
                return i4;
            }
        }
        return (int) x0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long r0() {
        long j;
        long j10;
        long j11;
        int i4 = this.f17652h;
        int i10 = this.f17650f;
        if (i10 != i4) {
            int i11 = i4 + 1;
            byte[] bArr = this.f17649e;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                this.f17652h = i11;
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
                this.f17652h = i12;
                return j;
            }
        }
        return x0();
    }

    public final void s0() {
        int i4 = this.f17650f + this.f17651g;
        this.f17650f = i4;
        int i10 = this.j + i4;
        int i11 = this.f17654k;
        if (i10 <= i11) {
            this.f17651g = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f17651g = i12;
        this.f17650f = i4 - i12;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int t() throws r1 {
        if (h()) {
            this.f17653i = 0;
            return 0;
        }
        int iP0 = p0();
        this.f17653i = iP0;
        if ((iP0 >>> 3) != 0) {
            return iP0;
        }
        throw new r1("Protocol message contained an invalid tag (zero).");
    }

    public final boolean t0(int i4) throws IOException {
        InputStream inputStream = this.f17648d;
        int i10 = this.f17652h;
        int i11 = i10 + i4;
        int i12 = this.f17650f;
        if (i11 <= i12) {
            throw new IllegalStateException(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 66), "refillBuffer() called when ", i4, " bytes were already available in buffer"));
        }
        int i13 = this.j;
        if (i4 > (Integer.MAX_VALUE - i13) - i10 || i13 + i10 + i4 > this.f17654k) {
            return false;
        }
        byte[] bArr = this.f17649e;
        if (i10 > 0) {
            if (i12 > i10) {
                System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
            }
            i13 = this.j + i10;
            this.j = i13;
            i12 = this.f17650f - i10;
            this.f17650f = i12;
            this.f17652h = 0;
        }
        try {
            int i14 = inputStream.read(bArr, i12, Math.min(bArr.length - i12, (Integer.MAX_VALUE - i13) - i12));
            if (i14 != 0 && i14 >= -1 && i14 <= bArr.length) {
                if (i14 <= 0) {
                    return false;
                }
                this.f17650f += i14;
                s0();
                return this.f17650f >= i4 || t0(i4);
            }
            String strValueOf = String.valueOf(inputStream.getClass());
            StringBuilder sb2 = new StringBuilder(String.valueOf(i14).length() + strValueOf.length() + 39 + 41);
            sb2.append(strValueOf);
            sb2.append("#read(byte[]) returned invalid result: ");
            sb2.append(i14);
            sb2.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb2.toString());
        } catch (r1 e10) {
            e10.f17595a = true;
            throw e10;
        }
    }

    public final byte[] u0(int i4) throws IOException {
        byte[] bArrV0 = v0(i4);
        if (bArrV0 != null) {
            return bArrV0;
        }
        int i10 = this.f17652h;
        int i11 = this.f17650f;
        int i12 = i11 - i10;
        this.j += i11;
        this.f17652h = 0;
        this.f17650f = 0;
        ArrayList arrayListW0 = w0(i4 - i12);
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f17649e, i10, bArr, 0, i12);
        int size = arrayListW0.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayListW0.get(i13);
            i13++;
            byte[] bArr2 = (byte[]) obj;
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i12, length);
            i12 += length;
        }
        return bArr;
    }

    public final byte[] v0(int i4) throws IOException {
        if (i4 == 0) {
            return n1.f17471a;
        }
        int i10 = this.j;
        int i11 = this.f17652h;
        int i12 = i10 + i11 + i4;
        if ((-2147483647) + i12 > 0) {
            throw new r1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i13 = this.f17654k;
        if (i12 > i13) {
            m((i13 - i10) - i11);
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = this.f17650f - i11;
        int i15 = i4 - i14;
        InputStream inputStream = this.f17648d;
        if (i15 >= 4096) {
            try {
                if (i15 > inputStream.available()) {
                    return null;
                }
            } catch (r1 e10) {
                e10.f17595a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f17649e, this.f17652h, bArr, 0, i14);
        this.j += this.f17650f;
        this.f17652h = 0;
        this.f17650f = 0;
        while (i14 < i4) {
            try {
                int i16 = inputStream.read(bArr, i14, i4 - i14);
                if (i16 == -1) {
                    throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.j += i16;
                i14 += i16;
            } catch (r1 e11) {
                e11.f17595a = true;
                throw e11;
            }
        }
        return bArr;
    }

    public final ArrayList w0(int i4) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i4 > 0) {
            int iMin = Math.min(i4, CodedOutputStream.DEFAULT_BUFFER_SIZE);
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                try {
                    int i11 = this.f17648d.read(bArr, i10, iMin - i10);
                    if (i11 == -1) {
                        throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.j += i11;
                    i10 += i11;
                } catch (r1 e10) {
                    e10.f17595a = true;
                    throw e10;
                }
            }
            i4 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final long x0() throws r1 {
        long j = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            if (this.f17652h == this.f17650f) {
                b(1);
            }
            int i10 = this.f17652h;
            this.f17652h = i10 + 1;
            byte b10 = this.f17649e[i10];
            j |= ((long) (b10 & 127)) << i4;
            if ((b10 & 128) == 0) {
                return j;
            }
        }
        throw new r1("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void y(int i4) throws r1 {
        if (this.f17653i != i4) {
            throw new r1("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final long y0() throws r1 {
        int i4 = this.f17652h;
        if (this.f17650f - i4 < 8) {
            b(8);
            i4 = this.f17652h;
        }
        this.f17652h = i4 + 8;
        byte[] bArr = this.f17649e;
        long j = bArr[i4];
        long j10 = (((long) bArr[i4 + 1]) & 255) << 8;
        long j11 = bArr[i4 + 2];
        long j12 = bArr[i4 + 3];
        return ((((long) bArr[i4 + 6]) & 255) << 48) | (j & 255) | j10 | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((bArr[i4 + 4] & 255) << 32) | ((bArr[i4 + 5] & 255) << 40) | ((((long) bArr[i4 + 7]) & 255) << 56);
    }
}
