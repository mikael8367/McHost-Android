package p7;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends u8.m {
    public final q F;

    public k(int i4, String str, String str2, u8.m mVar, q qVar) {
        super(i4, str, str2, mVar, 4);
        this.F = qVar;
    }

    @Override // u8.m
    public final JSONObject r() throws JSONException {
        JSONObject jSONObjectR = super.r();
        q qVar = this.F;
        if (qVar == null) {
            jSONObjectR.put("Response Info", "null");
            return jSONObjectR;
        }
        jSONObjectR.put("Response Info", qVar.a());
        return jSONObjectR;
    }

    @Override // u8.m
    public final String toString() {
        try {
            return r().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
