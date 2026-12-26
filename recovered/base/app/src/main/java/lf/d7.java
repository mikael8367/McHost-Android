package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d7 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f26851b;

    public /* synthetic */ d7(int i4, kg.a aVar) {
        this.f26850a = 2;
        this.f26851b = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f26850a;
        kg.a aVar = this.f26851b;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    of.f0.o(this.f26851b, null, false, null, null, null, null, q.f27380j2, oVar, 805306368, 510);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    of.f0.o(this.f26851b, null, false, null, null, null, null, x.J, oVar2, 805306368, 510);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                ze.c.d(aVar, (l0.o) obj, l0.p.X(7));
                break;
            case 3:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    t0.a aVarB = t0.f.b(oVar3, -1439340575, new d7(aVar, 4, (byte) 0));
                    long j = of.k.f28724a;
                    oVar3.W(2142919275);
                    long j10 = d1.u.f19349g;
                    j0.i1 i1Var = (j0.i1) oVar3.l(j0.k1.f24278a);
                    j0.b7 b7Var = i1Var.Q;
                    if (b7Var == null) {
                        float f10 = k0.a0.f25170a;
                        b7Var = new j0.b7(j0.k1.c(i1Var, 35), d1.u.d(j0.k1.c(i1Var, 35), i1Var.f24215p) ? j0.k1.e(i1Var, k0.a0.f25174e) : j0.k1.c(i1Var, 35), j0.k1.c(i1Var, k0.a0.f25173d), j0.k1.c(i1Var, k0.a0.f25171b), j0.k1.c(i1Var, k0.a0.f25175f));
                        i1Var.Q = b7Var;
                    }
                    j0.b7 b7VarA = b7Var.a(j, j10, j10, j10, j10);
                    oVar3.s(false);
                    j0.i0.c(null, aVarB, null, null, b7VarA, oVar3, 390);
                }
                break;
            default:
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    j0.t1.i(this.f26851b, null, false, null, null, ze.c.f37262k, oVar4, 196608, 30);
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ d7(kg.a aVar, int i4, byte b10) {
        this.f26850a = i4;
        this.f26851b = aVar;
    }
}
