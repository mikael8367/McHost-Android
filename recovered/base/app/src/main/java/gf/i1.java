package gf;

import android.app.Activity;
import cf.n5;
import qf.t5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f22481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f22482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(l2 l2Var, Activity activity, ag.c cVar, int i4) {
        super(1, cVar);
        this.f22479a = i4;
        this.f22481c = l2Var;
        this.f22482d = activity;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f22479a) {
            case 0:
                return new i1(this.f22481c, this.f22482d, cVar, 0);
            default:
                return new i1(this.f22481c, this.f22482d, cVar, 1);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f22479a) {
            case 0:
                break;
        }
        return ((i1) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws t5 {
        switch (this.f22479a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22480b;
                if (i4 == 0) {
                    n5.y(obj);
                    qf.r0 r0Var = this.f22481c.f22574g;
                    this.f22480b = 1;
                    r0Var.getClass();
                    if (r0Var.d(180000L, new qf.o0(r0Var, this.f22482d, null, 0), this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22480b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                qf.r0 r0Var2 = this.f22481c.f22574g;
                this.f22480b = 1;
                r0Var2.getClass();
                Object objD = r0Var2.d(180000L, new qf.o0(r0Var2, this.f22482d, null, 1), this);
                return objD == aVar2 ? aVar2 : objD;
        }
    }
}
