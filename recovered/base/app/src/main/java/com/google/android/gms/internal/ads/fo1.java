package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fo1 implements Closeable {
    public long D;
    public int E;
    public int[] F;
    public String[] H;
    public int[] I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringReader f8054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f8055b = new char[1024];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8056c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8057d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8058e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8059f = 0;
    public int C = 0;
    public int G = 1;

    public fo1(StringReader stringReader) {
        int[] iArr = new int[32];
        this.F = iArr;
        iArr[0] = 6;
        this.H = new String[32];
        this.I = new int[32];
        this.f8054a = stringReader;
    }

    public final String I() {
        String str;
        int iK = this.C;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 10) {
            str = n0();
        } else if (iK == 8) {
            str = m0('\'');
        } else if (iK == 9) {
            str = m0('\"');
        } else if (iK == 11) {
            str = null;
        } else if (iK == 15) {
            str = Long.toString(this.D);
        } else {
            if (iK != 16) {
                throw t0("a string");
            }
            str = new String(this.f8055b, this.f8056c, this.E);
            this.f8056c += this.E;
        }
        this.C = 0;
        int[] iArr = this.I;
        int i4 = this.G - 1;
        iArr[i4] = iArr[i4] + 1;
        return str;
    }

    public final String Q() {
        int i4 = this.f8058e + 1;
        int i10 = this.f8056c - this.f8059f;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i11 = 0; i11 < this.G; i11++) {
            int i12 = this.F[i11];
            switch (i12) {
                case 1:
                case 2:
                    int i13 = this.I[i11];
                    sb2.append('[');
                    sb2.append(i13);
                    sb2.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb2.append('.');
                    String str = this.H[i11];
                    if (str != null) {
                        sb2.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(s.f0.m(i12, "Unknown scope value: ", new StringBuilder(String.valueOf(i12).length() + 21)));
            }
        }
        int i14 = i10 + 1;
        String string = sb2.toString();
        int length = String.valueOf(i4).length();
        int length2 = String.valueOf(i14).length();
        StringBuilder sb3 = new StringBuilder(string.length() + length2 + length + 17 + 6);
        a4.a.t(sb3, " at line ", i4, " column ", i14);
        return l.c.n(sb3, " path ", string);
    }

    public final int X() {
        int iK = this.C;
        if (iK == 0) {
            iK = k();
        }
        switch (iK) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.C = 0;
        this.F[0] = 8;
        this.G = 1;
        this.f8054a.close();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014a  */
    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:144:0x01af  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x01d3 A[DONT_INVERT, PHI: r9
      0x01d3: PHI (r9v20 char) = (r9v10 char), (r9v21 char) binds: [B:142:0x01ab, B:148:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:160:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:173:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:175:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:178:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:183:0x0203 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:184:0x0204  */
    /* JADX WARN: Code duplicated, block: B:186:0x020e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0212  */
    /* JADX WARN: Code duplicated, block: B:190:0x0218 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:236:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x011c  */
    /* JADX WARN: Code duplicated, block: B:92:0x012d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0134  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0142 A[PHI: r1 r3
      0x0142: PHI (r1v30 int) = (r1v29 int), (r1v44 int) binds: [B:91:0x012b, B:98:0x013e] A[DONT_GENERATE, DONT_INLINE]
      0x0142: PHI (r3v9 int) = (r3v8 int), (r3v10 int) binds: [B:91:0x012b, B:98:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01c0, code lost:
    
        if (r6 == false) goto L156;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int k() {
        /*
            Method dump skipped, instruction units count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.fo1.k():int");
    }

    public final boolean l0(char c10) throws androidx.datastore.preferences.protobuf.l {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        r0();
        throw null;
    }

    public final String m0(char c10) {
        char[] cArr;
        int i4;
        StringBuilder sb2 = null;
        do {
            int i10 = this.f8056c;
            int i11 = this.f8057d;
            int i12 = i10;
            while (true) {
                cArr = this.f8055b;
                if (i10 < i11) {
                    int i13 = i10 + 1;
                    char c11 = cArr[i10];
                    if (c11 == c10) {
                        int i14 = (i13 - i12) - 1;
                        this.f8056c = i13;
                        if (sb2 == null) {
                            return new String(cArr, i12, i14);
                        }
                        sb2.append(cArr, i12, i14);
                        return sb2.toString();
                    }
                    char c12 = '\n';
                    if (c11 == '\\') {
                        int i15 = i13 - i12;
                        int i16 = i15 - 1;
                        this.f8056c = i13;
                        if (sb2 == null) {
                            sb2 = new StringBuilder(Math.max(i15 + i15, 16));
                        }
                        sb2.append(cArr, i12, i16);
                        if (this.f8056c == this.f8057d && !p0(1)) {
                            s0("Unterminated escape sequence");
                            throw null;
                        }
                        int i17 = this.f8056c;
                        int i18 = i17 + 1;
                        this.f8056c = i18;
                        char c13 = cArr[i17];
                        if (c13 != '\n') {
                            if (c13 != '\"' && c13 != '\'' && c13 != '/' && c13 != '\\') {
                                if (c13 == 'b') {
                                    c12 = '\b';
                                } else if (c13 == 'f') {
                                    c12 = '\f';
                                } else if (c13 != 'n') {
                                    if (c13 == 'r') {
                                        c12 = '\r';
                                    } else if (c13 == 't') {
                                        c12 = '\t';
                                    } else {
                                        if (c13 != 'u') {
                                            s0("Invalid escape sequence");
                                            throw null;
                                        }
                                        if (i17 + 5 > this.f8057d && !p0(4)) {
                                            s0("Unterminated escape sequence");
                                            throw null;
                                        }
                                        int i19 = this.f8056c;
                                        int i20 = i19 + 4;
                                        int i21 = 0;
                                        while (i19 < i20) {
                                            int i22 = i21 << 4;
                                            char c14 = cArr[i19];
                                            if (c14 >= '0' && c14 <= '9') {
                                                i4 = c14 - '0';
                                            } else if (c14 >= 'a' && c14 <= 'f') {
                                                i4 = c14 - 'W';
                                            } else {
                                                if (c14 < 'A' || c14 > 'F') {
                                                    s0("Malformed Unicode escape \\u".concat(new String(cArr, this.f8056c, 4)));
                                                    throw null;
                                                }
                                                i4 = c14 - '7';
                                            }
                                            i21 = i4 + i22;
                                            i19++;
                                        }
                                        this.f8056c += 4;
                                        c12 = (char) i21;
                                    }
                                }
                            }
                            sb2.append(c12);
                            i12 = this.f8056c;
                            i11 = this.f8057d;
                            i10 = i12;
                        } else {
                            this.f8058e++;
                            this.f8059f = i18;
                        }
                        c12 = c13;
                        sb2.append(c12);
                        i12 = this.f8056c;
                        i11 = this.f8057d;
                        i10 = i12;
                    } else {
                        if (c11 == '\n') {
                            this.f8058e++;
                            this.f8059f = i13;
                        }
                        i10 = i13;
                    }
                }
            }
            int i23 = i10 - i12;
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max(i23 + i23, 16));
            }
            sb2.append(cArr, i12, i23);
            this.f8056c = i10;
        } while (p0(1));
        s0("Unterminated string");
        throw null;
    }

    public final String n0() {
        char[] cArr;
        String string;
        int i4 = 0;
        int i10 = 0;
        StringBuilder sb2 = null;
        while (true) {
            int i11 = this.f8056c + i10;
            int i12 = this.f8057d;
            cArr = this.f8055b;
            if (i11 < i12) {
                char c10 = cArr[i11];
                if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                    if (c10 != '#') {
                        if (c10 != ',') {
                            if (c10 != '/' && c10 != '=') {
                                if (c10 != '{' && c10 != '}' && c10 != ':') {
                                    if (c10 != ';') {
                                        switch (c10) {
                                            case '[':
                                            case ']':
                                                break;
                                            case '\\':
                                                break;
                                            default:
                                                i10++;
                                                continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    r0();
                    throw null;
                }
                i4 = i10;
            } else if (i10 >= 1024) {
                if (sb2 == null) {
                    sb2 = new StringBuilder(Math.max(i10, 16));
                }
                sb2.append(cArr, this.f8056c, i10);
                this.f8056c += i10;
                if (p0(1)) {
                    i10 = 0;
                }
            } else if (!p0(i10 + 1)) {
                i4 = i10;
            }
        }
        if (sb2 == null) {
            string = new String(cArr, this.f8056c, i4);
        } else {
            sb2.append(cArr, this.f8056c, i4);
            string = sb2.toString();
        }
        this.f8056c += i4;
        return string;
    }

    public final void o0(int i4) {
        int i10 = this.G;
        if (i10 - 1 >= 1280) {
            String strQ = Q();
            throw new androidx.datastore.preferences.protobuf.l(l.c.n(new StringBuilder(strQ.length() + 26), "Nesting limit 1280 reached", strQ));
        }
        int[] iArr = this.F;
        if (i10 == iArr.length) {
            int i11 = i10 + i10;
            this.F = Arrays.copyOf(iArr, i11);
            this.I = Arrays.copyOf(this.I, i11);
            this.H = (String[]) Arrays.copyOf(this.H, i11);
        }
        int[] iArr2 = this.F;
        int i12 = this.G;
        this.G = i12 + 1;
        iArr2[i12] = i4;
    }

    public final boolean p0(int i4) throws IOException {
        int i10;
        int i11 = this.f8059f;
        int i12 = this.f8056c;
        this.f8059f = i11 - i12;
        int i13 = this.f8057d;
        char[] cArr = this.f8055b;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.f8057d = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.f8057d = 0;
        }
        this.f8056c = 0;
        do {
            int i15 = this.f8057d;
            int i16 = this.f8054a.read(cArr, i15, 1024 - i15);
            if (i16 == -1) {
                return false;
            }
            i10 = this.f8057d + i16;
            this.f8057d = i10;
            if (this.f8058e == 0 && this.f8059f == 0 && i10 > 0 && cArr[0] == 65279) {
                this.f8056c++;
                this.f8059f = 1;
                i4++;
            }
        } while (i10 < i4);
        return true;
    }

    public final int q0(boolean z2) throws IOException {
        int i4 = this.f8056c;
        int i10 = this.f8057d;
        while (true) {
            if (i4 == i10) {
                this.f8056c = i4;
                if (!p0(1)) {
                    if (z2) {
                        throw new EOFException("End of input".concat(Q()));
                    }
                    return -1;
                }
                i4 = this.f8056c;
                i10 = this.f8057d;
            }
            int i11 = i4 + 1;
            char c10 = this.f8055b[i4];
            if (c10 == '\n') {
                this.f8058e++;
                this.f8059f = i11;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 != '/') {
                    if (c10 != '#') {
                        this.f8056c = i11;
                        return c10;
                    }
                    this.f8056c = i11;
                    r0();
                    throw null;
                }
                this.f8056c = i11;
                if (i11 == i10) {
                    this.f8056c = i4;
                    boolean zP0 = p0(2);
                    this.f8056c++;
                    if (!zP0) {
                        return 47;
                    }
                }
                r0();
                throw null;
            }
            i4 = i11;
        }
    }

    public final void r0() throws androidx.datastore.preferences.protobuf.l {
        s0("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    public final void s0(String str) throws androidx.datastore.preferences.protobuf.l {
        String strQ = Q();
        throw new androidx.datastore.preferences.protobuf.l(a4.a.j(new StringBuilder(str.length() + strQ.length() + 79), str, strQ, "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json"));
    }

    public final IllegalStateException t0(String str) {
        int iX = X();
        String strA = an1.a(X());
        String strQ = Q();
        int iC = a4.a.c(str.length() + 18, strQ.length(), strA);
        String strConcat = "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iX == 9 ? "adapter-not-null-safe" : "unexpected-json-structure");
        StringBuilder sb2 = new StringBuilder(strConcat.length() + iC + 5);
        a4.a.u(sb2, "Expected ", str, " but was ", strA);
        return new IllegalStateException(a4.a.j(sb2, strQ, "\nSee ", strConcat));
    }

    public final String toString() {
        return fo1.class.getSimpleName().concat(Q());
    }
}
