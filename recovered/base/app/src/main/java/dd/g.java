package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f19591a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f19592b = ub.c.a("eventType");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f19593c = ub.c.a("sessionData");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f19594d = ub.c.a("applicationInfo");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        o0 o0Var = (o0) obj;
        ub.e eVar = (ub.e) obj2;
        o0Var.getClass();
        eVar.e(f19592b, n.SESSION_START);
        eVar.e(f19593c, o0Var.f19660a);
        eVar.e(f19594d, o0Var.f19661b);
    }
}
