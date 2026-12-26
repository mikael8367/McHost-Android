package gf;

import cf.n5;
import com.mcdroid.service.ServerProcess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f22379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f22380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d2(ServerProcess serverProcess, l2 l2Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22377a = i4;
        this.f22379c = serverProcess;
        this.f22380d = l2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22377a) {
            case 0:
                return new d2(this.f22379c, this.f22380d, cVar, 0);
            case 1:
                return new d2(this.f22379c, this.f22380d, cVar, 1);
            case 2:
                return new d2(this.f22379c, this.f22380d, cVar, 2);
            default:
                return new d2(this.f22379c, this.f22380d, cVar, 3);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22377a) {
            case 0:
                ((d2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            case 1:
                ((d2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            case 2:
                ((d2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
            default:
                ((d2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                break;
        }
        return bg.a.f2840a;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f22377a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22378b;
                if (i4 == 0) {
                    n5.y(obj);
                    xg.s0 s0Var = this.f22379c.W;
                    a1 a1Var = new a1(this.f22380d, 8);
                    this.f22378b = 1;
                    if (s0Var.f36175a.collect(a1Var, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22378b;
                if (i10 == 0) {
                    n5.y(obj);
                    xg.s0 s0Var2 = this.f22379c.f18729a0;
                    a1 a1Var2 = new a1(this.f22380d, 9);
                    this.f22378b = 1;
                    if (s0Var2.f36175a.collect(a1Var2, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f22378b;
                if (i11 == 0) {
                    n5.y(obj);
                    xg.s0 s0Var3 = this.f22379c.f18733c0;
                    a1 a1Var3 = new a1(this.f22380d, 10);
                    this.f22378b = 1;
                    if (s0Var3.f36175a.collect(a1Var3, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
            default:
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f22378b;
                if (i12 == 0) {
                    n5.y(obj);
                    xg.s0 s0Var4 = this.f22379c.f18737e0;
                    a1 a1Var4 = new a1(this.f22380d, 11);
                    this.f22378b = 1;
                    if (s0Var4.f36175a.collect(a1Var4, this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
        }
    }
}
