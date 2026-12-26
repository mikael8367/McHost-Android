package bf;

import cf.n5;
import com.unity3d.ads.metadata.MediationMetaData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n3 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2602a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p3 f2604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2606e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(p3 p3Var, String str, String str2, ag.c cVar) {
        super(1, cVar);
        this.f2604c = p3Var;
        this.f2605d = str;
        this.f2606e = str2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f2602a) {
            case 0:
                return new n3(this.f2606e, this.f2604c, cVar);
            default:
                return new n3(this.f2604c, this.f2605d, this.f2606e, cVar);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f2602a) {
            case 0:
                break;
        }
        return ((n3) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws JSONException, b1 {
        String str;
        int i4 = this.f2602a;
        vf.r rVar = vf.r.f34459a;
        String str2 = this.f2606e;
        p3 p3Var = this.f2604c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f2603b;
                if (i10 == 0) {
                    n5.y(obj);
                    xg.h1 h1Var = e2.f2422a;
                    String strB = e2.b(str2);
                    if (strB == null) {
                        throw new b1("INVALID_INVITE");
                    }
                    q0 q0Var = p3Var.f2648a.f2367b;
                    JSONObject jSONObjectPut = new JSONObject().put("invite", strB);
                    kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                    this.f2605d = strB;
                    this.f2603b = 1;
                    Object objA = q0Var.a("preview", jSONObjectPut, this);
                    if (objA == aVar) {
                        return aVar;
                    }
                    str = strB;
                    obj = objA;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = this.f2605d;
                    n5.y(obj);
                }
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                xg.h1 h1Var2 = p3Var.f2655h;
                String string = jSONObject.getString("serverId");
                String strI = a4.a.i(string, "getString(...)", jSONObject, MediationMetaData.KEY_NAME, "getString(...)");
                JSONArray jSONArray = jSONObject.getJSONArray("permissions");
                kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
                h2 h2Var = new h2(string, strI, p3.e(jSONArray), str);
                h1Var2.getClass();
                h1Var2.k(null, h2Var);
                return rVar;
            default:
                String str3 = this.f2605d;
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f2603b;
                if (i11 == 0) {
                    n5.y(obj);
                    q0 q0Var2 = p3Var.f2648a.f2367b;
                    JSONObject jSONObjectPut2 = new JSONObject().put("serverId", str3).put("inviteId", str2);
                    kotlin.jvm.internal.m.e(jSONObjectPut2, "put(...)");
                    this.f2603b = 1;
                    if (q0Var2.a("revoke-invite", jSONObjectPut2, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                p3Var.f2654g.j(null);
                p3Var.d(str3);
                return rVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(String str, p3 p3Var, ag.c cVar) {
        super(1, cVar);
        this.f2606e = str;
        this.f2604c = p3Var;
    }
}
