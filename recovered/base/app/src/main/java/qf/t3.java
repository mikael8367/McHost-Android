package qf;

import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v3 f31022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31024d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(v3 v3Var, String str, String str2, ag.c cVar) {
        super(2, cVar);
        this.f31022b = v3Var;
        this.f31023c = str;
        this.f31024d = str2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new t3(this.f31022b, this.f31023c, this.f31024d, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objC;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f31021a;
        v3 v3Var = this.f31022b;
        if (i4 == 0) {
            cf.n5.y(obj);
            this.f31021a = 1;
            MediaType mediaType = v3.f31060c;
            objC = v3Var.c(this.f31023c, this);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(obj);
            objC = obj;
        }
        Request.Builder builder = new Request.Builder();
        builder.g(v3.f31061d + "/premium/redeem");
        StringBuilder sb2 = new StringBuilder("Bearer ");
        sb2.append((String) objC);
        builder.d("Authorization", sb2.toString());
        RequestBody.Companion companion = RequestBody.f29026a;
        JSONObject jSONObject = new JSONObject();
        String str = this.f31024d;
        JSONObject jSONObjectPut = jSONObject.put("code", str);
        String strM = t.m(v3Var.f31062a);
        if (strM != null) {
            jSONObjectPut.put("device", strM);
        }
        String string = jSONObjectPut.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        MediaType mediaType2 = v3.f31060c;
        companion.getClass();
        builder.f(RequestBody.Companion.b(string, mediaType2));
        Response responseA = v3Var.f31063b.b(builder.a()).a();
        try {
            if (!responseA.I()) {
                throw new IllegalStateException("Unable to redeem the code. Please try again.");
            }
            ResponseBody responseBody = responseA.C;
            w3 w3VarB = null;
            String strM0 = responseBody != null ? responseBody.m0() : null;
            if (strM0 == null) {
                strM0 = "";
            }
            JSONObject jSONObject2 = new JSONObject(strM0);
            String strOptString = jSONObject2.optString("status", "NETWORK_ERROR");
            kotlin.jvm.internal.m.e(strOptString, "optString(...)");
            int iOptInt = jSONObject2.optInt("premiumDays", 0);
            boolean zOptBoolean = jSONObject2.optBoolean("referral", false);
            long jOptLong = jSONObject2.optLong("bonusSeconds", 0L);
            sg.i iVar = k0.f30762a;
            boolean zA = k0.a(str);
            boolean zOptBoolean2 = jSONObject2.optBoolean("gift", false);
            boolean zOptBoolean3 = jSONObject2.optBoolean("giftExtended", false);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("entitlement");
            if (jSONObjectOptJSONObject != null) {
                String string2 = jSONObjectOptJSONObject.toString();
                kotlin.jvm.internal.m.e(string2, "toString(...)");
                w3VarB = v3.b(v3Var, string2);
            }
            z3 z3Var = new z3(strOptString, w3VarB, iOptInt, zOptBoolean, jOptLong, zA, zOptBoolean2, zOptBoolean3);
            responseA.close();
            return z3Var;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(responseA, th2);
                throw th3;
            }
        }
    }
}
