package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f24780b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(l0.t0 t0Var, int i4) {
        super(2);
        this.f24779a = i4;
        this.f24780b = t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        float fMin;
        int i4 = this.f24779a;
        vf.r rVar = vf.r.f34459a;
        l0.t0 t0Var = this.f24780b;
        switch (i4) {
            case 0:
                m2.j jVar = (m2.j) obj;
                m2.j jVar2 = (m2.j) obj2;
                float f10 = d3.f24039a;
                int i10 = jVar2.f28113a;
                int i11 = jVar2.f28116d;
                int i12 = jVar2.f28115c;
                int i13 = jVar2.f28114b;
                int i14 = jVar.f28115c;
                int i15 = jVar.f28114b;
                int i16 = jVar.f28116d;
                int i17 = jVar.f28113a;
                float fMin2 = 1.0f;
                if (i10 >= i14) {
                    fMin = 0.0f;
                } else if (i12 <= i17) {
                    fMin = 1.0f;
                } else if (i12 - i10 == 0) {
                    fMin = 0.0f;
                } else {
                    fMin = (((Math.min(jVar.f28115c, i12) + Math.max(i17, i10)) / 2) - i10) / (i12 - jVar2.f28113a);
                }
                if (i13 >= i16) {
                    fMin2 = 0.0f;
                } else if (i11 > i15) {
                    if (i11 - i13 == 0) {
                        fMin2 = 0.0f;
                    } else {
                        fMin2 = (((Math.min(i16, i11) + Math.max(i15, i13)) / 2) - i13) / (i11 - i13);
                    }
                }
                t0Var.setValue(new d1.p0(d1.h0.i(fMin, fMin2)));
                break;
            case 1:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    ((kg.e) t0Var.getValue()).invoke(oVar, 0);
                }
                break;
            case 2:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    cf.j5.b(y1.l.a(x0.l.f35300a, false, q2.c.f30259b), t0.f.b(oVar2, -533674951, new z(t0Var, 1)), oVar2, 48);
                }
                break;
            default:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    l0.e0 e0Var = q2.k.f30287a;
                    ((kg.e) t0Var.getValue()).invoke(oVar3, 0);
                }
                break;
        }
        return rVar;
    }
}
