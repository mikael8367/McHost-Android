package ue;

import cf.n5;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends cg.i implements kg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ vf.g f33502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ boolean f33503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f33504c;

    @Override // kg.h
    public final Object a(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        x xVar = new x(5, (ag.c) serializable);
        xVar.f33502a = (vf.g) obj;
        xVar.f33503b = zBooleanValue;
        xVar.f33504c = zBooleanValue2;
        return xVar.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        vf.g gVar = this.f33502a;
        boolean z2 = this.f33503b;
        boolean z8 = this.f33504c;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        return new vf.l(gVar, Boolean.valueOf(z2), Boolean.valueOf(z8));
    }
}
