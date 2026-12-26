package af;

import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f506c;

    public /* synthetic */ d3(kg.a aVar, l0.t0 t0Var, int i4) {
        this.f504a = i4;
        this.f505b = aVar;
        this.f506c = t0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f504a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    of.f0.o(this.f505b, null, !((Boolean) this.f506c.getValue()).booleanValue(), null, null, null, null, c.f472z, oVar, 805306368, 506);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    of.f0.o(this.f505b, null, !((Boolean) this.f506c.getValue()).booleanValue(), null, null, null, null, lf.x.f27720g, oVar2, 805306368, 506);
                }
                break;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    of.f0.o(this.f505b, null, !x6.d(this.f506c), null, null, null, null, lf.x.f27726n, oVar3, 805306368, 506);
                }
                break;
            default:
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    of.f0.o(this.f505b, null, ((String) this.f506c.getValue()) == null, null, null, null, null, lf.x.f27737y, oVar4, 805306368, 506);
                }
                break;
        }
        return vf.r.f34459a;
    }
}
