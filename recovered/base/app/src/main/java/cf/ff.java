package cf;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f3708a = new sg.i("[a-z][a-z0-9_-]{1,63}");

    public static boolean a(String version, String predicate) {
        kotlin.jvm.internal.m.f(version, "version");
        kotlin.jvm.internal.m.f(predicate, "predicate");
        if (predicate.equals("*")) {
            return x8.b.f("[0-9]+\\.[0-9]+\\.[0-9]+", "compile(...)", version);
        }
        Pattern patternCompile = Pattern.compile("(>=|=)?([0-9]+)\\.([0-9]+)\\.([0-9]+)");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(predicate);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        Object obj = null;
        sg.g gVar = !matcher.matches() ? null : new sg.g(matcher, predicate);
        if (gVar != null) {
            Pattern patternCompile2 = Pattern.compile("([0-9]+)\\.([0-9]+)\\.([0-9]+)");
            kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
            Matcher matcher2 = patternCompile2.matcher(version);
            kotlin.jvm.internal.m.e(matcher2, "matcher(...)");
            sg.g gVar2 = !matcher2.matches() ? null : new sg.g(matcher2, version);
            if (gVar2 != null) {
                pg.g gVar3 = new pg.g(2, 4, 1);
                ArrayList arrayList = new ArrayList(wf.n.T(gVar3, 10));
                pg.f it = gVar3.iterator();
                while (it.f29952c) {
                    Integer numA0 = sg.r.a0((String) ((sg.f) gVar.a()).get(it.nextInt()));
                    if (numA0 != null) {
                        arrayList.add(numA0);
                    }
                }
                pg.g gVar4 = new pg.g(1, 3, 1);
                ArrayList arrayList2 = new ArrayList(wf.n.T(gVar4, 10));
                pg.f it2 = gVar4.iterator();
                while (it2.f29952c) {
                    Integer numA1 = sg.r.a0((String) ((sg.f) gVar2.a()).get(it2.nextInt()));
                    if (numA1 != null) {
                        arrayList2.add(numA1);
                    }
                }
                ArrayList arrayListU0 = wf.m.U0(arrayList2, arrayList);
                int size = arrayListU0.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayListU0.get(i4);
                    i4++;
                    vf.g gVar5 = (vf.g) obj2;
                    if (((Number) gVar5.f34445a).intValue() != ((Number) gVar5.f34446b).intValue()) {
                        obj = obj2;
                        break;
                    }
                }
                vf.g gVar6 = (vf.g) obj;
                int iG = gVar6 != null ? kotlin.jvm.internal.m.g(((Number) gVar6.f34445a).intValue(), ((Number) gVar6.f34446b).intValue()) : 0;
                if (!kotlin.jvm.internal.m.a(((sg.f) gVar.a()).get(1), ">=") ? iG == 0 : iG >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ef b(String str) {
        Object objI;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject;
        int i4;
        sg.i iVar = f3708a;
        try {
            byte[] bytes = str.getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            int length = bytes.length;
            if (1 <= length && length < 65537) {
                JSONObject jSONObject2 = new JSONObject(str);
                Object objOpt = jSONObject2.opt("schema_version");
                if ((objOpt instanceof Number) && kotlin.jvm.internal.m.a(((Number) objOpt).toString(), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION) && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("quilt_loader")) != null) {
                    Object objOpt2 = jSONObjectOptJSONObject.opt("id");
                    String str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
                    if (str2 != null) {
                        Object objOpt3 = jSONObjectOptJSONObject.opt("version");
                        String str3 = objOpt3 instanceof String ? (String) objOpt3 : null;
                        if (str3 != null && iVar.e(str2) && !sg.k.s0(str3) && str3.length() <= 256) {
                            if (jSONObject2.has("minecraft")) {
                                jSONObject = jSONObject2.optJSONObject("minecraft");
                                if (jSONObject == null) {
                                }
                            } else {
                                jSONObject = new JSONObject();
                            }
                            String strOptString = jSONObject.has("environment") ? jSONObject.optString("environment") : "*";
                            if (wf.l.W(new String[]{"*", "client", "server"}).contains(strOptString)) {
                                LinkedHashSet linkedHashSet = new LinkedHashSet(wf.a0.j0(1));
                                wf.l.R(new String[]{str2}, linkedHashSet);
                                if (jSONObjectOptJSONObject.has("provides")) {
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("provides");
                                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() <= 128) {
                                        int length2 = jSONArrayOptJSONArray.length();
                                        while (i4 < length2) {
                                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i4);
                                            if (jSONObjectOptJSONObject2 != null) {
                                                Object objOpt4 = jSONObjectOptJSONObject2.opt("id");
                                                String str4 = objOpt4 instanceof String ? (String) objOpt4 : null;
                                                if (str4 != null) {
                                                    Object objOpt5 = jSONObjectOptJSONObject2.opt("version");
                                                    String str5 = objOpt5 instanceof String ? (String) objOpt5 : null;
                                                    i4 = (str5 != null && iVar.e(str4) && !sg.k.s0(str5) && str5.length() <= 256 && linkedHashSet.add(str4)) ? i4 + 1 : 0;
                                                }
                                            }
                                        }
                                    }
                                }
                                kotlin.jvm.internal.m.c(strOptString);
                                objI = new ef(str2, str3, strOptString, linkedHashSet, c(jSONObjectOptJSONObject));
                                return (ef) (objI instanceof vf.h ? null : objI);
                            }
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static final Map c(JSONObject jSONObject) throws JSONException {
        String str;
        if (!jSONObject.has("depends")) {
            return wf.u.f35061a;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("depends");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() <= 128) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int length = jSONArrayOptJSONArray.length();
            for (int i4 = 0; i4 < length; i4++) {
                Object obj = jSONArrayOptJSONArray.get(i4);
                String str2 = "*";
                if (obj instanceof String) {
                    str = (String) obj;
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) obj;
                    Iterator<String> itKeys = jSONObject2.keys();
                    kotlin.jvm.internal.m.e(itKeys, "keys(...)");
                    Iterator it = ((rg.a) rg.l.B(itKeys)).iterator();
                    while (it.hasNext()) {
                        if (!wf.l.W(new String[]{"id", "versions", "optional"}).contains((String) it.next())) {
                        }
                    }
                    if (!jSONObject2.has("optional") || (jSONObject2.get("optional") instanceof Boolean)) {
                        if (jSONObject2.optBoolean("optional", false)) {
                            continue;
                        } else {
                            String strOptString = jSONObject2.optString("id");
                            kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                            if (jSONObject2.has("versions")) {
                                Object objOpt = jSONObject2.opt("versions");
                                str2 = objOpt instanceof String ? (String) objOpt : null;
                                if (str2 == null) {
                                }
                            }
                            str = strOptString;
                        }
                    }
                }
                if (f3708a.e(str) && !sg.k.s0(str2) && str2.length() <= 1024 && linkedHashMap.put(str, str2) == null) {
                }
            }
            return linkedHashMap;
        }
        return null;
    }
}
