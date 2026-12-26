package cf;

import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 {
    public static String a(String str) {
        Object objI;
        if (str == null) {
            return null;
        }
        h1 h1Var = w1.f5136d;
        try {
            HttpUrl.f28952k.getClass();
            HttpUrl httpUrlC = HttpUrl.Companion.c(str);
            objI = Boolean.valueOf(httpUrlC.j && w1.f5137e.contains(httpUrlC.f28957d) && httpUrlC.f28955b.length() == 0 && httpUrlC.f28961h == null);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Object obj = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        if (((Boolean) objI).booleanValue()) {
            return str;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x015d  */
    public static h0 b(JSONObject jSONObject) throws JSONException {
        Object obj;
        List list;
        Long l10;
        String strOptString;
        if (jSONObject.optInt(AndroidGetAdPlayerContext.KEY_GAME_ID, 432) != 432) {
            throw new IllegalArgumentException("Not Minecraft content.");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("hashes");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(jSONArrayOptJSONArray.getJSONObject(it.nextInt()));
        }
        int size = arrayList.size();
        int i4 = 0;
        do {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i4);
            i4++;
        } while (((JSONObject) obj).optInt("algo") != 1);
        JSONObject jSONObject2 = (JSONObject) obj;
        String str = (jSONObject2 == null || (strOptString = jSONObject2.optString("value")) == null || !x8.b.f("[0-9a-fA-F]{40}", "compile(...)", strOptString)) ? null : strOptString;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("dependencies");
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = new JSONArray();
        }
        long j = jSONObject.getLong("id");
        String str2 = "modId";
        long j10 = jSONObject.getLong("modId");
        String strOptString2 = jSONObject.optString("displayName");
        String strI = a4.a.i(strOptString2, "optString(...)", jSONObject, "fileName", "getString(...)");
        int iOptInt = jSONObject.optInt("releaseType");
        long j11 = jSONObject.getLong("fileLength");
        String strA = jSONObject.isNull("downloadUrl") ? null : a(jSONObject.optString("downloadUrl"));
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("gameVersions");
        if (jSONArrayOptJSONArray3 == null) {
            list = wf.t.f35060a;
        } else {
            pg.g gVarL2 = l3.L(0, jSONArrayOptJSONArray3.length());
            ArrayList arrayList2 = new ArrayList(wf.n.T(gVarL2, 10));
            pg.f it2 = gVarL2.iterator();
            while (it2.f29952c) {
                arrayList2.add(jSONArrayOptJSONArray3.getString(it2.nextInt()));
            }
            list = arrayList2;
        }
        pg.g gVarL3 = l3.L(0, jSONArrayOptJSONArray2.length());
        ArrayList arrayList3 = new ArrayList(wf.n.T(gVarL3, 10));
        pg.f it3 = gVarL3.iterator();
        while (it3.f29952c) {
            arrayList3.add(jSONArrayOptJSONArray2.getJSONObject(it3.nextInt()));
        }
        ArrayList arrayList4 = new ArrayList(wf.n.T(arrayList3, 10));
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            JSONObject jSONObject3 = (JSONObject) arrayList3.get(i10);
            arrayList4.add(new g0(jSONObject3.getInt("relationType"), jSONObject3.getLong(str2)));
            size2 = size2;
            strI = strI;
            i10++;
            str2 = str2;
        }
        String str3 = strI;
        if (jSONObject.isNull("serverPackFileId")) {
            l10 = null;
        } else {
            long jOptLong = jSONObject.optLong("serverPackFileId");
            Long lValueOf = Long.valueOf(jOptLong);
            if (jOptLong > 0) {
                l10 = lValueOf;
            } else {
                l10 = null;
            }
        }
        boolean zOptBoolean = jSONObject.optBoolean("isServerPack");
        boolean zOptBoolean2 = jSONObject.optBoolean("isAvailable", true);
        String strOptString3 = jSONObject.optString("fileDate");
        kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
        return new h0(j, j10, strOptString2, str3, iOptInt, j11, str, strA, list, arrayList4, l10, zOptBoolean, zOptBoolean2, strOptString3);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x0196  */
    public static k0 c(JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        Object objI;
        if (jSONObject.getInt(AndroidGetAdPlayerContext.KEY_GAME_ID) != 432) {
            throw new IllegalArgumentException("Not Minecraft content.");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("latestFilesIndexes");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(jSONArrayOptJSONArray.getJSONObject(it.nextInt()));
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("logo");
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("thumbnailUrl");
            if (sg.k.s0(strOptString)) {
                strOptString = jSONObjectOptJSONObject.optString("url");
            }
            if (strOptString != null) {
                h1 h1Var = w1.f5136d;
                try {
                    HttpUrl.f28952k.getClass();
                    HttpUrl httpUrlC = HttpUrl.Companion.c(strOptString);
                    objI = Boolean.valueOf(httpUrlC.j && w1.f5138f.contains(httpUrlC.f28957d));
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                Object obj = Boolean.FALSE;
                if (objI instanceof vf.h) {
                    objI = obj;
                }
                if (((Boolean) objI).booleanValue()) {
                    str = strOptString;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("authors");
        long j = jSONObject.getLong("id");
        int iOptInt = jSONObject.optInt("classId");
        String string = jSONObject.getString(MediationMetaData.KEY_NAME);
        kotlin.jvm.internal.m.e(string, "getString(...)");
        String string2 = sg.k.V0(string).toString();
        String strOptString2 = jSONObject.optString("slug");
        kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
        String strOptString3 = jSONObject.optString("summary");
        kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
        String string3 = sg.k.V0(strOptString3).toString();
        String strOptString4 = "CurseForge creator";
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            strOptString4 = jSONArrayOptJSONArray2.getJSONObject(0).optString(MediationMetaData.KEY_NAME, "CurseForge creator");
        }
        kotlin.jvm.internal.m.c(strOptString4);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("links");
        String strD = d(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("websiteUrl") : null);
        if (strD == null) {
            strD = "https://www.curseforge.com/minecraft";
        }
        String str3 = strD;
        long jOptLong = jSONObject.optLong("downloadCount");
        boolean zOptBoolean = jSONObject.optBoolean("allowModDistribution", false);
        long jOptLong2 = jSONObject.optLong("mainFileId");
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            arrayList2.add(((JSONObject) obj2).getString("gameVersion"));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            String str4 = (String) obj3;
            kotlin.jvm.internal.m.c(str4);
            ArrayList arrayList4 = arrayList2;
            Pattern patternCompile = Pattern.compile("[0-9]+(\\.[0-9]+){1,2}");
            int i11 = size2;
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (patternCompile.matcher(str4).matches()) {
                arrayList3.add(obj3);
            }
            arrayList2 = arrayList4;
            size2 = i11;
        }
        List listF0 = wf.m.f0(arrayList3);
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj4 = arrayList.get(i12);
            i12++;
            JSONObject jSONObject2 = (JSONObject) obj4;
            if (jSONObject2.isNull("modLoader")) {
                str2 = null;
            } else {
                h1 h1Var2 = w1.f5136d;
                int iOptInt2 = jSONObject2.optInt("modLoader");
                if (iOptInt2 == 1) {
                    str2 = "forge";
                } else if (iOptInt2 == 4) {
                    str2 = "fabric";
                } else if (iOptInt2 == 5) {
                    str2 = "quilt";
                } else if (iOptInt2 != 6) {
                    str2 = null;
                } else {
                    str2 = "neoforge";
                }
            }
            if (str2 != null) {
                arrayList5.add(str2);
            }
        }
        return new k0(j, iOptInt, string2, strOptString2, string3, strOptString4, str3, str, jOptLong, zOptBoolean, jOptLong2, listF0, wf.m.f0(arrayList5), (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) ? null : d(jSONArrayOptJSONArray2.getJSONObject(0).optString("url")));
    }

    public static String d(String str) {
        Object objI;
        if (str == null) {
            return null;
        }
        h1 h1Var = w1.f5136d;
        try {
            HttpUrl.f28952k.getClass();
            HttpUrl httpUrlC = HttpUrl.Companion.c(str);
            objI = Boolean.valueOf(httpUrlC.j && kotlin.jvm.internal.m.a(httpUrlC.f28957d, "www.curseforge.com"));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Object obj = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        if (((Boolean) objI).booleanValue()) {
            return str;
        }
        return null;
    }
}
