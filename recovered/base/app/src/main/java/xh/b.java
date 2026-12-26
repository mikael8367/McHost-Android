package xh;

import ci.g;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.attribute.FileTime;
import java.time.DateTimeException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import s.f0;
import yh.i0;
import yh.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f36225l = Pattern.compile("-?\\d{1,19}(?:\\.\\d{1,19})?");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f36228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f36229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f36230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f36234i;
    public boolean j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f36226a = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f36235k = new HashMap();

    public b(HashMap map, byte[] bArr, k kVar) throws IOException {
        String property = System.getProperty("user.name", "");
        if (property.length() > 31) {
            property.substring(0, 31);
        }
        try {
            f(map, bArr, kVar);
        } catch (IllegalArgumentException e10) {
            throw new IOException("Corrupted TAR archive.", e10);
        }
    }

    public static void a(long j) {
        if (j <= 0) {
            return;
        }
        int i4 = g.f5515a;
        FileTime.from(j, TimeUnit.SECONDS);
    }

    public static boolean c(int i4, byte[] bArr) {
        if ((bArr[i4] & 128) == 0) {
            for (int i10 = 0; i10 < 11; i10++) {
                byte b10 = bArr[i4 + i10];
                if (b10 < 48 || b10 > 55) {
                    return true;
                }
            }
            byte b11 = bArr[i4 + 11];
            if (b11 != 32 && b11 != 0) {
                return true;
            }
        }
        return false;
    }

    public static Instant e(String str) throws IOException {
        if (!f36225l.matcher(str).matches()) {
            throw new IOException(f0.o("Corrupted PAX header. Time field value is invalid '", str, "'"));
        }
        BigDecimal bigDecimal = new BigDecimal(str);
        try {
            return Instant.ofEpochSecond(bigDecimal.longValue(), bigDecimal.remainder(BigDecimal.ONE).movePointRight(9).longValue());
        } catch (ArithmeticException | DateTimeException e10) {
            throw new IOException(f0.o("Corrupted PAX header. Time field value is invalid '", str, "'"), e10);
        }
    }

    public final boolean b() {
        byte b10 = this.f36229d;
        if (b10 == 53) {
            return true;
        }
        return (b10 == 120 || b10 == 88 || b10 == 103 || !this.f36226a.endsWith("/")) ? false : true;
    }

    public final boolean d() {
        return this.f36229d == 83 || this.f36233h || this.j;
    }

    public final boolean equals(Object obj) {
        return obj != null && b.class == obj.getClass() && this.f36226a.equals(((b) obj).f36226a);
    }

    public final void f(Map map, byte[] bArr, i0 i0Var) throws IOException {
        String str;
        byte b10;
        this.f36226a = e.b(bArr, 0, 100, i0Var);
        this.f36227b = (int) e.d(bArr, 100, 8);
        e.d(bArr, 108, 8);
        e.d(bArr, 116, 8);
        long jD = e.d(bArr, 124, 12);
        this.f36228c = jD;
        long j = 0;
        if (jD < 0) {
            throw new IOException("broken archive, entry with negative size");
        }
        long jD2 = e.d(bArr, 136, 12);
        int i4 = g.f5515a;
        FileTime.from(jD2, TimeUnit.SECONDS);
        int i10 = 148;
        long jC = e.c(bArr, 148, 8);
        int i11 = 0;
        long j10 = 0;
        while (true) {
            byte b11 = 32;
            if (i11 >= bArr.length) {
                break;
            }
            byte b12 = bArr[i11];
            if (i10 > i11 || i11 >= 156) {
                b11 = b12;
            }
            j += (long) (b11 & 255);
            j10 += (long) b11;
            i11++;
            i10 = 148;
        }
        if (jC != j) {
            int i12 = (jC > j10 ? 1 : (jC == j10 ? 0 : -1));
        }
        this.f36229d = bArr[156];
        e.b(bArr, 157, 100, i0Var);
        e.a(bArr, 257, 6);
        e.a(bArr, 263, 2);
        e.b(bArr, 265, 32, i0Var);
        e.b(bArr, 297, 32, i0Var);
        byte b13 = this.f36229d;
        if (b13 == 51 || b13 == 52) {
            e.d(bArr, 329, 8);
            e.d(bArr, 337, 8);
        }
        if (ci.d.c("ustar ", bArr, 257, 6)) {
            a(e.d(bArr, 345, 12));
            a(e.d(bArr, 357, 12));
            this.f36230e = new ArrayList(e.g(bArr, 386, 4));
            this.f36231f = bArr[482] == 1;
            this.f36232g = e.c(bArr, 483, 12);
            return;
        }
        if (ci.d.c("ustar\u0000", bArr, 257, 6) && (ci.d.c("tar\u0000", bArr, 508, 4) || ((str = (String) map.get("SCHILY.archtype")) == null ? !(((b10 = bArr[475]) != 0 && (bArr[156] != 77 || ((bArr[464] & 128) == 0 && b10 != 32))) || c(476, bArr) || c(488, bArr)) : "xustar".equals(str) || "exustar".equals(str)))) {
            String strB = e.b(bArr, 345, 131, i0Var);
            if (!strB.isEmpty()) {
                StringBuilder sbR = f0.r(strB, "/");
                sbR.append(this.f36226a);
                this.f36226a = sbR.toString();
            }
            a(e.d(bArr, 476, 12));
            a(e.d(bArr, 488, 12));
            return;
        }
        String strB2 = e.b(bArr, 345, 155, i0Var);
        if (b() && !this.f36226a.endsWith("/")) {
            this.f36226a = l.c.n(new StringBuilder(), this.f36226a, "/");
        }
        if (strB2.isEmpty()) {
            return;
        }
        StringBuilder sbR2 = f0.r(strB2, "/");
        sbR2.append(this.f36226a);
        this.f36226a = sbR2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0027  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 A[LOOP:0: B:40:0x0079->B:42:0x0081, LOOP_END] */
    public final void g(String str) {
        String property;
        String strReplace;
        String lowerCase;
        int iIndexOf;
        try {
            int i4 = ji.a.f25117a;
            if (!("os.name".length() == 0)) {
                property = System.getProperty("os.name");
                if (property == null || property.length() == 0) {
                }
                if (property != null) {
                    lowerCase = property.toLowerCase(Locale.ROOT);
                    if (lowerCase.startsWith("windows")) {
                        if (str.length() > 2) {
                            char cCharAt = str.charAt(0);
                            if (str.charAt(1) == ':' && ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                                str = str.substring(2);
                            }
                        }
                    } else if (lowerCase.contains("netware") && (iIndexOf = str.indexOf(58)) != -1) {
                        str = str.substring(iIndexOf + 1);
                    }
                }
                strReplace = str.replace(File.separatorChar, '/');
                while (strReplace.startsWith("/")) {
                    strReplace = strReplace.substring(1);
                }
                this.f36226a = strReplace;
            }
        } catch (SecurityException unused) {
        }
        property = null;
        if (property != null) {
            lowerCase = property.toLowerCase(Locale.ROOT);
            if (lowerCase.startsWith("windows")) {
                if (str.length() > 2) {
                    char cCharAt2 = str.charAt(0);
                    if (str.charAt(1) == ':') {
                        str = str.substring(2);
                    }
                }
            } else if (lowerCase.contains("netware")) {
                str = str.substring(iIndexOf + 1);
            }
        }
        strReplace = str.replace(File.separatorChar, '/');
        while (strReplace.startsWith("/")) {
            strReplace = strReplace.substring(1);
        }
        this.f36226a = strReplace;
    }

    public final int hashCode() {
        return this.f36226a.hashCode();
    }
}
