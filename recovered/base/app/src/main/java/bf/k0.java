package bf;

import cf.n5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f2518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.z0 f2519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2520e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(androidx.lifecycle.z0 z0Var, Object obj, boolean z2, ag.c cVar, int i4) {
        super(1, cVar);
        this.f2516a = i4;
        this.f2519d = z0Var;
        this.f2520e = obj;
        this.f2518c = z2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f2516a) {
            case 0:
                return new k0((l0) this.f2519d, (e) this.f2520e, this.f2518c, cVar, 0);
            default:
                return new k0((p3) this.f2519d, (xe.g) this.f2520e, this.f2518c, cVar, 1);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f2516a) {
            case 0:
                break;
        }
        return ((k0) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        switch (this.f2516a) {
            case 0:
                l0 l0Var = (l0) this.f2519d;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f2517b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        n5.y(obj);
                    } else {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                q0 q0Var = l0Var.f2533a.f2367b;
                JSONObject jSONObjectPut = new JSONObject().put("serverId", ((e) this.f2520e).f2404a).put("notify", this.f2518c);
                kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                this.f2517b = 1;
                if (q0Var.a("member", jSONObjectPut, this) == aVar) {
                    return aVar;
                }
                this.f2517b = 2;
                if (l0Var.b(this) == aVar) {
                    return aVar;
                }
                return vf.r.f34459a;
            default:
                p3 p3Var = (p3) this.f2519d;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f2517b;
                if (i10 != 0) {
                    if (i10 == 1) {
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
                c2 c2Var = p3Var.f2648a;
                xe.g gVar = (xe.g) this.f2520e;
                this.f2517b = 1;
                if (c2Var.j(gVar, this.f2518c, this) == aVar2) {
                    return aVar2;
                }
                this.f2517b = 2;
                if (p3Var.f(this) == aVar2) {
                    return aVar2;
                }
                return vf.r.f34459a;
        }
    }
}
