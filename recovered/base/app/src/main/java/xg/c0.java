package xg;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cg.i f36056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f36057b;

    /* JADX WARN: Multi-variable type inference failed */
    public c0(kg.f fVar, h hVar) {
        this.f36056a = (cg.i) fVar;
        this.f36057b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v2, types: [cg.i, kg.f] */
    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        b0 b0Var;
        c0 c0Var;
        if (cVar instanceof b0) {
            b0Var = (b0) cVar;
            int i4 = b0Var.f36052c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                b0Var.f36052c = i4 - Integer.MIN_VALUE;
            } else {
                b0Var = new b0(this, cVar);
            }
        } else {
            b0Var = new b0(this, cVar);
        }
        Object objInvoke = b0Var.f36051b;
        bg.a aVar = bg.a.f2840a;
        int i10 = b0Var.f36052c;
        if (i10 == 0) {
            n5.y(objInvoke);
            b0Var.f36050a = this;
            b0Var.f36052c = 1;
            objInvoke = this.f36056a.invoke(this.f36057b, obj, b0Var);
            if (objInvoke == aVar) {
                return aVar;
            }
            c0Var = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = b0Var.f36050a;
            n5.y(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            return vf.r.f34459a;
        }
        throw new yg.a(c0Var);
    }
}
