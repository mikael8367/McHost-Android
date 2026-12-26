package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.uo1;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends uo1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16529i;
    public int j = Integer.MAX_VALUE;

    public j1(byte[] bArr, int i4, int i10) {
        this.f16524d = bArr;
        int i11 = i10 + i4;
        this.f16525e = i11;
        this.f16526f = i11;
        this.f16527g = i4;
        this.f16528h = i4;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void A(int i4) throws z1 {
        if (this.f16529i != i4) {
            throw new z1("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int D() {
        return x0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void E(int i4) {
        this.j = i4;
        int i10 = this.f16525e;
        if (i4 <= i10) {
            this.f16526f = i4;
        } else {
            this.f16526f = i10;
        }
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int G() {
        return t0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int H() {
        return x0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int J() {
        return t0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int L() {
        int iY0 = y0();
        return (-(iY0 & 1)) ^ (iY0 >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int M() throws z1 {
        if (o0()) {
            this.f16529i = 0;
            return 0;
        }
        int iY0 = y0();
        this.f16529i = iY0;
        if ((iY0 >>> 3) != 0) {
            return iY0;
        }
        throw z1.b();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int O() {
        return y0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long P() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long R() {
        return v0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long U() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long Y() {
        return uo1.u(v0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long b0() {
        return v0();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    @Override // com.google.android.gms.internal.ads.uo1
    public final i1 d0() throws z1 {
        byte[] bArrCopyOfRange;
        int iY0 = y0();
        byte[] bArr = this.f16524d;
        if (iY0 > 0) {
            int i4 = this.f16526f;
            int i10 = this.f16527g;
            if (iY0 <= i4 - i10) {
                i1 i1VarJ = f1.j(bArr, i10, iY0);
                this.f16527g += iY0;
                return i1VarJ;
            }
        }
        if (iY0 == 0) {
            return f1.f16410b;
        }
        if (iY0 > 0) {
            int i11 = this.f16526f;
            int i12 = this.f16527g;
            if (iY0 <= i11 - i12) {
                int i13 = iY0 + i12;
                this.f16527g = i13;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i12, i13);
            } else {
                if (iY0 <= 0) {
                    throw z1.g();
                }
                if (iY0 == 0) {
                    throw z1.e();
                }
                bArrCopyOfRange = w1.f16916a;
            }
        } else {
            if (iY0 <= 0) {
                throw z1.g();
            }
            if (iY0 == 0) {
                throw z1.e();
            }
            bArrCopyOfRange = w1.f16916a;
        }
        i1 i1Var = f1.f16410b;
        return bArrCopyOfRange.length == 0 ? f1.f16410b : new i1(bArrCopyOfRange);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String g0() throws z1 {
        int iY0 = y0();
        if (iY0 > 0) {
            int i4 = this.f16526f;
            int i10 = this.f16527g;
            if (iY0 <= i4 - i10) {
                String str = new String(this.f16524d, i10, iY0, StandardCharsets.UTF_8);
                this.f16527g += iY0;
                return str;
            }
        }
        if (iY0 == 0) {
            return "";
        }
        if (iY0 < 0) {
            throw z1.e();
        }
        throw z1.g();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String j0() throws z1 {
        int iY0 = y0();
        if (iY0 > 0) {
            int i4 = this.f16526f;
            int i10 = this.f16527g;
            if (iY0 <= i4 - i10) {
                String strX = b8.x(this.f16524d, i10, iY0);
                this.f16527g += iY0;
                return strX;
            }
        }
        if (iY0 == 0) {
            return "";
        }
        if (iY0 <= 0) {
            throw z1.e();
        }
        throw z1.g();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean o0() {
        return this.f16527g == this.f16526f;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean q0() {
        return v0() != 0;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final double s() {
        return Double.longBitsToDouble(u0());
    }

    public final int s0() {
        int i4;
        int i10 = this.f16527g;
        int i11 = this.f16526f;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f16524d;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f16527g = i12;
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
                this.f16527g = i13;
                return i4;
            }
        }
        return (int) w0();
    }

    public final int t0() throws z1 {
        int i4 = this.f16527g;
        if (this.f16526f - i4 < 4) {
            throw z1.g();
        }
        this.f16527g = i4 + 4;
        byte[] bArr = this.f16524d;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    public final long u0() throws z1 {
        int i4 = this.f16527g;
        if (this.f16526f - i4 < 8) {
            throw z1.g();
        }
        this.f16527g = i4 + 8;
        byte[] bArr = this.f16524d;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    public final long v0() {
        long j;
        long j10;
        long j11;
        long j12;
        int i4 = this.f16527g;
        int i10 = this.f16526f;
        if (i10 != i4) {
            int i11 = i4 + 1;
            byte[] bArr = this.f16524d;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                this.f16527g = i11;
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
                        i12 = i14;
                    } else {
                        int i16 = i4 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            j12 = (-2080896) ^ i17;
                        } else {
                            long j13 = i17;
                            i12 = i4 + 5;
                            long j14 = j13 ^ (((long) bArr[i16]) << 28);
                            if (j14 >= 0) {
                                j10 = 266354560;
                            } else {
                                i16 = i4 + 6;
                                long j15 = j14 ^ (((long) bArr[i12]) << 35);
                                if (j15 < 0) {
                                    j11 = -34093383808L;
                                } else {
                                    i12 = i4 + 7;
                                    j14 = j15 ^ (((long) bArr[i16]) << 42);
                                    if (j14 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i16 = i4 + 8;
                                        j15 = j14 ^ (((long) bArr[i12]) << 49);
                                        if (j15 < 0) {
                                            j11 = -558586000294016L;
                                        } else {
                                            i12 = i4 + 9;
                                            j14 = j15 ^ (((long) bArr[i16]) << 56);
                                            if (j14 >= 0) {
                                                j10 = 71499008037633920L;
                                            } else {
                                                int i18 = i4 + 10;
                                                long j16 = (((long) bArr[i12]) << 63) ^ j14;
                                                if (j16 >= 0) {
                                                    j = j16 ^ (-9151873028817141888L);
                                                    i12 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                                j12 = j11 ^ j15;
                            }
                            j = j10 ^ j14;
                        }
                        i12 = i16;
                        j = j12;
                    }
                }
                this.f16527g = i12;
                return j;
            }
        }
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final float w() {
        return Float.intBitsToFloat(t0());
    }

    public final long w0() throws z1 {
        long j = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            int i10 = this.f16527g;
            if (i10 == this.f16526f) {
                throw z1.g();
            }
            this.f16527g = i10 + 1;
            byte b10 = this.f16524d[i10];
            j |= ((long) (b10 & 127)) << i4;
            if ((b10 & 128) == 0) {
                return j;
            }
        }
        throw z1.d();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int x(int i4) throws z1 {
        if (i4 < 0) {
            throw z1.e();
        }
        int i10 = this.f16527g;
        int i11 = i10 + i4;
        if (i11 < 0) {
            i11 = Integer.MAX_VALUE;
            if (i4 > Integer.MAX_VALUE - (i10 - this.f16528h)) {
                throw new z1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
        }
        int i12 = this.j;
        if (i11 > i12) {
            throw z1.g();
        }
        this.j = i11;
        int i13 = this.f16525e;
        if (i11 <= i13) {
            this.f16526f = i11;
            return i12;
        }
        this.f16526f = i13;
        return i12;
    }

    public final int x0() {
        return s0();
    }

    public final int y0() {
        return s0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int z() {
        return this.f16527g - this.f16528h;
    }
}
