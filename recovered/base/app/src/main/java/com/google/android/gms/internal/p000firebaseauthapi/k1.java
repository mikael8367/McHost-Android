package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.uo1;
import com.google.protobuf.CodedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends uo1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ByteArrayInputStream f16560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f16561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16565i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16566k = Integer.MAX_VALUE;

    public k1(ByteArrayInputStream byteArrayInputStream) {
        byte[] bArr = w1.f16916a;
        this.f16560d = byteArrayInputStream;
        this.f16561e = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
        this.f16562f = 0;
        this.f16564h = 0;
        this.j = 0;
    }

    public static boolean s0(int i4, int i10, int i11) {
        return i11 < i4 || i10 > i11 - i4;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void A(int i4) throws z1 {
        if (this.f16565i != i4) {
            throw new z1("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final void A0(int i4) throws z1 {
        ByteArrayInputStream byteArrayInputStream = this.f16560d;
        int i10 = this.f16562f;
        int i11 = this.f16564h;
        if (i4 <= i10 - i11 && i4 >= 0) {
            this.f16564h = i11 + i4;
            return;
        }
        if (i4 < 0) {
            throw z1.e();
        }
        int i12 = this.j + i11;
        if (s0(i12, i4, Integer.MAX_VALUE)) {
            throw new z1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (s0(i12, i4, this.f16566k)) {
            int i13 = this.f16566k;
            if (i13 >= i12) {
                A0(i13 - i12);
            }
            throw z1.g();
        }
        int i14 = this.j;
        int i15 = this.f16564h;
        this.j = i14 + i15;
        int i16 = this.f16562f - i15;
        this.f16562f = 0;
        this.f16564h = 0;
        while (i16 < i4) {
            long j = i4 - i16;
            try {
                try {
                    long jSkip = byteArrayInputStream.skip(j);
                    if (jSkip >= 0 && jSkip <= j) {
                        if (jSkip == 0) {
                            break;
                        } else {
                            i16 += (int) jSkip;
                        }
                    } else {
                        throw new IllegalStateException(String.valueOf(byteArrayInputStream.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                } catch (z1 e10) {
                    e10.f17009a = true;
                    throw e10;
                }
            } catch (Throwable th2) {
                this.j += i16;
                x0();
                throw th2;
            }
        }
        this.j += i16;
        x0();
        if (i16 >= i4) {
            return;
        }
        int i17 = this.f16562f;
        int i18 = i17 - this.f16564h;
        this.f16564h = i17;
        z0(1);
        while (true) {
            int i19 = i4 - i18;
            int i20 = this.f16562f;
            if (i19 <= i20) {
                this.f16564h = i19;
                return;
            } else {
                i18 += i20;
                this.f16564h = i20;
                z0(1);
            }
        }
    }

    public final boolean B0(int i4) throws IOException {
        ByteArrayInputStream byteArrayInputStream = this.f16560d;
        int i10 = this.f16564h;
        if (i10 + i4 <= this.f16562f) {
            throw new IllegalStateException(f0.n("refillBuffer() called when ", i4, " bytes were already available in buffer"));
        }
        int i11 = this.j + i10;
        if (!s0(i11, i4, Integer.MAX_VALUE) && !s0(i11, i4, this.f16566k)) {
            int i12 = this.f16564h;
            byte[] bArr = this.f16561e;
            if (i12 > 0) {
                int i13 = this.f16562f;
                if (i13 > i12) {
                    System.arraycopy(bArr, i12, bArr, 0, i13 - i12);
                }
                this.j += i12;
                this.f16562f -= i12;
                this.f16564h = 0;
            }
            int i14 = this.f16562f;
            try {
                int i15 = byteArrayInputStream.read(bArr, i14, Math.min(bArr.length - i14, (Integer.MAX_VALUE - this.j) - i14));
                if (i15 == 0 || i15 < -1 || i15 > bArr.length) {
                    throw new IllegalStateException(String.valueOf(byteArrayInputStream.getClass()) + "#read(byte[]) returned invalid result: " + i15 + "\nThe InputStream implementation is buggy.");
                }
                if (i15 > 0) {
                    this.f16562f += i15;
                    x0();
                    if (this.f16562f >= i4 || B0(i4)) {
                        return true;
                    }
                }
            } catch (z1 e10) {
                e10.f17009a = true;
                throw e10;
            }
        }
        return false;
    }

    public final byte[] C0(int i4) throws IOException {
        if (i4 == 0) {
            return w1.f16916a;
        }
        if (i4 < 0) {
            throw z1.e();
        }
        int i10 = this.j + this.f16564h;
        if (s0(i10, i4, Integer.MAX_VALUE)) {
            throw new z1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (s0(i10, i4, this.f16566k)) {
            int i11 = this.f16566k;
            if (i11 >= i10) {
                A0(i11 - i10);
            }
            throw z1.g();
        }
        int i12 = this.f16562f - this.f16564h;
        int i13 = i4 - i12;
        ByteArrayInputStream byteArrayInputStream = this.f16560d;
        if (i13 >= 4096) {
            try {
                if (i13 > byteArrayInputStream.available()) {
                    return null;
                }
            } catch (z1 e10) {
                e10.f17009a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f16561e, this.f16564h, bArr, 0, i12);
        this.j += this.f16562f;
        this.f16564h = 0;
        this.f16562f = 0;
        while (i12 < i4) {
            try {
                int i14 = byteArrayInputStream.read(bArr, i12, i4 - i12);
                if (i14 == -1) {
                    throw z1.g();
                }
                this.j += i14;
                i12 += i14;
            } catch (z1 e11) {
                e11.f17009a = true;
                throw e11;
            }
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int D() {
        return u0();
    }

    public final long D0() throws z1 {
        long j = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            if (this.f16564h == this.f16562f) {
                z0(1);
            }
            int i10 = this.f16564h;
            this.f16564h = i10 + 1;
            byte b10 = this.f16561e[i10];
            j |= ((long) (b10 & 127)) << i4;
            if ((b10 & 128) == 0) {
                return j;
            }
        }
        throw z1.d();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final void E(int i4) {
        this.f16566k = i4;
        x0();
    }

    public final int E0() throws z1 {
        int i4 = this.f16564h;
        if (this.f16562f - i4 < 4) {
            z0(4);
            i4 = this.f16564h;
        }
        this.f16564h = i4 + 4;
        byte[] bArr = this.f16561e;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int G() {
        return E0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int H() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int J() {
        return E0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int L() {
        int iU0 = u0();
        return (-(iU0 & 1)) ^ (iU0 >>> 1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int M() throws z1 {
        if (o0()) {
            this.f16565i = 0;
            return 0;
        }
        int iU0 = u0();
        this.f16565i = iU0;
        if ((iU0 >>> 3) != 0) {
            return iU0;
        }
        throw z1.b();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int O() {
        return u0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long P() {
        return v0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long R() {
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long U() {
        return v0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long Y() {
        return uo1.u(w0());
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final long b0() {
        return w0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final i1 d0() throws IOException {
        int iU0 = u0();
        int i4 = this.f16562f;
        int i10 = this.f16564h;
        int i11 = i4 - i10;
        byte[] bArr = this.f16561e;
        if (iU0 <= i11 && iU0 > 0) {
            i1 i1VarJ = f1.j(bArr, i10, iU0);
            this.f16564h += iU0;
            return i1VarJ;
        }
        if (iU0 == 0) {
            return f1.f16410b;
        }
        if (iU0 < 0) {
            throw z1.e();
        }
        byte[] bArrC0 = C0(iU0);
        if (bArrC0 != null) {
            return f1.j(bArrC0, 0, bArrC0.length);
        }
        int i12 = this.f16564h;
        int i13 = this.f16562f;
        int length = i13 - i12;
        this.j += i13;
        this.f16564h = 0;
        this.f16562f = 0;
        ArrayList arrayListY0 = y0(iU0 - length);
        byte[] bArr2 = new byte[iU0];
        System.arraycopy(bArr, i12, bArr2, 0, length);
        int size = arrayListY0.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj = arrayListY0.get(i14);
            i14++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        try {
            i1 i1Var = f1.f16410b;
            return iU0 == 0 ? f1.f16410b : new i1(bArr2);
        } catch (z1 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String g0() throws z1 {
        int iU0 = u0();
        byte[] bArr = this.f16561e;
        if (iU0 > 0) {
            int i4 = this.f16562f;
            int i10 = this.f16564h;
            if (iU0 <= i4 - i10) {
                String str = new String(bArr, i10, iU0, StandardCharsets.UTF_8);
                this.f16564h += iU0;
                return str;
            }
        }
        if (iU0 == 0) {
            return "";
        }
        if (iU0 < 0) {
            throw z1.e();
        }
        if (iU0 > this.f16562f) {
            return new String(t0(iU0), StandardCharsets.UTF_8);
        }
        z0(iU0);
        String str2 = new String(bArr, this.f16564h, iU0, StandardCharsets.UTF_8);
        this.f16564h += iU0;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final String j0() throws IOException {
        int iU0 = u0();
        int i4 = this.f16564h;
        int i10 = this.f16562f;
        int i11 = i10 - i4;
        byte[] bArrT0 = this.f16561e;
        if (iU0 <= i11 && iU0 > 0) {
            this.f16564h = i4 + iU0;
        } else {
            if (iU0 == 0) {
                return "";
            }
            if (iU0 < 0) {
                throw z1.e();
            }
            i4 = 0;
            if (iU0 <= i10) {
                z0(iU0);
                this.f16564h = iU0;
            } else {
                bArrT0 = t0(iU0);
            }
        }
        return b8.x(bArrT0, i4, iU0);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean o0() {
        return this.f16564h == this.f16562f && !B0(1);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final boolean q0() {
        return w0() != 0;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final double s() {
        return Double.longBitsToDouble(v0());
    }

    public final byte[] t0(int i4) throws IOException {
        byte[] bArrC0 = C0(i4);
        if (bArrC0 != null) {
            return bArrC0;
        }
        int i10 = this.f16564h;
        int i11 = this.f16562f;
        int length = i11 - i10;
        this.j += i11;
        this.f16564h = 0;
        this.f16562f = 0;
        ArrayList arrayListY0 = y0(i4 - length);
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f16561e, i10, bArr, 0, length);
        int size = arrayListY0.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayListY0.get(i12);
            i12++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final int u0() {
        int i4;
        int i10 = this.f16564h;
        int i11 = this.f16562f;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f16561e;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f16564h = i12;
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
                this.f16564h = i13;
                return i4;
            }
        }
        return (int) D0();
    }

    public final long v0() throws z1 {
        int i4 = this.f16564h;
        if (this.f16562f - i4 < 8) {
            z0(8);
            i4 = this.f16564h;
        }
        this.f16564h = i4 + 8;
        byte[] bArr = this.f16561e;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final float w() {
        return Float.intBitsToFloat(E0());
    }

    public final long w0() {
        long j;
        long j10;
        long j11;
        long j12;
        int i4 = this.f16564h;
        int i10 = this.f16562f;
        if (i10 != i4) {
            int i11 = i4 + 1;
            byte[] bArr = this.f16561e;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                this.f16564h = i11;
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
                this.f16564h = i12;
                return j;
            }
        }
        return D0();
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int x(int i4) throws z1 {
        if (i4 < 0) {
            throw z1.e();
        }
        int i10 = this.j + this.f16564h;
        if (i4 > Integer.MAX_VALUE - i10) {
            throw new z1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (s0(i10, i4, this.f16566k)) {
            throw z1.g();
        }
        int i11 = this.f16566k;
        this.f16566k = i10 + i4;
        x0();
        return i11;
    }

    public final void x0() {
        int i4 = this.f16562f + this.f16563g;
        this.f16562f = i4;
        int i10 = this.j + i4;
        int i11 = this.f16566k;
        if (i10 <= i11) {
            this.f16563g = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f16563g = i12;
        this.f16562f = i4 - i12;
    }

    public final ArrayList y0(int i4) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i4 > 0) {
            int iMin = Math.min(i4, CodedOutputStream.DEFAULT_BUFFER_SIZE);
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                try {
                    int i11 = this.f16560d.read(bArr, i10, iMin - i10);
                    if (i11 == -1) {
                        throw z1.g();
                    }
                    this.j += i11;
                    i10 += i11;
                } catch (z1 e10) {
                    e10.f17009a = true;
                    throw e10;
                }
            }
            i4 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.uo1
    public final int z() {
        return this.j + this.f16564h;
    }

    public final void z0(int i4) throws z1 {
        if (B0(i4)) {
            return;
        }
        if (i4 <= (Integer.MAX_VALUE - this.j) - this.f16564h) {
            throw z1.g();
        }
        throw new z1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }
}
