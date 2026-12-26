package w3;

import androidx.datastore.core.NativeSharedCounter;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f34601b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(p0 p0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f34600a = i4;
        this.f34601b = p0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f34600a) {
            case 0:
                return new l0(this.f34601b, cVar, 0);
            default:
                return new l0(this.f34601b, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f34600a) {
            case 0:
                break;
        }
        return ((l0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f34600a;
        NativeSharedCounter nativeSharedCounter = u0.f34672b;
        p0 p0Var = this.f34601b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((u0) p0Var.f34635i.getValue()).f34673a));
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((u0) p0Var.f34635i.getValue()).f34673a));
        }
    }
}
