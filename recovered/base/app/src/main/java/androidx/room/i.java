package androidx.room;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f1631c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(j jVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f1629a = i4;
        this.f1631c = jVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f1629a) {
            case 0:
                return new i(this.f1631c, cVar, 0);
            default:
                return new i(this.f1631c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f1629a) {
            case 0:
                break;
        }
        return ((i) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f1629a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f1630b;
                if (i4 == 0) {
                    n5.y(obj);
                    m1 m1Var = this.f1631c.f1641c;
                    this.f1630b = 1;
                    if (m1Var.f(this) == aVar) {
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
                int i10 = this.f1630b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f1630b = 1;
                    if (this.f1631c.a(this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
