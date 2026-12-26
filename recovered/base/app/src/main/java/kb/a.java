package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25530a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f25531b = ub.c.a("arch");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f25532c = ub.c.a("libraryName");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ub.c f25533d = ub.c.a("buildId");

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        ub.e eVar = (ub.e) obj2;
        g0 g0Var = (g0) ((t1) obj);
        eVar.e(f25531b, g0Var.f25649a);
        eVar.e(f25532c, g0Var.f25650b);
        eVar.e(f25533d, g0Var.f25651c);
    }
}
