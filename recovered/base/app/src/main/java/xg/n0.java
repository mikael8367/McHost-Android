package xg;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36146a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ h f36148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object[] f36149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cg.i f36150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n0(ag.c cVar, kg.g gVar) {
        super(3, cVar);
        this.f36150e = (cg.i) gVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [cg.i, kg.g] */
    /* JADX WARN: Type inference failed for: r1v1, types: [cg.i, kg.f] */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        h hVar = (h) obj;
        Object[] objArr = (Object[]) obj2;
        ag.c cVar = (ag.c) obj3;
        switch (this.f36146a) {
            case 0:
                n0 n0Var = new n0(cVar, (kg.g) this.f36150e);
                n0Var.f36148c = hVar;
                n0Var.f36149d = objArr;
                return n0Var.invokeSuspend(vf.r.f34459a);
            default:
                n0 n0Var2 = new n0((kg.f) this.f36150e, cVar);
                n0Var2.f36148c = hVar;
                n0Var2.f36149d = objArr;
                return n0Var2.invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [cg.i, kg.g] */
    /* JADX WARN: Type inference failed for: r3v4, types: [cg.i, kg.f] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        h hVar;
        h hVar2;
        switch (this.f36146a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f36147b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        hVar = this.f36148c;
                        n5.y(obj);
                    } else {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                hVar = this.f36148c;
                Object[] objArr = this.f36149d;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                this.f36148c = hVar;
                this.f36147b = 1;
                obj = this.f36150e.f(obj2, obj3, obj4, this);
                if (obj == aVar) {
                    return aVar;
                }
                this.f36148c = null;
                this.f36147b = 2;
                if (hVar.emit(obj, this) == aVar) {
                    return aVar;
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f36147b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        hVar2 = this.f36148c;
                        n5.y(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                hVar2 = this.f36148c;
                Object[] objArr2 = this.f36149d;
                Object obj5 = objArr2[0];
                Object obj6 = objArr2[1];
                this.f36148c = hVar2;
                this.f36147b = 1;
                obj = this.f36150e.invoke(obj5, obj6, this);
                if (obj == aVar2) {
                    return aVar2;
                }
                this.f36148c = null;
                this.f36147b = 2;
                if (hVar2.emit(obj, this) == aVar2) {
                    return aVar2;
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n0(kg.f fVar, ag.c cVar) {
        super(3, cVar);
        this.f36150e = (cg.i) fVar;
    }
}
