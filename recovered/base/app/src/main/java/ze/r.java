package ze;

import cf.n5;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f37433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f37435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37436d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, String str, ag.c cVar) {
        super(2, cVar);
        this.f37435c = uVar;
        this.f37436d = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new r(this.f37435c, this.f37436d, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d1 A[Catch: all -> 0x00ec, TryCatch #3 {all -> 0x00ec, blocks: (B:34:0x00c8, B:36:0x00d1, B:38:0x00d7, B:42:0x00e3, B:47:0x00ee, B:51:0x00f8, B:53:0x00fc, B:56:0x0103, B:59:0x010c, B:62:0x0132), top: B:73:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00df A[Catch: CancellationException -> 0x001a, Exception -> 0x0140, TRY_ENTER, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x001a, Exception -> 0x0140, blocks: (B:7:0x0016, B:33:0x006d, B:40:0x00df, B:63:0x0136, B:49:0x00f4, B:67:0x013c, B:68:0x013f, B:13:0x0025, B:19:0x0039, B:22:0x003e, B:26:0x0049, B:29:0x0056, B:16:0x002c), top: B:75:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3 A[Catch: all -> 0x00ec, TRY_ENTER, TryCatch #3 {all -> 0x00ec, blocks: (B:34:0x00c8, B:36:0x00d1, B:38:0x00d7, B:42:0x00e3, B:47:0x00ee, B:51:0x00f8, B:53:0x00fc, B:56:0x0103, B:59:0x010c, B:62:0x0132), top: B:73:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee A[Catch: all -> 0x00ec, TRY_LEAVE, TryCatch #3 {all -> 0x00ec, blocks: (B:34:0x00c8, B:36:0x00d1, B:38:0x00d7, B:42:0x00e3, B:47:0x00ee, B:51:0x00f8, B:53:0x00fc, B:56:0x0103, B:59:0x010c, B:62:0x0132), top: B:73:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        l lVar;
        Response responseA;
        ab.d dVar;
        String str;
        ResponseBody responseBody;
        ph.j jVarL0;
        String strM;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f37434b;
        String str2 = this.f37436d;
        try {
            if (i4 == 0) {
                n5.y(obj);
                f fVar = this.f37435c.f37471b;
                this.f37434b = 1;
                obj = fVar.m(str2, this);
                if (obj == aVar) {
                }
                return aVar;
            }
            if (i4 == 1) {
                n5.y(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = this.f37433a;
                n5.y(obj);
            }
            String str3 = qf.o.f30856a;
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.b(15L, TimeUnit.SECONDS);
            OkHttpClient okHttpClientA = qf.o.a(new OkHttpClient(builder));
            Request.Builder builder2 = new Request.Builder();
            builder2.g(qf.o.f30856a + "/diagnostics/v1/reports/" + str2 + "/status");
            StringBuilder sb2 = new StringBuilder("Bearer ");
            sb2.append(((za.k) obj).f37080a);
            builder2.d("Authorization", sb2.toString());
            responseA = okHttpClientA.b(builder2.a()).a();
            try {
                dVar = FirebaseAuth.getInstance().f18329f;
                if (dVar != null) {
                    str = dVar.f333b.f387a;
                } else {
                    str = null;
                }
                if (!kotlin.jvm.internal.m.a(str, lVar.f37348b)) {
                    responseA.close();
                    return "";
                }
                if (responseA.f29035d == 404) {
                    if (responseA.I() && (responseBody = responseA.C) != null && (jVarL0 = responseBody.l0()) != null && !jVarL0.T(4097L)) {
                        JSONObject jSONObject = new JSONObject(jVarL0.Z());
                        String strOptString = jSONObject.optString("status");
                        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                        Integer num = new Integer(jSONObject.optInt("fixed_version"));
                        strM = c.m(strOptString, num.intValue() > 0 ? num : null);
                    }
                    responseA.close();
                    return "Status unavailable";
                }
                strM = "Report expired or removed";
                responseA.close();
                return strM;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(responseA, th2);
                    throw th3;
                }
            }
            l lVar2 = (l) obj;
            if (lVar2 != null) {
                ab.d dVar2 = FirebaseAuth.getInstance().f18329f;
                if (dVar2 == null) {
                    return "Sign in to check status";
                }
                if (kotlin.jvm.internal.m.a(lVar2.f37348b, dVar2.f333b.f387a)) {
                    Task taskE = dVar2.e(false);
                    kotlin.jvm.internal.m.e(taskE, "getIdToken(...)");
                    this.f37433a = lVar2;
                    this.f37434b = 2;
                    Object objD = s5.r.d(taskE, this);
                    if (objD != aVar) {
                        lVar = lVar2;
                        obj = objD;
                        String str4 = qf.o.f30856a;
                        OkHttpClient.Builder builder3 = new OkHttpClient.Builder();
                        builder3.b(15L, TimeUnit.SECONDS);
                        OkHttpClient okHttpClientA2 = qf.o.a(new OkHttpClient(builder3));
                        Request.Builder builder4 = new Request.Builder();
                        builder4.g(qf.o.f30856a + "/diagnostics/v1/reports/" + str2 + "/status");
                        StringBuilder sb3 = new StringBuilder("Bearer ");
                        sb3.append(((za.k) obj).f37080a);
                        builder4.d("Authorization", sb3.toString());
                        responseA = okHttpClientA2.b(builder4.a()).a();
                        dVar = FirebaseAuth.getInstance().f18329f;
                        if (dVar != null) {
                            str = dVar.f333b.f387a;
                        } else {
                            str = null;
                        }
                        if (!kotlin.jvm.internal.m.a(str, lVar.f37348b)) {
                            responseA.close();
                            return "";
                        }
                        if (responseA.f29035d == 404) {
                            if (responseA.I()) {
                                JSONObject jSONObject2 = new JSONObject(jVarL0.Z());
                                String strOptString2 = jSONObject2.optString("status");
                                kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                                Integer num2 = new Integer(jSONObject2.optInt("fixed_version"));
                                strM = c.m(strOptString2, num2.intValue() > 0 ? num2 : null);
                            }
                            responseA.close();
                            return "Status unavailable";
                        }
                        strM = "Report expired or removed";
                        responseA.close();
                        return strM;
                    }
                    return aVar;
                }
            }
            return "";
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return "Status unavailable";
        }
    }
}
