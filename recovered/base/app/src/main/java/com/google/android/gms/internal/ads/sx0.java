package com.google.android.gms.internal.ads;

import com.unity3d.services.core.network.model.HttpRequest;
import java.io.Closeable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sx0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j51 f12963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vb1 f12964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpURLConnection f12965c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        HttpURLConnection httpURLConnection = this.f12965c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public final HttpURLConnection k(vb1 vb1Var) throws IOException {
        this.f12963a = new ap0(12, (byte) 0);
        this.f12964b = vb1Var;
        ((Integer) this.f12963a.mo48zza()).getClass();
        vb1 vb1Var2 = this.f12964b;
        vb1Var2.getClass();
        Set set = zz.f15867f;
        mr mrVar = u7.k.C.f33322q;
        int iIntValue = ((Integer) v7.r.f34166e.f34169c.a(yl.f15210t0)).intValue();
        URL url = new URL(vb1Var2.f13864b);
        int i4 = 0;
        while (true) {
            i4++;
            if (i4 > 20) {
                throw new IOException("Too many redirects (20)");
            }
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
            uRLConnectionOpenConnection.setReadTimeout(iIntValue);
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Invalid protocol.");
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            a8.j jVar = new a8.j();
            jVar.a(httpURLConnection, null);
            httpURLConnection.setInstanceFollowRedirects(false);
            int responseCode = httpURLConnection.getResponseCode();
            jVar.b(httpURLConnection, responseCode);
            if (responseCode / 100 != 3) {
                this.f12965c = httpURLConnection;
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            if (headerField == null) {
                throw new IOException("Missing Location header in redirect");
            }
            URL url2 = new URL(url, headerField);
            String protocol = url2.getProtocol();
            if (protocol == null) {
                throw new IOException("Protocol is null");
            }
            if (!protocol.equals("http") && !protocol.equals(HttpRequest.DEFAULT_SCHEME)) {
                throw new IOException("Unsupported scheme: ".concat(protocol));
            }
            String strConcat = "Redirecting to ".concat(headerField);
            int i10 = z7.z.f37050b;
            a8.m.a(strConcat);
            httpURLConnection.disconnect();
            url = url2;
        }
    }
}
