package sg;

import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends q {
    public static String O(byte[] bArr) {
        return new String(bArr, a.f32172a);
    }

    public static boolean P(String str, String suffix, boolean z2) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(suffix, "suffix");
        return !z2 ? str.endsWith(suffix) : S(str.length() - suffix.length(), 0, suffix.length(), str, suffix, true);
    }

    public static boolean R(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static boolean S(int i4, int i10, int i11, String str, String other, boolean z2) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(other, "other");
        return !z2 ? str.regionMatches(i4, other, i10, i11) : str.regionMatches(z2, i4, other, i10, i11);
    }

    public static String T(int i4, String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i4 + '.').toString());
        }
        if (i4 == 0) {
            return "";
        }
        int i10 = 1;
        if (i4 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i4];
            for (int i11 = 0; i11 < i4; i11++) {
                cArr[i11] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(str.length() * i4);
        if (1 <= i4) {
            while (true) {
                sb2.append((CharSequence) str);
                if (i10 == i4) {
                    break;
                }
                i10++;
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.m.c(string);
        return string;
    }

    public static String U(String str, char c10, char c11) {
        kotlin.jvm.internal.m.f(str, "<this>");
        String strReplace = str.replace(c10, c11);
        kotlin.jvm.internal.m.e(strReplace, "replace(...)");
        return strReplace;
    }

    public static String V(String str, String oldValue, String newValue) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(oldValue, "oldValue");
        kotlin.jvm.internal.m.f(newValue, "newValue");
        int iN0 = k.n0(str, oldValue, 0, false);
        if (iN0 < 0) {
            return str;
        }
        int length = oldValue.length();
        int i4 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i10 = 0;
        do {
            sb2.append((CharSequence) str, i10, iN0);
            sb2.append(newValue);
            i10 = iN0 + length;
            if (iN0 >= str.length()) {
                break;
            }
            iN0 = k.n0(str, oldValue, iN0 + i4, false);
        } while (iN0 > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public static String W(String str, String str2, String str3) {
        kotlin.jvm.internal.m.f(str, "<this>");
        int iQ0 = k.q0(str, str2, 0, false, 2);
        return iQ0 < 0 ? str : k.D0(str, iQ0, str2.length() + iQ0, str3).toString();
    }

    public static boolean X(String str, int i4, String str2, boolean z2) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return !z2 ? str.startsWith(str2, i4) : S(i4, 0, str2.length(), str, str2, z2);
    }

    public static boolean Y(String str, String prefix, boolean z2) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(prefix, "prefix");
        return !z2 ? str.startsWith(prefix) : S(0, 0, prefix.length(), str, prefix, z2);
    }

    public static Integer a0(String str) {
        boolean z2;
        int i4;
        int i10;
        kotlin.jvm.internal.m.f(str, "<this>");
        l3.i(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        int i12 = -2147483647;
        if (kotlin.jvm.internal.m.g(cCharAt, 48) < 0) {
            i4 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z2 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i12 = Integer.MIN_VALUE;
                z2 = true;
            }
        } else {
            z2 = false;
            i4 = 0;
        }
        int i13 = -59652323;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i11 < i13 && (i13 != -59652323 || i11 < (i13 = i12 / 10))) || (i10 = i11 * 10) < i12 + iDigit) {
                return null;
            }
            i11 = i10 - iDigit;
            i4++;
        }
        return z2 ? Integer.valueOf(i11) : Integer.valueOf(-i11);
    }

    public static Long b0(int i4, String str) {
        boolean z2;
        kotlin.jvm.internal.m.f(str, "<this>");
        l3.i(i4);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        long j = -9223372036854775807L;
        if (kotlin.jvm.internal.m.g(cCharAt, 48) < 0) {
            z2 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z2 = false;
                i10 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i10 = 1;
            }
        } else {
            z2 = false;
        }
        long j10 = 0;
        long j11 = -256204778801521550L;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), i4);
            if (iDigit < 0) {
                return null;
            }
            if (j10 < j11) {
                if (j11 != -256204778801521550L) {
                    return null;
                }
                j11 = j / ((long) i4);
                if (j10 < j11) {
                    return null;
                }
            }
            long j12 = j10 * ((long) i4);
            long j13 = iDigit;
            if (j12 < j + j13) {
                return null;
            }
            j10 = j12 - j13;
            i10++;
        }
        return z2 ? Long.valueOf(j10) : Long.valueOf(-j10);
    }

    public static Long c0(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return b0(10, str);
    }
}
