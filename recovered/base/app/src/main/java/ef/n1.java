package ef;

import cf.n5;
import gf.l2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f21049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f21050c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n1(l2 l2Var, l0.t0 t0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f21048a = i4;
        this.f21049b = l2Var;
        this.f21050c = t0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f21048a) {
            case 0:
                return new n1(this.f21049b, this.f21050c, cVar, 0);
            default:
                return new n1(this.f21049b, this.f21050c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f21048a) {
            case 0:
                n1 n1Var = (n1) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                n1Var.invokeSuspend(rVar);
                return rVar;
            default:
                n1 n1Var2 = (n1) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                n1Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f21048a;
        vf.r rVar = vf.r.f34459a;
        l2 l2Var = this.f21049b;
        l0.t0 t0Var = this.f21050c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                List list = p1.f21074a;
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    l2Var.getClass();
                    ug.e0.D(androidx.lifecycle.t0.j(l2Var), null, null, new gf.c1(l2Var, null, 8), 3);
                }
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                List list2 = p1.f21074a;
                if (!((Boolean) t0Var.getValue()).booleanValue()) {
                    l2Var.W("shop_opened");
                }
                break;
        }
        return rVar;
    }
}
