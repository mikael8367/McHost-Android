package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bc.b f19646a;

    public l(bc.b transportFactoryProvider) {
        kotlin.jvm.internal.m.f(transportFactoryProvider, "transportFactoryProvider");
        this.f19646a = transportFactoryProvider;
    }

    public final void a(o0 o0Var) {
        ((d7.q) ((a7.f) this.f19646a.get())).a("FIREBASE_APPQUALITY_SESSION", new a7.c("json"), new a6.o(this, 10)).r(new a7.a(o0Var, a7.d.f270a, null), new a6.o(8));
    }
}
