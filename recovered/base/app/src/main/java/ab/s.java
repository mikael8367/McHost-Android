package ab;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f371c = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f373b;

    public s() {
        o oVar = o.f366d;
        if (g.f345d == null) {
            g gVar = new g(0, false);
            gVar.f347b = false;
            g.f345d = gVar;
        }
        g gVar2 = g.f345d;
        this.f372a = oVar;
        this.f373b = gVar2;
    }

    public final void a(g4.p pVar) {
        o oVar = this.f372a;
        oVar.getClass();
        o.b(pVar.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        oVar.f367a = null;
        oVar.f368b = 0L;
    }
}
