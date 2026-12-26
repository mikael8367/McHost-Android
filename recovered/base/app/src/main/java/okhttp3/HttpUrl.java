package okhttp3;

import a4.a;
import cf.l3;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import pg.e;
import ph.h;
import sg.k;
import sg.r;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpUrl {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Companion f28952k = new Companion(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f28953l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f28959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f28960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f28961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f28962i;
    public final boolean j;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Companion f28963i = new Companion(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f28964a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f28967d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f28969f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList f28970g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f28971h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f28965b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f28966c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f28968e = -1;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(int i4) {
                this();
            }

            private Companion() {
            }
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.f28969f = arrayList;
            arrayList.add("");
        }

        public final void a(String name, String str) {
            m.f(name, "name");
            if (this.f28970g == null) {
                this.f28970g = new ArrayList();
            }
            ArrayList arrayList = this.f28970g;
            m.c(arrayList);
            Companion companion = HttpUrl.f28952k;
            arrayList.add(Companion.a(companion, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219));
            ArrayList arrayList2 = this.f28970g;
            m.c(arrayList2);
            arrayList2.add(str != null ? Companion.a(companion, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 219) : null);
        }

        public final HttpUrl b() {
            ArrayList arrayList;
            String str = this.f28964a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            Companion companion = HttpUrl.f28952k;
            String strF = Companion.f(companion, this.f28965b, 0, 0, 7);
            String strF2 = Companion.f(companion, this.f28966c, 0, 0, 7);
            String str2 = this.f28967d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iB = this.f28968e;
            if (iB == -1) {
                String str3 = this.f28964a;
                m.c(str3);
                companion.getClass();
                iB = Companion.b(str3);
            }
            ArrayList arrayList2 = this.f28969f;
            ArrayList arrayList3 = new ArrayList(n.T(arrayList2, 10));
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                arrayList3.add(Companion.f(HttpUrl.f28952k, (String) obj, 0, 0, 7));
            }
            ArrayList arrayList4 = this.f28970g;
            if (arrayList4 != null) {
                arrayList = new ArrayList(n.T(arrayList4, 10));
                int size2 = arrayList4.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayList4.get(i10);
                    i10++;
                    String str4 = (String) obj2;
                    arrayList.add(str4 != null ? Companion.f(HttpUrl.f28952k, str4, 0, 0, 3) : null);
                }
            } else {
                arrayList = null;
            }
            String str5 = this.f28971h;
            return new HttpUrl(str, strF, strF2, str2, iB, arrayList3, arrayList, str5 != null ? Companion.f(HttpUrl.f28952k, str5, 0, 0, 7) : null, toString());
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0082  */
        public final void c(HttpUrl httpUrl, String str) throws EOFException {
            int i4;
            int iF;
            ArrayList arrayList;
            int i10;
            int i11;
            ArrayList arrayList2;
            int i12;
            ArrayList arrayList3;
            char cCharAt;
            String input = str;
            m.f(input, "input");
            byte[] bArr = Util.f29067a;
            int iM = Util.m(0, input.length(), input);
            int iN = Util.n(iM, input.length(), input);
            f28963i.getClass();
            if (iN - iM < 2) {
                i4 = -1;
                break;
            }
            char cCharAt2 = input.charAt(iM);
            if ((m.g(cCharAt2, 97) < 0 || m.g(cCharAt2, 122) > 0) && (m.g(cCharAt2, 65) < 0 || m.g(cCharAt2, 90) > 0)) {
                i4 = -1;
                break;
            }
            i4 = iM + 1;
            while (true) {
                if (i4 < iN) {
                    char cCharAt3 = input.charAt(i4);
                    if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                        if (cCharAt3 != ':') {
                            break;
                        } else {
                            break;
                        }
                    }
                    i4++;
                }
                i4 = -1;
                break;
            }
            if (i4 == -1) {
                if (httpUrl == null) {
                    throw new IllegalArgumentException(c.h("Expected URL scheme 'http' or 'https' but no scheme was found for ", input.length() > 6 ? k.T0(6, input).concat("...") : input));
                }
                this.f28964a = httpUrl.f28954a;
            } else if (r.X(input, iM, "https:", true)) {
                this.f28964a = HttpRequest.DEFAULT_SCHEME;
                iM += 6;
            } else {
                if (!r.X(input, iM, "http:", true)) {
                    StringBuilder sb2 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = input.substring(0, i4);
                    m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(strSubstring);
                    sb2.append('\'');
                    throw new IllegalArgumentException(sb2.toString());
                }
                this.f28964a = "http";
                iM += 5;
            }
            int i13 = 0;
            for (int i14 = iM; i14 < iN && ((cCharAt = input.charAt(i14)) == '\\' || cCharAt == '/'); i14++) {
                i13++;
            }
            char c10 = '?';
            ArrayList arrayList4 = this.f28969f;
            char c11 = '#';
            if (i13 >= 2 || httpUrl == null || !m.a(httpUrl.f28954a, this.f28964a)) {
                int i15 = iM + i13;
                boolean z2 = false;
                boolean z8 = false;
                while (true) {
                    iF = Util.f(input, i15, iN, "@/\\?#");
                    byte bCharAt = iF != iN ? input.charAt(iF) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c11 || bCharAt == 47 || bCharAt == 92 || bCharAt == c10) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z2) {
                            arrayList2 = arrayList4;
                            i12 = iF;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f28966c);
                            sb3.append("%40");
                            input = str;
                            sb3.append(Companion.a(HttpUrl.f28952k, input, i15, i12, " \"':;<=>@[]^`{}|/\\?#", 240));
                            this.f28966c = sb3.toString();
                        } else {
                            ArrayList arrayList5 = arrayList4;
                            int iE = Util.e(input, ':', i15, iF);
                            Companion companion = HttpUrl.f28952k;
                            arrayList2 = arrayList5;
                            String strA = Companion.a(companion, input, i15, iE, " \"':;<=>@[]^`{}|/\\?#", 240);
                            if (z8) {
                                strA = a.j(new StringBuilder(), this.f28965b, "%40", strA);
                            }
                            this.f28965b = strA;
                            if (iE != iF) {
                                int i16 = iE + 1;
                                i12 = iF;
                                this.f28966c = Companion.a(companion, str, i16, i12, " \"':;<=>@[]^`{}|/\\?#", 240);
                                z2 = true;
                            } else {
                                i12 = iF;
                            }
                            input = str;
                            z8 = true;
                        }
                        i15 = i12 + 1;
                        arrayList4 = arrayList2;
                        c10 = '?';
                        c11 = '#';
                    }
                }
                int i17 = i15;
                arrayList = arrayList4;
                int i18 = i17;
                while (true) {
                    if (i18 >= iF) {
                        i10 = iF;
                        break;
                    }
                    char cCharAt4 = input.charAt(i18);
                    if (cCharAt4 != '[') {
                        if (cCharAt4 == ':') {
                            i10 = i18;
                            break;
                        }
                    } else {
                        do {
                            i18++;
                            if (i18 >= iF) {
                                break;
                            }
                        } while (input.charAt(i18) != ']');
                    }
                    i18++;
                }
                int i19 = i10 + 1;
                if (i19 < iF) {
                    Companion companion2 = HttpUrl.f28952k;
                    this.f28967d = HostnamesKt.b(Companion.f(companion2, input, i17, i10, 4));
                    try {
                        i11 = Integer.parseInt(Companion.a(companion2, input, i19, iF, "", 248));
                        if (1 > i11 || i11 >= 65536) {
                            i11 = -1;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    this.f28968e = i11;
                    if (i11 == -1) {
                        StringBuilder sb4 = new StringBuilder("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i19, iF);
                        m.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb4.append(strSubstring2);
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                } else {
                    this.f28967d = HostnamesKt.b(Companion.f(HttpUrl.f28952k, input, i17, i10, 4));
                    String str2 = this.f28964a;
                    m.c(str2);
                    this.f28968e = Companion.b(str2);
                }
                if (this.f28967d == null) {
                    StringBuilder sb5 = new StringBuilder("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i17, i10);
                    m.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb5.append(strSubstring3);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                iM = iF;
            } else {
                this.f28965b = httpUrl.e();
                this.f28966c = httpUrl.a();
                this.f28967d = httpUrl.f28957d;
                this.f28968e = httpUrl.f28958e;
                arrayList4.clear();
                arrayList4.addAll(httpUrl.c());
                if (iM == iN || input.charAt(iM) == '#') {
                    String strD = httpUrl.d();
                    this.f28970g = strD != null ? Companion.g(Companion.a(HttpUrl.f28952k, strD, 0, 0, " \"'<>#", 211)) : null;
                }
                arrayList = arrayList4;
            }
            int iF2 = Util.f(input, iM, iN, "?#");
            if (iM != iF2) {
                char cCharAt5 = input.charAt(iM);
                if (cCharAt5 == '/' || cCharAt5 == '\\') {
                    arrayList3 = arrayList;
                    arrayList3.clear();
                    arrayList3.add("");
                    iM++;
                } else {
                    arrayList3 = arrayList;
                    arrayList3.set(arrayList.size() - 1, "");
                }
                while (iM < iF2) {
                    int iF3 = Util.f(input, iM, iF2, "/\\");
                    boolean z10 = iF3 < iF2;
                    String strA2 = Companion.a(HttpUrl.f28952k, input, iM, iF3, " \"<>^`{}|/\\?#", 240);
                    if (!strA2.equals(".") && !strA2.equalsIgnoreCase("%2e")) {
                        if (!strA2.equals("..") && !strA2.equalsIgnoreCase("%2e.") && !strA2.equalsIgnoreCase(".%2e") && !strA2.equalsIgnoreCase("%2e%2e")) {
                            if (((CharSequence) c.d(1, arrayList3)).length() == 0) {
                                arrayList3.set(arrayList3.size() - 1, strA2);
                            } else {
                                arrayList3.add(strA2);
                            }
                            if (z10) {
                                arrayList3.add("");
                            }
                        } else if (((String) arrayList3.remove(arrayList3.size() - 1)).length() != 0 || arrayList3.isEmpty()) {
                            arrayList3.add("");
                        } else {
                            arrayList3.set(arrayList3.size() - 1, "");
                        }
                    }
                    iM = z10 ? iF3 + 1 : iF3;
                }
            }
            if (iF2 < iN && input.charAt(iF2) == '?') {
                int iE2 = Util.e(input, '#', iF2, iN);
                this.f28970g = Companion.g(Companion.a(HttpUrl.f28952k, input, iF2 + 1, iE2, " \"'<>#", 208));
                iF2 = iE2;
            }
            if (iF2 >= iN || input.charAt(iF2) != '#') {
                return;
            }
            this.f28971h = Companion.a(HttpUrl.f28952k, input, iF2 + 1, iN, "", 176);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x008c  */
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.f28964a;
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append("//");
            }
            if (this.f28965b.length() > 0 || this.f28966c.length() > 0) {
                sb2.append(this.f28965b);
                if (this.f28966c.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.f28966c);
                }
                sb2.append('@');
            }
            String str2 = this.f28967d;
            if (str2 != null) {
                if (k.f0(str2, ':')) {
                    sb2.append('[');
                    sb2.append(this.f28967d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f28967d);
                }
            }
            int iB = this.f28968e;
            if (iB != -1 || this.f28964a != null) {
                if (iB == -1) {
                    Companion companion = HttpUrl.f28952k;
                    String str3 = this.f28964a;
                    m.c(str3);
                    companion.getClass();
                    iB = Companion.b(str3);
                }
                String str4 = this.f28964a;
                if (str4 != null) {
                    HttpUrl.f28952k.getClass();
                    if (iB != Companion.b(str4)) {
                        sb2.append(':');
                        sb2.append(iB);
                    }
                } else {
                    sb2.append(':');
                    sb2.append(iB);
                }
            }
            HttpUrl.f28952k.getClass();
            ArrayList arrayList = this.f28969f;
            m.f(arrayList, "<this>");
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                sb2.append('/');
                sb2.append((String) arrayList.get(i4));
            }
            if (this.f28970g != null) {
                sb2.append('?');
                Companion companion2 = HttpUrl.f28952k;
                ArrayList arrayList2 = this.f28970g;
                m.c(arrayList2);
                companion2.getClass();
                Companion.h(arrayList2, sb2);
            }
            if (this.f28971h != null) {
                sb2.append('#');
                sb2.append(this.f28971h);
            }
            String string = sb2.toString();
            m.e(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static String a(Companion companion, String str, int i4, int i10, String str2, int i11) throws EOFException {
            int i12 = (i11 & 1) != 0 ? 0 : i4;
            int length = (i11 & 2) != 0 ? str.length() : i10;
            boolean z2 = (i11 & 8) == 0;
            boolean z8 = (i11 & 16) == 0;
            boolean z10 = (i11 & 32) == 0;
            boolean z11 = (i11 & 64) == 0;
            companion.getClass();
            m.f(str, "<this>");
            int iCharCount = i12;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                int i13 = 128;
                int i14 = 32;
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z11) || k.f0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z2 || (z8 && !d(iCharCount, length, str)))) || (iCodePointAt == 43 && z10)))) {
                    h hVar = new h();
                    hVar.E0(i12, iCharCount, str);
                    h hVar2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = str.codePointAt(iCharCount);
                        if (!z2 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 == 43 && z10) {
                                hVar.F0(z2 ? "+" : "%2B");
                            } else if (iCodePointAt2 < i14 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i13 && !z11) || k.f0(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z2 || (z8 && !d(iCharCount, length, str)))))) {
                                if (hVar2 == null) {
                                    hVar2 = new h();
                                }
                                hVar2.G0(iCodePointAt2);
                                while (!hVar2.m0()) {
                                    byte b10 = hVar2.readByte();
                                    hVar.A0(37);
                                    char[] cArr = HttpUrl.f28953l;
                                    hVar.A0(cArr[((b10 & 255) >> 4) & 15]);
                                    hVar.A0(cArr[b10 & 15]);
                                }
                            } else {
                                hVar.G0(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i13 = 128;
                        i14 = 32;
                    }
                    return hVar.Z();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i12, length);
            m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public static int b(String scheme) {
            m.f(scheme, "scheme");
            if (scheme.equals("http")) {
                return 80;
            }
            return scheme.equals(HttpRequest.DEFAULT_SCHEME) ? 443 : -1;
        }

        public static HttpUrl c(String str) throws EOFException {
            m.f(str, "<this>");
            Builder builder = new Builder();
            builder.c(null, str);
            return builder.b();
        }

        public static boolean d(int i4, int i10, String str) {
            int i11 = i4 + 2;
            return i11 < i10 && str.charAt(i4) == '%' && Util.q(str.charAt(i4 + 1)) != -1 && Util.q(str.charAt(i11)) != -1;
        }

        public static HttpUrl e(String str) {
            m.f(str, "<this>");
            try {
                return c(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public static String f(Companion companion, String str, int i4, int i10, int i11) {
            int i12;
            if ((i11 & 1) != 0) {
                i4 = 0;
            }
            if ((i11 & 2) != 0) {
                i10 = str.length();
            }
            boolean z2 = (i11 & 4) == 0;
            companion.getClass();
            m.f(str, "<this>");
            int iCharCount = i4;
            while (iCharCount < i10) {
                char cCharAt = str.charAt(iCharCount);
                if (cCharAt == '%' || (cCharAt == '+' && z2)) {
                    h hVar = new h();
                    hVar.E0(i4, iCharCount, str);
                    while (iCharCount < i10) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (iCodePointAt == 37 && (i12 = iCharCount + 2) < i10) {
                            int iQ = Util.q(str.charAt(iCharCount + 1));
                            int iQ2 = Util.q(str.charAt(i12));
                            if (iQ == -1 || iQ2 == -1) {
                                hVar.G0(iCodePointAt);
                                iCharCount += Character.charCount(iCodePointAt);
                            } else {
                                hVar.A0((iQ << 4) + iQ2);
                                iCharCount = Character.charCount(iCodePointAt) + i12;
                            }
                        } else if (iCodePointAt == 43 && z2) {
                            hVar.A0(32);
                            iCharCount++;
                        } else {
                            hVar.G0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return hVar.Z();
                }
                iCharCount++;
            }
            String strSubstring = str.substring(i4, i10);
            m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public static ArrayList g(String str) {
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            while (i4 <= str.length()) {
                int iP0 = k.p0(str, '&', i4, 4);
                if (iP0 == -1) {
                    iP0 = str.length();
                }
                int iP1 = k.p0(str, '=', i4, 4);
                if (iP1 == -1 || iP1 > iP0) {
                    String strSubstring = str.substring(i4, iP0);
                    m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i4, iP1);
                    m.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iP1 + 1, iP0);
                    m.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i4 = iP0 + 1;
            }
            return arrayList;
        }

        public static void h(List list, StringBuilder sb2) {
            m.f(list, "<this>");
            e eVarI = l3.I(l3.L(0, list.size()), 2);
            int i4 = eVarI.f29947a;
            int i10 = eVarI.f29948b;
            int i11 = eVarI.f29949c;
            if ((i11 <= 0 || i4 > i10) && (i11 >= 0 || i10 > i4)) {
                return;
            }
            while (true) {
                String str = (String) list.get(i4);
                String str2 = (String) list.get(i4 + 1);
                if (i4 > 0) {
                    sb2.append('&');
                }
                sb2.append(str);
                if (str2 != null) {
                    sb2.append('=');
                    sb2.append(str2);
                }
                if (i4 == i10) {
                    return;
                } else {
                    i4 += i11;
                }
            }
        }

        private Companion() {
        }
    }

    public HttpUrl(String scheme, String str, String str2, String host, int i4, ArrayList arrayList, ArrayList arrayList2, String str3, String str4) {
        m.f(scheme, "scheme");
        m.f(host, "host");
        this.f28954a = scheme;
        this.f28955b = str;
        this.f28956c = str2;
        this.f28957d = host;
        this.f28958e = i4;
        this.f28959f = arrayList;
        this.f28960g = arrayList2;
        this.f28961h = str3;
        this.f28962i = str4;
        this.j = scheme.equals(HttpRequest.DEFAULT_SCHEME);
    }

    public final String a() {
        if (this.f28956c.length() == 0) {
            return "";
        }
        int length = this.f28954a.length() + 3;
        String str = this.f28962i;
        String strSubstring = str.substring(k.p0(str, ':', length, 4) + 1, k.p0(str, '@', 0, 6));
        m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int length = this.f28954a.length() + 3;
        String str = this.f28962i;
        int iP0 = k.p0(str, '/', length, 4);
        String strSubstring = str.substring(iP0, Util.f(str, iP0, str.length(), "?#"));
        m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList c() {
        int length = this.f28954a.length() + 3;
        String str = this.f28962i;
        int iP0 = k.p0(str, '/', length, 4);
        int iF = Util.f(str, iP0, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iP0 < iF) {
            int i4 = iP0 + 1;
            int iE = Util.e(str, '/', i4, iF);
            String strSubstring = str.substring(i4, iE);
            m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iP0 = iE;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f28960g == null) {
            return null;
        }
        String str = this.f28962i;
        int iP0 = k.p0(str, '?', 0, 6) + 1;
        String strSubstring = str.substring(iP0, Util.e(str, '#', iP0, str.length()));
        m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.f28955b.length() == 0) {
            return "";
        }
        int length = this.f28954a.length() + 3;
        String str = this.f28962i;
        String strSubstring = str.substring(length, Util.f(str, length, str.length(), ":@"));
        m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HttpUrl) && m.a(((HttpUrl) obj).f28962i, this.f28962i);
    }

    public final Builder f() {
        Builder builder = new Builder();
        String str = this.f28954a;
        builder.f28964a = str;
        builder.f28965b = e();
        builder.f28966c = a();
        builder.f28967d = this.f28957d;
        Companion companion = f28952k;
        companion.getClass();
        int iB = Companion.b(str);
        int i4 = this.f28958e;
        if (i4 == iB) {
            i4 = -1;
        }
        builder.f28968e = i4;
        ArrayList arrayList = builder.f28969f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        builder.f28970g = strD != null ? Companion.g(Companion.a(companion, strD, 0, 0, " \"'<>#", 211)) : null;
        if (this.f28961h != null) {
            String str2 = this.f28962i;
            strSubstring = str2.substring(k.p0(str2, '#', 0, 6) + 1);
            m.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        }
        builder.f28971h = strSubstring;
        return builder;
    }

    public final String g() {
        List list = this.f28960g;
        if (list == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        f28952k.getClass();
        Companion.h(list, sb2);
        return sb2.toString();
    }

    public final String h() throws EOFException {
        Builder builder;
        try {
            builder = new Builder();
            builder.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            builder = null;
        }
        m.c(builder);
        Companion companion = f28952k;
        builder.f28965b = Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        builder.f28966c = Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        return builder.b().f28962i;
    }

    public final int hashCode() {
        return this.f28962i.hashCode();
    }

    public final HttpUrl i(String str) throws EOFException {
        Builder builder;
        try {
            builder = new Builder();
            builder.c(this, str);
        } catch (IllegalArgumentException unused) {
            builder = null;
        }
        if (builder != null) {
            return builder.b();
        }
        return null;
    }

    public final URI j() {
        String strReplaceAll;
        Builder builderF = f();
        ArrayList arrayList = builderF.f28969f;
        String str = builderF.f28967d;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            m.e(patternCompile, "compile(...)");
            strReplaceAll = patternCompile.matcher(str).replaceAll("");
            m.e(strReplaceAll, "replaceAll(...)");
        } else {
            strReplaceAll = null;
        }
        builderF.f28967d = strReplaceAll;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.set(i4, Companion.a(f28952k, (String) arrayList.get(i4), 0, 0, "[]", 227));
        }
        ArrayList arrayList2 = builderF.f28970g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                String str2 = (String) arrayList2.get(i10);
                arrayList2.set(i10, str2 != null ? Companion.a(f28952k, str2, 0, 0, "\\^`{|}", 195) : null);
            }
        }
        String str3 = builderF.f28971h;
        builderF.f28971h = str3 != null ? Companion.a(f28952k, str3, 0, 0, " \"#<>\\^`{|}", 163) : null;
        String string = builderF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e10) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                m.e(patternCompile2, "compile(...)");
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                m.e(strReplaceAll2, "replaceAll(...)");
                URI uriCreate = URI.create(strReplaceAll2);
                m.e(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final URL k() {
        try {
            return new URL(this.f28962i);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final String toString() {
        return this.f28962i;
    }
}
