package cf;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class da extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wa f3498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3499b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(wa waVar, String str, ag.c cVar) {
        super(2, cVar);
        this.f3498a = waVar;
        this.f3499b = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new da(this.f3498a, this.f3499b, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((da) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        OkHttpClient okHttpClient = this.f3498a.f5187m;
        Request.Builder builder = new Request.Builder();
        builder.g(this.f3499b);
        Response responseA = okHttpClient.b(builder.a()).a();
        try {
            if (!responseA.I()) {
                throw new be("Download failed (HTTP " + responseA.f29035d + ").", null);
            }
            ResponseBody responseBody = responseA.C;
            if (responseBody == null) {
                throw new be("Empty download.", null);
            }
            if (responseBody.Q() > 4194304) {
                throw new be("Download is too large.", null);
            }
            String strM0 = responseBody.m0();
            if (strM0.length() > 4194304) {
                throw new be("Download is too large.", null);
            }
            responseA.close();
            return strM0;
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
