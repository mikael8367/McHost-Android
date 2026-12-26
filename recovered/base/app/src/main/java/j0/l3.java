package j0;

import com.google.android.gms.internal.ads.b70;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f5 f24313c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l3(f5 f5Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f24311a = i4;
        this.f24313c = f5Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f24311a) {
            case 0:
                return new l3(this.f24313c, cVar, 0);
            case 1:
                return new l3(this.f24313c, cVar, 1);
            case 2:
                return new l3(this.f24313c, cVar, 2);
            case 3:
                return new l3(this.f24313c, cVar, 3);
            case 4:
                return new l3(this.f24313c, cVar, 4);
            default:
                return new l3(this.f24313c, cVar, 5);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f24311a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((l3) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f24311a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f24312b;
                if (i4 == 0) {
                    cf.n5.y(obj);
                    this.f24312b = 1;
                    if (this.f24313c.d(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f24312b;
                if (i10 == 0) {
                    cf.n5.y(obj);
                    this.f24312b = 1;
                    if (this.f24313c.b(this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f24312b;
                vf.r rVar = vf.r.f34459a;
                if (i11 == 0) {
                    cf.n5.y(obj);
                    this.f24312b = 1;
                    b70 b70Var = this.f24313c.f24123b;
                    Object objT = t1.t(b70Var, g5.f24160b, ((l0.w0) b70Var.f6495i).h(), this);
                    if (objT != aVar3) {
                        objT = rVar;
                    }
                    if (objT == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return rVar;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f24312b;
                if (i12 == 0) {
                    cf.n5.y(obj);
                    this.f24312b = 1;
                    if (this.f24313c.d(this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f24312b;
                vf.r rVar2 = vf.r.f34459a;
                if (i13 == 0) {
                    cf.n5.y(obj);
                    this.f24312b = 1;
                    f5 f5Var = this.f24313c;
                    Map map = f5Var.f24123b.d().f24761a;
                    g5 g5Var = g5.f24161c;
                    if (!map.containsKey(g5Var)) {
                        g5Var = g5.f24160b;
                    }
                    Object objA = f5.a(f5Var, g5Var, this);
                    if (objA != aVar5) {
                        objA = rVar2;
                    }
                    if (objA == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return rVar2;
            default:
                bg.a aVar6 = bg.a.f2840a;
                int i14 = this.f24312b;
                if (i14 == 0) {
                    cf.n5.y(obj);
                    this.f24312b = 1;
                    if (this.f24313c.b(this) == aVar6) {
                        return aVar6;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
