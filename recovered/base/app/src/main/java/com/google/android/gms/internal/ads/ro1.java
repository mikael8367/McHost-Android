package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ro1 extends uo1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f12472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12477i;
    public int j = Integer.MAX_VALUE;

    public /* synthetic */ ro1(byte[] bArr, int i4, int i10) {
        this.f12472d = bArr;
        int i11 = i10 + i4;
        this.f12473e = i11;
        this.f12474f = i11;
        this.f12475g = i4;
        this.f12476h = i4;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean B(int i4) throws qp1 {
        int i10 = i4 & 7;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                t0(8);
                return true;
            }
            if (i10 == 2) {
                t0(u0());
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
            t0(4);
            return true;
        }
        int i12 = this.f12474f - this.f12475g;
        byte[] bArr = this.f12472d;
        if (i12 >= 10) {
            while (i11 < 10) {
                int i13 = this.f12475g;
                this.f12475g = i13 + 1;
                if (bArr[i13] < 0) {
                    i11++;
                }
            }
            throw new qp1("CodedInputStream encountered a malformed varint.");
        }
        while (i11 < 10) {
            int i14 = this.f12475g;
            if (i14 == this.f12474f) {
                throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f12475g = i14 + 1;
            if (bArr[i14] < 0) {
                i11++;
            }
        }
        throw new qp1("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final double C() {
        return Double.longBitsToDouble(s0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final float F() {
        return Float.intBitsToFloat(w0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long I() {
        return v0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long K() {
        return v0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int L() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long N() {
        return s0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int O() {
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean Q() {
        return v0() != 0;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String S() throws qp1 {
        int iU0 = u0();
        if (iU0 > 0) {
            int i4 = this.f12474f;
            int i10 = this.f12475g;
            if (iU0 <= i4 - i10) {
                String str = new String(this.f12472d, i10, iU0, StandardCharsets.UTF_8);
                this.f12475g += iU0;
                return str;
            }
        }
        if (iU0 == 0) {
            return "";
        }
        if (iU0 < 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String T() throws qp1 {
        int iU0 = u0();
        if (iU0 > 0) {
            int i4 = this.f12474f;
            int i10 = this.f12475g;
            if (iU0 <= i4 - i10) {
                String strD = wq1.d(this.f12472d, i10, iU0);
                this.f12475g += iU0;
                return strD;
            }
        }
        if (iU0 == 0) {
            return "";
        }
        if (iU0 <= 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final oo1 V() throws qp1 {
        int iU0 = u0();
        byte[] bArr = this.f12472d;
        if (iU0 > 0) {
            int i4 = this.f12474f;
            int i10 = this.f12475g;
            if (iU0 <= i4 - i10) {
                oo1 oo1VarU = qo1.u(bArr, i10, iU0);
                this.f12475g += iU0;
                return oo1VarU;
            }
        }
        if (iU0 == 0) {
            return qo1.f12119b;
        }
        if (iU0 > 0) {
            int i11 = this.f12474f;
            int i12 = this.f12475g;
            if (iU0 <= i11 - i12) {
                int i13 = iU0 + i12;
                this.f12475g = i13;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i12, i13);
                oo1 oo1Var = qo1.f12119b;
                return bArrCopyOfRange.length == 0 ? qo1.f12119b : new oo1(bArrCopyOfRange);
            }
        }
        if (iU0 <= 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int X() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int a(int i4) throws qp1 {
        if (i4 < 0) {
            throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i10 = this.f12475g;
        int i11 = i10 + i4;
        if (i11 < 0) {
            i11 = Integer.MAX_VALUE;
            if (i4 > Integer.MAX_VALUE - (i10 - this.f12476h)) {
                throw new qp1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
        }
        int i12 = this.j;
        if (i11 > i12) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.j = i11;
        int i13 = this.f12473e;
        if (i11 > i13) {
            i11 = i13;
        }
        this.f12474f = i11;
        return i12;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int a0() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void b(int i4) {
        this.j = i4;
        int i10 = this.f12473e;
        if (i4 > i10) {
            i4 = i10;
        }
        this.f12474f = i4;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int c() {
        int i4 = this.j;
        if (i4 == Integer.MAX_VALUE) {
            return -1;
        }
        return i4 - this.f12475g;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int c0() {
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean f() {
        return this.f12475g == this.f12474f;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long f0() {
        return s0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int g() {
        return this.f12475g - this.f12476h;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int h0() throws qp1 {
        int iU0 = u0();
        return (-(iU0 & 1)) ^ (iU0 >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long l0() throws qp1 {
        long jV0 = v0();
        return (-(jV0 & 1)) ^ (jV0 >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int n0() {
        return u0();
    }

    public final long s0() throws qp1 {
        int i4 = this.f12475g;
        if (this.f12474f - i4 < 8) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f12475g = i4 + 8;
        byte[] bArr = this.f12472d;
        long j = bArr[i4];
        long j10 = (((long) bArr[i4 + 1]) & 255) << 8;
        long j11 = bArr[i4 + 2];
        long j12 = bArr[i4 + 3];
        return ((((long) bArr[i4 + 6]) & 255) << 48) | (j & 255) | j10 | ((j11 & 255) << 16) | ((j12 & 255) << 24) | ((bArr[i4 + 4] & 255) << 32) | ((bArr[i4 + 5] & 255) << 40) | ((((long) bArr[i4 + 7]) & 255) << 56);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int t() throws qp1 {
        if (f()) {
            this.f12477i = 0;
            return 0;
        }
        int iU0 = u0();
        this.f12477i = iU0;
        if ((iU0 >>> 3) != 0) {
            return iU0;
        }
        throw new qp1("Protocol message contained an invalid tag (zero).");
    }

    public final void t0(int i4) throws qp1 {
        if (i4 >= 0) {
            int i10 = this.f12474f;
            int i11 = this.f12475g;
            if (i4 <= i10 - i11) {
                this.f12475g = i11 + i4;
                return;
            }
        }
        if (i4 >= 0) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new qp1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[PHI: r4
      0x0071: PHI (r4v5 int) = (r4v4 int), (r4v9 int), (r4v11 int) binds: [B:17:0x0044, B:21:0x0050, B:25:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    public final int u0() throws qp1 {
        try {
            int i4 = this.f12475g;
            byte[] bArr = this.f12472d;
            int i10 = i4 + 1;
            int i11 = bArr[i4];
            if (i11 < 0) {
                int i12 = i4 + 2;
                int i13 = (bArr[i10] << 7) ^ i11;
                if (i13 < 0) {
                    i11 = (i13 == true ? 1 : 0) ^ (-128);
                } else {
                    int i14 = i4 + 3;
                    int i15 = (i13 == true ? 1 : 0) ^ (bArr[i12] << 14);
                    if (i15 >= 0) {
                        int i16 = i15 ^ 16256;
                        i10 = i14;
                        i11 = i16;
                    } else {
                        i12 = i4 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            i11 = i17 ^ (-2080896);
                        } else {
                            int i18 = i4 + 5;
                            int i19 = bArr[i12];
                            int i20 = (i17 ^ (i19 << 28)) ^ 266354560;
                            if (i19 < 0) {
                                i12 = i4 + 6;
                                if (bArr[i18] < 0) {
                                    i18 = i4 + 7;
                                    if (bArr[i12] < 0) {
                                        i12 = i4 + 8;
                                        if (bArr[i18] < 0) {
                                            i18 = i4 + 9;
                                            if (bArr[i12] < 0) {
                                                int i21 = i4 + 10;
                                                if (bArr[i18] < 0) {
                                                    throw new qp1("CodedInputStream encountered a malformed varint.");
                                                }
                                                i11 = i20;
                                                i10 = i21;
                                            } else {
                                                int i22 = i18;
                                                i11 = i20;
                                                i10 = i22;
                                            }
                                        }
                                    } else {
                                        int i23 = i18;
                                        i11 = i20;
                                        i10 = i23;
                                    }
                                }
                                i11 = i20;
                            } else {
                                int i24 = i18;
                                i11 = i20;
                                i10 = i24;
                            }
                        }
                    }
                }
                i10 = i12;
            }
            this.f12475g = i10;
            if (i10 <= this.f12474f) {
                return i11;
            }
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (qp1 e10) {
            if (this.f12475g > this.f12474f) {
                throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw e10;
        } catch (IndexOutOfBoundsException unused) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final long v0() throws qp1 {
        long j;
        long j10;
        long j11;
        int i4 = this.f12475g;
        int i10 = this.f12474f;
        byte[] bArr = this.f12472d;
        long j12 = 0;
        if (i10 != i4) {
            int i11 = i4 + 1;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                this.f12475g = i11;
                return b10;
            }
            if (i10 - i11 >= 9) {
                int i12 = i4 + 2;
                int i13 = (bArr[i11] << 7) ^ b10;
                if (i13 < 0) {
                    j11 = i13 ^ (-128);
                } else {
                    int i14 = i4 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        j11 = i15 ^ 16256;
                    } else {
                        int i16 = i4 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            j11 = (-2080896) ^ i17;
                            i12 = i16;
                        } else {
                            i14 = i4 + 5;
                            long j13 = (((long) bArr[i16]) << 28) ^ ((long) i17);
                            if (j13 >= 0) {
                                j11 = j13 ^ 266354560;
                            } else {
                                i12 = i4 + 6;
                                long j14 = (((long) bArr[i14]) << 35) ^ j13;
                                if (j14 < 0) {
                                    j = -34093383808L;
                                } else {
                                    int i18 = i4 + 7;
                                    long j15 = j14 ^ (((long) bArr[i12]) << 42);
                                    if (j15 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i12 = i4 + 8;
                                        j14 = j15 ^ (((long) bArr[i18]) << 49);
                                        if (j14 < 0) {
                                            j = -558586000294016L;
                                        } else {
                                            i18 = i4 + 9;
                                            j15 = j14 ^ (((long) bArr[i12]) << 56);
                                            if (j15 >= 0) {
                                                j10 = 71499008037633920L;
                                            } else {
                                                i12 = i4 + 10;
                                                j14 = j15 ^ (((long) bArr[i18]) << 63);
                                                if (j14 >= 0) {
                                                    j = -9151873028817141888L;
                                                }
                                            }
                                        }
                                    }
                                    j11 = j15 ^ j10;
                                    i12 = i18;
                                }
                                j11 = j ^ j14;
                            }
                        }
                    }
                    i12 = i14;
                }
                this.f12475g = i12;
                return j11;
            }
        }
        for (int i19 = 0; i19 < 64; i19 += 7) {
            int i20 = this.f12475g;
            if (i20 == this.f12474f) {
                throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f12475g = i20 + 1;
            byte b11 = bArr[i20];
            j12 |= ((long) (b11 & 127)) << i19;
            if ((b11 & 128) == 0) {
                return j12;
            }
        }
        throw new qp1("CodedInputStream encountered a malformed varint.");
    }

    public final int w0() throws qp1 {
        int i4 = this.f12475g;
        if (this.f12474f - i4 < 4) {
            throw new qp1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f12475g = i4 + 4;
        byte[] bArr = this.f12472d;
        int i10 = bArr[i4] & 255;
        int i11 = bArr[i4 + 1] & 255;
        int i12 = bArr[i4 + 2] & 255;
        return ((bArr[i4 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void y(int i4) throws qp1 {
        if (this.f12477i != i4) {
            throw new qp1("Protocol message end-group tag did not match expected tag.");
        }
    }
}
