package bf;

import cf.n5;
import com.google.protobuf.CodedOutputStream;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0 f2589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f2591e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(q0 q0Var, String str, JSONObject jSONObject, ag.c cVar) {
        super(2, cVar);
        this.f2589c = q0Var;
        this.f2590d = str;
        this.f2591e = jSONObject;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        n0 n0Var = new n0(this.f2589c, this.f2590d, this.f2591e, cVar);
        n0Var.f2588b = obj;
        return n0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        Charset charsetA;
        Object obj2 = "REMOTE_UNAVAILABLE";
        ug.c0 c0Var = (ug.c0) this.f2588b;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f2587a;
        q0 q0Var = this.f2589c;
        if (i4 == 0) {
            n5.y(obj);
            this.f2588b = c0Var;
            this.f2587a = 1;
            obj = q0Var.b(this.f2590d, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        Request.Builder builder = (Request.Builder) obj;
        RequestBody.Companion companion = RequestBody.f29026a;
        String string = this.f2591e.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        MediaType.f28972c.getClass();
        MediaType mediaTypeA = MediaType.Companion.a("application/json");
        companion.getClass();
        builder.f(RequestBody.Companion.b(string, mediaTypeA));
        Response responseA = q0Var.f2674a.b(builder.a()).a();
        try {
            ResponseBody responseBody = responseA.C;
            if (responseBody == null) {
                throw new b1("EMPTY_RESPONSE");
            }
            ResponseBody.BomAwareReader bomAwareReader = responseBody.f29051a;
            if (bomAwareReader == null) {
                ph.j jVarL0 = responseBody.l0();
                MediaType mediaTypeX = responseBody.X();
                if (mediaTypeX == null || (charsetA = mediaTypeX.a(sg.a.f32172a)) == null) {
                    charsetA = sg.a.f32172a;
                }
                bomAwareReader = new ResponseBody.BomAwareReader(jVarL0, charsetA);
                responseBody.f29051a = bomAwareReader;
            }
            StringBuilder sb2 = new StringBuilder();
            char[] cArr = new char[CodedOutputStream.DEFAULT_BUFFER_SIZE];
            while (true) {
                int i10 = bomAwareReader.read(cArr);
                if (i10 < 0) {
                    if (responseA.I()) {
                        Object objNextValue = new JSONTokener(sb2.toString()).nextValue();
                        responseA.close();
                        return objNextValue;
                    }
                    try {
                        objI = new JSONObject(sb2.toString()).optString("error", "REMOTE_UNAVAILABLE");
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (!(objI instanceof vf.h)) {
                        obj2 = objI;
                    }
                    kotlin.jvm.internal.m.e(obj2, "getOrDefault(...)");
                    throw new b1((String) obj2);
                }
                if (sb2.length() + i10 > 262144) {
                    throw new b1("RESPONSE_TOO_LARGE");
                }
                sb2.append(cArr, 0, i10);
            }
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
