package cf;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3428a;

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    public ch(JSONObject jSONObject) {
        Object objJ;
        if (jSONObject.optInt("schema") == 1 && kotlin.jvm.internal.m.a(jSONObject.optString("scope"), "PROVIDER_HINT_ONLY")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("records");
            if ((jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0) <= 500) {
                za zaVar = za.f5422a;
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("records");
                objJ = za.j(jSONArrayOptJSONArray2 == null ? new JSONArray() : jSONArrayOptJSONArray2);
            } else {
                objJ = wf.t.f35060a;
            }
        } else {
            objJ = wf.t.f35060a;
        }
        this.f3428a = objJ;
    }
}
