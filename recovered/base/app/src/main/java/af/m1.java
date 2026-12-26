package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3 f680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f681c;

    public m1(l0.t0 t0Var, c3 c3Var, l0.t0 t0Var2) {
        this.f679a = t0Var;
        this.f680b = c3Var;
        this.f681c = t0Var2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(-1746271574);
            l0.t0 t0Var = this.f679a;
            boolean zG = oVar.g(t0Var);
            c3 c3Var = this.f680b;
            boolean zG2 = zG | oVar.g(c3Var);
            Object objM = oVar.M();
            if (zG2 || objM == l0.k.f26310a) {
                objM = new l1(0, (Object) c3Var, (Object) t0Var, (Object) this.f681c);
                oVar.i0(objM);
            }
            oVar.s(false);
            j0.t1.i((kg.a) objM, null, false, null, null, t0.f.b(oVar, 180261595, new k1(c3Var, 3)), oVar, 196608, 30);
        }
        return vf.r.f34459a;
    }
}
