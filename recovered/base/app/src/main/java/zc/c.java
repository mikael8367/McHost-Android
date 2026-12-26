package zc;

import com.google.android.gms.internal.ads.p02;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Date f37161h = new Date(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f37162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f37163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Date f37164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONArray f37165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONObject f37166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f37167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final JSONArray f37168g;

    public c(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.f37163b = jSONObject;
        this.f37164c = date;
        this.f37165d = jSONArray;
        this.f37166e = jSONObject2;
        this.f37167f = j;
        this.f37168g = jSONArray2;
        this.f37162a = jSONObject3;
    }

    public static c a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new c(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    public static p02 d() {
        p02 p02Var = new p02();
        p02Var.f11468b = new JSONObject();
        p02Var.f11469c = f37161h;
        p02Var.f11470d = new JSONArray();
        p02Var.f11471e = new JSONObject();
        p02Var.f11467a = 0L;
        p02Var.f11472f = new JSONArray();
        return p02Var;
    }

    public final HashMap b() throws JSONException {
        HashMap map = new HashMap();
        int i4 = 0;
        while (true) {
            JSONArray jSONArray = this.f37165d;
            if (i4 >= jSONArray.length()) {
                return map;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            if (jSONObject.has("affectedParameterKeys") && !jSONObject.getString("experimentId").startsWith("rollout")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                    map.put(jSONArray2.getString(i10), jSONObject);
                }
            }
            i4++;
        }
    }

    public final HashMap c() throws JSONException {
        HashMap map = new HashMap();
        int i4 = 0;
        while (true) {
            JSONArray jSONArray = this.f37168g;
            if (i4 >= jSONArray.length()) {
                return map;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                String string3 = jSONArray2.getString(i10);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
            i4++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f37162a.toString().equals(((c) obj).f37162a.toString());
        }
        return false;
    }

    public final int hashCode() {
        return this.f37162a.hashCode();
    }

    public final String toString() {
        return this.f37162a.toString();
    }
}
