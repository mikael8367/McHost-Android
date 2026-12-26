package sg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends p {
    /* JADX WARN: Code duplicated, block: B:61:0x00b3 A[RETURN] */
    public static final boolean L(String str) {
        int i4;
        if (str.length() != 0) {
            int i10 = (str.charAt(0) == '-' || str.charAt(0) == '+') ? 1 : 0;
            int i11 = i10;
            while (i11 < str.length() && Character.isDigit(str.charAt(i11))) {
                i11++;
            }
            if (i11 != str.length()) {
                if (str.charAt(i11) == '.') {
                    i11++;
                    if (i11 != str.length()) {
                        while (i11 < str.length() && Character.isDigit(str.charAt(i11))) {
                            i11++;
                        }
                    } else if (i11 - i10 > 1) {
                        return true;
                    }
                }
                if (i11 != str.length()) {
                    if ((str.charAt(i11) == 'e' || str.charAt(i11) == 'E') && (i4 = i11 + 1) != str.length()) {
                        if (str.charAt(i4) == '+' || str.charAt(i4) == '-') {
                            i4 = i11 + 2;
                        }
                        if (i4 != str.length()) {
                            while (i4 < str.length() && Character.isDigit(str.charAt(i4))) {
                                i4++;
                            }
                            if (i4 == str.length()) {
                            }
                        }
                    }
                }
                return true;
            }
            if (i11 - i10 > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    public static final boolean M(String str) {
        char c10;
        boolean z2;
        boolean z8;
        int i4;
        boolean z10;
        String str2;
        boolean z11;
        boolean z12 = true;
        int length = str.length() - 1;
        int i10 = 0;
        while (true) {
            c10 = ' ';
            if (i10 > length || str.charAt(i10) > ' ') {
                break;
            }
            i10++;
        }
        if (i10 > length) {
            return false;
        }
        while (length > i10 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i10) == '+' || str.charAt(i10) == '-') {
            i10++;
        }
        if (i10 > length) {
            return false;
        }
        if (str.charAt(i10) != '0') {
            z2 = true;
            z8 = false;
        } else {
            int i11 = i10 + 1;
            if (i11 > length) {
                return true;
            }
            if ((str.charAt(i11) | ' ') == 120) {
                int i12 = i10 + 2;
                int i13 = i12;
                while (true) {
                    if (i13 > length) {
                        z2 = z12;
                        break;
                    }
                    char cCharAt = str.charAt(i13);
                    z2 = z12;
                    if (((cCharAt - '0') & 65535) >= 10 && (((cCharAt | ' ') - 97) & 65535) >= 6) {
                        break;
                    }
                    i13++;
                    z12 = z2;
                }
                boolean z13 = i12 != i13 ? z2 : false;
                if (i13 <= length) {
                    if (str.charAt(i13) == '.') {
                        int i14 = i13 + 1;
                        int i15 = i14;
                        while (i15 <= length) {
                            char cCharAt2 = str.charAt(i15);
                            char c11 = c10;
                            if (((cCharAt2 - '0') & 65535) >= 10 && (((cCharAt2 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i15++;
                            c10 = c11;
                        }
                        z11 = i14 != i15 ? z2 : false;
                        i13 = i15;
                    } else {
                        z11 = false;
                    }
                    if (z13 || z11) {
                        i10 = i13;
                    }
                    if (i10 != -1 || i10 > length) {
                        return false;
                    }
                    z8 = z2;
                }
                i10 = -1;
                if (i10 != -1) {
                }
                return false;
            }
            z2 = true;
            z8 = false;
        }
        if (!z8) {
            int i16 = i10;
            while (i16 <= length && ((str.charAt(i16) - '0') & 65535) < 10) {
                i16++;
            }
            boolean z14 = i10 != i16 ? z2 : false;
            if (i16 > length) {
                i10 = i16;
            } else {
                if (str.charAt(i16) == '.') {
                    int i17 = i16 + 1;
                    i4 = i17;
                    while (i4 <= length && ((str.charAt(i4) - '0') & 65535) < 10) {
                        i4++;
                    }
                    if (i17 != i4) {
                        z10 = z2;
                    }
                    if (!z14 || z10) {
                        i10 = i4;
                    } else {
                        if (length == i4 + 2) {
                            str2 = "NaN";
                        } else {
                            str2 = length == i4 + 7 ? "Infinity" : null;
                        }
                        i10 = (str2 != null && k.n0(str, str2, i4, false) == i4) ? length + 1 : -1;
                    }
                } else {
                    i4 = i16;
                }
                z10 = false;
                if (z14) {
                    i10 = i4;
                } else {
                    i10 = i4;
                }
            }
            if (i10 == -1) {
                return false;
            }
            if (i10 > length) {
                return z2;
            }
        }
        int i18 = i10 + 1;
        int iCharAt = str.charAt(i10) | ' ';
        if (iCharAt != (z8 ? 112 : 101)) {
            if (z8 || (!(iCharAt == 102 || iCharAt == 100) || i18 <= length)) {
                return false;
            }
            return z2;
        }
        if (i18 > length) {
            return false;
        }
        if ((str.charAt(i18) == '+' || str.charAt(i18) == '-') && (i18 = i10 + 2) > length) {
            return false;
        }
        while (i18 <= length && ((str.charAt(i18) - '0') & 65535) < 10) {
            i18++;
        }
        if (i18 > length) {
            return z2;
        }
        if (i18 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i18) | ' ';
        if (iCharAt2 == 102 || iCharAt2 == 100) {
            return z2;
        }
        return false;
    }

    public static Double N(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        try {
            if (M(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
