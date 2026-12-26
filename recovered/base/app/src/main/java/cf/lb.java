package cf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class lb extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ we.m f4248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb(we.m mVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f4245a = i4;
        this.f4248d = mVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4245a) {
            case 0:
                lb lbVar = new lb(this.f4248d, cVar, 0);
                lbVar.f4247c = obj;
                return lbVar;
            default:
                lb lbVar2 = new lb(this.f4248d, cVar, 1);
                lbVar2.f4247c = obj;
                return lbVar2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4245a) {
            case 0:
                return ((lb) create((List) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((lb) create((String) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f4245a) {
            case 0:
                List list = (List) this.f4247c;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f4246b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                z6 z6Var = (z6) this.f4248d.f35031a;
                this.f4247c = null;
                this.f4246b = 1;
                Object objF = z6Var.f(list, "sha512", this);
                return objF == aVar ? aVar : objF;
            default:
                String str = (String) this.f4247c;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f4246b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                z6 z6Var2 = (z6) this.f4248d.f35031a;
                this.f4247c = null;
                this.f4246b = 1;
                Object objH = z6Var2.h(str, 8388608, this);
                return objH == aVar2 ? aVar2 : objH;
        }
    }
}
