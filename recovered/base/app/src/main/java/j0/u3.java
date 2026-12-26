package j0;

import com.google.android.gms.internal.ads.b70;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f24616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24617d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u3(Object obj, float f10, ag.c cVar, int i4) {
        super(2, cVar);
        this.f24614a = i4;
        this.f24617d = obj;
        this.f24616c = f10;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f24614a) {
            case 0:
                return new u3((f5) this.f24617d, this.f24616c, cVar, 0);
            default:
                return new u3((y.d) this.f24617d, this.f24616c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f24614a) {
            case 0:
                break;
        }
        return ((u3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objT;
        switch (this.f24614a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f24615b;
                vf.r rVar = vf.r.f34459a;
                if (i4 == 0) {
                    cf.n5.y(obj);
                    f5 f5Var = (f5) this.f24617d;
                    this.f24615b = 1;
                    b70 b70Var = f5Var.f24123b;
                    Object value = ((l0.a1) b70Var.f6492f).getValue();
                    float f10 = b70Var.f();
                    float f11 = this.f24616c;
                    Object objC = b70Var.c(f10, f11, value);
                    if (!((Boolean) ((kg.c) b70Var.f6489c).invoke(objC)).booleanValue() ? (objT = t1.t(b70Var, value, f11, this)) != aVar : (objT = t1.t(b70Var, objC, f11, this)) != aVar) {
                        objT = rVar;
                    }
                    if (objT != aVar) {
                        objT = rVar;
                    }
                    if (objT == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return rVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f24615b;
                vf.r rVar2 = vf.r.f34459a;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    y.d dVar = (y.d) this.f24617d;
                    this.f24615b = 1;
                    Object objD = v.i0.d(dVar.f36279a, this.f24616c, t.c.o(7, null), this);
                    if (objD != aVar2) {
                        objD = rVar2;
                    }
                    if (objD == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return rVar2;
        }
    }
}
