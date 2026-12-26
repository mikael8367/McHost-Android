package gf;

import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.Set;
import qf.t5;
import qf.u5;
import qf.w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f22788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f22789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22790e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(l2 l2Var, String str, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22786a = i4;
        this.f22789d = l2Var;
        this.f22790e = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22786a) {
            case 0:
                u1 u1Var = new u1(this.f22789d, this.f22790e, cVar, 0);
                u1Var.f22788c = obj;
                return u1Var;
            default:
                u1 u1Var2 = new u1(this.f22789d, this.f22790e, cVar, 1);
                u1Var2.f22788c = obj;
                return u1Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22786a) {
            case 0:
                return ((u1) create((w3) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        String strB;
        u5 u5Var;
        int i4 = this.f22786a;
        vf.r rVar = vf.r.f34459a;
        l2 l2Var = this.f22789d;
        String str = this.f22790e;
        switch (i4) {
            case 0:
                w3 w3Var = (w3) this.f22788c;
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f22787b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                this.f22788c = null;
                this.f22787b = 1;
                Set set = l2.Q1;
                return l2Var.k(w3Var, str, this) == aVar ? aVar : rVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f22787b;
                try {
                    if (i11 == 0) {
                        n5.y(obj);
                        qf.r0 r0Var = l2Var.f22574g;
                        this.f22788c = null;
                        this.f22787b = 1;
                        r0Var.getClass();
                        obj = r0Var.d(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new af.i1(r0Var, str, null, 12), this);
                        if (obj == aVar2) {
                            return aVar2;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    objI = (Void) obj;
                    break;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                Throwable thB = vf.i.b(objI);
                t5 t5Var = thB instanceof t5 ? (t5) thB : null;
                xg.h1 h1Var = l2Var.G0;
                if (objI instanceof vf.h) {
                    if ((t5Var != null ? t5Var.f31027a : null) == u5.f31043a) {
                        strB = qf.c.b(new Object[]{sg.k.V0(str).toString()}, R.string.si_reset_sent, "If %1$s has a McHost account, we sent it a link to set a new password. Check spam too.");
                    } else {
                        if (t5Var == null || (u5Var = t5Var.f31027a) == null) {
                            u5Var = u5.I;
                        }
                        sg.k.V0(str).toString();
                        strB = l2.i0(u5Var);
                    }
                } else {
                    strB = qf.c.b(new Object[]{sg.k.V0(str).toString()}, R.string.si_reset_sent, "If %1$s has a McHost account, we sent it a link to set a new password. Check spam too.");
                }
                h1Var.getClass();
                h1Var.k(null, strB);
                xg.h1 h1Var2 = l2Var.C0;
                Boolean bool = Boolean.FALSE;
                h1Var2.getClass();
                h1Var2.k(null, bool);
                return rVar;
        }
    }
}
