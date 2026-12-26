package okhttp3.internal.tls;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.m;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import s.f0;
import sg.k;
import sg.r;
import wf.t;
import x8.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OkHostnameVerifier implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OkHostnameVerifier f29453a = new OkHostnameVerifier();

    private OkHostnameVerifier() {
    }

    public static List a(X509Certificate x509Certificate, int i4) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && m.a(list.get(0), Integer.valueOf(i4)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return t.f35060a;
    }

    public static boolean b(String str) {
        int i4;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(f0.n("endIndex < beginIndex: ", length2, " < 0").toString());
        }
        if (length2 > str.length()) {
            StringBuilder sbD = b.d("endIndex > string.length: ", length2, " > ");
            sbD.append(str.length());
            throw new IllegalArgumentException(sbD.toString().toString());
        }
        long j = 0;
        int i10 = 0;
        while (i10 < length2) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 128) {
                j++;
            } else {
                if (cCharAt < 2048) {
                    i4 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i4 = 3;
                } else {
                    int i11 = i10 + 1;
                    char cCharAt2 = i11 < length2 ? str.charAt(i11) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j++;
                        i10 = i11;
                    } else {
                        j += (long) 4;
                        i10 += 2;
                    }
                }
                j += (long) i4;
            }
            i10++;
        }
        return length == ((int) j);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    public static boolean c(String host, X509Certificate x509Certificate) {
        boolean zA;
        int length;
        m.f(host, "host");
        byte[] bArr = Util.f29067a;
        if (Util.f29073g.e(host)) {
            String strB = HostnamesKt.b(host);
            List listA = a(x509Certificate, 7);
            if (!listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (m.a(strB, HostnamesKt.b((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (b(host)) {
            Locale locale = Locale.US;
            host = b.c(locale, "US", host, locale, "this as java.lang.String).toLowerCase(locale)");
        }
        List<String> listA2 = a(x509Certificate, 2);
        if (!listA2.isEmpty()) {
            for (String strC : listA2) {
                f29453a.getClass();
                if (host.length() == 0 || r.Y(host, ".", false) || r.P(host, "..", false) || strC == null || strC.length() == 0 || r.Y(strC, ".", false) || r.P(strC, "..", false)) {
                    zA = false;
                } else {
                    String strConcat = !r.P(host, ".", false) ? host.concat(".") : host;
                    if (!r.P(strC, ".", false)) {
                        strC = strC.concat(".");
                    }
                    if (b(strC)) {
                        Locale locale2 = Locale.US;
                        strC = b.c(locale2, "US", strC, locale2, "this as java.lang.String).toLowerCase(locale)");
                    }
                    if (!k.e0(strC, "*", false)) {
                        zA = m.a(strConcat, strC);
                    } else if (!r.Y(strC, "*.", false) || k.p0(strC, '*', 1, 4) != -1 || strConcat.length() < strC.length() || "*.".equals(strC)) {
                        zA = false;
                    } else {
                        String strSubstring = strC.substring(1);
                        m.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                        if (r.P(strConcat, strSubstring, false) && ((length = strConcat.length() - strSubstring.length()) <= 0 || k.u0(strConcat, '.', length - 1, 4) == -1)) {
                            zA = true;
                        } else {
                            zA = false;
                        }
                    }
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String host, SSLSession session) {
        m.f(host, "host");
        m.f(session, "session");
        if (b(host)) {
            try {
                Certificate certificate = session.getPeerCertificates()[0];
                m.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                return c(host, (X509Certificate) certificate);
            } catch (SSLException unused) {
            }
        }
        return false;
    }
}
