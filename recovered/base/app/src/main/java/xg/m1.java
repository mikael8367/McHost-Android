package xg;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f36142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cg.i f36143b;

    /* JADX WARN: Multi-variable type inference failed */
    public m1(t0 t0Var, kg.e eVar) {
        this.f36142a = t0Var;
        this.f36143b = (cg.i) eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [cg.i, kg.e] */
    @Override // xg.g
    public final Object collect(h hVar, ag.c cVar) {
        l1 l1Var;
        if (cVar instanceof l1) {
            l1Var = (l1) cVar;
            int i4 = l1Var.f36131c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                l1Var.f36131c = i4 - Integer.MIN_VALUE;
            } else {
                l1Var = new l1(this, cVar);
            }
        } else {
            l1Var = new l1(this, cVar);
        }
        Object obj = l1Var.f36129a;
        bg.a aVar = bg.a.f2840a;
        int i10 = l1Var.f36131c;
        if (i10 == 0) {
            n5.y(obj);
            k1 k1Var = new k1(hVar, this.f36143b);
            l1Var.f36131c = 1;
            if (this.f36142a.collect(k1Var, l1Var) == aVar) {
                return aVar;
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
