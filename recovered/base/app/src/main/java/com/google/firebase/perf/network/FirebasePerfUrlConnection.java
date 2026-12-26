package com.google.firebase.perf.network;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import rc.c;
import rc.d;
import uc.f;
import vc.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfUrlConnection {
    public static Object getContent(URL url) throws IOException {
        f fVar = f.O;
        h hVar = new h();
        hVar.d();
        long j = hVar.f34281a;
        pc.f fVar2 = new pc.f(fVar);
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionOpenConnection, hVar, fVar2).f31565a.b();
            }
            return uRLConnectionOpenConnection instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionOpenConnection, hVar, fVar2).f31564a.b() : uRLConnectionOpenConnection.getContent();
        } catch (IOException e10) {
            fVar2.f(j);
            fVar2.i(hVar.b());
            fVar2.j(url.toString());
            rc.h.c(fVar2);
            throw e10;
        }
    }

    public static Object instrument(Object obj) {
        if (obj instanceof HttpsURLConnection) {
            return new d((HttpsURLConnection) obj, new h(), new pc.f(f.O));
        }
        return obj instanceof HttpURLConnection ? new c((HttpURLConnection) obj, new h(), new pc.f(f.O)) : obj;
    }

    public static InputStream openStream(URL url) throws IOException {
        f fVar = f.O;
        h hVar = new h();
        if (!fVar.f33414c.get()) {
            return url.openConnection().getInputStream();
        }
        hVar.d();
        long j = hVar.f34281a;
        pc.f fVar2 = new pc.f(fVar);
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionOpenConnection, hVar, fVar2).f31565a.e();
            }
            return uRLConnectionOpenConnection instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionOpenConnection, hVar, fVar2).f31564a.e() : uRLConnectionOpenConnection.getInputStream();
        } catch (IOException e10) {
            fVar2.f(j);
            fVar2.i(hVar.b());
            fVar2.j(url.toString());
            rc.h.c(fVar2);
            throw e10;
        }
    }

    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        f fVar = f.O;
        h hVar = new h();
        hVar.d();
        long j = hVar.f34281a;
        pc.f fVar2 = new pc.f(fVar);
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionOpenConnection, hVar, fVar2).f31565a.c(clsArr);
            }
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                return new c((HttpURLConnection) uRLConnectionOpenConnection, hVar, fVar2).f31564a.c(clsArr);
            }
            return uRLConnectionOpenConnection.getContent(clsArr);
        } catch (IOException e10) {
            fVar2.f(j);
            fVar2.i(hVar.b());
            fVar2.j(url.toString());
            rc.h.c(fVar2);
            throw e10;
        }
    }
}
