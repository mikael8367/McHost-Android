package d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f19440a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f19441b = new ub.c("currentCacheSizeBytes", com.google.android.recaptcha.internal.a.q(com.google.android.recaptcha.internal.a.p(xb.e.class, new xb.a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f19442c = new ub.c("maxCacheSizeBytes", com.google.android.recaptcha.internal.a.q(com.google.android.recaptcha.internal.a.p(xb.e.class, new xb.a(2))));

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        g7.f fVar = (g7.f) obj;
        ub.e eVar = (ub.e) obj2;
        eVar.c(f19441b, fVar.f22113a);
        eVar.c(f19442c, fVar.f22114b);
    }
}
