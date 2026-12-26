package okhttp3;

import com.google.android.recaptcha.internal.a;
import io.github.ladysnake.pal.AbilitySource;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import s.f0;
import sg.k;
import x8.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Cookie {
    public static final Companion j = new Companion(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f28918k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f28919l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f28920m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f28921n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f28930i;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static int a(int i4, int i10, String str, boolean z2) {
            while (i4 < i10) {
                char cCharAt = str.charAt(i4);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z2)) {
                    return i4;
                }
                i4++;
            }
            return i10;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x00a0  */
        public static long b(int i4, String str) {
            int iA = a(0, i4, str, false);
            Matcher matcher = Cookie.f28921n.matcher(str);
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int iQ0 = -1;
            int i13 = -1;
            int i14 = -1;
            while (iA < i4) {
                int iA2 = a(iA + 1, i4, str, true);
                matcher.region(iA, iA2);
                if (i11 == -1 && matcher.usePattern(Cookie.f28921n).matches()) {
                    String strGroup = matcher.group(1);
                    m.e(strGroup, "matcher.group(1)");
                    i11 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    m.e(strGroup2, "matcher.group(2)");
                    i13 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    m.e(strGroup3, "matcher.group(3)");
                    i14 = Integer.parseInt(strGroup3);
                } else if (i12 == -1 && matcher.usePattern(Cookie.f28920m).matches()) {
                    String strGroup4 = matcher.group(1);
                    m.e(strGroup4, "matcher.group(1)");
                    i12 = Integer.parseInt(strGroup4);
                } else if (iQ0 == -1) {
                    Pattern pattern = Cookie.f28919l;
                    if (matcher.usePattern(pattern).matches()) {
                        String strGroup5 = matcher.group(1);
                        m.e(strGroup5, "matcher.group(1)");
                        Locale locale = Locale.US;
                        String strC = b.c(locale, "US", strGroup5, locale, "this as java.lang.String).toLowerCase(locale)");
                        String strPattern = pattern.pattern();
                        m.e(strPattern, "MONTH_PATTERN.pattern()");
                        iQ0 = k.q0(strPattern, strC, 0, false, 6) / 4;
                    } else if (i10 != -1 && matcher.usePattern(Cookie.f28918k).matches()) {
                        String strGroup6 = matcher.group(1);
                        m.e(strGroup6, "matcher.group(1)");
                        i10 = Integer.parseInt(strGroup6);
                    }
                } else if (i10 != -1) {
                }
                iA = a(iA2 + 1, i4, str, false);
            }
            if (70 <= i10 && i10 < 100) {
                i10 += 1900;
            }
            if (i10 >= 0 && i10 < 70) {
                i10 += AbilitySource.FREE;
            }
            if (i10 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iQ0 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i12 || i12 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i11 < 0 || i11 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i13 < 0 || i13 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i14 < 0 || i14 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.f29072f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i10);
            gregorianCalendar.set(2, iQ0 - 1);
            gregorianCalendar.set(5, i12);
            gregorianCalendar.set(11, i11);
            gregorianCalendar.set(12, i13);
            gregorianCalendar.set(13, i14);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private Companion() {
        }
    }

    public Cookie(String str, String str2, long j10, String str3, String str4, boolean z2, boolean z8, boolean z10, boolean z11) {
        this.f28922a = str;
        this.f28923b = str2;
        this.f28924c = j10;
        this.f28925d = str3;
        this.f28926e = str4;
        this.f28927f = z2;
        this.f28928g = z8;
        this.f28929h = z10;
        this.f28930i = z11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        return m.a(cookie.f28922a, this.f28922a) && m.a(cookie.f28923b, this.f28923b) && cookie.f28924c == this.f28924c && m.a(cookie.f28925d, this.f28925d) && m.a(cookie.f28926e, this.f28926e) && cookie.f28927f == this.f28927f && cookie.f28928g == this.f28928g && cookie.f28929h == this.f28929h && cookie.f28930i == this.f28930i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28930i) + f0.f(f0.f(f0.f(a.d(a.d(f0.g(a.d(a.d(527, 31, this.f28922a), 31, this.f28923b), this.f28924c, 31), 31, this.f28925d), 31, this.f28926e), 31, this.f28927f), 31, this.f28928g), 31, this.f28929h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f28922a);
        sb2.append('=');
        sb2.append(this.f28923b);
        if (this.f28929h) {
            long j10 = this.f28924c;
            if (j10 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                String str = DatesKt.f29189a.get().format(new Date(j10));
                m.e(str, "STANDARD_DATE_FORMAT.get().format(this)");
                sb2.append(str);
            }
        }
        if (!this.f28930i) {
            sb2.append("; domain=");
            sb2.append(this.f28925d);
        }
        sb2.append("; path=");
        sb2.append(this.f28926e);
        if (this.f28927f) {
            sb2.append("; secure");
        }
        if (this.f28928g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        m.e(string, "toString()");
        return string;
    }
}
