package w3;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f34608c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(x xVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f34606a = i4;
        this.f34608c = xVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f34606a) {
            case 0:
                return new n(this.f34608c, cVar, 0);
            case 1:
                return new n(this.f34608c, cVar, 1);
            default:
                return new n(this.f34608c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f34606a) {
            case 0:
                return ((n) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((n) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((n) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f34606a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f34607b;
                if (i4 == 0) {
                    n5.y(obj);
                    this.f34607b = 1;
                    if (x.d(this.f34608c, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f34607b;
                vf.r rVar = vf.r.f34459a;
                x xVar = this.f34608c;
                if (i10 != 0) {
                    if (i10 == 1) {
                        n5.y(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return rVar;
                }
                n5.y(obj);
                ic.v vVar = xVar.f34702i;
                this.f34607b = 1;
                Object objM = ((ug.t) vVar.f23814c).m(this);
                if (objM != aVar2) {
                    objM = rVar;
                }
                if (objM == aVar2) {
                    return aVar2;
                }
                xg.g gVarG = xg.k.g(xVar.g().e(), -1);
                dd.a1 a1Var = new dd.a1(xVar, 3);
                this.f34607b = 2;
                if (gVarG.collect(a1Var, this) == aVar2) {
                    return aVar2;
                }
                return rVar;
            default:
                x xVar2 = this.f34608c;
                androidx.room.v vVar2 = xVar2.f34701h;
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f34607b;
                try {
                    if (i11 != 0) {
                        if (i11 == 1) {
                            n5.y(obj);
                        } else {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            n5.y(obj);
                        }
                        return (y0) obj;
                    }
                    n5.y(obj);
                    if (vVar2.b() instanceof h0) {
                        return vVar2.b();
                    }
                    this.f34607b = 1;
                    if (xVar2.h(this) == aVar3) {
                        return aVar3;
                    }
                    this.f34607b = 2;
                    obj = x.e(xVar2, false, this);
                    if (obj == aVar3) {
                        return aVar3;
                    }
                    return (y0) obj;
                } catch (Throwable th2) {
                    return new r0(-1, th2);
                }
        }
    }
}
