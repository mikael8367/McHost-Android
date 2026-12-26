package ue;

import android.content.Context;
import androidx.lifecycle.t0;
import cf.n5;
import com.mcdroid.MainActivity;
import df.i3;
import qf.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f33440c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(MainActivity mainActivity, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33438a = i4;
        this.f33440c = mainActivity;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33438a) {
            case 0:
                return new d0(this.f33440c, cVar, 0);
            case 1:
                return new d0(this.f33440c, cVar, 1);
            case 2:
                return new d0(this.f33440c, cVar, 2);
            default:
                return new d0(this.f33440c, cVar, 3);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f33438a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((d0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f33438a;
        androidx.lifecycle.o oVar = androidx.lifecycle.o.f1482e;
        ag.c cVar = null;
        MainActivity mainActivity = this.f33440c;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f33439b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                Context applicationContext = mainActivity.getApplicationContext();
                kotlin.jvm.internal.m.e(applicationContext, "getApplicationContext(...)");
                xg.g gVarM = xg.k.m(xg.k.h(new qf.j(applicationContext, null, 1)));
                i3 i3Var = new i3(mainActivity, null);
                this.f33439b = 1;
                return xg.k.k(gVarM, i3Var, this) == aVar ? aVar : rVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f33439b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                androidx.lifecycle.p lifecycle = mainActivity.getLifecycle();
                d0 d0Var = new d0(mainActivity, cVar, 0);
                this.f33439b = 1;
                return t0.k(lifecycle, oVar, d0Var, this) == aVar2 ? aVar2 : rVar;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i12 = this.f33439b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                androidx.lifecycle.p lifecycle2 = mainActivity.getLifecycle();
                q0 q0Var = new q0(mainActivity, (ag.c) null, 9);
                this.f33439b = 1;
                return t0.k(lifecycle2, oVar, q0Var, this) == aVar3 ? aVar3 : rVar;
            default:
                bg.a aVar4 = bg.a.f2840a;
                int i13 = this.f33439b;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                int i14 = MainActivity.F;
                ve.d0 d0Var2 = mainActivity.j().f22559b;
                this.f33439b = 1;
                d0Var2.getClass();
                return rVar == aVar4 ? aVar4 : rVar;
        }
    }
}
