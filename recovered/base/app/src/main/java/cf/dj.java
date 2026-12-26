package cf;

import java.io.File;
import java.util.concurrent.TimeUnit;
import okhttp3.Authenticator;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f3552a;

    public dj(OkHttpClient http) {
        kotlin.jvm.internal.m.f(http, "http");
        OkHttpClient.Builder builderC = http.c();
        builderC.f28986c.clear();
        builderC.f28987d.clear();
        Authenticator authenticator = Authenticator.f28856a;
        kotlin.jvm.internal.m.f(authenticator, "authenticator");
        builderC.f28990g = authenticator;
        if (!authenticator.equals(builderC.f28995m)) {
            builderC.A = null;
        }
        builderC.f28995m = authenticator;
        CookieJar cookieJar = CookieJar.f28931a;
        kotlin.jvm.internal.m.f(cookieJar, "cookieJar");
        builderC.j = cookieJar;
        builderC.f28991h = false;
        builderC.f28992i = false;
        builderC.b(20L, TimeUnit.MINUTES);
        builderC.d(45L, TimeUnit.SECONDS);
        this.f3552a = new OkHttpClient(builderC);
    }

    public final Object a(w2 w2Var, File file, kg.f fVar, cg.i iVar) throws Throwable {
        String str = w2Var.f5149h;
        if (str == null) {
            throw new sc("INVALID_URL", "Missing download URL", wf.u.f35061a);
        }
        Object objB = b(str, w2Var.f5147f, file, new of(26), 2147483648L, fVar, iVar);
        bg.a aVar = bg.a.f2840a;
        vf.r rVar = vf.r.f34459a;
        if (objB != aVar) {
            objB = rVar;
        }
        return objB == aVar ? objB : rVar;
    }

    public final Object b(String str, long j, File file, kg.c cVar, long j10, kg.f fVar, cg.c cVar2) throws Throwable {
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new cj(j10, j, file, cVar, str, this, fVar, null), cVar2);
        return objP == bg.a.f2840a ? objP : vf.r.f34459a;
    }
}
