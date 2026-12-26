package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r7 extends cg.i implements kg.c {
    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new r7(1, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        r7 r7Var = (r7) create((ag.c) obj);
        vf.r rVar = vf.r.f34459a;
        r7Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        cf.n5.y(obj);
        return vf.r.f34459a;
    }
}
