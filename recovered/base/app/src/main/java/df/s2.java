package df;

import cf.n5;
import cf.wa;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerService f20174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe.g f20175d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s2(ServerService serverService, xe.g gVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20172a = i4;
        this.f20174c = serverService;
        this.f20175d = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20172a) {
            case 0:
                return new s2(this.f20174c, this.f20175d, cVar, 0);
            default:
                return new s2(this.f20174c, this.f20175d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20172a) {
            case 0:
                return ((s2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                ((s2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f20172a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f20173b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                wa waVarS = this.f20174c.s();
                String str = this.f20175d.f35954a;
                this.f20173b = 1;
                Object objT = waVarS.t(str, System.currentTimeMillis(), this);
                return objT == aVar ? aVar : objT;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f20173b;
                if (i10 == 0) {
                    n5.y(obj);
                    ServerService serverService = this.f20174c;
                    xg.s0 s0Var = serverService.w().f20013l;
                    androidx.room.l lVar = new androidx.room.l(1, serverService, this.f20175d);
                    this.f20173b = 1;
                    if (s0Var.f36175a.collect(lVar, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
        }
    }
}
