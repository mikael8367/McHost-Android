package okhttp3.internal;

import cf.th;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kj.d;
import kotlin.jvm.internal.m;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.ResponseBody$Companion$asResponseBody$1;
import okhttp3.internal.http2.Header;
import ph.b;
import ph.h;
import ph.h0;
import ph.j;
import ph.k;
import ph.x;
import sg.a;
import sg.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f29067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Headers f29068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ResponseBody$Companion$asResponseBody$1 f29069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RequestBody$Companion$toRequestBody$2 f29070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f29071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TimeZone f29072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f29073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f29074h;

    /* JADX WARN: Type inference failed for: r5v0, types: [okhttp3.ResponseBody$Companion$asResponseBody$1] */
    static {
        byte[] bArr = new byte[0];
        f29067a = bArr;
        Headers.f28949b.getClass();
        f29068b = Headers.Companion.c(new String[0]);
        ResponseBody.f29050b.getClass();
        final h hVar = new h();
        hVar.m344write(bArr);
        final long j = 0;
        f29069c = new ResponseBody() { // from class: okhttp3.ResponseBody$Companion$asResponseBody$1
            @Override // okhttp3.ResponseBody
            public final long Q() {
                return j;
            }

            @Override // okhttp3.ResponseBody
            public final MediaType X() {
                return null;
            }

            @Override // okhttp3.ResponseBody
            public final j l0() {
                return hVar;
            }
        };
        RequestBody.f29026a.getClass();
        f29070d = RequestBody.Companion.a(0, null, bArr);
        k kVar = k.f30008d;
        f29071e = b.g(d.g("efbbbf"), d.g("feff"), d.g("fffe"), d.g("0000ffff"), d.g("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        m.c(timeZone);
        f29072f = timeZone;
        f29073g = new i("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f29074h = sg.k.C0(sg.k.B0(OkHttpClient.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(HttpUrl httpUrl, HttpUrl other) {
        m.f(httpUrl, "<this>");
        m.f(other, "other");
        return m.a(httpUrl.f28957d, other.f28957d) && httpUrl.f28958e == other.f28958e && m.a(httpUrl.f28954a, other.f28954a);
    }

    public static final int b(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalStateException("timeout".concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout".concat(" too large.").toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout".concat(" too small.").toString());
    }

    public static final void c(Closeable closeable) {
        m.f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void d(Socket socket) {
        m.f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!m.a(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final int e(String str, char c10, int i4, int i10) {
        m.f(str, "<this>");
        while (i4 < i10) {
            if (str.charAt(i4) == c10) {
                return i4;
            }
            i4++;
        }
        return i10;
    }

    public static final int f(String str, int i4, int i10, String str2) {
        m.f(str, "<this>");
        while (i4 < i10) {
            if (sg.k.f0(str2, str.charAt(i4))) {
                return i4;
            }
            i4++;
        }
        return i10;
    }

    public static /* synthetic */ int g(String str, char c10, int i4, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i4 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = str.length();
        }
        return e(str, c10, i4, i10);
    }

    public static final String h(String format, Object... objArr) {
        m.f(format, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean i(String[] strArr, String[] strArr2, Comparator comparator) {
        m.f(strArr, "<this>");
        m.f(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                kotlin.jvm.internal.b bVarI = m.i(strArr2);
                while (bVarI.hasNext()) {
                    if (comparator.compare(str, (String) bVarI.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long j(Response response) {
        String strA = response.f29037f.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... elements) {
        m.f(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List listUnmodifiableList = Collections.unmodifiableList(th.F(Arrays.copyOf(objArr, objArr.length)));
        m.e(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (m.g(cCharAt, 31) <= 0 || m.g(cCharAt, 127) >= 0) {
                return i4;
            }
        }
        return -1;
    }

    public static final int m(int i4, int i10, String str) {
        m.f(str, "<this>");
        while (i4 < i10) {
            char cCharAt = str.charAt(i4);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i4;
            }
            i4++;
        }
        return i10;
    }

    public static final int n(int i4, int i10, String str) {
        m.f(str, "<this>");
        int i11 = i10 - 1;
        if (i4 <= i11) {
            while (true) {
                char cCharAt = str.charAt(i11);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i11 + 1;
                }
                if (i11 != i4) {
                    i11--;
                }
            }
        }
        return i4;
    }

    public static final String[] o(String[] strArr, String[] other, Comparator comparator) {
        m.f(other, "other");
        m.f(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String name) {
        m.f(name, "name");
        return name.equalsIgnoreCase("Authorization") || name.equalsIgnoreCase("Cookie") || name.equalsIgnoreCase("Proxy-Authorization") || name.equalsIgnoreCase("Set-Cookie");
    }

    public static final int q(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            return -1;
        }
        return c10 - '7';
    }

    public static final Charset r(j jVar, Charset charset) {
        m.f(jVar, "<this>");
        m.f(charset, "default");
        int iW = jVar.w(f29071e);
        if (iW == -1) {
            return charset;
        }
        if (iW == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            m.e(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iW == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            m.e(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iW == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            m.e(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iW == 3) {
            Charset charset2 = a.f32172a;
            Charset charset3 = a.f32176e;
            if (charset3 != null) {
                return charset3;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            m.e(charsetForName, "forName(...)");
            a.f32176e = charsetForName;
            return charsetForName;
        }
        if (iW != 4) {
            throw new AssertionError();
        }
        Charset charset4 = a.f32172a;
        Charset charset5 = a.f32175d;
        if (charset5 != null) {
            return charset5;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        m.e(charsetForName2, "forName(...)");
        a.f32175d = charsetForName2;
        return charsetForName2;
    }

    public static final int s(j jVar) {
        m.f(jVar, "<this>");
        return (jVar.readByte() & 255) | ((jVar.readByte() & 255) << 16) | ((jVar.readByte() & 255) << 8);
    }

    public static final int t(h hVar) throws EOFException {
        int i4 = 0;
        while (!hVar.m0() && hVar.n0(0L) == 61) {
            i4++;
            hVar.readByte();
        }
        return i4;
    }

    public static final boolean u(h0 h0Var, int i4) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        m.f(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = h0Var.d().e() ? h0Var.d().c() - jNanoTime : Long.MAX_VALUE;
        h0Var.d().d(Math.min(jC, timeUnit.toNanos(i4)) + jNanoTime);
        try {
            h hVar = new h();
            while (h0Var.y(8192L, hVar) != -1) {
                hVar.skip(hVar.f30003b);
            }
            if (jC == Long.MAX_VALUE) {
                h0Var.d().a();
                return true;
            }
            h0Var.d().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                h0Var.d().a();
                return false;
            }
            h0Var.d().d(jNanoTime + jC);
            return false;
        } catch (Throwable th2) {
            if (jC == Long.MAX_VALUE) {
                h0Var.d().a();
            } else {
                h0Var.d().d(jNanoTime + jC);
            }
            throw th2;
        }
    }

    public static final Headers v(List list) {
        Headers.Builder builder = new Headers.Builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            builder.b(header.f29250a.q(), header.f29251b.q());
        }
        return builder.d();
    }

    public static final String w(HttpUrl httpUrl, boolean z2) {
        m.f(httpUrl, "<this>");
        int i4 = httpUrl.f28958e;
        String strF = httpUrl.f28957d;
        if (sg.k.e0(strF, ":", false)) {
            strF = a4.a.f(']', "[", strF);
        }
        if (!z2) {
            HttpUrl.Companion companion = HttpUrl.f28952k;
            String str = httpUrl.f28954a;
            companion.getClass();
            if (i4 == HttpUrl.Companion.b(str)) {
                return strF;
            }
        }
        return strF + ':' + i4;
    }

    public static final List x(List list) {
        m.f(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(wf.m.P0(list));
        m.e(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final int y(int i4, String str) {
        if (str == null) {
            return i4;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i4;
        }
    }

    public static final String z(int i4, int i10, String str) {
        int iM = m(i4, i10, str);
        String strSubstring = str.substring(iM, n(iM, i10, str));
        m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
