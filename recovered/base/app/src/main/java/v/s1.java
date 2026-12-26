package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f33823b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s1(u0 u0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33822a = i4;
        this.f33823b = u0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33822a) {
            case 0:
                return new s1(this.f33823b, cVar, 0);
            case 1:
                return new s1(this.f33823b, cVar, 1);
            case 2:
                return new s1(this.f33823b, cVar, 2);
            case 3:
                return new s1(this.f33823b, cVar, 3);
            case 4:
                return new s1(this.f33823b, cVar, 4);
            case 5:
                return new s1(this.f33823b, cVar, 5);
            case 6:
                return new s1(this.f33823b, cVar, 6);
            default:
                return new s1(this.f33823b, cVar, 7);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f33822a) {
            case 0:
                s1 s1Var = (s1) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                s1Var.invokeSuspend(rVar);
                return rVar;
            case 1:
                s1 s1Var2 = (s1) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                s1Var2.invokeSuspend(rVar2);
                return rVar2;
            case 2:
                s1 s1Var3 = (s1) create(c0Var, cVar);
                vf.r rVar3 = vf.r.f34459a;
                s1Var3.invokeSuspend(rVar3);
                return rVar3;
            case 3:
                s1 s1Var4 = (s1) create(c0Var, cVar);
                vf.r rVar4 = vf.r.f34459a;
                s1Var4.invokeSuspend(rVar4);
                return rVar4;
            case 4:
                s1 s1Var5 = (s1) create(c0Var, cVar);
                vf.r rVar5 = vf.r.f34459a;
                s1Var5.invokeSuspend(rVar5);
                return rVar5;
            case 5:
                s1 s1Var6 = (s1) create(c0Var, cVar);
                vf.r rVar6 = vf.r.f34459a;
                s1Var6.invokeSuspend(rVar6);
                return rVar6;
            case 6:
                s1 s1Var7 = (s1) create(c0Var, cVar);
                vf.r rVar7 = vf.r.f34459a;
                s1Var7.invokeSuspend(rVar7);
                return rVar7;
            default:
                s1 s1Var8 = (s1) create(c0Var, cVar);
                vf.r rVar8 = vf.r.f34459a;
                s1Var8.invokeSuspend(rVar8);
                return rVar8;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f33822a;
        vf.r rVar = vf.r.f34459a;
        u0 u0Var = this.f33823b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                u0Var.f33837c = true;
                u0Var.f33838d.Q(null);
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                u0Var.f33836b = true;
                u0Var.f33838d.Q(null);
                break;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                u0Var.f33836b = true;
                u0Var.f33838d.Q(null);
                break;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                u0Var.f33837c = true;
                u0Var.f33838d.Q(null);
                break;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                n5.y(obj);
                u0Var.f33836b = true;
                u0Var.f33838d.Q(null);
                break;
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                n5.y(obj);
                u0Var.f33836b = true;
                u0Var.f33838d.Q(null);
                break;
            case 6:
                bg.a aVar7 = bg.a.f2840a;
                n5.y(obj);
                u0Var.f33836b = true;
                u0Var.f33838d.Q(null);
                break;
            default:
                bg.a aVar8 = bg.a.f2840a;
                n5.y(obj);
                u0Var.f33837c = true;
                u0Var.f33838d.Q(null);
                break;
        }
        return rVar;
    }
}
