package okhttp3;

import a4.a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.m;
import l.c;
import sg.r;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaType {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f28972c = new Companion(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f28973d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f28974e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f28976b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static MediaType a(String str) {
            m.f(str, "<this>");
            Matcher matcher = MediaType.f28973d.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(a.f('\"', "No subtype found for: \"", str).toString());
            }
            String strGroup = matcher.group(1);
            m.e(strGroup, "typeSubtype.group(1)");
            Locale US = Locale.US;
            m.e(US, "US");
            m.e(strGroup.toLowerCase(US), "this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            m.e(strGroup2, "typeSubtype.group(2)");
            m.e(strGroup2.toLowerCase(US), "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = MediaType.f28974e.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(iEnd);
                    m.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                    sb2.append(strSubstring);
                    sb2.append("\" for: \"");
                    throw new IllegalArgumentException(c.m(sb2, str, '\"').toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (r.Y(strGroup4, "'", false) && r.P(strGroup4, "'", false) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        m.e(strGroup4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            return new MediaType(str, (String[]) arrayList.toArray(new String[0]));
        }

        public static MediaType b(String str) {
            m.f(str, "<this>");
            try {
                return a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private Companion() {
        }
    }

    public MediaType(String str, String[] strArr) {
        this.f28975a = str;
        this.f28976b = strArr;
    }

    public final Charset a(Charset charset) {
        String str;
        String[] strArr = this.f28976b;
        int i4 = 0;
        int i10 = e0.i(0, strArr.length - 1, 2);
        if (i10 < 0) {
            str = null;
            break;
        }
        while (true) {
            if (!r.R(strArr[i4], "charset")) {
                if (i4 == i10) {
                    str = null;
                    break;
                }
                i4 += 2;
            } else {
                str = strArr[i4 + 1];
                break;
            }
        }
        if (str == null) {
            return charset;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MediaType) && m.a(((MediaType) obj).f28975a, this.f28975a);
    }

    public final int hashCode() {
        return this.f28975a.hashCode();
    }

    public final String toString() {
        return this.f28975a;
    }
}
