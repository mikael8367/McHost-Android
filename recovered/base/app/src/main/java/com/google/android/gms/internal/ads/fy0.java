package com.google.android.gms.internal.ads;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fy0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8138a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy0() {
        super(2, null);
        this.f8138a = 2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f8138a) {
            case 0:
                return new fy0(2, cVar, 0);
            case 1:
                return new fy0(2, cVar, 1);
            case 2:
                return new fy0(2, cVar, 2);
            case 3:
                return new fy0(2, cVar, 3);
            case 4:
                return new fy0(2, cVar, 4);
            default:
                return new fy0(2, cVar, 5);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f8138a) {
            case 0:
                return ((fy0) create((yx0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                fy0 fy0Var = (fy0) create((n1.a0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                fy0Var.invokeSuspend(rVar);
                return rVar;
            case 2:
                fy0 fy0Var2 = (fy0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                fy0Var2.invokeSuspend(rVar2);
                return rVar2;
            case 3:
                return ((fy0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((fy0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                fy0 fy0Var3 = (fy0) create((xg.h) obj, (ag.c) obj2);
                vf.r rVar3 = vf.r.f34459a;
                fy0Var3.invokeSuspend(rVar3);
                return rVar3;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f8138a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                cf.n5.y(obj);
                yx0 yx0VarC = yx0.C();
                kotlin.jvm.internal.m.e(yx0VarC, "getDefaultInstance(...)");
                return yx0VarC;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                cf.n5.y(obj);
                return rVar;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                cf.n5.y(obj);
                xg.h1 h1Var = qf.b3.f30540a;
                qf.a3 a3Var = qf.a3.f30507c;
                xg.h1 h1Var2 = qf.b3.f30540a;
                if (h1Var2.getValue() == a3Var) {
                    h1Var2.j(null);
                }
                return rVar;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                cf.n5.y(obj);
                return Choreographer.getInstance();
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                cf.n5.y(obj);
                return Choreographer.getInstance();
            default:
                bg.a aVar6 = bg.a.f2840a;
                cf.n5.y(obj);
                return rVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy0(int i4, ag.c cVar, int i10) {
        super(i4, cVar);
        this.f8138a = i10;
    }
}
