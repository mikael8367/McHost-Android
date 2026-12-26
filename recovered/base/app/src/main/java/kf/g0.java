package kf;

import cf.n5;
import l0.i2;
import l0.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f25962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f25963c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(t0 t0Var, t0 t0Var2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f25961a = i4;
        this.f25962b = t0Var;
        this.f25963c = t0Var2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f25961a) {
            case 0:
                return new g0(this.f25962b, this.f25963c, cVar, 0);
            case 1:
                return new g0(this.f25962b, this.f25963c, cVar, 1);
            case 2:
                return new g0(this.f25962b, this.f25963c, cVar, 2);
            default:
                return new g0(this.f25962b, this.f25963c, cVar, 3);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f25961a) {
            case 0:
                g0 g0Var = (g0) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                g0Var.invokeSuspend(rVar);
                return rVar;
            case 1:
                g0 g0Var2 = (g0) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                g0Var2.invokeSuspend(rVar2);
                return rVar2;
            case 2:
                g0 g0Var3 = (g0) create(c0Var, cVar);
                vf.r rVar3 = vf.r.f34459a;
                g0Var3.invokeSuspend(rVar3);
                return rVar3;
            default:
                g0 g0Var4 = (g0) create(c0Var, cVar);
                vf.r rVar4 = vf.r.f34459a;
                g0Var4.invokeSuspend(rVar4);
                return rVar4;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f25961a;
        vf.r rVar = vf.r.f34459a;
        t0 t0Var = this.f25963c;
        t0 t0Var2 = this.f25962b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                i2 i2Var = h0.f25966a;
                if (((Boolean) t0Var2.getValue()).booleanValue()) {
                    t0Var.setValue(Boolean.FALSE);
                }
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                i2 i2Var2 = h0.f25966a;
                if (((Boolean) t0Var2.getValue()).booleanValue()) {
                    t0Var.setValue(null);
                }
                break;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                t0Var2.setValue(null);
                t0Var.setValue(null);
                break;
            default:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                if (((Boolean) t0Var2.getValue()).booleanValue()) {
                    t0Var.setValue(Boolean.FALSE);
                }
                break;
        }
        return rVar;
    }
}
