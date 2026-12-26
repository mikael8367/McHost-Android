package ef;

import cf.n5;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z1 f21141c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(z1 z1Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f21139a = i4;
        this.f21141c = z1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f21139a) {
            case 0:
                return new t1(this.f21141c, cVar, 0);
            case 1:
                return new t1(this.f21141c, cVar, 1);
            default:
                return new t1(this.f21141c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f21139a) {
            case 0:
                ((t1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 1:
                ((t1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            default:
                return ((t1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i4 = this.f21139a;
        int i10 = 0;
        z1 z1Var = this.f21141c;
        int i11 = 1;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i12 = this.f21140b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    throw new bb.m(18, (byte) 0);
                }
                n5.y(obj);
                xg.w0 w0Var = z1Var.f21221a.f30906e;
                s1 s1Var = new s1(z1Var, i10);
                this.f21140b = 1;
                w0Var.getClass();
                xg.w0.k(w0Var, s1Var, this);
                return aVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i13 = this.f21140b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    throw new bb.m(18, (byte) 0);
                }
                n5.y(obj);
                xg.h1 h1Var = z1Var.f21221a.f30907f;
                s1 s1Var2 = new s1(z1Var, i11);
                this.f21140b = 1;
                h1Var.collect(s1Var2, this);
                return aVar2;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i14 = this.f21140b;
                if (i14 == 0) {
                    n5.y(obj);
                    this.f21140b = 1;
                    Set set = z1.f21220k;
                    if (z1Var.c("plan_tapped", this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}
