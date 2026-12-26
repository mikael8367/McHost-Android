package cf;

import com.unity3d.ads.BuildConfig;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class td {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final td f4937a = new td();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f4938b = th.F(new qd("uXXizFIs", "ferritecore", "FerriteCore"), new qd("nmDcB62a", "modernfix", "ModernFix"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4939c = wf.z.p0(new vf.g("modernfix", wf.l.W(new String[]{"optifine", "optifabric", "memoryleakfix_forge_old"})), new vf.g("ferritecore", hj.r("optifine")));

    public static rd b(qd candidate, String versionsJson, String minecraft, q7 loader) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        Object obj;
        kotlin.jvm.internal.m.f(candidate, "candidate");
        kotlin.jvm.internal.m.f(versionsJson, "versionsJson");
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        kotlin.jvm.internal.m.f(loader, "loader");
        String lowerCase = loader.name().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        JSONArray jSONArray = new JSONArray(versionsJson);
        int length = jSONArray.length();
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                return null;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            if (kotlin.jvm.internal.m.a(jSONObject.optString("version_type"), BuildConfig.BUILD_TYPE) && d(jSONObject.optJSONArray("game_versions")).contains(minecraft) && d(jSONObject.optJSONArray("loaders")).contains(lowerCase) && kotlin.jvm.internal.m.a(jSONObject.optString("project_id"), candidate.f4702a) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("files")) != null) {
                pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
                pg.f it = gVarL.iterator();
                while (it.f29952c) {
                    arrayList.add(jSONArrayOptJSONArray.getJSONObject(it.nextInt()));
                }
                int size = arrayList.size();
                int i10 = 0;
                do {
                    if (i10 >= size) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i10);
                    i10++;
                } while (!((JSONObject) obj).optBoolean("primary"));
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    jSONObject2 = (JSONObject) wf.m.F0(arrayList);
                }
                if (jSONObject2 == null) {
                    continue;
                } else {
                    String strOptString = jSONObject2.optString("url");
                    String strOptString2 = jSONObject2.optString("filename");
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("hashes");
                    String strOptString3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("sha512") : null;
                    if (strOptString3 == null) {
                        strOptString3 = "";
                    }
                    long jOptLong = jSONObject2.optLong("size");
                    kotlin.jvm.internal.m.c(strOptString);
                    if (sg.r.Y(strOptString, "https://cdn.modrinth.com/", false)) {
                        c2 c2Var = c2.f3349a;
                        kotlin.jvm.internal.m.c(strOptString2);
                        if (c2.g(strOptString2) != null && x8.b.f("[0-9a-f]{128}", "compile(...)", strOptString3) && 1 <= jOptLong && jOptLong < 67108865) {
                            String strOptString4 = jSONObject.optString("version_number");
                            kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
                            return new rd(candidate, strOptString, strOptString2, jOptLong, strOptString3, sg.k.T0(40, strOptString4));
                        }
                    } else {
                        continue;
                    }
                }
            }
            i4++;
        }
    }

    public static String c(qd candidate, String str, q7 q7Var) {
        kotlin.jvm.internal.m.f(candidate, "candidate");
        StringBuilder sb2 = new StringBuilder("https://api.modrinth.com/v2/project/");
        sb2.append(candidate.f4702a);
        sb2.append("/version?loaders=");
        StringBuilder sb3 = new StringBuilder("[\"");
        String lowerCase = q7Var.name().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        sb3.append(lowerCase);
        sb3.append("\"]");
        sb2.append(URLEncoder.encode(sb3.toString(), "UTF-8"));
        sb2.append("&game_versions=");
        sb2.append(URLEncoder.encode("[\"" + str + "\"]", "UTF-8"));
        return sb2.toString();
    }

    public static List d(JSONArray jSONArray) {
        if (jSONArray == null) {
            return wf.t.f35060a;
        }
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(jSONArray.optString(it.nextInt()));
        }
        return arrayList;
    }

    public static String e(File file) {
        File file2 = new File(file, ".mchost-performance-mods.txt");
        if (!file2.isFile() || file2.length() >= 4096) {
            file2 = null;
        }
        if (file2 != null) {
            ArrayList arrayListZ = hg.l.z(file2);
            ArrayList arrayList = new ArrayList();
            int size = arrayListZ.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListZ.get(i4);
                i4++;
                if (!sg.k.s0((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
            if (arrayList2 != null) {
                return "PERFORMANCE_MODS: McHost added memory-saving server mods: " + wf.m.s0(arrayList2, ", ", null, null, new ab(23), 30);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0246 A[Catch: CancellationException -> 0x005a, Exception -> 0x02bb, TRY_ENTER, TryCatch #2 {Exception -> 0x02bb, blocks: (B:101:0x0235, B:105:0x0246, B:107:0x0264), top: B:143:0x0235 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0264 A[Catch: CancellationException -> 0x005a, Exception -> 0x02bb, TRY_LEAVE, TryCatch #2 {Exception -> 0x02bb, blocks: (B:101:0x0235, B:105:0x0246, B:107:0x0264), top: B:143:0x0235 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0294  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ff  */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0294 -> B:153:0x029b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:128:0x02be -> B:121:0x02a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x02ce -> B:120:0x02a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(java.io.File r22, java.lang.String r23, cf.q7 r24, cf.z6 r25, cg.c r26) {
        /*
            Method dump skipped, instruction units count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.td.a(java.io.File, java.lang.String, cf.q7, cf.z6, cg.c):java.lang.Object");
    }
}
