package qf;

import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v3 f30960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30961c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(v3 v3Var, String str, ag.c cVar) {
        super(2, cVar);
        this.f30960b = v3Var;
        this.f30961c = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new q3(this.f30960b, this.f30961c, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f30959a;
        String str = this.f30961c;
        v3 v3Var = this.f30960b;
        if (i4 == 0) {
            cf.n5.y(obj);
            this.f30959a = 1;
            MediaType mediaType = v3.f31060c;
            obj = v3Var.c(str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(obj);
        }
        Request.Builder builder = new Request.Builder();
        builder.g(v3.f31061d + "/premium/status");
        builder.e("GET", null);
        builder.d("Authorization", "Bearer " + ((String) obj));
        Response responseA = v3Var.f31063b.b(builder.a()).a();
        try {
            ResponseBody responseBody = responseA.C;
            String strM0 = responseBody != null ? responseBody.m0() : null;
            if (strM0 == null) {
                strM0 = "";
            }
            if (!responseA.I()) {
                throw new IllegalStateException("Premium status check failed: " + responseA.f29035d);
            }
            w3 w3VarB = v3.b(v3Var, strM0);
            v3.a(v3Var, w3VarB, str);
            responseA.close();
            return w3VarB;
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
