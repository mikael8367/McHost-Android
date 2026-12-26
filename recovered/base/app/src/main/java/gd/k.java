package gd;

import cf.n5;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f22262c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(m mVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22260a = i4;
        this.f22262c = mVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22260a) {
            case 0:
                return new k(this.f22262c, cVar, 0);
            default:
                return new k(this.f22262c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22260a) {
            case 0:
                break;
        }
        return ((k) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f22260a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22261b;
                if (i4 == 0) {
                    n5.y(obj);
                    m mVar = this.f22262c;
                    xg.g data = mVar.f22267b.getData();
                    f6.j jVar = new f6.j(mVar.f22268c, 1);
                    this.f22261b = 1;
                    if (data.collect(jVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22261b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                xg.g data2 = this.f22262c.f22267b.getData();
                this.f22261b = 1;
                Object objO = xg.k.o(data2, this);
                return objO == aVar2 ? aVar2 : objO;
        }
    }
}
