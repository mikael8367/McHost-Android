package xg;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final cg.i f36055f;

    /* JADX WARN: Multi-variable type inference failed */
    public c(kg.e eVar, ag.h hVar, int i4, wg.a aVar) {
        super(eVar, hVar, i4, aVar);
        this.f36055f = (cg.i) eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // xg.d, yg.e
    public final Object c(wg.u uVar, ag.c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i4 = bVar.f36049d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f36049d = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, (cg.c) cVar);
            }
        } else {
            bVar = new b(this, (cg.c) cVar);
        }
        Object obj = bVar.f36047b;
        Object obj2 = bg.a.f2840a;
        int i10 = bVar.f36049d;
        if (i10 == 0) {
            n5.y(obj);
            bVar.f36046a = uVar;
            bVar.f36049d = 1;
            if (super.c(uVar, bVar) == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVar = bVar.f36046a;
            n5.y(obj);
        }
        if (((wg.t) uVar).f35115d.x()) {
            return vf.r.f34459a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [cg.i, kg.e] */
    @Override // xg.d, yg.e
    public final yg.e d(ag.h hVar, int i4, wg.a aVar) {
        return new c(this.f36055f, hVar, i4, aVar);
    }
}
