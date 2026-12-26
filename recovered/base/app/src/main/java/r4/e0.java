package r4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f31318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f31322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31323f;

    public e0() {
        c0 c0Var = new c0();
        c0Var.f31305b = -1;
        c0Var.f31306c = -1;
        c0Var.f31307d = -1;
        this.f31318a = c0Var;
        this.f31321d = -1;
    }

    public static void a(e0 e0Var, String route) {
        e0Var.getClass();
        kotlin.jvm.internal.m.f(route, "route");
        if (sg.k.s0(route)) {
            throw new IllegalArgumentException("Cannot pop up to an empty route");
        }
        e0Var.f31322e = route;
        e0Var.f31321d = -1;
        e0Var.f31323f = false;
    }
}
