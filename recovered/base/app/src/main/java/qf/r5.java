package qf;

import java.time.ZoneId;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f30992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZoneId f30993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f30994c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f30995d;

    public r5(JSONObject jSONObject, ZoneId zoneId) {
        this.f30992a = jSONObject;
        this.f30993b = zoneId;
    }

    public final void a(long j) {
        b(j);
        Iterator it = wf.m.N0(this.f30994c.keySet()).iterator();
        while (it.hasNext()) {
            e(j, (String) it.next());
        }
    }

    public final void b(long j) {
        long j10 = this.f30995d;
        if (1 <= j10 && j10 <= j) {
            JSONObject jSONObject = this.f30992a;
            jSONObject.put("upMs", (j - this.f30995d) + jSONObject.optLong("upMs"));
            this.f30995d = j;
        }
        LinkedHashMap linkedHashMap = this.f30994c;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            if (j > jLongValue) {
                JSONObject jSONObjectOptJSONObject = d().optJSONObject(str);
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.put("ms", (j - jLongValue) + jSONObjectOptJSONObject.optLong("ms")).put("last", j);
                }
                linkedHashMap.put(str, Long.valueOf(j));
            }
        }
    }

    public final JSONObject c() throws JSONException {
        JSONObject jSONObject = this.f30992a;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("days");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("days", jSONObject2);
        return jSONObject2;
    }

    public final JSONObject d() {
        JSONObject jSONObject = this.f30992a;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("players");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("players", jSONObject2);
        return jSONObject2;
    }

    public final void e(long j, String name) {
        JSONObject jSONObjectOptJSONObject;
        kotlin.jvm.internal.m.f(name, "name");
        b(j);
        if (this.f30994c.remove(name) == null || (jSONObjectOptJSONObject = d().optJSONObject(name)) == null) {
            return;
        }
        jSONObjectOptJSONObject.put("last", j);
    }
}
