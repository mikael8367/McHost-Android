package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f35212b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k1(h1 h1Var, int i4) {
        super(3);
        this.f35211a = i4;
        this.f35212b = h1Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.f35211a) {
            case 0:
                l0.o oVar = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar.W(788931215);
                oVar.W(1157296644);
                h1 h1Var = this.f35212b;
                boolean zG = oVar.g(h1Var);
                Object objM = oVar.M();
                if (zG || objM == l0.k.f26310a) {
                    objM = new e1(h1Var);
                    oVar.i0(objM);
                }
                oVar.s(false);
                e1 e1Var = (e1) objM;
                oVar.s(false);
                return e1Var;
            default:
                l0.o oVar2 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar2.W(-1415685722);
                oVar2.W(1157296644);
                h1 h1Var2 = this.f35212b;
                boolean zG2 = oVar2.g(h1Var2);
                Object objM2 = oVar2.M();
                if (zG2 || objM2 == l0.k.f26310a) {
                    objM2 = new i0(h1Var2);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                i0 i0Var = (i0) objM2;
                oVar2.s(false);
                return i0Var;
        }
    }
}
