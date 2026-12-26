package q2;

import t.a0;
import t.b0;
import t.d1;
import t.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f30258e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        super(0);
        this.f30254a = i4;
        this.f30255b = obj;
        this.f30256c = obj2;
        this.f30257d = obj3;
        this.f30258e = obj4;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f30254a) {
            case 0:
                ((s) this.f30255b).d((kg.a) this.f30256c, (p) this.f30257d, (m2.l) this.f30258e);
                break;
            default:
                Float f10 = (Float) this.f30257d;
                Float f11 = (Float) this.f30255b;
                b0 b0Var = (b0) this.f30256c;
                if (!f11.equals(b0Var.f32336a) || !f10.equals(b0Var.f32337b)) {
                    a0 a0Var = (a0) this.f30258e;
                    b0Var.f32336a = f11;
                    b0Var.f32337b = f10;
                    b0Var.f32339d = new r0(a0Var, d1.f32361a, f11, f10, null);
                    b0Var.D.f32358b.setValue(Boolean.TRUE);
                    b0Var.f32340e = false;
                    b0Var.f32341f = true;
                }
                break;
        }
        return vf.r.f34459a;
    }
}
