package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p3 f2599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g3 f2600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2601d;

    public /* synthetic */ n2(p3 p3Var, g3 g3Var, l0.t0 t0Var, int i4) {
        this.f2598a = i4;
        this.f2599b = p3Var;
        this.f2600c = g3Var;
        this.f2601d = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f2598a) {
            case 0:
                g2 g2Var = g2.f2453e;
                l0.t0 t0Var = this.f2601d;
                String text = (String) t0Var.getValue();
                kotlin.jvm.internal.m.f(text, "text");
                g3 g3Var = this.f2600c;
                p3 p3Var = this.f2599b;
                p3Var.b(new i3((ag.c) null, g2Var, g3Var, p3Var, text));
                t0Var.setValue("");
                break;
            default:
                l0.t0 t0Var2 = this.f2601d;
                t0Var2.setValue(Boolean.valueOf(!((Boolean) t0Var2.getValue()).booleanValue()));
                if (((Boolean) t0Var2.getValue()).booleanValue()) {
                    p3 p3Var2 = this.f2599b;
                    p3Var2.b(new b5.q(p3Var2, this.f2600c, (ag.c) null, 4));
                }
                break;
        }
        return vf.r.f34459a;
    }
}
