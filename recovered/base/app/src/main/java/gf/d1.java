package gf;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d1 extends cg.i implements kg.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ ve.h f22374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ boolean f22375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f22376c;

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        d1 d1Var = new d1(4, (ag.c) obj4);
        d1Var.f22374a = (ve.h) obj;
        d1Var.f22375b = zBooleanValue;
        d1Var.f22376c = zBooleanValue2;
        return d1Var.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        ve.h hVar = this.f22374a;
        boolean z2 = this.f22375b;
        boolean z8 = this.f22376c;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        return new vf.g(Boolean.valueOf(hVar.a() && !z2), Boolean.valueOf(z8));
    }
}
