package sg;

import af.d0;
import cf.l3;
import cf.nj;
import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import l0.g2;
import s.f0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k extends r {
    public static final boolean A0(CharSequence charSequence, int i4, CharSequence other, int i10, int i11, boolean z2) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(other, "other");
        if (i10 < 0 || i4 < 0 || i4 > charSequence.length() - i11 || i10 > other.length() - i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!l3.u(charSequence.charAt(i4 + i12), other.charAt(i10 + i12), z2)) {
                return false;
            }
        }
        return true;
    }

    public static String B0(String str, String prefix) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(prefix, "prefix");
        if (!I0(prefix, str)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String C0(String str, String str2) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (!i0(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static StringBuilder D0(CharSequence charSequence, int i4, int i10, CharSequence replacement) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(replacement, "replacement");
        if (i10 < i4) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.i(i10, i4, "End index (", ") is less than start index (", ")."));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence, 0, i4);
        sb2.append(replacement);
        sb2.append(charSequence, i10, charSequence.length());
        return sb2;
    }

    public static final void E0(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List F0(CharSequence charSequence, String str, int i4) {
        E0(i4);
        int iN0 = n0(charSequence, str, 0, false);
        if (iN0 == -1 || i4 == 1) {
            return th.E(charSequence.toString());
        }
        boolean z2 = i4 > 0;
        int i10 = 10;
        if (z2 && i4 <= 10) {
            i10 = i4;
        }
        ArrayList arrayList = new ArrayList(i10);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iN0).toString());
            length = str.length() + iN0;
            if (z2 && arrayList.size() == i4 - 1) {
                break;
            }
            iN0 = n0(charSequence, str, length, false);
        } while (iN0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List G0(CharSequence charSequence, char[] cArr, int i4) {
        int i10 = (i4 & 4) != 0 ? 0 : 2;
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        if (cArr.length == 1) {
            return F0(charSequence, String.valueOf(cArr[0]), i10);
        }
        E0(i10);
        g2 g2Var = new g2(new c(charSequence, i10, new d0(cArr, 16)), 1);
        ArrayList arrayList = new ArrayList(wf.n.T(g2Var, 10));
        Iterator it = g2Var.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            pg.g range = (pg.g) bVar.next();
            kotlin.jvm.internal.m.f(range, "range");
            arrayList.add(charSequence.subSequence(range.f29947a, range.f29948b + 1).toString());
        }
    }

    public static List H0(CharSequence charSequence, String[] strArr) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return F0(charSequence, str, 0);
            }
        }
        E0(0);
        g2 g2Var = new g2(new c(charSequence, 0, new ef.g(wf.l.r(strArr), 2, (byte) 0)), 1);
        ArrayList arrayList = new ArrayList(wf.n.T(g2Var, 10));
        Iterator it = g2Var.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            pg.g range = (pg.g) bVar.next();
            kotlin.jvm.internal.m.f(range, "range");
            arrayList.add(charSequence.subSequence(range.f29947a, range.f29948b + 1).toString());
        }
    }

    public static boolean I0(CharSequence prefix, String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(prefix, "prefix");
        return prefix instanceof String ? r.Y(str, (String) prefix, false) : A0(str, 0, prefix, 0, prefix.length(), false);
    }

    public static boolean J0(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return str.length() > 0 && l3.u(str.charAt(0), '/', false);
    }

    public static String K0(char c10, String str, String missingDelimiterValue) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iP0 = p0(str, c10, 0, 6);
        if (iP0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iP0 + 1, str.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String L0(String str, String delimiter, String str2) {
        kotlin.jvm.internal.m.f(delimiter, "delimiter");
        int iQ0 = q0(str, delimiter, 0, false, 6);
        if (iQ0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(delimiter.length() + iQ0, str.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String M0(char c10, String str, String missingDelimiterValue) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iU0 = u0(str, c10, 0, 6);
        if (iU0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iU0 + 1, str.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String O0(String missingDelimiterValue, String str) {
        kotlin.jvm.internal.m.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iV0 = v0(missingDelimiterValue, 6, str);
        if (iV0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(str.length() + iV0, missingDelimiterValue.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String P0(String missingDelimiterValue, char c10) {
        kotlin.jvm.internal.m.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iP0 = p0(missingDelimiterValue, c10, 0, 6);
        if (iP0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iP0);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String Q0(String missingDelimiterValue, String str) {
        kotlin.jvm.internal.m.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iQ0 = q0(missingDelimiterValue, str, 0, false, 6);
        if (iQ0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iQ0);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String R0(char c10, String str, String missingDelimiterValue) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iU0 = u0(str, c10, 0, 6);
        if (iU0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iU0);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String S0(String missingDelimiterValue, String str) {
        kotlin.jvm.internal.m.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iV0 = v0(missingDelimiterValue, 6, str);
        if (iV0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iV0);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String T0(int i4, String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Requested character count ", i4, " is less than zero.").toString());
        }
        int length = str.length();
        if (i4 > length) {
            i4 = length;
        }
        String strSubstring = str.substring(0, i4);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String U0(int i4, String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Requested character count ", i4, " is less than zero.").toString());
        }
        int length = str.length();
        if (i4 > length) {
            i4 = length;
        }
        String strSubstring = str.substring(length - i4);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence V0(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i4 = 0;
        boolean z2 = false;
        while (i4 <= length) {
            boolean zF = l3.F(charSequence.charAt(!z2 ? i4 : length));
            if (z2) {
                if (!zF) {
                    break;
                }
                length--;
            } else if (zF) {
                i4++;
            } else {
                z2 = true;
            }
        }
        return charSequence.subSequence(i4, length + 1);
    }

    public static String W0(String str, char... cArr) {
        kotlin.jvm.internal.m.f(str, "<this>");
        int length = str.length() - 1;
        int i4 = 0;
        boolean z2 = false;
        while (i4 <= length) {
            boolean zU = wf.l.u(cArr, str.charAt(!z2 ? i4 : length));
            if (z2) {
                if (!zU) {
                    break;
                }
                length--;
            } else if (zU) {
                i4++;
            } else {
                z2 = true;
            }
        }
        return str.subSequence(i4, length + 1).toString();
    }

    public static CharSequence X0(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i4 = length - 1;
            if (!l3.F(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i4 < 0) {
                return "";
            }
            length = i4;
        }
    }

    public static String Y0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.m.f(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i4 = length - 1;
            if (!wf.l.u(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i4 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i4;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence Z0(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (!l3.F(str.charAt(i4))) {
                return str.subSequence(i4, str.length());
            }
        }
        return "";
    }

    public static String a1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.m.f(str, "<this>");
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (!wf.l.u(cArr, str.charAt(i4))) {
                charSequenceSubSequence = str.subSequence(i4, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    public static ArrayList d0(CharSequence charSequence, int i4) {
        nj.e(i4, i4);
        int length = charSequence.length();
        int i10 = 0;
        ArrayList arrayList = new ArrayList((length / i4) + (length % i4 == 0 ? 0 : 1));
        while (i10 >= 0 && i10 < length) {
            int i11 = i10 + i4;
            CharSequence it = charSequence.subSequence(i10, (i11 < 0 || i11 > length) ? length : i11);
            kotlin.jvm.internal.m.f(it, "it");
            arrayList.add(it.toString());
            i10 = i11;
        }
        return arrayList;
    }

    public static boolean e0(CharSequence charSequence, CharSequence other, boolean z2) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(other, "other");
        if (other instanceof String) {
            if (q0(charSequence, (String) other, 0, z2, 2) >= 0) {
                return true;
            }
        } else if (o0(charSequence, other, 0, charSequence.length(), z2, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean f0(CharSequence charSequence, char c10) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return p0(charSequence, c10, 0, 2) >= 0;
    }

    public static String g0(int i4, String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Requested character count ", i4, " is less than zero.").toString());
        }
        int length = str.length();
        if (i4 > length) {
            i4 = length;
        }
        String strSubstring = str.substring(i4);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String h0(int i4, String str) {
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Requested character count ", i4, " is less than zero.").toString());
        }
        int length = str.length() - i4;
        if (length < 0) {
            length = 0;
        }
        return T0(length, str);
    }

    public static boolean i0(CharSequence charSequence, String str) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return charSequence instanceof String ? r.P((String) charSequence, str, false) : A0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean j0(String str, char c10) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return str.length() > 0 && l3.u(str.charAt(m0(str)), c10, false);
    }

    public static char k0(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (str.length() != 0) {
            return str.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static Character l0(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (str.length() == 0) {
            return null;
        }
        return Character.valueOf(str.charAt(0));
    }

    public static int m0(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int n0(CharSequence charSequence, String string, int i4, boolean z2) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(string, "string");
        return (z2 || !(charSequence instanceof String)) ? o0(charSequence, string, i4, charSequence.length(), z2, false) : ((String) charSequence).indexOf(string, i4);
    }

    public static final int o0(CharSequence charSequence, CharSequence charSequence2, int i4, int i10, boolean z2, boolean z8) {
        pg.e eVar;
        if (z8) {
            int iM0 = m0(charSequence);
            if (i4 > iM0) {
                i4 = iM0;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            eVar = new pg.e(i4, i10, -1);
        } else {
            if (i4 < 0) {
                i4 = 0;
            }
            int length = charSequence.length();
            if (i10 > length) {
                i10 = length;
            }
            eVar = new pg.g(i4, i10, 1);
        }
        boolean z10 = charSequence instanceof String;
        int i11 = eVar.f29949c;
        int i12 = eVar.f29948b;
        int i13 = eVar.f29947a;
        if (!z10 || !(charSequence2 instanceof String)) {
            boolean z11 = z2;
            if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z12 = z11;
                    z11 = z12;
                    if (A0(charSequence4, 0, charSequence3, i13, charSequence2.length(), z12)) {
                        return i13;
                    }
                    if (i13 != i12) {
                        i13 += i11;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
            int i14 = i13;
            while (true) {
                String str = (String) charSequence2;
                boolean z13 = z2;
                if (r.S(0, i14, str.length(), str, (String) charSequence, z13)) {
                    return i14;
                }
                if (i14 != i12) {
                    i14 += i11;
                    z2 = z13;
                }
            }
        }
        return -1;
    }

    public static int p0(CharSequence charSequence, char c10, int i4, int i10) {
        if ((i10 & 2) != 0) {
            i4 = 0;
        }
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return !(charSequence instanceof String) ? r0(charSequence, new char[]{c10}, i4, false) : ((String) charSequence).indexOf(c10, i4);
    }

    public static /* synthetic */ int q0(CharSequence charSequence, String str, int i4, boolean z2, int i10) {
        if ((i10 & 2) != 0) {
            i4 = 0;
        }
        if ((i10 & 4) != 0) {
            z2 = false;
        }
        return n0(charSequence, str, i4, z2);
    }

    public static final int r0(CharSequence charSequence, char[] cArr, int i4, boolean z2) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        if (!z2 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(wf.l.Q(cArr), i4);
        }
        if (i4 < 0) {
            i4 = 0;
        }
        int iM0 = m0(charSequence);
        if (i4 > iM0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i4);
            for (char c10 : cArr) {
                if (l3.u(c10, cCharAt, z2)) {
                    return i4;
                }
            }
            if (i4 == iM0) {
                return -1;
            }
            i4++;
        }
    }

    public static boolean s0(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        for (int i4 = 0; i4 < charSequence.length(); i4++) {
            if (!l3.F(charSequence.charAt(i4))) {
                return false;
            }
        }
        return true;
    }

    public static char t0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(m0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int u0(CharSequence charSequence, char c10, int i4, int i10) {
        if ((i10 & 2) != 0) {
            i4 = m0(charSequence);
        }
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c10, i4);
        }
        char[] cArr = {c10};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(wf.l.Q(cArr), i4);
        }
        int iM0 = m0(charSequence);
        if (i4 > iM0) {
            i4 = iM0;
        }
        while (-1 < i4) {
            if (l3.u(cArr[0], charSequence.charAt(i4), false)) {
                return i4;
            }
            i4--;
        }
        return -1;
    }

    public static int v0(String str, int i4, String string) {
        int iM0 = (i4 & 2) != 0 ? m0(str) : 0;
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(string, "string");
        return str.lastIndexOf(string, iM0);
    }

    public static hg.n w0(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return new hg.n(charSequence, 4);
    }

    public static List x0(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return rg.l.K(w0(str));
    }

    public static String y0(int i4, String str) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Desired length ", i4, " is less than zero."));
        }
        if (i4 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i4);
            sb2.append((CharSequence) str);
            int length = i4 - str.length();
            int i10 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append(' ');
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
            charSequenceSubSequence = sb2;
        }
        return charSequenceSubSequence.toString();
    }

    public static String z0(int i4, String str) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Desired length ", i4, " is less than zero."));
        }
        if (i4 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i4);
            int length = i4 - str.length();
            int i10 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append('0');
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
            sb2.append((CharSequence) str);
            charSequenceSubSequence = sb2;
        }
        return charSequenceSubSequence.toString();
    }
}
