package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18964a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z1 f18965b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(z1 z1Var) {
        super(0);
        this.f18965b = z1Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18964a) {
            case 0:
                return this.f18965b.d();
            default:
                this.f18965b.f19287u.invoke(new g2.l(1));
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(z1 z1Var, g2.m mVar) {
        super(0);
        this.f18965b = z1Var;
    }
}
