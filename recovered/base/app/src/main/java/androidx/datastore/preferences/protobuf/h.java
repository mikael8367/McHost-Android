package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f1298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1304i = Integer.MAX_VALUE;

    public h(byte[] bArr, int i4, int i10, boolean z2) {
        this.f1298c = bArr;
        this.f1299d = i10 + i4;
        this.f1301f = i4;
        this.f1302g = i4;
    }

    public final int A() throws a0 {
        int i4 = this.f1301f;
        if (this.f1299d - i4 < 4) {
            throw a0.e();
        }
        this.f1301f = i4 + 4;
        byte[] bArr = this.f1298c;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    public final long B() throws a0 {
        int i4 = this.f1301f;
        if (this.f1299d - i4 < 8) {
            throw a0.e();
        }
        this.f1301f = i4 + 8;
        byte[] bArr = this.f1298c;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    public final int C() {
        int i4;
        int i10 = this.f1301f;
        int i11 = this.f1299d;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f1298c;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f1301f = i12;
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
                this.f1301f = i13;
                return i4;
            }
        }
        return (int) E();
    }

    public final long D() {
        long j;
        long j10;
        long j11;
        long j12;
        int i4 = this.f1301f;
        int i10 = this.f1299d;
        if (i10 != i4) {
            int i11 = i4 + 1;
            byte[] bArr = this.f1298c;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                this.f1301f = i11;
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
                                j11 = 266354560;
                            } else {
                                i16 = i4 + 6;
                                long j15 = j14 ^ (((long) bArr[i12]) << 35);
                                if (j15 < 0) {
                                    j10 = -34093383808L;
                                } else {
                                    i12 = i4 + 7;
                                    j14 = j15 ^ (((long) bArr[i16]) << 42);
                                    if (j14 >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        i16 = i4 + 8;
                                        j15 = j14 ^ (((long) bArr[i12]) << 49);
                                        if (j15 < 0) {
                                            j10 = -558586000294016L;
                                        } else {
                                            i12 = i4 + 9;
                                            long j16 = (j15 ^ (((long) bArr[i16]) << 56)) ^ 71499008037633920L;
                                            if (j16 < 0) {
                                                int i18 = i4 + 10;
                                                if (bArr[i12] >= 0) {
                                                    i12 = i18;
                                                }
                                            }
                                            j = j16;
                                        }
                                    }
                                }
                                j12 = j10 ^ j15;
                            }
                            j = j11 ^ j14;
                        }
                        i12 = i16;
                        j = j12;
                    }
                }
                this.f1301f = i12;
                return j;
            }
        }
        return E();
    }

    public final long E() throws a0 {
        long j = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            int i10 = this.f1301f;
            if (i10 == this.f1299d) {
                throw a0.e();
            }
            this.f1301f = i10 + 1;
            byte b10 = this.f1298c[i10];
            j |= ((long) (b10 & 127)) << i4;
            if ((b10 & 128) == 0) {
                return j;
            }
        }
        throw a0.c();
    }

    public final void F() {
        int i4 = this.f1299d + this.f1300e;
        this.f1299d = i4;
        int i10 = i4 - this.f1302g;
        int i11 = this.f1304i;
        if (i10 <= i11) {
            this.f1300e = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f1300e = i12;
        this.f1299d = i4 - i12;
    }

    public final void G(int i4) throws a0 {
        if (i4 >= 0) {
            int i10 = this.f1299d;
            int i11 = this.f1301f;
            if (i4 <= i10 - i11) {
                this.f1301f = i11 + i4;
                return;
            }
        }
        if (i4 >= 0) {
            throw a0.e();
        }
        throw a0.d();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final void a(int i4) throws a0 {
        if (this.f1303h != i4) {
            throw new a0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int b() {
        return this.f1301f - this.f1302g;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean c() {
        return this.f1301f == this.f1299d;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final void d(int i4) {
        this.f1304i = i4;
        F();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int e(int i4) throws a0 {
        if (i4 < 0) {
            throw a0.d();
        }
        int iB = b() + i4;
        if (iB < 0) {
            throw new a0("Failed to parse the message.");
        }
        int i10 = this.f1304i;
        if (iB > i10) {
            throw a0.e();
        }
        this.f1304i = iB;
        F();
        return i10;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean f() {
        return D() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // androidx.datastore.preferences.protobuf.j
    public final g g() throws a0 {
        byte[] bArrCopyOfRange;
        int iC = C();
        byte[] bArr = this.f1298c;
        if (iC > 0) {
            int i4 = this.f1299d;
            int i10 = this.f1301f;
            if (iC <= i4 - i10) {
                g gVarD = g.d(bArr, i10, iC);
                this.f1301f += iC;
                return gVarD;
            }
        }
        if (iC == 0) {
            return g.f1292c;
        }
        if (iC > 0) {
            int i11 = this.f1299d;
            int i12 = this.f1301f;
            if (iC <= i11 - i12) {
                int i13 = iC + i12;
                this.f1301f = i13;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i12, i13);
            } else {
                if (iC <= 0) {
                    throw a0.e();
                }
                if (iC == 0) {
                    throw a0.d();
                }
                bArrCopyOfRange = y.f1408b;
            }
        } else {
            if (iC <= 0) {
                throw a0.e();
            }
            if (iC == 0) {
                throw a0.d();
            }
            bArrCopyOfRange = y.f1408b;
        }
        g gVar = g.f1292c;
        return new g(bArrCopyOfRange);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final double h() {
        return Double.longBitsToDouble(B());
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int i() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int j() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long k() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final float l() {
        return Float.intBitsToFloat(A());
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int m() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long n() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int o() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long p() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int q() {
        int iC = C();
        return (-(iC & 1)) ^ (iC >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long r() {
        long jD = D();
        return (-(jD & 1)) ^ (jD >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final String s() throws a0 {
        int iC = C();
        if (iC > 0) {
            int i4 = this.f1299d;
            int i10 = this.f1301f;
            if (iC <= i4 - i10) {
                String str = new String(this.f1298c, i10, iC, y.f1407a);
                this.f1301f += iC;
                return str;
            }
        }
        if (iC == 0) {
            return "";
        }
        if (iC < 0) {
            throw a0.d();
        }
        throw a0.e();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final String t() throws a0 {
        int iC = C();
        if (iC > 0) {
            int i4 = this.f1299d;
            int i10 = this.f1301f;
            if (iC <= i4 - i10) {
                String strC = n1.f1349a.c(this.f1298c, i10, iC);
                this.f1301f += iC;
                return strC;
            }
        }
        if (iC == 0) {
            return "";
        }
        if (iC <= 0) {
            throw a0.d();
        }
        throw a0.e();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int u() throws a0 {
        if (c()) {
            this.f1303h = 0;
            return 0;
        }
        int iC = C();
        this.f1303h = iC;
        if ((iC >>> 3) != 0) {
            return iC;
        }
        throw new a0("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int v() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long w() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean x(int i4) throws a0 {
        int i10 = i4 & 7;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                G(8);
                return true;
            }
            if (i10 == 2) {
                G(C());
                return true;
            }
            if (i10 == 3) {
                y();
                a(((i4 >>> 3) << 3) | 4);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw a0.b();
            }
            G(4);
            return true;
        }
        int i12 = this.f1299d - this.f1301f;
        byte[] bArr = this.f1298c;
        if (i12 >= 10) {
            while (i11 < 10) {
                int i13 = this.f1301f;
                this.f1301f = i13 + 1;
                if (bArr[i13] < 0) {
                    i11++;
                }
            }
            throw a0.c();
        }
        while (i11 < 10) {
            int i14 = this.f1301f;
            if (i14 == this.f1299d) {
                throw a0.e();
            }
            this.f1301f = i14 + 1;
            if (bArr[i14] < 0) {
                i11++;
            }
        }
        throw a0.c();
        return true;
    }
}
