package cf;

import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f3266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3267b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [wf.t] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    public b0(JSONObject jSONObject) {
        Object arrayList;
        this.f3266a = jSONObject;
        if (jSONObject.optInt("schema") == 1 && jSONObject.optInt("checker") == 1) {
            za zaVar = za.f5422a;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("records");
            ArrayList arrayListJ = za.j(jSONArrayOptJSONArray == null ? new JSONArray() : jSONArrayOptJSONArray);
            arrayList = new ArrayList();
            int size = arrayListJ.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListJ.get(i4);
                i4++;
                JSONObject jSONObject2 = (JSONObject) obj;
                if (kotlin.jvm.internal.m.a(jSONObject2.optString("status"), "PASS") && wf.l.W(new String[]{"plugin", "modpack"}).contains(jSONObject2.optString("kind"))) {
                    String strOptString = jSONObject2.optString("project");
                    kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                    Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{1,128}");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    if (patternCompile.matcher(strOptString).matches()) {
                        String strOptString2 = jSONObject2.optString("version");
                        kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                        Pattern patternCompile2 = Pattern.compile("[A-Za-z0-9_-]{1,128}");
                        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                        if (patternCompile2.matcher(strOptString2).matches()) {
                            String strOptString3 = jSONObject2.optString("hash");
                            kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
                            Pattern patternCompile3 = Pattern.compile("[0-9a-fA-F]{128}");
                            kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
                            if (patternCompile3.matcher(strOptString3).matches()) {
                                String strOptString4 = jSONObject2.optString("minecraft");
                                kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
                                if (!sg.k.s0(strOptString4)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            arrayList = wf.t.f35060a;
        }
        this.f3267b = arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    public final boolean a(String str, String project, String version, String str2, String str3) {
        kotlin.jvm.internal.m.f(project, "project");
        kotlin.jvm.internal.m.f(version, "version");
        ?? r7 = this.f3267b;
        if (r7 != 0 && r7.isEmpty()) {
            return false;
        }
        for (JSONObject jSONObject : r7) {
            if (kotlin.jvm.internal.m.a(jSONObject.optString("kind"), str) && kotlin.jvm.internal.m.a(jSONObject.optString("project"), project) && kotlin.jvm.internal.m.a(jSONObject.optString("version"), version) && sg.r.R(jSONObject.optString("hash"), str2) && x8.b.f("[0-9a-fA-F]{128}", "compile(...)", str2) && (str3 == null || kotlin.jvm.internal.m.a(jSONObject.optString("minecraft"), str3))) {
                return true;
            }
        }
        return false;
    }
}
