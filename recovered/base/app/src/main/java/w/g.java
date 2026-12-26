package w;

import cf.n5;
import java.util.ArrayList;
import l0.t0;
import ug.c0;
import vf.r;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f34479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f34480d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(k kVar, t0 t0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f34477a = i4;
        this.f34479c = kVar;
        this.f34480d = t0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f34477a) {
            case 0:
                return new g(this.f34479c, this.f34480d, cVar, 0);
            case 1:
                return new g(this.f34479c, this.f34480d, cVar, 1);
            default:
                return new g(this.f34479c, this.f34480d, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f34477a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((g) create(c0Var, cVar)).invokeSuspend(r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f34477a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f34478b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return r.f34459a;
                }
                n5.y(obj);
                ArrayList arrayList = new ArrayList();
                w0 w0Var = this.f34479c.f34482a;
                f fVar = new f(arrayList, this.f34480d, 0);
                this.f34478b = 1;
                w0Var.collect(fVar, this);
                return aVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f34478b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return r.f34459a;
                }
                n5.y(obj);
                ArrayList arrayList2 = new ArrayList();
                w0 w0Var2 = this.f34479c.f34482a;
                f fVar2 = new f(arrayList2, this.f34480d, 1);
                this.f34478b = 1;
                w0Var2.collect(fVar2, this);
                return aVar2;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f34478b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return r.f34459a;
                }
                n5.y(obj);
                ArrayList arrayList3 = new ArrayList();
                w0 w0Var3 = this.f34479c.f34482a;
                f fVar3 = new f(arrayList3, this.f34480d, 2);
                this.f34478b = 1;
                w0Var3.collect(fVar3, this);
                return aVar3;
        }
    }
}
