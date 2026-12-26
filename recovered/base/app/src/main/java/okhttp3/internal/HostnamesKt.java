package okhttp3.internal;

import a4.a;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.m;
import ph.h;
import sg.k;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HostnamesKt {
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac A[LOOP:1: B:54:0x00a0->B:57:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 A[EDGE_INSN: B:79:0x00b2->B:58:0x00b2 BREAK  A[LOOP:1: B:54:0x00a0->B:57:0x00ac], SYNTHETIC] */
    public static final InetAddress a(int i4, int i10, String str) {
        int i11;
        int i12;
        int iQ;
        byte[] bArr = new byte[16];
        int i13 = i4;
        int i14 = 0;
        int i15 = -1;
        int i16 = -1;
        while (i13 < i10) {
            if (i14 == 16) {
                return null;
            }
            int i17 = i13 + 2;
            if (i17 <= i10 && r.X(str, i13, "::", false)) {
                if (i15 != -1) {
                    return null;
                }
                i14 += 2;
                i15 = i14;
                if (i17 == i10) {
                    break;
                }
                i16 = i17;
                i11 = 0;
                i13 = i16;
                while (i13 < i10) {
                    iQ = Util.q(str.charAt(i13));
                    if (iQ != -1) {
                        break;
                        break;
                    }
                    i11 = (i11 << 4) + iQ;
                    i13++;
                }
                i12 = i13 - i16;
                return i12 == 0 ? null : null;
            }
            if (i14 != 0) {
                if (!r.X(str, i13, ":", false)) {
                    if (!r.X(str, i13, ".", false)) {
                        return null;
                    }
                    int i18 = i14 - 2;
                    int i19 = i18;
                    while (i16 < i10) {
                        if (i19 == 16) {
                            return null;
                        }
                        if (i19 != i18) {
                            if (str.charAt(i16) != '.') {
                                return null;
                            }
                            i16++;
                        }
                        int i20 = 0;
                        int i21 = i16;
                        while (i21 < i10) {
                            char cCharAt = str.charAt(i21);
                            if (m.g(cCharAt, 48) < 0 || m.g(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i20 == 0 && i16 != i21) || (i20 = ((i20 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i21++;
                        }
                        if (i21 - i16 == 0) {
                            return null;
                        }
                        bArr[i19] = (byte) i20;
                        i19++;
                        i16 = i21;
                    }
                    if (i19 != i14 + 2) {
                        return null;
                    }
                    i14 += 2;
                    break;
                }
                i13++;
            }
            i16 = i13;
            i11 = 0;
            i13 = i16;
            while (i13 < i10) {
                iQ = Util.q(str.charAt(i13));
                if (iQ != -1) {
                    break;
                }
                i11 = (i11 << 4) + iQ;
                i13++;
            }
            i12 = i13 - i16;
            if (i12 == 0 && i12 <= 4) {
                int i22 = i14 + 1;
                bArr[i14] = (byte) (255 & (i11 >>> 8));
                i14 += 2;
                bArr[i22] = (byte) (i11 & 255);
            }
        }
        if (i14 != 16) {
            if (i15 == -1) {
                return null;
            }
            int i23 = i14 - i15;
            System.arraycopy(bArr, i15, bArr, 16 - i23, i23);
            Arrays.fill(bArr, i15, (16 - i14) + i15, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static final String b(String str) {
        m.f(str, "<this>");
        int i4 = 0;
        int i10 = -1;
        if (!k.e0(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                m.e(ascii, "toASCII(host)");
                Locale US = Locale.US;
                m.e(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                m.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = lowerCase.charAt(i11);
                    if (m.g(cCharAt, 31) <= 0 || m.g(cCharAt, 127) >= 0 || k.p0(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressA = (r.Y(str, "[", false) && r.P(str, "]", false)) ? a(1, str.length() - 1, str) : a(0, str.length(), str);
        if (inetAddressA == null) {
            return null;
        }
        byte[] address = inetAddressA.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressA.getHostAddress();
            }
            throw new AssertionError(a.f('\'', "Invalid IPv6 address: '", str));
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < address.length) {
            int i14 = i12;
            while (i14 < 16 && address[i14] == 0 && address[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        h hVar = new h();
        while (i4 < address.length) {
            if (i4 == i10) {
                hVar.A0(58);
                i4 += i13;
                if (i4 == 16) {
                    hVar.A0(58);
                }
            } else {
                if (i4 > 0) {
                    hVar.A0(58);
                }
                byte b10 = address[i4];
                byte[] bArr = Util.f29067a;
                hVar.B0(((b10 & 255) << 8) | (address[i4 + 1] & 255));
                i4 += 2;
            }
        }
        return hVar.Z();
    }
}
