package r5;

import androidx.work.CoroutineWorker;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f31455c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(CoroutineWorker coroutineWorker, ag.c cVar, int i4) {
        super(2, cVar);
        this.f31453a = i4;
        this.f31455c = coroutineWorker;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f31453a) {
            case 0:
                return new g(this.f31455c, cVar, 0);
            default:
                return new g(this.f31455c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f31453a) {
            case 0:
                break;
        }
        return ((g) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f31453a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f31454b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                this.f31454b = 1;
                Object foregroundInfo = this.f31455c.getForegroundInfo(this);
                return foregroundInfo == aVar ? aVar : foregroundInfo;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f31454b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                this.f31454b = 1;
                Object objDoWork = this.f31455c.doWork(this);
                return objDoWork == aVar2 ? aVar2 : objDoWork;
        }
    }
}
