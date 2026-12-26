package okhttp3.internal.http;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kj.d;
import kotlin.jvm.internal.m;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import ph.h;
import ph.k;
import sg.a;
import sg.r;
import wf.t;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpHeaders {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f29192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f29193b;

    static {
        k kVar = k.f30008d;
        f29192a = d.i("\"\\");
        f29193b = d.i("\t ,=");
    }

    public static final boolean a(Response response) {
        if (m.a(response.f29032a.f29016b, "HEAD")) {
            return false;
        }
        int i4 = response.f29035d;
        return (((i4 >= 100 && i4 < 200) || i4 == 204 || i4 == 304) && Util.j(response) == -1 && !"chunked".equalsIgnoreCase(Response.k("Transfer-Encoding", response))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x010a A[EDGE_INSN: B:76:0x010a->B:64:0x010a BREAK  A[LOOP:2: B:22:0x0073->B:63:0x0107], SYNTHETIC] */
    public static final void b(h hVar, ArrayList arrayList) throws EOFException {
        String strC;
        while (true) {
            String strC2 = null;
            while (true) {
                if (strC2 == null) {
                    e(hVar);
                    strC2 = c(hVar);
                    if (strC2 == null) {
                        return;
                    }
                }
                boolean zE = e(hVar);
                String strC3 = c(hVar);
                if (strC3 == null) {
                    if (hVar.m0()) {
                        arrayList.add(new Challenge(strC2, u.f35061a));
                        return;
                    }
                    return;
                }
                int iT = Util.t(hVar);
                boolean zE2 = e(hVar);
                if (zE || !(zE2 || hVar.m0())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iT2 = Util.t(hVar) + iT;
                    while (true) {
                        if (strC3 != null) {
                            if (iT2 != 0) {
                                break;
                                break;
                            }
                            if (iT2 <= 1) {
                                return;
                            }
                            if (hVar.m0()) {
                                strC = c(hVar);
                            } else {
                                strC = c(hVar);
                            }
                            if (strC != null) {
                                return;
                            }
                            if (e(hVar)) {
                            }
                            strC3 = null;
                        } else {
                            strC3 = c(hVar);
                            if (!e(hVar)) {
                                iT2 = Util.t(hVar);
                                if (iT2 != 0) {
                                    break;
                                }
                                if (iT2 <= 1 || e(hVar)) {
                                    return;
                                }
                                if (hVar.m0() || hVar.n0(0L) != 34) {
                                    strC = c(hVar);
                                } else {
                                    if (hVar.readByte() != 34) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    h hVar2 = new h();
                                    while (true) {
                                        long jP0 = hVar.p0(f29192a);
                                        if (jP0 != -1) {
                                            if (hVar.n0(jP0) == 34) {
                                                hVar2.Y(jP0, hVar);
                                                hVar.readByte();
                                                strC = hVar2.Z();
                                                break;
                                            } else if (hVar.f30003b != jP0 + 1) {
                                                hVar2.Y(jP0, hVar);
                                                hVar.readByte();
                                                hVar2.Y(1L, hVar);
                                            }
                                        }
                                        strC = null;
                                        break;
                                    }
                                }
                                if (strC != null || ((String) linkedHashMap.put(strC3, strC)) != null) {
                                    return;
                                }
                                if (e(hVar) && !hVar.m0()) {
                                    return;
                                } else {
                                    strC3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    arrayList.add(new Challenge(strC2, linkedHashMap));
                    strC2 = strC3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strC3 + r.T(iT, "="));
                    m.e(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
                    arrayList.add(new Challenge(strC2, mapSingletonMap));
                }
            }
        }
    }

    public static final String c(h hVar) {
        long jP0 = hVar.p0(f29193b);
        if (jP0 == -1) {
            jP0 = hVar.f30003b;
        }
        if (jP0 != 0) {
            return hVar.u0(jP0, a.f32172a);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    public static final void d(CookieJar cookieJar, HttpUrl url, Headers headers) {
        int i4;
        List list;
        List listUnmodifiableList;
        t tVar;
        Cookie cookie;
        int i10;
        long j;
        Cookie cookie2;
        m.f(cookieJar, "<this>");
        m.f(url, "url");
        m.f(headers, "headers");
        if (cookieJar == CookieJar.f28931a) {
            return;
        }
        Cookie.j.getClass();
        int size = headers.size();
        int i11 = 0;
        int i12 = 0;
        ArrayList arrayList = null;
        while (true) {
            i4 = 2;
            if (i12 >= size) {
                break;
            }
            if ("Set-Cookie".equalsIgnoreCase(headers.d(i12))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(headers.g(i12));
            }
            i12++;
        }
        t tVar2 = t.f35060a;
        if (arrayList != null) {
            List listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
            m.e(listUnmodifiableList2, "{\n      Collections.unmodifiableList(result)\n    }");
            list = listUnmodifiableList2;
        } else {
            list = tVar2;
        }
        int size2 = list.size();
        int i13 = 0;
        ArrayList arrayList2 = null;
        while (i13 < size2) {
            String setCookie = (String) list.get(i13);
            m.f(setCookie, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c10 = ';';
            int iG = Util.g(setCookie, ';', i11, i11, 6);
            char c11 = '=';
            int iG2 = Util.g(setCookie, '=', i11, iG, i4);
            if (iG2 == iG) {
                tVar = tVar2;
                cookie = null;
                i10 = 0;
            } else {
                String strZ = Util.z(i11, iG2, setCookie);
                if (strZ.length() != 0 && Util.l(strZ) == -1) {
                    String strZ2 = Util.z(iG2 + 1, iG, setCookie);
                    if (Util.l(strZ2) == -1) {
                        int i14 = iG + 1;
                        int length = setCookie.length();
                        long j10 = -1;
                        long jB = 253402300799999L;
                        String str = null;
                        String str2 = null;
                        boolean z2 = false;
                        boolean z8 = true;
                        boolean z10 = false;
                        boolean z11 = false;
                        while (true) {
                            if (i14 >= length) {
                                tVar = tVar2;
                                if (j10 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j10 != -1) {
                                    long j11 = jCurrentTimeMillis + (j10 <= 9223372036854775L ? j10 * ((long) 1000) : Long.MAX_VALUE);
                                    j = (j11 < jCurrentTimeMillis || j11 > 253402300799999L) ? 253402300799999L : j11;
                                } else {
                                    j = jB;
                                }
                                String str3 = url.f28957d;
                                if (str2 != null) {
                                    if (!m.a(str3, str2) && (!r.P(str3, str2, false) || str3.charAt((str3.length() - str2.length()) - 1) != '.' || Util.f29073g.e(str3))) {
                                        i10 = 0;
                                        cookie2 = null;
                                    }
                                    cookie = cookie2;
                                    break;
                                }
                                str2 = str3;
                                if (str3.length() != str2.length()) {
                                    PublicSuffixDatabase.f29442e.getClass();
                                    if (PublicSuffixDatabase.f29445h.a(str2) == null) {
                                        i10 = 0;
                                        cookie2 = null;
                                    }
                                    cookie = cookie2;
                                    break;
                                }
                                String strSubstring = "/";
                                i10 = 0;
                                if (str == null || !r.Y(str, "/", false)) {
                                    String strB = url.b();
                                    int iU0 = sg.k.u0(strB, '/', 0, 6);
                                    if (iU0 != 0) {
                                        strSubstring = strB.substring(0, iU0);
                                        m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    }
                                    str = strSubstring;
                                }
                                cookie2 = new Cookie(strZ, strZ2, j, str2, str, z11, z2, z10, z8);
                                cookie = cookie2;
                                break;
                            }
                            t tVar3 = tVar2;
                            int iE = Util.e(setCookie, c10, i14, length);
                            int iE2 = Util.e(setCookie, c11, i14, iE);
                            String strZ3 = Util.z(i14, iE2, setCookie);
                            String strZ4 = iE2 < iE ? Util.z(iE2 + 1, iE, setCookie) : "";
                            if (strZ3.equalsIgnoreCase("expires")) {
                                try {
                                    jB = Cookie.Companion.b(strZ4.length(), strZ4);
                                    z10 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strZ3.equalsIgnoreCase("max-age")) {
                                try {
                                    j10 = Long.parseLong(strZ4);
                                    if (j10 <= 0) {
                                        j10 = Long.MIN_VALUE;
                                    }
                                } catch (NumberFormatException e10) {
                                    Pattern patternCompile = Pattern.compile("-?\\d+");
                                    m.e(patternCompile, "compile(...)");
                                    if (!patternCompile.matcher(strZ4).matches()) {
                                        throw e10;
                                    }
                                    j10 = r.Y(strZ4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                z10 = true;
                            } else if (strZ3.equalsIgnoreCase("domain")) {
                                if (r.P(strZ4, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String strB2 = HostnamesKt.b(sg.k.B0(strZ4, "."));
                                if (strB2 == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strB2;
                                z8 = false;
                            } else if (strZ3.equalsIgnoreCase("path")) {
                                str = strZ4;
                            } else if (strZ3.equalsIgnoreCase("secure")) {
                                z11 = true;
                            } else if (strZ3.equalsIgnoreCase("httponly")) {
                                z2 = true;
                            }
                            i14 = iE + 1;
                            tVar2 = tVar3;
                            c11 = '=';
                            c10 = ';';
                        }
                    } else {
                        tVar = tVar2;
                        cookie = null;
                        i10 = 0;
                    }
                } else {
                    tVar = tVar2;
                    cookie = null;
                    i10 = 0;
                }
            }
            if (cookie != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(cookie);
            }
            i13++;
            i11 = i10;
            tVar2 = tVar;
            i4 = 2;
        }
        t tVar4 = tVar2;
        if (arrayList2 != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            m.e(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
        } else {
            listUnmodifiableList = tVar4;
        }
        if (listUnmodifiableList.isEmpty()) {
            return;
        }
        cookieJar.a(url, listUnmodifiableList);
    }

    public static final boolean e(h hVar) throws EOFException {
        boolean z2 = false;
        while (!hVar.m0()) {
            byte bN0 = hVar.n0(0L);
            if (bN0 == 44) {
                hVar.readByte();
                z2 = true;
            } else {
                if (bN0 != 32 && bN0 != 9) {
                    break;
                }
                hVar.readByte();
            }
        }
        return z2;
    }
}
