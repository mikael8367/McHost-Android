package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f19603a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f19604b = ub.c.a("sessionId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f19605c = ub.c.a("firstSessionId");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f19606d = ub.c.a("sessionIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ub.c f19607e = ub.c.a("eventTimestampUs");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ub.c f19608f = ub.c.a("dataCollectionStatus");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ub.c f19609g = ub.c.a("firebaseInstallationId");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ub.c f19610h = ub.c.a("firebaseAuthenticationToken");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        x0 x0Var = (x0) obj;
        ub.e eVar = (ub.e) obj2;
        eVar.e(f19604b, x0Var.f19709a);
        eVar.e(f19605c, x0Var.f19710b);
        eVar.d(f19606d, x0Var.f19711c);
        eVar.c(f19607e, x0Var.f19712d);
        eVar.e(f19608f, x0Var.f19713e);
        eVar.e(f19609g, x0Var.f19714f);
        eVar.e(f19610h, x0Var.f19715g);
    }
}
