package ab;

import com.google.android.gms.internal.p000firebaseauthapi.b8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v implements com.google.android.gms.internal.p000firebaseauthapi.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f379e;

    public v(String str, String str2, String str3, String str4, String str5, int i4) {
        switch (i4) {
            case 1:
                w8.z.e(str);
                this.f375a = str;
                w8.z.e(str2);
                this.f376b = str2;
                this.f377c = str3;
                this.f378d = str4;
                this.f379e = str5;
                break;
            default:
                this.f375a = str;
                this.f376b = str2;
                this.f377c = str3;
                this.f378d = str4;
                this.f379e = str5;
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x
    public String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f375a;
        if (str != null) {
            jSONObject.put("email", str);
        }
        String str2 = this.f376b;
        if (str2 != null) {
            jSONObject.put("password", str2);
        }
        String str3 = this.f377c;
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.f378d;
        if (str4 != null) {
            b8.J(jSONObject, "captchaResponse", str4);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        String str5 = this.f379e;
        if (str5 != null) {
            jSONObject.put("idToken", str5);
        }
        return jSONObject.toString();
    }
}
