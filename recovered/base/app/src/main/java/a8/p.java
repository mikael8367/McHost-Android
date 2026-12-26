package a8;

import android.content.Context;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.yl;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import s.f0;
import v7.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f318c;

    public p(Context context, String str) {
        this.f316a = context;
        this.f317b = str;
    }

    public final o a(String str, HashMap map) {
        o oVar = o.f313c;
        o oVar2 = o.f312b;
        if (str != null) {
            ul ulVar = yl.f14995g;
            r rVar = r.f34166e;
            if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || !str.isEmpty()) {
                if (!((Boolean) rVar.f34169c.a(yl.f15162q3)).booleanValue() || !v7.p.f34156g.f34159c) {
                    try {
                        StringBuilder sb2 = new StringBuilder(str.length() + 13);
                        sb2.append("Pinging URL: ");
                        sb2.append(str);
                        m.a(sb2.toString());
                        HttpURLConnection httpURLConnection = (HttpURLConnection) b(str).openConnection();
                        try {
                            f fVar = v7.p.f34156g.f34157a;
                            String str2 = this.f317b;
                            httpURLConnection.setConnectTimeout(60000);
                            httpURLConnection.setInstanceFollowRedirects(true);
                            httpURLConnection.setReadTimeout(60000);
                            if (str2 != null) {
                                httpURLConnection.setRequestProperty("User-Agent", str2);
                            }
                            httpURLConnection.setUseCaches(false);
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                }
                            }
                            j jVar = new j();
                            jVar.a(httpURLConnection, null);
                            int responseCode = httpURLConnection.getResponseCode();
                            jVar.b(httpURLConnection, responseCode);
                            if (responseCode < 200 || responseCode >= 300) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(responseCode).length() + 54 + str.length());
                                sb3.append("Received non-success response code ");
                                sb3.append(responseCode);
                                sb3.append(" from pinging URL: ");
                                sb3.append(str);
                                m.f(sb3.toString());
                                if (responseCode == 502) {
                                    oVar2 = oVar;
                                }
                            } else {
                                if (((Boolean) r.f34166e.f34169c.a(yl.f15085l9)).booleanValue()) {
                                    this.f318c = httpURLConnection.getHeaderField("X-Afma-Ad-Event-Value");
                                }
                                oVar2 = o.f311a;
                            }
                            return oVar2;
                        } finally {
                            httpURLConnection.disconnect();
                        }
                    } catch (MalformedURLException e10) {
                        e = e10;
                        oVar = oVar2;
                        c(str, e);
                        return oVar;
                    } catch (IOException e11) {
                        e = e11;
                        String message = e.getMessage();
                        StringBuilder sb4 = new StringBuilder(f0.h(str.length() + 27, message));
                        sb4.append("Error while pinging URL: ");
                        sb4.append(str);
                        sb4.append(". ");
                        sb4.append(message);
                        m.f(sb4.toString());
                        return oVar;
                    } catch (IndexOutOfBoundsException e12) {
                        e = e12;
                        oVar = oVar2;
                        c(str, e);
                        return oVar;
                    } catch (RuntimeException e13) {
                        e = e13;
                        String message2 = e.getMessage();
                        StringBuilder sb5 = new StringBuilder(f0.h(str.length() + 27, message2));
                        sb5.append("Error while pinging URL: ");
                        sb5.append(str);
                        sb5.append(". ");
                        sb5.append(message2);
                        m.f(sb5.toString());
                        return oVar;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        return oVar2;
    }

    public final URL b(String str) {
        URL url = null;
        try {
            url = new URI(str).toURL();
        } catch (IllegalArgumentException e10) {
            e = e10;
            c(str, e);
        } catch (MalformedURLException e11) {
            e = e11;
            c(str, e);
        } catch (URISyntaxException e12) {
            c(str, e12);
            if (((Boolean) r.f34166e.f34169c.a(yl.f14978f)).booleanValue()) {
                try {
                    m.a("Attempting to parse components, encode, and reconstruct URI.");
                    URL url2 = new URL(str);
                    URI uri = new URI(url2.getProtocol(), url2.getUserInfo(), url2.getHost(), url2.getPort(), url2.getPath(), url2.getQuery(), url2.getRef());
                    url = uri.toURL();
                    String string = uri.toString();
                    StringBuilder sb2 = new StringBuilder(str.length() + 114 + string.length());
                    sb2.append("Successfully constructed URL after component encoding via new URI(parts).toURL() for original: \"");
                    sb2.append(str);
                    sb2.append("\" -> encoded URI: ");
                    sb2.append(string);
                    m.a(sb2.toString());
                } catch (IllegalArgumentException | MalformedURLException | URISyntaxException e13) {
                    c(str, e13);
                }
            }
        }
        if (url != null) {
            return url;
        }
        StringBuilder sb3 = new StringBuilder(str.length() + 47);
        sb3.append("Falling back to direct new URL(\"");
        sb3.append(str);
        sb3.append("\") constructor.");
        m.a(sb3.toString());
        return new URL(str);
    }

    public final void c(String str, Exception exc) {
        String message = exc.getMessage();
        StringBuilder sb2 = new StringBuilder(str.length() + 32 + String.valueOf(message).length());
        sb2.append("Error while parsing ping URL: ");
        sb2.append(str);
        sb2.append(". ");
        sb2.append(message);
        m.f(sb2.toString());
        dv.a(this.f316a).c(exc, "HttpUrlPinger.pingUrl", ((Integer) r.f34166e.f34169c.a(yl.De)).intValue() / 100.0f);
    }

    @Override // a8.e
    public final o zza(String str) {
        return a(str, null);
    }
}
