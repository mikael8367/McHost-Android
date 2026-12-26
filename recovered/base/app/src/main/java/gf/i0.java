package gf;

import af.t3;
import android.content.Context;
import cf.ab;
import cf.l5;
import cf.n5;
import cf.tk;
import cf.wa;
import cf.yc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22475a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f22477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(z zVar, String str, ag.c cVar) {
        super(1, cVar);
        this.f22477c = zVar;
        this.f22478d = str;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f22475a) {
            case 0:
                return new i0(this.f22478d, this.f22477c, cVar);
            default:
                return new i0(this.f22477c, this.f22478d, cVar);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f22475a) {
            case 0:
                break;
        }
        return ((i0) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objR;
        cf.w wVar;
        switch (this.f22475a) {
            case 0:
                vf.r rVar = vf.r.f34459a;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22476b;
                if (i4 == 0) {
                    n5.y(obj);
                    zg.d dVar = tk.f4953a;
                    this.f22476b = 1;
                    ug.b2 b2Var = tk.f4954b;
                    if (b2Var != null) {
                        objR = ug.e0.R(180000L, new t3(b2Var, (ag.c) null, 6), this);
                        if (objR != aVar) {
                            objR = rVar;
                        }
                        return aVar;
                    }
                    objR = rVar;
                    if (objR != aVar) {
                    }
                    return aVar;
                }
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                cf.d dVar2 = cf.w.f5128b;
                yc ycVar = yc.f5358a;
                int iE = yc.e(this.f22478d, null);
                dVar2.getClass();
                if (iE <= 8) {
                    wVar = cf.w.JRE8;
                } else if (iE <= 17) {
                    wVar = cf.w.JRE17;
                } else {
                    wVar = iE <= 21 ? cf.w.JRE21 : cf.w.JRE25;
                }
                cf.w wVar2 = wVar;
                l5 l5Var = new l5();
                Context context = this.f22477c.f22874k;
                ab abVar = new ab(12);
                ab abVar2 = new ab(13);
                this.f22476b = 2;
                if (l5Var.d(context, abVar, abVar2, wVar2, this) != aVar) {
                    return rVar;
                }
                return aVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22476b;
                if (i10 == 0) {
                    n5.y(obj);
                    z zVar = this.f22477c;
                    String str = this.f22478d;
                    this.f22476b = 1;
                    wa waVar = zVar.f22871g;
                    waVar.getClass();
                    if (waVar.y(str, new b5.q(waVar, str, (ag.c) null, 9), this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, z zVar, ag.c cVar) {
        super(1, cVar);
        this.f22478d = str;
        this.f22477c = zVar;
    }
}
