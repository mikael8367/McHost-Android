package gf;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 extends cg.i implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ xe.j f22390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ xe.g f22391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ xe.i f22392c;

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        e1 e1Var = new e1(4, (ag.c) obj4);
        e1Var.f22390a = (xe.j) obj;
        e1Var.f22391b = (xe.g) obj2;
        e1Var.f22392c = (xe.i) obj3;
        return e1Var.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        xe.j jVar = this.f22390a;
        xe.g gVar = this.f22391b;
        xe.i iVar = this.f22392c;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        return new vf.l(jVar, gVar, iVar);
    }
}
