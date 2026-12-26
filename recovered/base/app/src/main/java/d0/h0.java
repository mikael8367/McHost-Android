package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0.k1 f19076b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(f0.k1 k1Var, int i4) {
        super(0);
        this.f19075a = i4;
        this.f19076b = k1Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f19075a) {
            case 0:
                this.f19076b.k();
                return Boolean.TRUE;
            case 1:
                this.f19076b.f(true);
                return Boolean.TRUE;
            case 2:
                this.f19076b.b(true);
                return Boolean.TRUE;
            case 3:
                this.f19076b.d();
                return Boolean.TRUE;
            case 4:
                f0.k1 k1Var = this.f19076b;
                k1Var.b(true);
                k1Var.j();
                return vf.r.f34459a;
            case 5:
                f0.k1 k1Var2 = this.f19076b;
                k1Var2.d();
                k1Var2.j();
                return vf.r.f34459a;
            case 6:
                f0.k1 k1Var3 = this.f19076b;
                k1Var3.k();
                k1Var3.j();
                return vf.r.f34459a;
            default:
                f0.k1 k1Var4 = this.f19076b;
                g2.u uVarC = f0.k1.c(k1Var4.i().f21872a, cf.e1.b(0, k1Var4.i().f21872a.f79a.length()));
                k1Var4.f21363c.invoke(uVarC);
                k1Var4.f21377r = g2.u.a(k1Var4.f21377r, null, uVarC.f21873b, 5);
                k1Var4.f(true);
                return vf.r.f34459a;
        }
    }
}
