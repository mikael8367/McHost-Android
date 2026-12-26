package dd;

import android.util.Log;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f1 f19532c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1(f1 f1Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f19530a = i4;
        this.f19532c = f1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19530a) {
            case 0:
                return new b1(this.f19532c, cVar, 0);
            default:
                return new b1(this.f19532c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19530a) {
            case 0:
                break;
        }
        return ((b1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19530a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f19531b;
                if (i4 == 0) {
                    n5.y(obj);
                    f1 f1Var = this.f19532c;
                    xg.p pVar = new xg.p(f1Var.f19585e.getData(), new z0(f1Var, (ag.c) null));
                    a1 a1Var = new a1(f1Var, 0);
                    this.f19531b = 1;
                    if (pVar.collect(a1Var, this) == aVar) {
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
                int i10 = this.f19531b;
                ag.c cVar = null;
                f1 f1Var2 = this.f19532c;
                try {
                    if (i10 == 0) {
                        n5.y(obj);
                        w3.g gVar = f1Var2.f19585e;
                        d1 d1Var = new d1(f1Var2, cVar, 0);
                        this.f19531b = 1;
                        if (gVar.a(d1Var, this) == aVar2) {
                            return aVar2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    break;
                } catch (Exception e10) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e10.getMessage());
                    i0 i0Var = f1Var2.f19588h;
                    if (i0Var == null) {
                        kotlin.jvm.internal.m.l("localSessionData");
                        throw null;
                    }
                    f1Var2.f19588h = i0.a(i0Var, null, f1Var2.f19584d.a(), null, 5);
                }
                return vf.r.f34459a;
        }
    }
}
