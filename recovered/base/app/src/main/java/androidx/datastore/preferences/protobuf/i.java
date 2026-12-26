package androidx.datastore.preferences.protobuf;

import com.google.protobuf.CodedOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FileInputStream f1309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f1310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1315i;
    public int j = Integer.MAX_VALUE;

    public i(FileInputStream fileInputStream) {
        Charset charset = y.f1407a;
        this.f1309c = fileInputStream;
        this.f1310d = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
        this.f1311e = 0;
        this.f1313g = 0;
        this.f1315i = 0;
    }

    public final byte[] A(int i4) throws IOException {
        byte[] bArrB = B(i4);
        if (bArrB != null) {
            return bArrB;
        }
        int i10 = this.f1313g;
        int i11 = this.f1311e;
        int length = i11 - i10;
        this.f1315i += i11;
        this.f1313g = 0;
        this.f1311e = 0;
        ArrayList arrayListC = C(i4 - length);
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f1310d, i10, bArr, 0, length);
        int size = arrayListC.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayListC.get(i12);
            i12++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] B(int i4) throws IOException {
        if (i4 == 0) {
            return y.f1408b;
        }
        if (i4 < 0) {
            throw a0.d();
        }
        int i10 = this.f1315i;
        int i11 = this.f1313g;
        int i12 = i10 + i11 + i4;
        if (i12 - Integer.MAX_VALUE > 0) {
            throw new a0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i13 = this.j;
        if (i12 > i13) {
            K((i13 - i10) - i11);
            throw a0.e();
        }
        int i14 = this.f1311e - i11;
        int i15 = i4 - i14;
        FileInputStream fileInputStream = this.f1309c;
        if (i15 >= 4096) {
            try {
                if (i15 > fileInputStream.available()) {
                    return null;
                }
            } catch (a0 e10) {
                e10.f1256a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f1310d, this.f1313g, bArr, 0, i14);
        this.f1315i += this.f1311e;
        this.f1313g = 0;
        this.f1311e = 0;
        while (i14 < i4) {
            try {
                int i16 = fileInputStream.read(bArr, i14, i4 - i14);
                if (i16 == -1) {
                    throw a0.e();
                }
                this.f1315i += i16;
                i14 += i16;
            } catch (a0 e11) {
                e11.f1256a = true;
                throw e11;
            }
        }
        return bArr;
    }

    public final ArrayList C(int i4) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i4 > 0) {
            int iMin = Math.min(i4, CodedOutputStream.DEFAULT_BUFFER_SIZE);
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                int i11 = this.f1309c.read(bArr, i10, iMin - i10);
                if (i11 == -1) {
                    throw a0.e();
                }
                this.f1315i += i11;
                i10 += i11;
            }
            i4 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int D() throws a0 {
        int i4 = this.f1313g;
        if (this.f1311e - i4 < 4) {
            J(4);
            i4 = this.f1313g;
        }
        this.f1313g = i4 + 4;
        byte[] bArr = this.f1310d;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    public final long E() throws a0 {
        int i4 = this.f1313g;
        if (this.f1311e - i4 < 8) {
            J(8);
            i4 = this.f1313g;
        }
        this.f1313g = i4 + 8;
        byte[] bArr = this.f1310d;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    public final int F() {
        int i4;
        int i10 = this.f1313g;
        int i11 = this.f1311e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f1310d;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f1313g = i12;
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
                this.f1313g = i13;
                return i4;
            }
        }
        return (int) H();
    }

    public final long G() {
        long j;
        long j10;
        long j11;
        long j12;
        int i4 = this.f1313g;
        int i10 = this.f1311e;
        if (i10 != i4) {
            int i11 = i4 + 1;
            byte[] bArr = this.f1310d;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                this.f1313g = i11;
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
                this.f1313g = i12;
                return j;
            }
        }
        return H();
    }

    public final long H() throws a0 {
        long j = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            if (this.f1313g == this.f1311e) {
                J(1);
            }
            int i10 = this.f1313g;
            this.f1313g = i10 + 1;
            byte b10 = this.f1310d[i10];
            j |= ((long) (b10 & 127)) << i4;
            if ((b10 & 128) == 0) {
                return j;
            }
        }
        throw a0.c();
    }

    public final void I() {
        int i4 = this.f1311e + this.f1312f;
        this.f1311e = i4;
        int i10 = this.f1315i + i4;
        int i11 = this.j;
        if (i10 <= i11) {
            this.f1312f = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f1312f = i12;
        this.f1311e = i4 - i12;
    }

    public final void J(int i4) throws a0 {
        if (L(i4)) {
            return;
        }
        if (i4 <= (Integer.MAX_VALUE - this.f1315i) - this.f1313g) {
            throw a0.e();
        }
        throw new a0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void K(int i4) throws a0 {
        int i10 = this.f1311e;
        int i11 = this.f1313g;
        int i12 = i10 - i11;
        if (i4 <= i12 && i4 >= 0) {
            this.f1313g = i11 + i4;
            return;
        }
        FileInputStream fileInputStream = this.f1309c;
        if (i4 < 0) {
            throw a0.d();
        }
        int i13 = this.f1315i;
        int i14 = i13 + i11;
        int i15 = i14 + i4;
        int i16 = this.j;
        if (i15 > i16) {
            K((i16 - i13) - i11);
            throw a0.e();
        }
        this.f1315i = i14;
        this.f1311e = 0;
        this.f1313g = 0;
        while (i12 < i4) {
            long j = i4 - i12;
            try {
                try {
                    long jSkip = fileInputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i12 += (int) jSkip;
                    }
                } catch (a0 e10) {
                    e10.f1256a = true;
                    throw e10;
                }
            } catch (Throwable th2) {
                this.f1315i += i12;
                I();
                throw th2;
            }
        }
        this.f1315i += i12;
        I();
        if (i12 >= i4) {
            return;
        }
        int i17 = this.f1311e;
        int i18 = i17 - this.f1313g;
        this.f1313g = i17;
        J(1);
        while (true) {
            int i19 = i4 - i18;
            int i20 = this.f1311e;
            if (i19 <= i20) {
                this.f1313g = i19;
                return;
            } else {
                i18 += i20;
                this.f1313g = i20;
                J(1);
            }
        }
    }

    public final boolean L(int i4) throws IOException {
        FileInputStream fileInputStream = this.f1309c;
        int i10 = this.f1313g;
        int i11 = i10 + i4;
        int i12 = this.f1311e;
        if (i11 <= i12) {
            throw new IllegalStateException(s.f0.n("refillBuffer() called when ", i4, " bytes were already available in buffer"));
        }
        int i13 = this.f1315i;
        if (i4 <= (Integer.MAX_VALUE - i13) - i10 && i13 + i10 + i4 <= this.j) {
            byte[] bArr = this.f1310d;
            if (i10 > 0) {
                if (i12 > i10) {
                    System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
                }
                this.f1315i += i10;
                this.f1311e -= i10;
                this.f1313g = 0;
            }
            int i14 = this.f1311e;
            try {
                int i15 = fileInputStream.read(bArr, i14, Math.min(bArr.length - i14, (Integer.MAX_VALUE - this.f1315i) - i14));
                if (i15 == 0 || i15 < -1 || i15 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i15 + "\nThe InputStream implementation is buggy.");
                }
                if (i15 > 0) {
                    this.f1311e += i15;
                    I();
                    if (this.f1311e >= i4) {
                        return true;
                    }
                    return L(i4);
                }
            } catch (a0 e10) {
                e10.f1256a = true;
                throw e10;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final void a(int i4) throws a0 {
        if (this.f1314h != i4) {
            throw new a0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int b() {
        return this.f1315i + this.f1313g;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean c() {
        return this.f1313g == this.f1311e && !L(1);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final void d(int i4) {
        this.j = i4;
        I();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int e(int i4) throws a0 {
        if (i4 < 0) {
            throw a0.d();
        }
        int i10 = this.f1315i + this.f1313g + i4;
        if (i10 < 0) {
            throw new a0("Failed to parse the message.");
        }
        int i11 = this.j;
        if (i10 > i11) {
            throw a0.e();
        }
        this.j = i10;
        I();
        return i11;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean f() {
        return G() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final g g() throws IOException {
        int iF = F();
        int i4 = this.f1311e;
        int i10 = this.f1313g;
        int i11 = i4 - i10;
        byte[] bArr = this.f1310d;
        if (iF <= i11 && iF > 0) {
            g gVarD = g.d(bArr, i10, iF);
            this.f1313g += iF;
            return gVarD;
        }
        if (iF == 0) {
            return g.f1292c;
        }
        if (iF < 0) {
            throw a0.d();
        }
        byte[] bArrB = B(iF);
        if (bArrB != null) {
            return g.d(bArrB, 0, bArrB.length);
        }
        int i12 = this.f1313g;
        int i13 = this.f1311e;
        int length = i13 - i12;
        this.f1315i += i13;
        this.f1313g = 0;
        this.f1311e = 0;
        ArrayList arrayListC = C(iF - length);
        byte[] bArr2 = new byte[iF];
        System.arraycopy(bArr, i12, bArr2, 0, length);
        int size = arrayListC.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj = arrayListC.get(i14);
            i14++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        g gVar = g.f1292c;
        return new g(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final double h() {
        return Double.longBitsToDouble(E());
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int i() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int j() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long k() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final float l() {
        return Float.intBitsToFloat(D());
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int m() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long n() {
        return G();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int o() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long p() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int q() {
        int iF = F();
        return (-(iF & 1)) ^ (iF >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long r() {
        long jG = G();
        return (-(jG & 1)) ^ (jG >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final String s() throws a0 {
        int iF = F();
        byte[] bArr = this.f1310d;
        if (iF > 0) {
            int i4 = this.f1311e;
            int i10 = this.f1313g;
            if (iF <= i4 - i10) {
                String str = new String(bArr, i10, iF, y.f1407a);
                this.f1313g += iF;
                return str;
            }
        }
        if (iF == 0) {
            return "";
        }
        if (iF < 0) {
            throw a0.d();
        }
        if (iF > this.f1311e) {
            return new String(A(iF), y.f1407a);
        }
        J(iF);
        String str2 = new String(bArr, this.f1313g, iF, y.f1407a);
        this.f1313g += iF;
        return str2;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final String t() throws IOException {
        int iF = F();
        int i4 = this.f1313g;
        int i10 = this.f1311e;
        int i11 = i10 - i4;
        byte[] bArrA = this.f1310d;
        if (iF <= i11 && iF > 0) {
            this.f1313g = i4 + iF;
        } else {
            if (iF == 0) {
                return "";
            }
            if (iF < 0) {
                throw a0.d();
            }
            i4 = 0;
            if (iF <= i10) {
                J(iF);
                this.f1313g = iF;
            } else {
                bArrA = A(iF);
            }
        }
        return n1.f1349a.c(bArrA, i4, iF);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int u() throws a0 {
        if (c()) {
            this.f1314h = 0;
            return 0;
        }
        int iF = F();
        this.f1314h = iF;
        if ((iF >>> 3) != 0) {
            return iF;
        }
        throw new a0("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int v() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long w() {
        return G();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean x(int i4) throws a0 {
        int i10 = i4 & 7;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                K(8);
                return true;
            }
            if (i10 == 2) {
                K(F());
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
            K(4);
            return true;
        }
        int i12 = this.f1311e - this.f1313g;
        byte[] bArr = this.f1310d;
        if (i12 >= 10) {
            while (i11 < 10) {
                int i13 = this.f1313g;
                this.f1313g = i13 + 1;
                if (bArr[i13] < 0) {
                    i11++;
                }
            }
            throw a0.c();
        }
        while (i11 < 10) {
            if (this.f1313g == this.f1311e) {
                J(1);
            }
            int i14 = this.f1313g;
            this.f1313g = i14 + 1;
            if (bArr[i14] < 0) {
                i11++;
            }
        }
        throw a0.c();
        return true;
    }
}
