package ph;

import cf.jg;
import com.google.android.gms.internal.measurement.cc;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements j, i, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f30002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f30003b;

    @Override // ph.j
    public final String A(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "limit < 0: ").toString());
        }
        long j10 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jO0 = o0((byte) 10, 0L, j10);
        if (jO0 != -1) {
            return qh.a.a(jO0, this);
        }
        if (j10 < this.f30003b && n0(j10 - 1) == 13 && n0(j10) == 10) {
            return qh.a.a(j10, this);
        }
        h hVar = new h();
        l0(hVar, 0L, Math.min(32, this.f30003b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f30003b, j) + " content=" + hVar.l(hVar.f30003b).e() + (char) 8230);
    }

    public final void A0(int i4) {
        c0 c0VarW0 = w0(1);
        byte[] bArr = c0VarW0.f29973a;
        int i10 = c0VarW0.f29975c;
        c0VarW0.f29975c = i10 + 1;
        bArr[i10] = (byte) i4;
        this.f30003b++;
    }

    public final void B0(long j) {
        if (j == 0) {
            A0(48);
            return;
        }
        long j10 = (j >>> 1) | j;
        long j11 = j10 | (j10 >>> 2);
        long j12 = j11 | (j11 >>> 4);
        long j13 = j12 | (j12 >>> 8);
        long j14 = j13 | (j13 >>> 16);
        long j15 = j14 | (j14 >>> 32);
        long j16 = j15 - ((j15 >>> 1) & 6148914691236517205L);
        long j17 = ((j16 >>> 2) & 3689348814741910323L) + (j16 & 3689348814741910323L);
        long j18 = ((j17 >>> 4) + j17) & 1085102592571150095L;
        long j19 = j18 + (j18 >>> 8);
        long j20 = j19 + (j19 >>> 16);
        int i4 = (int) ((((j20 & 63) + ((j20 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        c0 c0VarW0 = w0(i4);
        byte[] bArr = c0VarW0.f29973a;
        int i10 = c0VarW0.f29975c;
        for (int i11 = (i10 + i4) - 1; i11 >= i10; i11--) {
            bArr[i11] = qh.a.f31183a[(int) (15 & j)];
            j >>>= 4;
        }
        c0VarW0.f29975c += i4;
        this.f30003b += (long) i4;
    }

    public final void C0(int i4) {
        c0 c0VarW0 = w0(4);
        byte[] bArr = c0VarW0.f29973a;
        int i10 = c0VarW0.f29975c;
        bArr[i10] = (byte) ((i4 >>> 24) & 255);
        bArr[i10 + 1] = (byte) ((i4 >>> 16) & 255);
        bArr[i10 + 2] = (byte) ((i4 >>> 8) & 255);
        bArr[i10 + 3] = (byte) (i4 & 255);
        c0VarW0.f29975c = i10 + 4;
        this.f30003b += 4;
    }

    public final void D0(int i4) {
        c0 c0VarW0 = w0(2);
        byte[] bArr = c0VarW0.f29973a;
        int i10 = c0VarW0.f29975c;
        bArr[i10] = (byte) ((i4 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (i4 & 255);
        c0VarW0.f29975c = i10 + 2;
        this.f30003b += 2;
    }

    public final void E0(int i4, int i10, String string) {
        char cCharAt;
        kotlin.jvm.internal.m.f(string, "string");
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "beginIndex < 0: ").toString());
        }
        if (i10 < i4) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("endIndex < beginIndex: ", i10, i4, " < ").toString());
        }
        if (i10 > string.length()) {
            StringBuilder sbD = x8.b.d("endIndex > string.length: ", i10, " > ");
            sbD.append(string.length());
            throw new IllegalArgumentException(sbD.toString().toString());
        }
        while (i4 < i10) {
            char cCharAt2 = string.charAt(i4);
            if (cCharAt2 < 128) {
                c0 c0VarW0 = w0(1);
                byte[] bArr = c0VarW0.f29973a;
                int i11 = c0VarW0.f29975c - i4;
                int iMin = Math.min(i10, 8192 - i11);
                int i12 = i4 + 1;
                bArr[i4 + i11] = (byte) cCharAt2;
                while (true) {
                    i4 = i12;
                    if (i4 >= iMin || (cCharAt = string.charAt(i4)) >= 128) {
                        break;
                    }
                    i12 = i4 + 1;
                    bArr[i4 + i11] = (byte) cCharAt;
                }
                int i13 = c0VarW0.f29975c;
                int i14 = (i11 + i4) - i13;
                c0VarW0.f29975c = i13 + i14;
                this.f30003b += (long) i14;
            } else {
                if (cCharAt2 < 2048) {
                    c0 c0VarW1 = w0(2);
                    byte[] bArr2 = c0VarW1.f29973a;
                    int i15 = c0VarW1.f29975c;
                    bArr2[i15] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i15 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c0VarW1.f29975c = i15 + 2;
                    this.f30003b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    c0 c0VarW2 = w0(3);
                    byte[] bArr3 = c0VarW2.f29973a;
                    int i16 = c0VarW2.f29975c;
                    bArr3[i16] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i16 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i16 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c0VarW2.f29975c = i16 + 3;
                    this.f30003b += 3;
                } else {
                    int i17 = i4 + 1;
                    char cCharAt3 = i17 < i10 ? string.charAt(i17) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        A0(63);
                        i4 = i17;
                    } else {
                        int i18 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        c0 c0VarW3 = w0(4);
                        byte[] bArr4 = c0VarW3.f29973a;
                        int i19 = c0VarW3.f29975c;
                        bArr4[i19] = (byte) ((i18 >> 18) | 240);
                        bArr4[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                        bArr4[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                        bArr4[i19 + 3] = (byte) ((i18 & 63) | 128);
                        c0VarW3.f29975c = i19 + 4;
                        this.f30003b += 4;
                        i4 += 2;
                    }
                }
                i4++;
            }
        }
    }

    public final void F0(String string) {
        kotlin.jvm.internal.m.f(string, "string");
        E0(0, string.length(), string);
    }

    public final void G0(int i4) {
        String str;
        if (i4 < 128) {
            A0(i4);
            return;
        }
        if (i4 < 2048) {
            c0 c0VarW0 = w0(2);
            byte[] bArr = c0VarW0.f29973a;
            int i10 = c0VarW0.f29975c;
            bArr[i10] = (byte) ((i4 >> 6) | 192);
            bArr[i10 + 1] = (byte) ((i4 & 63) | 128);
            c0VarW0.f29975c = i10 + 2;
            this.f30003b += 2;
            return;
        }
        if (55296 <= i4 && i4 < 57344) {
            A0(63);
            return;
        }
        if (i4 < 65536) {
            c0 c0VarW1 = w0(3);
            byte[] bArr2 = c0VarW1.f29973a;
            int i11 = c0VarW1.f29975c;
            bArr2[i11] = (byte) ((i4 >> 12) | 224);
            bArr2[i11 + 1] = (byte) (((i4 >> 6) & 63) | 128);
            bArr2[i11 + 2] = (byte) ((i4 & 63) | 128);
            c0VarW1.f29975c = i11 + 3;
            this.f30003b += 3;
            return;
        }
        if (i4 <= 1114111) {
            c0 c0VarW2 = w0(4);
            byte[] bArr3 = c0VarW2.f29973a;
            int i12 = c0VarW2.f29975c;
            bArr3[i12] = (byte) ((i4 >> 18) | 240);
            bArr3[i12 + 1] = (byte) (((i4 >> 12) & 63) | 128);
            bArr3[i12 + 2] = (byte) (((i4 >> 6) & 63) | 128);
            bArr3[i12 + 3] = (byte) ((i4 & 63) | 128);
            c0VarW2.f29975c = i12 + 4;
            this.f30003b += 4;
            return;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected code point: 0x");
        if (i4 != 0) {
            char[] cArr = qh.b.f31184a;
            char[] cArr2 = {cArr[(i4 >> 28) & 15], cArr[(i4 >> 24) & 15], cArr[(i4 >> 20) & 15], cArr[(i4 >> 16) & 15], cArr[(i4 >> 12) & 15], cArr[(i4 >> 8) & 15], cArr[(i4 >> 4) & 15], cArr[i4 & 15]};
            int i13 = 0;
            while (i13 < 8 && cArr2[i13] == '0') {
                i13++;
            }
            jg.f(i13, 8, 8);
            str = new String(cArr2, i13, 8 - i13);
        } else {
            str = "0";
        }
        sb2.append(str);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // ph.i
    public final /* bridge */ /* synthetic */ i J(int i4, byte[] bArr) {
        x0(i4, bArr);
        return this;
    }

    @Override // ph.i
    public final /* bridge */ /* synthetic */ i L(String str) {
        F0(str);
        return this;
    }

    @Override // ph.j
    public final String O(Charset charset) {
        return u0(this.f30003b, charset);
    }

    @Override // ph.i
    public final /* bridge */ /* synthetic */ i R(long j) {
        B0(j);
        return this;
    }

    @Override // ph.j
    public final boolean T(long j) {
        return this.f30003b >= j;
    }

    @Override // ph.j
    public final void V(long j, h hVar) throws EOFException {
        long j10 = this.f30003b;
        if (j10 >= j) {
            hVar.Y(j, this);
        } else {
            hVar.Y(j10, this);
            throw new EOFException();
        }
    }

    @Override // ph.j
    public final String W() {
        return A(Long.MAX_VALUE);
    }

    public final long X() {
        long j = this.f30003b;
        if (j == 0) {
            return 0L;
        }
        c0 c0Var = this.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        c0 c0Var2 = c0Var.f29979g;
        kotlin.jvm.internal.m.c(c0Var2);
        int i4 = c0Var2.f29975c;
        return (i4 >= 8192 || !c0Var2.f29977e) ? j : j - ((long) (i4 - c0Var2.f29974b));
    }

    @Override // ph.f0
    public final void Y(long j, h source) {
        c0 c0VarB;
        kotlin.jvm.internal.m.f(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        b.e(source.f30003b, 0L, j);
        while (j > 0) {
            c0 c0Var = source.f30002a;
            kotlin.jvm.internal.m.c(c0Var);
            int i4 = c0Var.f29975c;
            c0 c0Var2 = source.f30002a;
            kotlin.jvm.internal.m.c(c0Var2);
            long j10 = i4 - c0Var2.f29974b;
            int i10 = 0;
            if (j < j10) {
                c0 c0Var3 = this.f30002a;
                c0 c0Var4 = c0Var3 != null ? c0Var3.f29979g : null;
                if (c0Var4 != null && c0Var4.f29977e) {
                    if ((((long) c0Var4.f29975c) + j) - ((long) (c0Var4.f29976d ? 0 : c0Var4.f29974b)) <= 8192) {
                        c0 c0Var5 = source.f30002a;
                        kotlin.jvm.internal.m.c(c0Var5);
                        c0Var5.d(c0Var4, (int) j);
                        source.f30003b -= j;
                        this.f30003b += j;
                        return;
                    }
                }
                c0 c0Var6 = source.f30002a;
                kotlin.jvm.internal.m.c(c0Var6);
                int i11 = (int) j;
                if (i11 <= 0 || i11 > c0Var6.f29975c - c0Var6.f29974b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i11 >= 1024) {
                    c0VarB = c0Var6.c();
                } else {
                    c0VarB = d0.b();
                    byte[] bArr = c0Var6.f29973a;
                    byte[] bArr2 = c0VarB.f29973a;
                    int i12 = c0Var6.f29974b;
                    wf.l.w(0, i12, i12 + i11, bArr, bArr2);
                }
                c0VarB.f29975c = c0VarB.f29974b + i11;
                c0Var6.f29974b += i11;
                c0 c0Var7 = c0Var6.f29979g;
                kotlin.jvm.internal.m.c(c0Var7);
                c0Var7.b(c0VarB);
                source.f30002a = c0VarB;
            }
            c0 c0Var8 = source.f30002a;
            kotlin.jvm.internal.m.c(c0Var8);
            long j11 = c0Var8.f29975c - c0Var8.f29974b;
            source.f30002a = c0Var8.a();
            c0 c0Var9 = this.f30002a;
            if (c0Var9 == null) {
                this.f30002a = c0Var8;
                c0Var8.f29979g = c0Var8;
                c0Var8.f29978f = c0Var8;
            } else {
                c0 c0Var10 = c0Var9.f29979g;
                kotlin.jvm.internal.m.c(c0Var10);
                c0Var10.b(c0Var8);
                c0 c0Var11 = c0Var8.f29979g;
                if (c0Var11 == c0Var8) {
                    throw new IllegalStateException("cannot compact");
                }
                kotlin.jvm.internal.m.c(c0Var11);
                if (c0Var11.f29977e) {
                    int i13 = c0Var8.f29975c - c0Var8.f29974b;
                    c0 c0Var12 = c0Var8.f29979g;
                    kotlin.jvm.internal.m.c(c0Var12);
                    int i14 = 8192 - c0Var12.f29975c;
                    c0 c0Var13 = c0Var8.f29979g;
                    kotlin.jvm.internal.m.c(c0Var13);
                    if (!c0Var13.f29976d) {
                        c0 c0Var14 = c0Var8.f29979g;
                        kotlin.jvm.internal.m.c(c0Var14);
                        i10 = c0Var14.f29974b;
                    }
                    if (i13 <= i14 + i10) {
                        c0 c0Var15 = c0Var8.f29979g;
                        kotlin.jvm.internal.m.c(c0Var15);
                        c0Var8.d(c0Var15, i13);
                        c0Var8.a();
                        d0.a(c0Var8);
                    }
                }
            }
            source.f30003b -= j11;
            this.f30003b += j11;
            j -= j11;
        }
    }

    @Override // ph.j
    public final String Z() {
        return u0(this.f30003b, sg.a.f32172a);
    }

    public final Object clone() {
        h hVar = new h();
        if (this.f30003b == 0) {
            return hVar;
        }
        c0 c0Var = this.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        c0 c0VarC = c0Var.c();
        hVar.f30002a = c0VarC;
        c0VarC.f29979g = c0VarC;
        c0VarC.f29978f = c0VarC;
        for (c0 c0Var2 = c0Var.f29978f; c0Var2 != c0Var; c0Var2 = c0Var2.f29978f) {
            c0 c0Var3 = c0VarC.f29979g;
            kotlin.jvm.internal.m.c(c0Var3);
            kotlin.jvm.internal.m.c(c0Var2);
            c0Var3.b(c0Var2.c());
        }
        hVar.f30003b = this.f30003b;
        return hVar;
    }

    @Override // ph.h0
    public final j0 d() {
        return j0.f30004d;
    }

    @Override // ph.j
    public final void d0(long j) throws EOFException {
        if (this.f30003b < j) {
            throw new EOFException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        long j = this.f30003b;
        h hVar = (h) obj;
        if (j != hVar.f30003b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        c0 c0Var = this.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        c0 c0Var2 = hVar.f30002a;
        kotlin.jvm.internal.m.c(c0Var2);
        int i4 = c0Var.f29974b;
        int i10 = c0Var2.f29974b;
        long j10 = 0;
        while (j10 < this.f30003b) {
            long jMin = Math.min(c0Var.f29975c - i4, c0Var2.f29975c - i10);
            long j11 = 0;
            while (j11 < jMin) {
                int i11 = i4 + 1;
                int i12 = i10 + 1;
                if (c0Var.f29973a[i4] != c0Var2.f29973a[i10]) {
                    return false;
                }
                j11++;
                i4 = i11;
                i10 = i12;
            }
            if (i4 == c0Var.f29975c) {
                c0Var = c0Var.f29978f;
                kotlin.jvm.internal.m.c(c0Var);
                i4 = c0Var.f29974b;
            }
            if (i10 == c0Var2.f29975c) {
                c0Var2 = c0Var2.f29978f;
                kotlin.jvm.internal.m.c(c0Var2);
                i10 = c0Var2.f29974b;
            }
            j10 += jMin;
        }
        return true;
    }

    @Override // ph.i
    public final /* bridge */ /* synthetic */ i f0(k kVar) {
        y0(kVar);
        return this;
    }

    public final int hashCode() {
        c0 c0Var = this.f30002a;
        if (c0Var == null) {
            return 0;
        }
        int i4 = 1;
        do {
            int i10 = c0Var.f29975c;
            for (int i11 = c0Var.f29974b; i11 < i10; i11++) {
                i4 = (i4 * 31) + c0Var.f29973a[i11];
            }
            c0Var = c0Var.f29978f;
            kotlin.jvm.internal.m.c(c0Var);
        } while (c0Var != this.f30002a);
        return i4;
    }

    @Override // ph.j
    public final long i0() throws EOFException {
        int i4;
        if (this.f30003b == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z2 = false;
        long j = 0;
        do {
            c0 c0Var = this.f30002a;
            kotlin.jvm.internal.m.c(c0Var);
            byte[] bArr = c0Var.f29973a;
            int i11 = c0Var.f29974b;
            int i12 = c0Var.f29975c;
            while (i11 < i12) {
                byte b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    i4 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i4 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        z2 = true;
                        if (i10 != 0) {
                            break;
                        }
                        char[] cArr = qh.b.f31184a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b10 >> 4) & 15], cArr[b10 & 15]})));
                    }
                    i4 = b10 - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    h hVar = new h();
                    hVar.B0(j);
                    hVar.A0(b10);
                    throw new NumberFormatException("Number too large: ".concat(hVar.Z()));
                }
                j = (j << 4) | ((long) i4);
                i11++;
                i10++;
            }
            if (i11 == i12) {
                this.f30002a = c0Var.a();
                d0.a(c0Var);
            } else {
                c0Var.f29974b = i11;
            }
            if (z2) {
                break;
            }
        } while (this.f30002a != null);
        this.f30003b -= (long) i10;
        return j;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // ph.j
    public final InputStream k0() {
        return new cc(this, 3);
    }

    @Override // ph.j
    public final k l(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount: ").toString());
        }
        if (this.f30003b < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new k(s0(j));
        }
        k kVarV0 = v0((int) j);
        skip(j);
        return kVarV0;
    }

    public final void l0(h out, long j, long j10) {
        kotlin.jvm.internal.m.f(out, "out");
        long j11 = j;
        b.e(this.f30003b, j11, j10);
        if (j10 == 0) {
            return;
        }
        out.f30003b += j10;
        c0 c0Var = this.f30002a;
        while (true) {
            kotlin.jvm.internal.m.c(c0Var);
            long j12 = c0Var.f29975c - c0Var.f29974b;
            if (j11 < j12) {
                break;
            }
            j11 -= j12;
            c0Var = c0Var.f29978f;
        }
        c0 c0Var2 = c0Var;
        long j13 = j10;
        while (j13 > 0) {
            kotlin.jvm.internal.m.c(c0Var2);
            c0 c0VarC = c0Var2.c();
            int i4 = c0VarC.f29974b + ((int) j11);
            c0VarC.f29974b = i4;
            c0VarC.f29975c = Math.min(i4 + ((int) j13), c0VarC.f29975c);
            c0 c0Var3 = out.f30002a;
            if (c0Var3 == null) {
                c0VarC.f29979g = c0VarC;
                c0VarC.f29978f = c0VarC;
                out.f30002a = c0VarC;
            } else {
                c0 c0Var4 = c0Var3.f29979g;
                kotlin.jvm.internal.m.c(c0Var4);
                c0Var4.b(c0VarC);
            }
            j13 -= (long) (c0VarC.f29975c - c0VarC.f29974b);
            c0Var2 = c0Var2.f29978f;
            j11 = 0;
        }
    }

    public final boolean m0() {
        return this.f30003b == 0;
    }

    public final byte n0(long j) {
        b.e(this.f30003b, j, 1L);
        c0 c0Var = this.f30002a;
        if (c0Var == null) {
            kotlin.jvm.internal.m.c(null);
            throw null;
        }
        long j10 = this.f30003b;
        if (j10 - j < j) {
            while (j10 > j) {
                c0Var = c0Var.f29979g;
                kotlin.jvm.internal.m.c(c0Var);
                j10 -= (long) (c0Var.f29975c - c0Var.f29974b);
            }
            return c0Var.f29973a[(int) ((((long) c0Var.f29974b) + j) - j10)];
        }
        long j11 = 0;
        while (true) {
            int i4 = c0Var.f29975c;
            int i10 = c0Var.f29974b;
            long j12 = ((long) (i4 - i10)) + j11;
            if (j12 > j) {
                return c0Var.f29973a[(int) ((((long) i10) + j) - j11)];
            }
            c0Var = c0Var.f29978f;
            kotlin.jvm.internal.m.c(c0Var);
            j11 = j12;
        }
    }

    public final long o0(byte b10, long j, long j10) {
        c0 c0Var;
        long j11 = 0;
        if (0 > j || j > j10) {
            StringBuilder sb2 = new StringBuilder("size=");
            sb2.append(this.f30003b);
            s.f0.x(sb2, " fromIndex=", j, " toIndex=");
            sb2.append(j10);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        long j12 = this.f30003b;
        if (j10 > j12) {
            j10 = j12;
        }
        if (j == j10 || (c0Var = this.f30002a) == null) {
            return -1L;
        }
        if (j12 - j < j) {
            while (j12 > j) {
                c0Var = c0Var.f29979g;
                kotlin.jvm.internal.m.c(c0Var);
                j12 -= (long) (c0Var.f29975c - c0Var.f29974b);
            }
            while (j12 < j10) {
                byte[] bArr = c0Var.f29973a;
                int iMin = (int) Math.min(c0Var.f29975c, (((long) c0Var.f29974b) + j10) - j12);
                for (int i4 = (int) ((((long) c0Var.f29974b) + j) - j12); i4 < iMin; i4++) {
                    if (bArr[i4] == b10) {
                        return ((long) (i4 - c0Var.f29974b)) + j12;
                    }
                }
                j12 += (long) (c0Var.f29975c - c0Var.f29974b);
                c0Var = c0Var.f29978f;
                kotlin.jvm.internal.m.c(c0Var);
                j = j12;
            }
            return -1L;
        }
        while (true) {
            long j13 = ((long) (c0Var.f29975c - c0Var.f29974b)) + j11;
            if (j13 > j) {
                break;
            }
            c0Var = c0Var.f29978f;
            kotlin.jvm.internal.m.c(c0Var);
            j11 = j13;
        }
        while (j11 < j10) {
            byte[] bArr2 = c0Var.f29973a;
            int iMin2 = (int) Math.min(c0Var.f29975c, (((long) c0Var.f29974b) + j10) - j11);
            for (int i10 = (int) ((((long) c0Var.f29974b) + j) - j11); i10 < iMin2; i10++) {
                if (bArr2[i10] == b10) {
                    return ((long) (i10 - c0Var.f29974b)) + j11;
                }
            }
            j11 += (long) (c0Var.f29975c - c0Var.f29974b);
            c0Var = c0Var.f29978f;
            kotlin.jvm.internal.m.c(c0Var);
            j = j11;
        }
        return -1L;
    }

    public final long p0(k targetBytes) {
        int i4;
        int i10;
        kotlin.jvm.internal.m.f(targetBytes, "targetBytes");
        c0 c0Var = this.f30002a;
        if (c0Var == null) {
            return -1L;
        }
        long j = this.f30003b;
        long j10 = 0;
        if (j < 0) {
            while (j > 0) {
                c0Var = c0Var.f29979g;
                kotlin.jvm.internal.m.c(c0Var);
                j -= (long) (c0Var.f29975c - c0Var.f29974b);
            }
            if (targetBytes.d() == 2) {
                byte bI = targetBytes.i(0);
                byte bI2 = targetBytes.i(1);
                while (j < this.f30003b) {
                    byte[] bArr = c0Var.f29973a;
                    i4 = (int) ((((long) c0Var.f29974b) + j10) - j);
                    int i11 = c0Var.f29975c;
                    while (true) {
                        if (i4 >= i11) {
                            j10 = ((long) (c0Var.f29975c - c0Var.f29974b)) + j;
                            c0Var = c0Var.f29978f;
                            kotlin.jvm.internal.m.c(c0Var);
                            j = j10;
                        } else {
                            byte b10 = bArr[i4];
                            if (b10 == bI || b10 == bI2) {
                                i10 = c0Var.f29974b;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                return -1L;
            }
            byte[] bArrH = targetBytes.h();
            while (j < this.f30003b) {
                byte[] bArr2 = c0Var.f29973a;
                i4 = (int) ((((long) c0Var.f29974b) + j10) - j);
                int i12 = c0Var.f29975c;
                while (true) {
                    if (i4 < i12) {
                        byte b11 = bArr2[i4];
                        int length = bArrH.length;
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length) {
                                i4++;
                            } else if (b11 == bArrH[i13]) {
                                i10 = c0Var.f29974b;
                            } else {
                                i13++;
                            }
                        }
                    } else {
                        j10 = ((long) (c0Var.f29975c - c0Var.f29974b)) + j;
                        c0Var = c0Var.f29978f;
                        kotlin.jvm.internal.m.c(c0Var);
                        j = j10;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j11 = ((long) (c0Var.f29975c - c0Var.f29974b)) + j;
            if (j11 > 0) {
                break;
            }
            c0Var = c0Var.f29978f;
            kotlin.jvm.internal.m.c(c0Var);
            j = j11;
        }
        if (targetBytes.d() == 2) {
            byte bI3 = targetBytes.i(0);
            byte bI4 = targetBytes.i(1);
            while (j < this.f30003b) {
                byte[] bArr3 = c0Var.f29973a;
                i4 = (int) ((((long) c0Var.f29974b) + j10) - j);
                int i14 = c0Var.f29975c;
                while (true) {
                    if (i4 >= i14) {
                        j10 = ((long) (c0Var.f29975c - c0Var.f29974b)) + j;
                        c0Var = c0Var.f29978f;
                        kotlin.jvm.internal.m.c(c0Var);
                        j = j10;
                    } else {
                        byte b12 = bArr3[i4];
                        if (b12 == bI3 || b12 == bI4) {
                            i10 = c0Var.f29974b;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            return -1L;
        }
        byte[] bArrH2 = targetBytes.h();
        while (j < this.f30003b) {
            byte[] bArr4 = c0Var.f29973a;
            i4 = (int) ((((long) c0Var.f29974b) + j10) - j);
            int i15 = c0Var.f29975c;
            while (true) {
                if (i4 < i15) {
                    byte b13 = bArr4[i4];
                    int length2 = bArrH2.length;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= length2) {
                            i4++;
                        } else if (b13 == bArrH2[i16]) {
                            i10 = c0Var.f29974b;
                        } else {
                            i16++;
                        }
                    }
                } else {
                    j10 = ((long) (c0Var.f29975c - c0Var.f29974b)) + j;
                    c0Var = c0Var.f29978f;
                    kotlin.jvm.internal.m.c(c0Var);
                    j = j10;
                }
            }
        }
        return -1L;
        return ((long) (i4 - i10)) + j;
    }

    public final boolean q0(long j, k bytes) {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        int iD = bytes.d();
        if (j >= 0 && iD >= 0 && this.f30003b - j >= iD && bytes.d() >= iD) {
            for (int i4 = 0; i4 < iD; i4++) {
                if (n0(((long) i4) + j) == bytes.i(i4)) {
                }
            }
            return true;
        }
        return false;
    }

    public final g r0(g unsafeCursor) {
        kotlin.jvm.internal.m.f(unsafeCursor, "unsafeCursor");
        byte[] bArr = qh.a.f31183a;
        if (unsafeCursor == b.f29966a) {
            unsafeCursor = new g();
        }
        if (unsafeCursor.f29995a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.f29995a = this;
        unsafeCursor.f29996b = true;
        return unsafeCursor;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        c0 c0Var = this.f30002a;
        if (c0Var == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), c0Var.f29975c - c0Var.f29974b);
        sink.put(c0Var.f29973a, c0Var.f29974b, iMin);
        int i4 = c0Var.f29974b + iMin;
        c0Var.f29974b = i4;
        this.f30003b -= (long) iMin;
        if (i4 == c0Var.f29975c) {
            this.f30002a = c0Var.a();
            d0.a(c0Var);
        }
        return iMin;
    }

    @Override // ph.j
    public final byte readByte() throws EOFException {
        if (this.f30003b == 0) {
            throw new EOFException();
        }
        c0 c0Var = this.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        int i4 = c0Var.f29974b;
        int i10 = c0Var.f29975c;
        int i11 = i4 + 1;
        byte b10 = c0Var.f29973a[i4];
        this.f30003b--;
        if (i11 != i10) {
            c0Var.f29974b = i11;
            return b10;
        }
        this.f30002a = c0Var.a();
        d0.a(c0Var);
        return b10;
    }

    @Override // ph.j
    public final void readFully(byte[] sink) throws EOFException {
        kotlin.jvm.internal.m.f(sink, "sink");
        int i4 = 0;
        while (i4 < sink.length) {
            int i10 = read(sink, i4, sink.length - i4);
            if (i10 == -1) {
                throw new EOFException();
            }
            i4 += i10;
        }
    }

    @Override // ph.j
    public final int readInt() throws EOFException {
        if (this.f30003b < 4) {
            throw new EOFException();
        }
        c0 c0Var = this.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        int i4 = c0Var.f29974b;
        int i10 = c0Var.f29975c;
        if (i10 - i4 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c0Var.f29973a;
        int i11 = i4 + 3;
        int i12 = ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4] & 255) << 24) | ((bArr[i4 + 2] & 255) << 8);
        int i13 = i4 + 4;
        int i14 = (bArr[i11] & 255) | i12;
        this.f30003b -= 4;
        if (i13 != i10) {
            c0Var.f29974b = i13;
            return i14;
        }
        this.f30002a = c0Var.a();
        d0.a(c0Var);
        return i14;
    }

    @Override // ph.j
    public final long readLong() throws EOFException {
        if (this.f30003b < 8) {
            throw new EOFException();
        }
        c0 c0Var = this.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        int i4 = c0Var.f29974b;
        int i10 = c0Var.f29975c;
        if (i10 - i4 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = c0Var.f29973a;
        int i11 = i4 + 7;
        long j = ((((long) bArr[i4]) & 255) << 56) | ((((long) bArr[i4 + 1]) & 255) << 48) | ((((long) bArr[i4 + 2]) & 255) << 40) | ((((long) bArr[i4 + 3]) & 255) << 32) | ((((long) bArr[i4 + 4]) & 255) << 24) | ((((long) bArr[i4 + 5]) & 255) << 16) | ((((long) bArr[i4 + 6]) & 255) << 8);
        int i12 = i4 + 8;
        long j10 = j | (((long) bArr[i11]) & 255);
        this.f30003b -= 8;
        if (i12 != i10) {
            c0Var.f29974b = i12;
            return j10;
        }
        this.f30002a = c0Var.a();
        d0.a(c0Var);
        return j10;
    }

    @Override // ph.j
    public final short readShort() throws EOFException {
        if (this.f30003b < 2) {
            throw new EOFException();
        }
        c0 c0Var = this.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        int i4 = c0Var.f29974b;
        int i10 = c0Var.f29975c;
        if (i10 - i4 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = c0Var.f29973a;
        int i11 = i4 + 1;
        int i12 = (bArr[i4] & 255) << 8;
        int i13 = i4 + 2;
        int i14 = (bArr[i11] & 255) | i12;
        this.f30003b -= 2;
        if (i13 == i10) {
            this.f30002a = c0Var.a();
            d0.a(c0Var);
        } else {
            c0Var.f29974b = i13;
        }
        return (short) i14;
    }

    public final byte[] s0(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount: ").toString());
        }
        if (this.f30003b < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // ph.j
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            c0 c0Var = this.f30002a;
            if (c0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, c0Var.f29975c - c0Var.f29974b);
            long j10 = iMin;
            this.f30003b -= j10;
            j -= j10;
            int i4 = c0Var.f29974b + iMin;
            c0Var.f29974b = i4;
            if (i4 == c0Var.f29975c) {
                this.f30002a = c0Var.a();
                d0.a(c0Var);
            }
        }
    }

    @Override // ph.j
    public final byte[] t() {
        return s0(this.f30003b);
    }

    public final short t0() throws EOFException {
        short s3 = readShort();
        return (short) (((s3 & 255) << 8) | ((65280 & s3) >>> 8));
    }

    public final String toString() {
        long j = this.f30003b;
        if (j <= 2147483647L) {
            return v0((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f30003b).toString());
    }

    public final String u0(long j, Charset charset) throws EOFException {
        kotlin.jvm.internal.m.f(charset, "charset");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount: ").toString());
        }
        if (this.f30003b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        c0 c0Var = this.f30002a;
        kotlin.jvm.internal.m.c(c0Var);
        int i4 = c0Var.f29974b;
        if (((long) i4) + j > c0Var.f29975c) {
            return new String(s0(j), charset);
        }
        int i10 = (int) j;
        String str = new String(c0Var.f29973a, i4, i10, charset);
        int i11 = c0Var.f29974b + i10;
        c0Var.f29974b = i11;
        this.f30003b -= j;
        if (i11 == c0Var.f29975c) {
            this.f30002a = c0Var.a();
            d0.a(c0Var);
        }
        return str;
    }

    public final k v0(int i4) {
        if (i4 == 0) {
            return k.f30008d;
        }
        b.e(this.f30003b, 0L, i4);
        c0 c0Var = this.f30002a;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i4) {
            kotlin.jvm.internal.m.c(c0Var);
            int i13 = c0Var.f29975c;
            int i14 = c0Var.f29974b;
            if (i13 == i14) {
                throw new AssertionError("s.limit == s.pos");
            }
            i11 += i13 - i14;
            i12++;
            c0Var = c0Var.f29978f;
        }
        byte[][] bArr = new byte[i12][];
        int[] iArr = new int[i12 * 2];
        c0 c0Var2 = this.f30002a;
        int i15 = 0;
        while (i10 < i4) {
            kotlin.jvm.internal.m.c(c0Var2);
            bArr[i15] = c0Var2.f29973a;
            i10 += c0Var2.f29975c - c0Var2.f29974b;
            iArr[i15] = Math.min(i10, i4);
            iArr[i15 + i12] = c0Var2.f29974b;
            c0Var2.f29976d = true;
            i15++;
            c0Var2 = c0Var2.f29978f;
        }
        return new e0(bArr, iArr);
    }

    @Override // ph.j
    public final int w(x options) throws EOFException {
        kotlin.jvm.internal.m.f(options, "options");
        int iB = qh.a.b(this, options, false);
        if (iB == -1) {
            return -1;
        }
        skip(options.f30040a[iB].d());
        return iB;
    }

    public final c0 w0(int i4) {
        if (i4 < 1 || i4 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        c0 c0Var = this.f30002a;
        if (c0Var == null) {
            c0 c0VarB = d0.b();
            this.f30002a = c0VarB;
            c0VarB.f29979g = c0VarB;
            c0VarB.f29978f = c0VarB;
            return c0VarB;
        }
        c0 c0Var2 = c0Var.f29979g;
        kotlin.jvm.internal.m.c(c0Var2);
        if (c0Var2.f29975c + i4 <= 8192 && c0Var2.f29977e) {
            return c0Var2;
        }
        c0 c0VarB2 = d0.b();
        c0Var2.b(c0VarB2);
        return c0VarB2;
    }

    @Override // ph.i
    public final /* bridge */ /* synthetic */ i write(byte[] bArr) {
        m344write(bArr);
        return this;
    }

    @Override // ph.i
    public final /* bridge */ /* synthetic */ i writeByte(int i4) {
        A0(i4);
        return this;
    }

    @Override // ph.i
    public final /* bridge */ /* synthetic */ i writeInt(int i4) {
        C0(i4);
        return this;
    }

    @Override // ph.i
    public final /* bridge */ /* synthetic */ i writeShort(int i4) {
        D0(i4);
        return this;
    }

    public final void x0(int i4, byte[] source) {
        kotlin.jvm.internal.m.f(source, "source");
        int i10 = 0;
        long j = i4;
        b.e(source.length, 0, j);
        while (i10 < i4) {
            c0 c0VarW0 = w0(1);
            int iMin = Math.min(i4 - i10, 8192 - c0VarW0.f29975c);
            int i11 = i10 + iMin;
            wf.l.w(c0VarW0.f29975c, i10, i11, source, c0VarW0.f29973a);
            c0VarW0.f29975c += iMin;
            i10 = i11;
        }
        this.f30003b += j;
    }

    @Override // ph.h0
    public final long y(long j, h sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount < 0: ").toString());
        }
        long j10 = this.f30003b;
        if (j10 == 0) {
            return -1L;
        }
        if (j > j10) {
            j = j10;
        }
        sink.Y(j, this);
        return j;
    }

    public final void y0(k byteString) {
        kotlin.jvm.internal.m.f(byteString, "byteString");
        byteString.r(this, byteString.d());
    }

    @Override // ph.j
    public final long z(a0 a0Var) {
        long j = this.f30003b;
        if (j > 0) {
            a0Var.Y(j, this);
        }
        return j;
    }

    public final long z0(h0 source) {
        kotlin.jvm.internal.m.f(source, "source");
        long j = 0;
        while (true) {
            long jY = source.y(8192L, this);
            if (jY == -1) {
                return j;
            }
            j += jY;
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        kotlin.jvm.internal.m.f(source, "source");
        int iRemaining = source.remaining();
        int i4 = iRemaining;
        while (i4 > 0) {
            c0 c0VarW0 = w0(1);
            int iMin = Math.min(i4, 8192 - c0VarW0.f29975c);
            source.get(c0VarW0.f29973a, c0VarW0.f29975c, iMin);
            i4 -= iMin;
            c0VarW0.f29975c += iMin;
        }
        this.f30003b += (long) iRemaining;
        return iRemaining;
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m344write(byte[] source) {
        kotlin.jvm.internal.m.f(source, "source");
        x0(source.length, source);
    }

    public final int read(byte[] sink, int i4, int i10) {
        kotlin.jvm.internal.m.f(sink, "sink");
        b.e(sink.length, i4, i10);
        c0 c0Var = this.f30002a;
        if (c0Var == null) {
            return -1;
        }
        int iMin = Math.min(i10, c0Var.f29975c - c0Var.f29974b);
        byte[] bArr = c0Var.f29973a;
        int i11 = c0Var.f29974b;
        wf.l.w(i4, i11, i11 + iMin, bArr, sink);
        int i12 = c0Var.f29974b + iMin;
        c0Var.f29974b = i12;
        this.f30003b -= (long) iMin;
        if (i12 == c0Var.f29975c) {
            this.f30002a = c0Var.a();
            d0.a(c0Var);
        }
        return iMin;
    }

    @Override // ph.j
    public final h c() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, ph.f0
    public final void close() {
    }

    @Override // ph.i, ph.f0, java.io.Flushable
    public final void flush() {
    }

    @Override // ph.i
    public final i p() {
        return this;
    }
}
