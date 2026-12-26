package gf;

import cf.da;
import cf.n5;
import cf.vj;
import cf.wa;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22503a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f22506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(z zVar, String str, ag.c cVar) {
        super(2, cVar);
        this.f22506d = zVar;
        this.f22505c = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22503a) {
            case 0:
                return new j0(this.f22506d, this.f22505c, cVar);
            default:
                return new j0(this.f22505c, this.f22506d, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22503a) {
            case 0:
                break;
        }
        return ((j0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i4 = this.f22503a;
        String str = this.f22505c;
        z zVar = this.f22506d;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f22504b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                wa waVar = zVar.f22871g;
                this.f22504b = 1;
                waVar.getClass();
                bh.e eVar = ug.p0.f33590a;
                Object objP = ug.e0.P(bh.d.f2868b, new da(waVar, str, null), this);
                return objP == aVar ? aVar : objP;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f22504b;
                if (i11 == 0) {
                    n5.y(obj);
                    vj vjVar = vj.f5120a;
                    this.f22504b = 1;
                    if (vj.f5120a.a(this.f22505c, 900000L, "Vanilla jar and Paperclip", null, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                zVar.f22871g.A(0L, str);
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(String str, z zVar, ag.c cVar) {
        super(2, cVar);
        this.f22505c = str;
        this.f22506d = zVar;
    }
}
