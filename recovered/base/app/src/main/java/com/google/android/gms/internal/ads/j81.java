package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class j81 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h81 f9320d = new h81("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h81 f9321e = new h81("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g81 f9322f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f81 f9323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Character f9324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile j81 f9325c;

    static {
        new j81("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new j81("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f9322f = new g81(new f81("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public j81(f81 f81Var, Character ch2) {
        this.f9323a = f81Var;
        boolean z2 = true;
        if (ch2 != null) {
            byte[] bArr = f81Var.f7920g;
            if (bArr.length > 61 && bArr[61] != -1) {
                z2 = false;
            }
        }
        iz.L(z2, "Padding character %s was already in alphabet", ch2);
        this.f9324b = ch2;
    }

    public void a(StringBuilder sb2, byte[] bArr, int i4) {
        int i10 = 0;
        iz.X(0, i4, bArr.length);
        while (i10 < i4) {
            int i11 = this.f9323a.f7919f;
            d(sb2, bArr, i10, Math.min(i11, i4 - i10));
            i10 += i11;
        }
    }

    public int b(byte[] bArr, CharSequence charSequence) throws i81 {
        int i4;
        CharSequence charSequenceE = e(charSequence);
        int length = charSequenceE.length();
        f81 f81Var = this.f9323a;
        boolean z2 = f81Var.f7921h[length % f81Var.f7918e];
        int i10 = f81Var.f7917d;
        if (!z2) {
            int length2 = charSequenceE.length();
            throw new i81(s.f0.m(length2, "Invalid input length ", new StringBuilder(String.valueOf(length2).length() + 21)));
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequenceE.length()) {
            long jA = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                i4 = f81Var.f7918e;
                if (i13 >= i4) {
                    break;
                }
                jA <<= i10;
                if (i11 + i13 < charSequenceE.length()) {
                    jA |= (long) f81Var.a(charSequenceE.charAt(i14 + i11));
                    i14++;
                }
                i13++;
            }
            int i15 = f81Var.f7919f;
            int i16 = i14 * i10;
            int i17 = (i15 - 1) * 8;
            while (i17 >= (i15 * 8) - i16) {
                bArr[i12] = (byte) ((jA >>> i17) & 255);
                i17 -= 8;
                i12++;
            }
            i11 += i4;
        }
        return i12;
    }

    public j81 c(f81 f81Var, Character ch2) {
        return new j81(f81Var, ch2);
    }

    public final void d(StringBuilder sb2, byte[] bArr, int i4, int i10) {
        iz.X(i4, i4 + i10, bArr.length);
        f81 f81Var = this.f9323a;
        int i11 = f81Var.f7919f;
        int i12 = 0;
        iz.l(i10 <= i11);
        long j = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            j = (j | ((long) (bArr[i4 + i13] & 255))) << 8;
        }
        int i14 = (i10 + 1) * 8;
        int i15 = f81Var.f7917d;
        while (i12 < i10 * 8) {
            sb2.append(f81Var.f7915b[f81Var.f7916c & ((int) (j >>> ((i14 - i15) - i12)))]);
            i12 += i15;
        }
        if (this.f9324b != null) {
            while (i12 < i11 * 8) {
                sb2.append('=');
                i12 += i15;
            }
        }
    }

    public final CharSequence e(CharSequence charSequence) {
        charSequence.getClass();
        if (this.f9324b == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j81) {
            j81 j81Var = (j81) obj;
            if (this.f9323a.equals(j81Var.f9323a) && Objects.equals(this.f9324b, j81Var.f9324b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    public final j81 f() {
        f81 f81Var;
        boolean z2;
        j81 j81VarC = this.f9325c;
        if (j81VarC == null) {
            f81 f81Var2 = this.f9323a;
            int i4 = 0;
            while (true) {
                char[] cArr = f81Var2.f7915b;
                int length = cArr.length;
                if (i4 >= length) {
                    f81Var = f81Var2;
                    break;
                }
                if (r41.H(cArr[i4])) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            z2 = false;
                            break;
                        }
                        char c10 = cArr[i10];
                        if (c10 >= 'a' && c10 <= 'z') {
                            z2 = true;
                            break;
                        }
                        i10++;
                    }
                    iz.P("Cannot call lowerCase() on a mixed-case alphabet", !z2);
                    char[] cArr2 = new char[cArr.length];
                    for (int i11 = 0; i11 < cArr.length; i11++) {
                        char c11 = cArr[i11];
                        if (r41.H(c11)) {
                            c11 ^= 32;
                        }
                        cArr2[i11] = (char) c11;
                    }
                    f81Var = new f81(f81Var2.f7914a.concat(".lowerCase()"), cArr2);
                    if (!f81Var2.f7922i || f81Var.f7922i) {
                        break;
                        break;
                    }
                    byte[] bArr = f81Var.f7920g;
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                    for (int i12 = 65; i12 <= 90; i12++) {
                        int i13 = i12 | 32;
                        byte b10 = bArr[i12];
                        byte b11 = bArr[i13];
                        if (b10 == -1) {
                            bArrCopyOf[i12] = b11;
                        } else {
                            char c12 = (char) i12;
                            char c13 = (char) i13;
                            if (b11 != -1) {
                                throw new IllegalStateException(s80.L("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c12), Character.valueOf(c13)));
                            }
                            bArrCopyOf[i13] = b10;
                        }
                    }
                    f81Var = new f81(f81Var.f7914a.concat(".ignoreCase()"), f81Var.f7915b, bArrCopyOf, true);
                    break;
                }
                i4++;
            }
            j81VarC = f81Var == f81Var2 ? this : c(f81Var, this.f9324b);
            this.f9325c = j81VarC;
        }
        return j81VarC;
    }

    public final String g(int i4, byte[] bArr) {
        iz.X(0, i4, bArr.length);
        f81 f81Var = this.f9323a;
        int i10 = f81Var.f7919f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(f81Var.f7918e * yv0.q(i4, i10));
        try {
            a(sb2, bArr, i4);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final byte[] h(String str) {
        try {
            CharSequence charSequenceE = e(str);
            int length = (int) (((((long) this.f9323a.f7917d) * ((long) charSequenceE.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iB = b(bArr, charSequenceE);
            if (iB == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iB];
            System.arraycopy(bArr, 0, bArr2, 0, iB);
            return bArr2;
        } catch (i81 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final int hashCode() {
        return this.f9323a.hashCode() ^ Objects.hashCode(this.f9324b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        f81 f81Var = this.f9323a;
        sb2.append(f81Var);
        if (8 % f81Var.f7917d != 0) {
            Character ch2 = this.f9324b;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public j81(String str, String str2) {
        this(new f81(str, str2.toCharArray()), (Character) '=');
    }
}
