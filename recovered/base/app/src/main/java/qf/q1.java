package qf;

import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f30956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f30957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(JSONObject jSONObject, r1 r1Var, ag.c cVar) {
        super(2, cVar);
        this.f30956c = jSONObject;
        this.f30957d = r1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        q1 q1Var = new q1(this.f30956c, this.f30957d, cVar);
        q1Var.f30955b = obj;
        return q1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Request requestA;
        Object objI;
        ug.c0 c0Var = (ug.c0) this.f30955b;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f30954a;
        if (i4 == 0) {
            cf.n5.y(obj);
            ab.d dVar = FirebaseAuth.getInstance().f18329f;
            if (dVar == null) {
                throw new s1("SIGN_IN");
            }
            Task taskE = dVar.e(false);
            kotlin.jvm.internal.m.e(taskE, "getIdToken(...)");
            this.f30955b = c0Var;
            this.f30954a = 1;
            obj = s5.r.d(taskE, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(obj);
        }
        String str = ((za.k) obj).f37080a;
        if (str == null) {
            throw new s1("SIGN_IN");
        }
        Request.Builder builder = new Request.Builder();
        builder.g(o.f30856a + "/premium/address");
        builder.d("Authorization", "Bearer ".concat(str));
        JSONObject jSONObject = this.f30956c;
        if (jSONObject == null) {
            builder.e("GET", null);
            requestA = builder.a();
        } else {
            RequestBody.Companion companion = RequestBody.f29026a;
            String string = jSONObject.toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            MediaType.f28972c.getClass();
            MediaType mediaTypeA = MediaType.Companion.a("application/json");
            companion.getClass();
            builder.f(RequestBody.Companion.b(string, mediaTypeA));
            requestA = builder.a();
        }
        Response responseA = this.f30957d.f30983a.b(requestA).a();
        try {
            try {
                ResponseBody responseBody = responseA.C;
                String strM0 = responseBody != null ? responseBody.m0() : null;
                if (strM0 == null) {
                    strM0 = "";
                }
                objI = new JSONObject(strM0);
            } catch (Throwable th2) {
                objI = cf.n5.i(th2);
            }
            Object jSONObject2 = new JSONObject();
            if (objI instanceof vf.h) {
                objI = jSONObject2;
            }
            JSONObject jSONObject3 = (JSONObject) objI;
            if (!responseA.I()) {
                String strOptString = jSONObject3.optString("error", "ADDRESS_UNAVAILABLE");
                kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                throw new s1(strOptString);
            }
            String strOptString2 = jSONObject3.optString("label");
            kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
            String strOptString3 = jSONObject3.optString("address");
            kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
            String strOptString4 = jSONObject3.optString("domain");
            kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
            p1 p1Var = new p1(strOptString2, strOptString3, strOptString4);
            responseA.close();
            return p1Var;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                v6.a.e(responseA, th3);
                throw th4;
            }
        }
    }
}
