package p7;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
import v7.g3;
import v7.z1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g3 f29751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u8.m f29752b;

    public i(g3 g3Var) {
        this.f29751a = g3Var;
        z1 z1Var = g3Var.f34098c;
        this.f29752b = z1Var == null ? null : z1Var.e();
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        g3 g3Var = this.f29751a;
        jSONObject.put("Adapter", g3Var.f34096a);
        jSONObject.put("Latency", g3Var.f34097b);
        String str = g3Var.f34100e;
        if (str == null) {
            jSONObject.put("Ad Source Name", "null");
        } else {
            jSONObject.put("Ad Source Name", str);
        }
        String str2 = g3Var.f34101f;
        if (str2 == null) {
            jSONObject.put("Ad Source ID", "null");
        } else {
            jSONObject.put("Ad Source ID", str2);
        }
        String str3 = g3Var.C;
        if (str3 == null) {
            jSONObject.put("Ad Source Instance Name", "null");
        } else {
            jSONObject.put("Ad Source Instance Name", str3);
        }
        String str4 = g3Var.D;
        if (str4 == null) {
            jSONObject.put("Ad Source Instance ID", "null");
        } else {
            jSONObject.put("Ad Source Instance ID", str4);
        }
        JSONObject jSONObject2 = new JSONObject();
        Bundle bundle = g3Var.f34099d;
        for (String str5 : bundle.keySet()) {
            jSONObject2.put(str5, bundle.get(str5));
        }
        jSONObject.put("Credentials", jSONObject2);
        u8.m mVar = this.f29752b;
        if (mVar == null) {
            jSONObject.put("Ad Error", "null");
            return jSONObject;
        }
        jSONObject.put("Ad Error", mVar.r());
        return jSONObject;
    }

    public final String toString() {
        try {
            return a().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
