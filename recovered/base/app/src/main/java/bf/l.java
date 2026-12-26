package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f2531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f2532c;

    public /* synthetic */ l(l0 l0Var, e eVar, int i4) {
        this.f2530a = i4;
        this.f2531b = l0Var;
        this.f2532c = eVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f2530a) {
            case 0:
                g2 it = (g2) obj;
                kotlin.jvm.internal.m.f(it, "it");
                e server = this.f2532c;
                kotlin.jvm.internal.m.f(server, "server");
                l0 l0Var = this.f2531b;
                l0Var.a(new af.l3(server, it, l0Var, null, 1));
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e server2 = this.f2532c;
                kotlin.jvm.internal.m.f(server2, "server");
                l0 l0Var2 = this.f2531b;
                l0Var2.a(new k0(l0Var2, server2, zBooleanValue, null, 0));
                break;
            default:
                l0 l0Var3 = this.f2531b;
                l0Var3.f2535c.a((String) obj, new j(l0Var3, 2), new af.c0(5, l0Var3, this.f2532c));
                break;
        }
        return vf.r.f34459a;
    }
}
