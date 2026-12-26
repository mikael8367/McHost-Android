package dd;

import android.util.Log;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19723a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ xg.h f19725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f19726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19727e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(ag.c cVar, ue.x xVar) {
        super(3, cVar);
        this.f19727e = xVar;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [cg.i, kg.e] */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        xg.h hVar = (xg.h) obj;
        switch (this.f19723a) {
            case 0:
                z0 z0Var = new z0((f1) this.f19727e, (ag.c) obj3);
                z0Var.f19725c = hVar;
                z0Var.f19726d = (Throwable) obj2;
                return z0Var.invokeSuspend(vf.r.f34459a);
            case 1:
                z0 z0Var2 = new z0((kg.e) this.f19727e, (ag.c) obj3);
                z0Var2.f19725c = hVar;
                z0Var2.f19726d = obj2;
                return z0Var2.invokeSuspend(vf.r.f34459a);
            default:
                z0 z0Var3 = new z0((ag.c) obj3, (ue.x) this.f19727e);
                z0Var3.f19725c = hVar;
                z0Var3.f19726d = (Object[]) obj2;
                return z0Var3.invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [cg.i, kg.e] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        xg.h hVar;
        xg.h hVar2;
        z0 z0Var;
        switch (this.f19723a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f19724b;
                if (i4 == 0) {
                    n5.y(obj);
                    xg.h hVar3 = this.f19725c;
                    Throwable th2 = (Throwable) this.f19726d;
                    n0 n0VarA = ((f1) this.f19727e).f19582b.a(null);
                    i0 i0Var = new i0(n0VarA, null, null);
                    Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th2.getMessage() + ". Emit fallback session " + n0VarA.f19654a);
                    this.f19725c = null;
                    this.f19724b = 1;
                    if (hVar3.emit(i0Var, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f19724b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        hVar = this.f19725c;
                        n5.y(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                hVar = this.f19725c;
                Object obj2 = this.f19726d;
                kg.e r7 = (kg.e) this.f19727e;
                this.f19725c = hVar;
                this.f19724b = 1;
                obj = r7.invoke(obj2, this);
                if (obj == aVar2) {
                    return aVar2;
                }
                this.f19725c = null;
                this.f19724b = 2;
                if (hVar.emit(obj, this) == aVar2) {
                    return aVar2;
                }
                return vf.r.f34459a;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f19724b;
                if (i11 != 0) {
                    if (i11 == 1) {
                        hVar2 = this.f19725c;
                        n5.y(obj);
                        z0Var = this;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                hVar2 = this.f19725c;
                Object[] objArr = (Object[]) this.f19726d;
                ue.x xVar = (ue.x) this.f19727e;
                Object obj3 = objArr[0];
                Object obj4 = objArr[1];
                Object obj5 = objArr[2];
                Object obj6 = objArr[3];
                this.f19725c = hVar2;
                this.f19724b = 1;
                z0Var = this;
                obj = xVar.a(obj3, obj4, obj5, obj6, z0Var);
                if (obj == aVar3) {
                    return aVar3;
                }
                z0Var.f19725c = null;
                z0Var.f19724b = 2;
                if (hVar2.emit(obj, this) == aVar3) {
                    return aVar3;
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(f1 f1Var, ag.c cVar) {
        super(3, cVar);
        this.f19727e = f1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z0(kg.e eVar, ag.c cVar) {
        super(3, cVar);
        this.f19727e = (cg.i) eVar;
    }
}
