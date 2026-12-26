package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m1 f24349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m1 f24350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m1 f24351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m1 f24352e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24353a;

    static {
        int i4 = 3;
        f24349b = new m1(i4, 0);
        f24350c = new m1(i4, 1);
        f24351d = new m1(i4, 2);
        f24352e = new m1(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m1(int i4, int i10) {
        super(i4);
        this.f24353a = i10;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        Object b1Var;
        switch (this.f24353a) {
            case 0:
                l0.o oVar = (l0.o) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && oVar.E()) {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            case 2:
                v5 v5Var = (v5) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= oVar3.g(v5Var) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    f6.b(v5Var, null, null, 0L, 0L, 0L, 0L, 0L, oVar3, iIntValue & 14);
                }
                return vf.r.f34459a;
            default:
                t.u0 u0Var = (t.u0) obj;
                l0.o oVar4 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar4.W(-1635067817);
                n2 n2Var = n2.f24403a;
                n2 n2Var2 = n2.f24404b;
                if (u0Var.b(n2Var, n2Var2)) {
                    b1Var = t.c.p(67, 0, t.v.f32464d, 2);
                } else {
                    b1Var = (u0Var.b(n2Var2, n2Var) || u0Var.b(n2.f24405c, n2Var2)) ? new t.b1(83, 67, t.v.f32464d) : t.c.o(7, null);
                }
                oVar4.s(false);
                return b1Var;
        }
    }
}
