package xg;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f36121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cg.i f36122b;

    /* JADX WARN: Multi-variable type inference failed */
    public k1(h hVar, kg.e eVar) {
        this.f36121a = hVar;
        this.f36122b = (cg.i) eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [cg.c] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v4, types: [cg.i, kg.e] */
    public final Object a(cg.c cVar) {
        j1 j1Var;
        yg.s sVar;
        k1 k1Var;
        if (cVar instanceof j1) {
            j1Var = (j1) cVar;
            int i4 = j1Var.f36115e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                j1Var.f36115e = i4 - Integer.MIN_VALUE;
            } else {
                j1Var = new j1(this, cVar);
            }
        } else {
            j1Var = new j1(this, cVar);
        }
        Object obj = j1Var.f36113c;
        bg.a aVar = bg.a.f2840a;
        ?? r7 = j1Var.f36115e;
        vf.r rVar = vf.r.f34459a;
        try {
            if (r7 == 0) {
                n5.y(obj);
                sVar = new yg.s(this.f36121a, j1Var.getContext());
                ?? r10 = this.f36122b;
                j1Var.f36111a = this;
                j1Var.f36112b = sVar;
                j1Var.f36115e = 1;
                if (r10.invoke(sVar, j1Var) != aVar) {
                    k1Var = this;
                }
                return aVar;
            }
            if (r7 != 1) {
                if (r7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return rVar;
            }
            sVar = j1Var.f36112b;
            k1Var = j1Var.f36111a;
            n5.y(obj);
            sVar.releaseIntercepted();
            h hVar = k1Var.f36121a;
            r7 = hVar instanceof k1;
            if (r7 != 0) {
                j1Var.f36111a = null;
                j1Var.f36112b = null;
                j1Var.f36115e = 2;
                if (((k1) hVar).a(j1Var) == aVar) {
                    return aVar;
                }
            }
            return rVar;
        } catch (Throwable th2) {
            r7.releaseIntercepted();
            throw th2;
        }
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        return this.f36121a.emit(obj, cVar);
    }
}
