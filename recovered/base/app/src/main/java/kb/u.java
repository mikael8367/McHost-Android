package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f25842a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f25843b = ub.c.a("batteryLevel");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f25844c = ub.c.a("batteryVelocity");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f25845d = ub.c.a("proximityOn");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub.c f25846e = ub.c.a("orientation");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ub.c f25847f = ub.c.a("ramUsed");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ub.c f25848g = ub.c.a("diskUsed");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        ub.e eVar = (ub.e) obj2;
        g1 g1Var = (g1) ((l2) obj);
        eVar.e(f25843b, g1Var.f25652a);
        eVar.d(f25844c, g1Var.f25653b);
        eVar.a(f25845d, g1Var.f25654c);
        eVar.d(f25846e, g1Var.f25655d);
        eVar.c(f25847f, g1Var.f25656e);
        eVar.c(f25848g, g1Var.f25657f);
    }
}
