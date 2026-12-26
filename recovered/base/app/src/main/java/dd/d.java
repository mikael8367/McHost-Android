package dd;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f19545a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f19546b = ub.c.a("appId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f19547c = ub.c.a("deviceModel");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f19548d = ub.c.a("sessionSdkVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub.c f19549e = ub.c.a("osVersion");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ub.c f19550f = ub.c.a("logEnvironment");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ub.c f19551g = ub.c.a("androidAppInfo");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        b bVar = (b) obj;
        ub.e eVar = (ub.e) obj2;
        eVar.e(f19546b, bVar.f19528a);
        eVar.e(f19547c, Build.MODEL);
        eVar.e(f19548d, "3.0.8");
        eVar.e(f19549e, Build.VERSION.RELEASE);
        eVar.e(f19550f, z.LOG_ENVIRONMENT_PROD);
        eVar.e(f19551g, bVar.f19529b);
    }
}
