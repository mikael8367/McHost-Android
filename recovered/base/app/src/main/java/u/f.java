package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f33079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f33080c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33081a;

    static {
        int i4 = 3;
        f33079b = new f(i4, 0);
        f33080c = new f(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i4, int i10) {
        super(i4);
        this.f33081a = i10;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f33081a) {
            case 0:
                q1.j0 j0Var = (q1.j0) obj;
                q1.q0 q0VarB = ((q1.g0) obj2).B(((m2.a) obj3).f28095a);
                int iD0 = j0Var.d0(w.f33175a * 2);
                int iA0 = q0VarB.a0() - iD0;
                if (iA0 < 0) {
                    iA0 = 0;
                }
                int iX = q0VarB.X() - iD0;
                return j0Var.E(iA0, iX >= 0 ? iX : 0, wf.u.f35061a, new e(iD0, 0, q0VarB));
            default:
                q1.j0 j0Var2 = (q1.j0) obj;
                q1.q0 q0VarB2 = ((q1.g0) obj2).B(((m2.a) obj3).f28095a);
                int iD1 = j0Var2.d0(w.f33175a * 2);
                return j0Var2.E(q0VarB2.f30208a + iD1, q0VarB2.f30209b + iD1, wf.u.f35061a, new e(iD1, 1, q0VarB2));
        }
    }
}
