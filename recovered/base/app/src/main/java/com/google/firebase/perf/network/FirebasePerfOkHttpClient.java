package com.google.firebase.perf.network;

import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import pc.f;
import rc.g;
import vc.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfOkHttpClient {
    public static void a(Response response, f fVar, long j, long j10) {
        Request request = response.f29032a;
        if (request == null) {
            return;
        }
        fVar.j(request.f29015a.k().toString());
        fVar.c(request.f29016b);
        RequestBody requestBody = request.f29018d;
        if (requestBody != null) {
            long jA = requestBody.a();
            if (jA != -1) {
                fVar.e(jA);
            }
        }
        ResponseBody responseBody = response.C;
        if (responseBody != null) {
            long jQ = responseBody.Q();
            if (jQ != -1) {
                fVar.h(jQ);
            }
            MediaType mediaTypeX = responseBody.X();
            if (mediaTypeX != null) {
                fVar.g(mediaTypeX.f28975a);
            }
        }
        fVar.d(response.f29035d);
        fVar.f(j);
        fVar.i(j10);
        fVar.b();
    }

    public static void enqueue(Call call, Callback callback) {
        h hVar = new h();
        call.k(new g(callback, uc.f.O, hVar, hVar.f34281a));
    }

    public static Response execute(Call call) throws IOException {
        f fVar = new f(uc.f.O);
        long jE = h.e();
        long jA = h.a();
        try {
            Response responseA = call.a();
            h.e();
            a(responseA, fVar, jE, h.a() - jA);
            return responseA;
        } catch (IOException e10) {
            Request requestQ = call.Q();
            if (requestQ != null) {
                HttpUrl httpUrl = requestQ.f29015a;
                if (httpUrl != null) {
                    fVar.j(httpUrl.k().toString());
                }
                String str = requestQ.f29016b;
                if (str != null) {
                    fVar.c(str);
                }
            }
            fVar.f(jE);
            h.e();
            fVar.i(h.a() - jA);
            rc.h.c(fVar);
            throw e10;
        }
    }
}
