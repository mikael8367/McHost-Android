package d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ub.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f19436a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ub.c f19437b = new ub.c("logSource", com.google.android.recaptcha.internal.a.q(com.google.android.recaptcha.internal.a.p(xb.e.class, new xb.a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ub.c f19438c = new ub.c("logEventDropped", com.google.android.recaptcha.internal.a.q(com.google.android.recaptcha.internal.a.p(xb.e.class, new xb.a(2))));

    @Override // ub.a
    public final void a(Object obj, Object obj2) {
        g7.e eVar = (g7.e) obj;
        ub.e eVar2 = (ub.e) obj2;
        eVar2.e(f19437b, eVar.f22111a);
        eVar2.e(f19438c, eVar.f22112b);
    }
}
