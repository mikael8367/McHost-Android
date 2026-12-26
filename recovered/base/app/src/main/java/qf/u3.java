package qf;

import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f31037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v3 f31039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f31041e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(v3 v3Var, String str, String str2, ag.c cVar) {
        super(2, cVar);
        this.f31039c = v3Var;
        this.f31040d = str;
        this.f31041e = str2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new u3(this.f31039c, this.f31040d, this.f31041e, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        String str;
        Object objC;
        Object objI;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f31038b;
        v3 v3Var = this.f31039c;
        w3 w3Var = null;
        if (i4 == 0) {
            cf.n5.y(obj);
            ab.d dVar = FirebaseAuth.getInstance().f18329f;
            str = dVar != null ? dVar.f333b.f387a : null;
            this.f31037a = str;
            this.f31038b = 1;
            MediaType mediaType = v3.f31060c;
            objC = v3Var.c(null, this);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = this.f31037a;
            cf.n5.y(obj);
            objC = obj;
            str = str2;
        }
        RequestBody.Companion companion = RequestBody.f29026a;
        String string = new JSONObject().put("purchaseToken", this.f31040d).put(InAppPurchaseMetaData.KEY_PRODUCT_ID, "premium_monthly").put(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, v3Var.f31062a.getPackageName()).put("accountKey", this.f31041e).toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        MediaType mediaType2 = v3.f31060c;
        companion.getClass();
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2B = RequestBody.Companion.b(string, mediaType2);
        Request.Builder builder = new Request.Builder();
        builder.g(v3.f31061d + "/premium/verify");
        builder.f(requestBody$Companion$toRequestBody$2B);
        builder.d("Content-Type", "application/json");
        builder.d("Authorization", "Bearer " + ((String) objC));
        Response responseA = v3Var.f31063b.b(builder.a()).a();
        try {
            ResponseBody responseBody = responseA.C;
            int i10 = responseA.f29035d;
            String strM0 = responseBody != null ? responseBody.m0() : null;
            if (strM0 == null) {
                strM0 = "";
            }
            String str3 = strM0;
            if (i10 == 409) {
                try {
                    objI = new JSONObject(str3).optString("error");
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                if (kotlin.jvm.internal.m.a((String) objI, "ACCOUNT_MISMATCH")) {
                    w3Var = new w3(false, "ACCOUNT_MISMATCH_OR_UNLINKED", "", false, "google_play", null, null, null, null);
                }
            }
            if (w3Var != null) {
                responseA.close();
                return w3Var;
            }
            if (!responseA.I()) {
                throw new IllegalStateException("Premium verification failed: " + i10);
            }
            w3 w3VarB = v3.b(v3Var, str3);
            v3.a(v3Var, w3VarB, str);
            responseA.close();
            return w3VarB;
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
