package qf;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f30983a;

    public r1(OkHttpClient http) {
        kotlin.jvm.internal.m.f(http, "http");
        OkHttpClient.Builder builderC = o.a(http).c();
        builderC.b(15L, TimeUnit.SECONDS);
        this.f30983a = new OkHttpClient(builderC);
    }

    public final Object a(String str, e5.a aVar) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("label", sg.k.V0(str).toString());
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new q1(jSONObjectPut, this, null), aVar);
    }
}
