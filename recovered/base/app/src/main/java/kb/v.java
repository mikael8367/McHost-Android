package kb;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f25858a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f25859b = ub.c.a("timestamp");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f25860c = ub.c.a(HandleInvocationsFromAdViewer.KEY_AD_TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f25861d = ub.c.a("app");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub.c f25862e = ub.c.a("device");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ub.c f25863f = ub.c.a("log");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ub.c f25864g = ub.c.a("rollouts");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        ub.e eVar = (ub.e) obj2;
        t0 t0Var = (t0) ((q2) obj);
        eVar.c(f25859b, t0Var.f25836a);
        eVar.e(f25860c, t0Var.f25837b);
        eVar.e(f25861d, t0Var.f25838c);
        eVar.e(f25862e, t0Var.f25839d);
        eVar.e(f25863f, t0Var.f25840e);
        eVar.e(f25864g, t0Var.f25841f);
    }
}
