package cf;

import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i9 f3974a = new i9();

    public static void a(String value) {
        kotlin.jvm.internal.m.f(value, "value");
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{1,128}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(value).matches()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x004f  */
    public static List b(String json, qj qjVar) throws JSONException {
        pg.f fVar;
        dc dcVar;
        qj project = qjVar;
        kotlin.jvm.internal.m.f(json, "json");
        kotlin.jvm.internal.m.f(project, "project");
        JSONArray jSONArray = new JSONArray(json);
        int i4 = 0;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObject = jSONArray.getJSONObject(it.nextInt());
            if (!kotlin.jvm.internal.m.a(jSONObject.getString("project_id"), project.f4718b)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String string = jSONObject.getString("version_type");
            if (kotlin.jvm.internal.m.a(string, BuildConfig.BUILD_TYPE)) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("files");
                pg.g gVarL2 = l3.L(i4, jSONArray2.length());
                ArrayList arrayList2 = new ArrayList(wf.n.T(gVarL2, 10));
                pg.f it2 = gVarL2.iterator();
                while (it2.f29952c) {
                    arrayList2.add(jSONArray2.getJSONObject(it2.nextInt()));
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i10 = i4;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    JSONObject jSONObject2 = (JSONObject) obj;
                    if (jSONObject2.optBoolean("primary")) {
                        String string2 = jSONObject2.getString("filename");
                        kotlin.jvm.internal.m.e(string2, "getString(...)");
                        if (sg.r.P(string2, ".mrpack", true)) {
                            arrayList3.add(obj);
                        }
                    }
                }
                JSONObject jSONObject3 = (JSONObject) wf.m.F0(arrayList3);
                if (jSONObject3 == null) {
                    fVar = it;
                    dcVar = null;
                } else {
                    String string3 = jSONObject3.getJSONObject("hashes").getString("sha512");
                    kotlin.jvm.internal.m.c(string3);
                    if (!x8.b.f("[0-9a-fA-F]{128}", "compile(...)", string3)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    w8 w8Var = w8.f5168a;
                    String string4 = jSONObject3.getString("url");
                    kotlin.jvm.internal.m.e(string4, "getString(...)");
                    String strA = w8.a(string4);
                    String string5 = jSONObject3.getString("filename");
                    kotlin.jvm.internal.m.e(string5, "getString(...)");
                    long j = jSONObject3.getLong("size");
                    z zVar = new z(j, strA, string5, string3);
                    if (1 > j || j >= 2147483649L) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String string6 = jSONObject.getString("id");
                    kotlin.jvm.internal.m.e(string6, "getString(...)");
                    a(string6);
                    String string7 = jSONObject.getString(MediationMetaData.KEY_NAME);
                    String strI = a4.a.i(string7, "getString(...)", jSONObject, "version_number", "getString(...)");
                    List listC = c(jSONObject.getJSONArray("game_versions"));
                    List listC2 = c(jSONObject.getJSONArray("loaders"));
                    kotlin.jvm.internal.m.c(string);
                    String string8 = jSONObject.getString("date_published");
                    kotlin.jvm.internal.m.e(string8, "getString(...)");
                    String strOptString = jSONObject.optString("environment", "unknown");
                    kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                    fVar = it;
                    dcVar = new dc(project, string6, string7, strI, listC, listC2, string, string8, strOptString, zVar, (String) null, 3072);
                }
            } else {
                fVar = it;
                dcVar = null;
            }
            if (dcVar != null) {
                arrayList.add(dcVar);
            }
            project = qjVar;
            it = fVar;
            i4 = 0;
        }
        return wf.m.H0(arrayList, new b(13));
    }

    public static List c(JSONArray jSONArray) {
        if (jSONArray == null) {
            return wf.t.f35060a;
        }
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(jSONArray.getString(it.nextInt()));
        }
        return arrayList;
    }
}
