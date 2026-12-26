package ef;

import cf.n5;
import gf.l2;
import java.util.List;
import java.util.Set;
import l0.i2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f21064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f21065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f21066d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1(l2 l2Var, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f21063a = i4;
        this.f21064b = l2Var;
        this.f21065c = t0Var;
        this.f21066d = t0Var2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f21063a) {
            case 0:
                return new o1(this.f21064b, this.f21065c, this.f21066d, cVar, 0);
            default:
                return new o1(this.f21064b, this.f21065c, this.f21066d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f21063a) {
            case 0:
                o1 o1Var = (o1) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                o1Var.invokeSuspend(rVar);
                return rVar;
            default:
                o1 o1Var2 = (o1) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                o1Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f21063a;
        vf.r rVar = vf.r.f34459a;
        l2 l2Var = this.f21064b;
        l0.t0 t0Var = this.f21065c;
        l0.t0 t0Var2 = this.f21066d;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                List list = p1.f21074a;
                if (!((Boolean) t0Var.getValue()).booleanValue()) {
                    q1 q1Var = (q1) t0Var2.getValue();
                    q1Var.getClass();
                    Set set = k.f21006a;
                    if (k.a(q1Var.f21102p)) {
                        l2Var.W("shop_opened_asia");
                    }
                }
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                i2 i2Var = kf.h0.f25966a;
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    t0Var2.setValue(Boolean.TRUE);
                } else if (((Boolean) t0Var2.getValue()).booleanValue()) {
                    t0Var2.setValue(Boolean.FALSE);
                    l2Var.s();
                }
                break;
        }
        return rVar;
    }
}
