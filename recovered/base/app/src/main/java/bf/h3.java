package bf;

import cf.n5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h3 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p3 f2479c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h3(p3 p3Var, ag.c cVar, int i4) {
        super(1, cVar);
        this.f2477a = i4;
        this.f2479c = p3Var;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f2477a) {
            case 0:
                return new h3(this.f2479c, cVar, 0);
            default:
                return new h3(this.f2479c, cVar, 1);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f2477a) {
            case 0:
                break;
        }
        return ((h3) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        switch (this.f2477a) {
            case 0:
                p3 p3Var = this.f2479c;
                xg.h1 h1Var = p3Var.f2655h;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f2478b;
                vf.r rVar = vf.r.f34459a;
                if (i4 == 0) {
                    n5.y(obj);
                    h2 h2Var = (h2) h1Var.getValue();
                    if (h2Var != null) {
                        q0 q0Var = p3Var.f2648a.f2367b;
                        JSONObject jSONObjectPut = new JSONObject().put("invite", h2Var.f2476d);
                        kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                        this.f2478b = 1;
                        if (q0Var.a("accept", jSONObjectPut, this) == aVar) {
                            return aVar;
                        }
                        h1Var.j(null);
                        this.f2478b = 2;
                        if (p3Var.f(this) == aVar) {
                            return aVar;
                        }
                    }
                } else if (i4 == 1) {
                    n5.y(obj);
                    h1Var.j(null);
                    this.f2478b = 2;
                    if (p3Var.f(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return rVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f2478b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f2478b = 1;
                    if (this.f2479c.f(this) == aVar2) {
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
}
