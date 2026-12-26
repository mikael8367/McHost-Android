package df;

import cf.n5;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p2 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerService f20113c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p2(int i4, ag.c cVar, ServerService serverService) {
        super(1, cVar);
        this.f20111a = i4;
        this.f20113c = serverService;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f20111a) {
            case 0:
                return new p2(0, cVar, this.f20113c);
            default:
                return new p2(1, cVar, this.f20113c);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f20111a) {
            case 0:
                break;
        }
        return ((p2) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f20111a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f20112b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                l4 l4VarW = this.f20113c.w();
                this.f20112b = 1;
                Object objD = l4VarW.D(this);
                return objD == aVar ? aVar : objD;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f20112b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                ve.d0 d0VarV = this.f20113c.v();
                this.f20112b = 1;
                Boolean boolK = d0VarV.k();
                return boolK == aVar2 ? aVar2 : boolK;
        }
    }
}
