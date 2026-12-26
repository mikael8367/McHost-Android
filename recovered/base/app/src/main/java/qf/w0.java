package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31081d;

    public /* synthetic */ w0(int i4, Object obj, Object obj2, Object obj3) {
        this.f31078a = i4;
        this.f31079b = obj;
        this.f31080c = obj2;
        this.f31081d = obj3;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f31078a) {
            case 0:
                q5.j jVar = (q5.j) this.f31079b;
                kg.a aVar = (kg.a) this.f31080c;
                t0.a aVar2 = (t0.a) this.f31081d;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    l0.p.b(jVar, t0.f.b(oVar, 582417725, new lf.q4(aVar, aVar2, 2)), oVar, 48);
                }
                break;
            default:
                ze.l lVar = (ze.l) this.f31079b;
                l0.t0 t0Var = (l0.t0) this.f31080c;
                l0.t0 t0Var2 = (l0.t0) this.f31081d;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(-1746271574);
                    boolean zG = oVar2.g(lVar);
                    Object objM = oVar2.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new lf.t4(lVar, t0Var, t0Var2, 8);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, ze.c.f37269r, oVar2, 805306368, 510);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
