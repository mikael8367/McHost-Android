package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends uo1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f17622d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17624f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17627i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17623e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17625g = 0;

    public /* synthetic */ s0(byte[] bArr) {
        this.f17622d = bArr;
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
                m(w0());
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
        int i12 = this.f17623e - this.f17625g;
        byte[] bArr = this.f17622d;
        if (i12 >= 10) {
            while (i11 < 10) {
                int i13 = this.f17625g;
                this.f17625g = i13 + 1;
                if (bArr[i13] < 0) {
                    i11++;
                }
            }
            throw new r1("CodedInputStream encountered a malformed varint.");
        }
        while (i11 < 10) {
            int i14 = this.f17625g;
            if (i14 == this.f17623e) {
                throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f17625g = i14 + 1;
            if (bArr[i14] < 0) {
                i11++;
            }
        }
        throw new r1("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final double C() {
        return Double.longBitsToDouble(u0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final float F() {
        return Float.intBitsToFloat(t0());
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
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long N() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int O() {
        return t0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean Q() {
        return r0() != 0;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String S() throws r1 {
        int iW0 = w0();
        if (iW0 > 0) {
            int i4 = this.f17623e;
            int i10 = this.f17625g;
            if (iW0 <= i4 - i10) {
                String str = new String(this.f17622d, i10, iW0, StandardCharsets.UTF_8);
                this.f17625g += iW0;
                return str;
            }
        }
        if (iW0 == 0) {
            return "";
        }
        if (iW0 < 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String T() throws r1 {
        int iW0 = w0();
        if (iW0 > 0) {
            int i4 = this.f17623e;
            int i10 = this.f17625g;
            if (iW0 <= i4 - i10) {
                String strD = x2.d(this.f17622d, i10, iW0);
                this.f17625g += iW0;
                return strD;
            }
        }
        if (iW0 == 0) {
            return "";
        }
        if (iW0 <= 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final q0 W() throws r1 {
        int iW0 = w0();
        if (iW0 > 0) {
            int i4 = this.f17623e;
            int i10 = this.f17625g;
            if (iW0 <= i4 - i10) {
                q0 q0VarJ = r0.j(this.f17622d, i10, iW0);
                this.f17625g += iW0;
                return q0VarJ;
            }
        }
        if (iW0 == 0) {
            return r0.f17593b;
        }
        byte[] bArrV0 = v0(iW0);
        q0 q0Var = r0.f17593b;
        return bArrV0.length == 0 ? r0.f17593b : new q0(bArrV0);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final byte[] Z() {
        return v0(w0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int a0() {
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int c0() {
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int d(int i4) {
        if (i4 < 0) {
            throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i10 = i4 + this.f17625g;
        if (i10 < 0) {
            throw new r1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i11 = this.f17627i;
        if (i10 > i11) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f17627i = i10;
        int i12 = this.f17623e + this.f17624f;
        this.f17623e = i12;
        if (i12 <= i10) {
            this.f17624f = 0;
            return i11;
        }
        int i13 = i12 - i10;
        this.f17624f = i13;
        this.f17623e = i12 - i13;
        return i11;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void e(int i4) {
        this.f17627i = i4;
        int i10 = this.f17623e + this.f17624f;
        this.f17623e = i10;
        if (i10 <= i4) {
            this.f17624f = 0;
            return;
        }
        int i11 = i10 - i4;
        this.f17624f = i11;
        this.f17623e = i10 - i11;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int e0() {
        return t0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int g() {
        int i4 = this.f17627i;
        if (i4 == Integer.MAX_VALUE) {
            return -1;
        }
        return i4 - this.f17625g;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean h() {
        return this.f17625g == this.f17623e;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int i() {
        return this.f17625g;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long i0() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int k(byte[] bArr, int i4, int i10) {
        if ((bArr.length - i4) - i10 < 0 || (i4 | i10) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == 0) {
            return 0;
        }
        int iMin = Math.min(i10, this.f17623e - this.f17625g);
        if (iMin == 0) {
            return -1;
        }
        System.arraycopy(this.f17622d, this.f17625g, bArr, i4, iMin);
        this.f17625g += iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int k0() {
        return uo1.q(w0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void m(int i4) throws r1 {
        if (i4 >= 0) {
            int i10 = this.f17623e;
            int i11 = this.f17625g;
            if (i4 <= i10 - i11) {
                this.f17625g = i11 + i4;
                return;
            }
        }
        if (i4 >= 0) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long m0() {
        return uo1.r(r0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int p0() {
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long r0() {
        long j;
        long j10;
        long j11;
        int i4 = this.f17625g;
        int i10 = this.f17623e;
        if (i10 != i4) {
            int i11 = i4 + 1;
            byte[] bArr = this.f17622d;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                this.f17625g = i11;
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
                this.f17625g = i12;
                return j;
            }
        }
        return s0();
    }

    public final long s0() throws r1 {
        long j = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            int i10 = this.f17625g;
            if (i10 == this.f17623e) {
                throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f17625g = i10 + 1;
            byte b10 = this.f17622d[i10];
            j |= ((long) (b10 & 127)) << i4;
            if ((b10 & 128) == 0) {
                return j;
            }
        }
        throw new r1("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int t() throws r1 {
        if (h()) {
            this.f17626h = 0;
            return 0;
        }
        int iW0 = w0();
        this.f17626h = iW0;
        if ((iW0 >>> 3) != 0) {
            return iW0;
        }
        throw new r1("Protocol message contained an invalid tag (zero).");
    }

    public final int t0() throws r1 {
        int i4 = this.f17625g;
        if (this.f17623e - i4 < 4) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f17625g = i4 + 4;
        byte[] bArr = this.f17622d;
        int i10 = bArr[i4] & 255;
        int i11 = bArr[i4 + 1] & 255;
        int i12 = bArr[i4 + 2] & 255;
        return ((bArr[i4 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16);
    }

    public final long u0() throws r1 {
        int i4 = this.f17625g;
        if (this.f17623e - i4 < 8) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f17625g = i4 + 8;
        byte[] bArr = this.f17622d;
        long j = bArr[i4];
        long j10 = (((long) bArr[i4 + 1]) & 255) << 8;
        long j11 = bArr[i4 + 2];
        long j12 = bArr[i4 + 3];
        return ((((long) bArr[i4 + 6]) & 255) << 48) | (j & 255) | j10 | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((bArr[i4 + 4] & 255) << 32) | ((bArr[i4 + 5] & 255) << 40) | ((((long) bArr[i4 + 7]) & 255) << 56);
    }

    public final byte[] v0(int i4) throws r1 {
        if (i4 > 0) {
            int i10 = this.f17623e;
            int i11 = this.f17625g;
            if (i4 <= i10 - i11) {
                int i12 = i4 + i11;
                this.f17625g = i12;
                return Arrays.copyOfRange(this.f17622d, i11, i12);
            }
        }
        if (i4 > 0) {
            throw new r1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i4 == 0) {
            return n1.f17471a;
        }
        throw new r1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final int w0() {
        int i4;
        int i10 = this.f17625g;
        int i11 = this.f17623e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f17622d;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f17625g = i12;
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
                this.f17625g = i13;
                return i4;
            }
        }
        return (int) s0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void y(int i4) throws r1 {
        if (this.f17626h != i4) {
            throw new r1("Protocol message end-group tag did not match expected tag.");
        }
    }
}
