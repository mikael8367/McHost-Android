package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import sg.k;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CacheControl {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Companion f28859n = new Companion(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final CacheControl f28860o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final CacheControl f28861p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28870i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f28871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f28872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f28873m;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f28874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f28875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f28876c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f28877d;

        public final CacheControl a() {
            return new CacheControl(this.f28874a, this.f28875b, -1, -1, false, false, false, this.f28876c, -1, this.f28877d, false, false, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:108:0x0066 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:109:0x006c A[EDGE_INSN: B:109:0x006c->B:22:0x006c BREAK  A[LOOP:2: B:16:0x004e->B:20:0x005f], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x0049  */
        /* JADX WARN: Code duplicated, block: B:17:0x0050  */
        /* JADX WARN: Code duplicated, block: B:20:0x005f A[LOOP:2: B:16:0x004e->B:20:0x005f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:51:0x010a  */
        /* JADX WARN: Code duplicated, block: B:54:0x0116  */
        /* JADX WARN: Code duplicated, block: B:56:0x011e  */
        /* JADX WARN: Code duplicated, block: B:58:0x0126  */
        /* JADX WARN: Code duplicated, block: B:59:0x012b  */
        /* JADX WARN: Code duplicated, block: B:61:0x0133  */
        /* JADX WARN: Code duplicated, block: B:63:0x013b  */
        /* JADX WARN: Code duplicated, block: B:65:0x0144  */
        /* JADX WARN: Code duplicated, block: B:66:0x0149  */
        /* JADX WARN: Code duplicated, block: B:68:0x0151  */
        /* JADX WARN: Code duplicated, block: B:69:0x0156  */
        /* JADX WARN: Code duplicated, block: B:71:0x015e  */
        /* JADX WARN: Code duplicated, block: B:72:0x0163  */
        /* JADX WARN: Code duplicated, block: B:74:0x016b  */
        /* JADX WARN: Code duplicated, block: B:75:0x0170  */
        /* JADX WARN: Code duplicated, block: B:77:0x0178  */
        /* JADX WARN: Code duplicated, block: B:78:0x0180  */
        /* JADX WARN: Code duplicated, block: B:80:0x0188  */
        /* JADX WARN: Code duplicated, block: B:81:0x018e  */
        /* JADX WARN: Code duplicated, block: B:83:0x0197  */
        /* JADX WARN: Code duplicated, block: B:84:0x019d  */
        /* JADX WARN: Code duplicated, block: B:86:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:87:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:89:0x01b3  */
        public static CacheControl a(Headers headers) {
            int i4;
            int length;
            int length2;
            int i10;
            String string;
            String string2;
            int length3;
            Headers headers2 = headers;
            m.f(headers2, "headers");
            int size = headers2.size();
            int i11 = 0;
            boolean z2 = true;
            String str = null;
            boolean z8 = false;
            boolean z10 = false;
            int iY = -1;
            int iY2 = -1;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            int iY3 = -1;
            int iY4 = -1;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            while (i11 < size) {
                String strD = headers2.d(i11);
                String strG = headers2.g(i11);
                if (r.R(strD, "Cache-Control")) {
                    if (str == null) {
                        str = strG;
                    }
                    i4 = 0;
                    while (i4 < strG.length()) {
                        length = strG.length();
                        length2 = i4;
                        while (true) {
                            if (length2 < length) {
                                i10 = size;
                                length2 = strG.length();
                                break;
                            }
                            i10 = size;
                            if (k.f0("=,;", strG.charAt(length2))) {
                                break;
                            }
                            length2++;
                            size = i10;
                        }
                        String strSubstring = strG.substring(i4, length2);
                        m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = k.V0(strSubstring).toString();
                        if (length2 != strG.length() || strG.charAt(length2) == ',' || strG.charAt(length2) == ';') {
                            i4 = length2 + 1;
                            string2 = null;
                        } else {
                            int length4 = length2 + 1;
                            byte[] bArr = Util.f29067a;
                            int length5 = strG.length();
                            while (true) {
                                if (length4 >= length5) {
                                    length4 = strG.length();
                                    break;
                                }
                                char cCharAt = strG.charAt(length4);
                                int i12 = length5;
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length4++;
                                length5 = i12;
                            }
                            if (length4 >= strG.length() || strG.charAt(length4) != '\"') {
                                int length6 = strG.length();
                                int i13 = length4;
                                while (true) {
                                    if (i13 >= length6) {
                                        length3 = strG.length();
                                        break;
                                    }
                                    int i14 = length6;
                                    int i15 = i13;
                                    if (k.f0(",;", strG.charAt(i13))) {
                                        length3 = i15;
                                        break;
                                    }
                                    i13 = i15 + 1;
                                    length6 = i14;
                                }
                                String strSubstring2 = strG.substring(length4, length3);
                                m.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                string2 = k.V0(strSubstring2).toString();
                                i4 = length3;
                            } else {
                                int i16 = length4 + 1;
                                int iP0 = k.p0(strG, '\"', i16, 4);
                                string2 = strG.substring(i16, iP0);
                                m.e(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                                i4 = iP0 + 1;
                            }
                        }
                        if ("no-cache".equalsIgnoreCase(string)) {
                            z8 = true;
                        } else if ("no-store".equalsIgnoreCase(string)) {
                            z10 = true;
                        } else if ("max-age".equalsIgnoreCase(string)) {
                            iY = Util.y(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iY2 = Util.y(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            z11 = true;
                        } else if ("public".equalsIgnoreCase(string)) {
                            z12 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            z13 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iY3 = Util.y(Integer.MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iY4 = Util.y(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            z14 = true;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            z15 = true;
                        } else if ("immutable".equalsIgnoreCase(string)) {
                            z16 = true;
                        }
                        size = i10;
                    }
                    i11++;
                    headers2 = headers;
                    size = size;
                } else {
                    if (r.R(strD, "Pragma")) {
                    }
                    i11++;
                    headers2 = headers;
                    size = size;
                }
                z2 = false;
                i4 = 0;
                while (i4 < strG.length()) {
                    length = strG.length();
                    length2 = i4;
                    while (true) {
                        if (length2 < length) {
                            i10 = size;
                            length2 = strG.length();
                            break;
                        }
                        i10 = size;
                        if (k.f0("=,;", strG.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        size = i10;
                    }
                    String strSubstring3 = strG.substring(i4, length2);
                    m.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = k.V0(strSubstring3).toString();
                    if (length2 != strG.length()) {
                        i4 = length2 + 1;
                        string2 = null;
                    } else {
                        i4 = length2 + 1;
                        string2 = null;
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z10 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iY = Util.y(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iY2 = Util.y(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z11 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z12 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z13 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iY3 = Util.y(Integer.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iY4 = Util.y(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z14 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z15 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z16 = true;
                    }
                    size = i10;
                }
                i11++;
                headers2 = headers;
                size = size;
            }
            return new CacheControl(z8, z10, iY, iY2, z11, z12, z13, iY3, iY4, z14, z15, z16, !z2 ? null : str);
        }

        private Companion() {
        }
    }

    static {
        Builder builder = new Builder();
        builder.f28874a = true;
        f28860o = builder.a();
        Builder builder2 = new Builder();
        builder2.f28877d = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        m.f(timeUnit, "timeUnit");
        long seconds = timeUnit.toSeconds(Integer.MAX_VALUE);
        builder2.f28876c = seconds <= 2147483647L ? (int) seconds : Integer.MAX_VALUE;
        f28861p = builder2.a();
    }

    public CacheControl(boolean z2, boolean z8, int i4, int i10, boolean z10, boolean z11, boolean z12, int i11, int i12, boolean z13, boolean z14, boolean z15, String str) {
        this.f28862a = z2;
        this.f28863b = z8;
        this.f28864c = i4;
        this.f28865d = i10;
        this.f28866e = z10;
        this.f28867f = z11;
        this.f28868g = z12;
        this.f28869h = i11;
        this.f28870i = i12;
        this.j = z13;
        this.f28871k = z14;
        this.f28872l = z15;
        this.f28873m = str;
    }

    public final String toString() {
        String str = this.f28873m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f28862a) {
            sb2.append("no-cache, ");
        }
        if (this.f28863b) {
            sb2.append("no-store, ");
        }
        int i4 = this.f28864c;
        if (i4 != -1) {
            sb2.append("max-age=");
            sb2.append(i4);
            sb2.append(", ");
        }
        int i10 = this.f28865d;
        if (i10 != -1) {
            sb2.append("s-maxage=");
            sb2.append(i10);
            sb2.append(", ");
        }
        if (this.f28866e) {
            sb2.append("private, ");
        }
        if (this.f28867f) {
            sb2.append("public, ");
        }
        if (this.f28868g) {
            sb2.append("must-revalidate, ");
        }
        int i11 = this.f28869h;
        if (i11 != -1) {
            sb2.append("max-stale=");
            sb2.append(i11);
            sb2.append(", ");
        }
        int i12 = this.f28870i;
        if (i12 != -1) {
            sb2.append("min-fresh=");
            sb2.append(i12);
            sb2.append(", ");
        }
        if (this.j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f28871k) {
            sb2.append("no-transform, ");
        }
        if (this.f28872l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        this.f28873m = string;
        return string;
    }
}
