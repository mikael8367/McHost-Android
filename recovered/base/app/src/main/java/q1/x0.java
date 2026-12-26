package q1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f30237b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x0(y0 y0Var, int i4) {
        super(2);
        this.f30236a = i4;
        this.f30237b = y0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f30236a) {
            case 0:
                this.f30237b.a().f30172b = (l0.r) obj2;
                break;
            case 1:
                d0 d0VarA = this.f30237b.a();
                ((androidx.compose.ui.node.a) obj).V(new a0(d0VarA, (kg.e) obj2, d0VarA.L));
                break;
            default:
                androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) obj;
                y0 y0Var = this.f30237b;
                b1 b1Var = y0Var.f30242a;
                d0 d0Var = aVar.U;
                if (d0Var == null) {
                    d0Var = new d0(aVar, b1Var);
                    aVar.U = d0Var;
                }
                y0Var.f30243b = d0Var;
                y0Var.a().d();
                d0 d0VarA2 = y0Var.a();
                if (d0VarA2.f30173c != b1Var) {
                    d0VarA2.f30173c = b1Var;
                    d0VarA2.e(false);
                    androidx.compose.ui.node.a.P(d0VarA2.f30171a, false, 3);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
