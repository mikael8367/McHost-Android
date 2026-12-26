package ue;

import androidx.lifecycle.t0;
import cf.n5;
import com.mcdroid.MainActivity;
import gf.m1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MainActivity f33511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f33512d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(MainActivity mainActivity, c0 c0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f33509a = i4;
        this.f33511c = mainActivity;
        this.f33512d = c0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f33509a) {
            case 0:
                return new z(this.f33511c, this.f33512d, cVar, 0);
            default:
                return new z(this.f33511c, this.f33512d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f33509a) {
            case 0:
                break;
        }
        return ((z) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f33509a;
        vf.r rVar = vf.r.f34459a;
        ag.c cVar = null;
        c0 c0Var = this.f33512d;
        MainActivity mainActivity = this.f33511c;
        int i10 = 0;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i11 = this.f33510b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                androidx.room.m mVar = new androidx.room.m(8, new xg.g[]{xg.k.m(xg.k.h(new qf.j(mainActivity, null, 0))), c0Var.f33433f, c0Var.f33434g, qf.e.f30597b}, new x(5, null));
                m1 m1Var = new m1(c0Var, mainActivity, cVar, 29);
                this.f33510b = 1;
                return xg.k.k(mVar, m1Var, this) == aVar ? aVar : rVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i12 = this.f33510b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                androidx.lifecycle.p lifecycle = mainActivity.getLifecycle();
                z zVar = new z(mainActivity, c0Var, cVar, i10);
                this.f33510b = 1;
                return t0.k(lifecycle, androidx.lifecycle.o.f1482e, zVar, this) == aVar2 ? aVar2 : rVar;
        }
    }
}
