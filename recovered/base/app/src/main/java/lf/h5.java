package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h5 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gf.l2 f27006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f27007c;

    public /* synthetic */ h5(gf.l2 l2Var, xe.g gVar, int i4) {
        this.f27005a = i4;
        this.f27006b = l2Var;
        this.f27007c = gVar;
    }

    @Override // kg.a
    public final Object invoke() {
        xe.g gVar;
        switch (this.f27005a) {
            case 0:
                gf.l2 l2Var = this.f27006b;
                l2Var.getClass();
                xg.h1 h1Var = l2Var.f22584k0;
                h1Var.getClass();
                h1Var.k(null, this.f27007c);
                break;
            case 1:
                this.f27006b.Y(this.f27007c);
                break;
            case 2:
                String id2 = this.f27007c.f35954a;
                gf.l2 l2Var2 = this.f27006b;
                l2Var2.getClass();
                kotlin.jvm.internal.m.f(id2, "id");
                if (kotlin.jvm.internal.m.a(l2Var2.N.getValue(), id2)) {
                    l2Var2.l0();
                } else {
                    ug.b2 b2Var = l2Var2.f22609s1;
                    if (b2Var != null) {
                        b2Var.cancel(null);
                    }
                    xe.g gVar2 = l2Var2.f22626y1;
                    if (kotlin.jvm.internal.m.a(gVar2 != null ? gVar2.f35954a : null, id2)) {
                        l2Var2.f22626y1 = null;
                    }
                    vf.g gVar3 = l2Var2.f22629z1;
                    if (kotlin.jvm.internal.m.a((gVar3 == null || (gVar = (xe.g) gVar3.f34445a) == null) ? null : gVar.f35954a, id2)) {
                        l2Var2.f22629z1 = null;
                    }
                }
                break;
            default:
                this.f27006b.Y(this.f27007c);
                break;
        }
        return vf.r.f34459a;
    }
}
