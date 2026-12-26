package gf;

import cf.kj;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f22826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22827d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w1(l2 l2Var, String str, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22824a = i4;
        this.f22826c = l2Var;
        this.f22827d = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22824a) {
            case 0:
                return new w1(this.f22826c, this.f22827d, cVar, 0);
            default:
                return new w1(this.f22826c, this.f22827d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22824a) {
            case 0:
                break;
        }
        return ((w1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        xe.g gVar;
        switch (this.f22824a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22825b;
                if (i4 == 0) {
                    n5.y(obj);
                    ve.d0 d0Var = this.f22826c.f22559b;
                    this.f22825b = 1;
                    if (d0Var.p(this.f22827d, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22825b;
                vf.r rVar = vf.r.f34459a;
                l2 l2Var = this.f22826c;
                if (i10 != 0) {
                    if (i10 == 1) {
                        n5.y(obj);
                    } else {
                        if (i10 == 2) {
                            n5.y(obj);
                            if (((Boolean) obj).booleanValue()) {
                                kj kjVar = l2Var.f22586l;
                                this.f22825b = 3;
                                obj = kjVar.f4173a.m(this.f22827d, this);
                                if (obj == aVar2) {
                                    return aVar2;
                                }
                            }
                            return rVar;
                        }
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    gVar = (xe.g) obj;
                    if (gVar != null) {
                        l2Var.k0(gVar);
                    }
                    return rVar;
                }
                n5.y(obj);
                c1 c1Var = new c1(l2Var, null, 10);
                this.f22825b = 1;
                if (ug.e0.R(15000L, c1Var, this) == aVar2) {
                    return aVar2;
                }
                ve.d0 d0Var2 = l2Var.f22559b;
                this.f22825b = 2;
                obj = d0Var2.k();
                if (obj == aVar2) {
                    return aVar2;
                }
                if (((Boolean) obj).booleanValue()) {
                    kj kjVar2 = l2Var.f22586l;
                    this.f22825b = 3;
                    obj = kjVar2.f4173a.m(this.f22827d, this);
                    if (obj == aVar2) {
                        return aVar2;
                    }
                    gVar = (xe.g) obj;
                    if (gVar != null) {
                        l2Var.k0(gVar);
                    }
                }
                return rVar;
        }
    }
}
