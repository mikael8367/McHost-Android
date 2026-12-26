package cf;

import com.unity3d.ads.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c2 f3349a = new c2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f3350b = wf.l.W(new String[]{"resourcepacks", "shaderpacks", "screenshots", "saves", "logs", "crash-reports", "options.txt", "optionsof.txt", "optionsshaders.txt", "servers.dat", "servers.dat_old", "emotes", "replay_recordings", "xaerowaypoints", "xaeroworldmap", "texturepacks", "downloads", "launcher_profiles.json", "manifest.json", "modlist.html"});

    public static void a(File file, File file2) throws IOException {
        if (Files.isSymbolicLink(file.toPath())) {
            return;
        }
        if (!file.isDirectory()) {
            if (file.isFile()) {
                File parentFile = file2.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                Files.copy(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
                return;
            }
            return;
        }
        if (!file2.isDirectory() && !file2.mkdirs()) {
            throw new IllegalStateException("Check failed.");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file3 : fileArrListFiles) {
            kotlin.jvm.internal.m.c(file3);
            a(file3, new File(file2, file3.getName()));
        }
    }

    public static void b(File file, File to) throws IOException {
        kotlin.jvm.internal.m.f(to, "to");
        if (!file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            String lowerCase = name.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            if (!f3350b.contains(lowerCase)) {
                a(file2, new File(to, file2.getName()));
            }
        }
    }

    public static Map c(String modrinthJson, Map blocked) {
        Object objI;
        JSONObject jSONObjectOptJSONObject;
        kotlin.jvm.internal.m.f(blocked, "blocked");
        kotlin.jvm.internal.m.f(modrinthJson, "modrinthJson");
        try {
            objI = new JSONObject(modrinthJson);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        JSONObject jSONObject = (JSONObject) objI;
        if (jSONObject == null) {
            return wf.u.f35061a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : blocked.entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(lowerCase);
            if (jSONObjectOptJSONObject2 != null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject(str)) != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("files");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i4 = 0; i4 < length; i4++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i4);
                        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("hashes")) != null) {
                            String strOptString = jSONObjectOptJSONObject3.optString("url");
                            String strOptString2 = jSONObjectOptJSONObject.optString("sha512");
                            if (sg.r.R(jSONObjectOptJSONObject.optString("sha1"), str) && jSONObjectOptJSONObject3.optLong("size") == jLongValue && jLongValue > 0) {
                                kotlin.jvm.internal.m.c(strOptString);
                                if (sg.r.Y(strOptString, "https://cdn.modrinth.com/data/", false)) {
                                    kotlin.jvm.internal.m.c(strOptString2);
                                    Pattern patternCompile = Pattern.compile("[0-9a-f]{128}");
                                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                    if (patternCompile.matcher(strOptString2).matches()) {
                                        String lowerCase2 = str.toLowerCase(Locale.ROOT);
                                        kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                                        linkedHashMap.put(lowerCase2, new z1(jLongValue, strOptString, strOptString2));
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static x1 d(byte[] bArr) throws sc {
        String str = "overrides";
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, sg.a.f32172a));
            if (!kotlin.jvm.internal.m.a(jSONObject.getString("manifestType"), "minecraftModpack")) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("files");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            if (jSONArrayOptJSONArray.length() > 1500) {
                throw new IllegalArgumentException("Too many files");
            }
            int i4 = 0;
            pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
            pg.f it = gVarL.iterator();
            while (it.f29952c) {
                arrayList.add(jSONArrayOptJSONArray.getJSONObject(it.nextInt()));
            }
            ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                JSONObject jSONObject2 = (JSONObject) obj;
                arrayList2.add(new y1(jSONObject2.getLong("projectID"), jSONObject2.getLong("fileID"), jSONObject2.optBoolean("required", true)));
            }
            if (!arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    y1 y1Var = (y1) obj2;
                    long j = y1Var.f5319a;
                    if (1 <= j && j < 10000000000L) {
                        long j10 = y1Var.f5320b;
                        if (1 > j10 || j10 >= 10000000000L) {
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            String strOptString = jSONObject.optString("overrides", "overrides");
            if (!sg.k.s0(strOptString)) {
                str = strOptString;
            }
            Pattern patternCompile = Pattern.compile("[A-Za-z0-9._ -]{1,64}");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (!patternCompile.matcher(str).matches() || str.equals(".") || str.equals("..")) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            int size3 = arrayList2.size();
            while (i4 < size3) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                y1 y1Var2 = (y1) obj3;
                if (hashSet.add(new vf.g(Long.valueOf(y1Var2.f5319a), Long.valueOf(y1Var2.f5320b)))) {
                    arrayList3.add(obj3);
                }
            }
            return new x1(str, arrayList3);
        } catch (sc e10) {
            throw e10;
        } catch (Exception unused) {
            throw new sc("INVALID_MANIFEST", s5.r.i(), wf.u.f35061a);
        }
    }

    public static String e(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        Pattern patternCompile = Pattern.compile("[(\\[].*?[)\\]]");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("[^a-z0-9]");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
        return strReplaceAll2;
    }

    public static String f(String cfName, String cfSlug, String searchJson) {
        Object objI;
        kotlin.jvm.internal.m.f(cfName, "cfName");
        kotlin.jvm.internal.m.f(cfSlug, "cfSlug");
        kotlin.jvm.internal.m.f(searchJson, "searchJson");
        try {
            objI = new JSONObject(searchJson).optJSONArray("hits");
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        JSONArray jSONArray = (JSONArray) objI;
        if (jSONArray != null) {
            String strE = e(cfName);
            if (strE.length() >= 3) {
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject != null && kotlin.jvm.internal.m.a(jSONObjectOptJSONObject.optString("project_type"), "mod") && !kotlin.jvm.internal.m.a(jSONObjectOptJSONObject.optString("server_side"), "unsupported")) {
                        String strOptString = jSONObjectOptJSONObject.optString("title");
                        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                        if (e(strOptString).equals(strE) || (!sg.k.s0(cfSlug) && sg.r.R(jSONObjectOptJSONObject.optString("slug"), cfSlug))) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("project_id");
                            kotlin.jvm.internal.m.c(strOptString2);
                            Pattern patternCompile = Pattern.compile("[A-Za-z0-9]{6,12}");
                            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                            if (patternCompile.matcher(strOptString2).matches()) {
                                return strOptString2;
                            }
                            return null;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String g(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        Pattern patternCompile = Pattern.compile("[^/\\\\:\\u0000]{1,200}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(name).matches() || name.equals(".") || name.equals("..") || !sg.r.P(name, ".jar", true)) {
            return null;
        }
        return name;
    }

    public static vf.g h(x1 contents, LinkedHashMap linkedHashMap) {
        kotlin.jvm.internal.m.f(contents, "contents");
        ArrayList arrayList = contents.f5231a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (((y1) obj).f5321c) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            Integer num = (Integer) linkedHashMap.get(Long.valueOf(((y1) obj2).f5319a));
            if (num != null && num.intValue() == 6) {
                arrayList3.add(obj2);
            }
        }
        return new vf.g(arrayList3, Integer.valueOf(arrayList2.size() - arrayList3.size()));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x012f A[PHI: r12
      0x012f: PHI (r12v3 org.json.JSONObject) = (r12v2 org.json.JSONObject), (r12v6 org.json.JSONObject), (r12v8 org.json.JSONObject) binds: [B:51:0x0105, B:59:0x0123, B:61:0x012c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:71:0x015e  */
    public static a2 i(String versionsJson, String cfFileName, b2 target) {
        Object objI;
        Object obj;
        Object obj2;
        Object obj3;
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        String strOptString3;
        vf.g gVar;
        Object obj4;
        kotlin.jvm.internal.m.f(versionsJson, "versionsJson");
        kotlin.jvm.internal.m.f(cfFileName, "cfFileName");
        kotlin.jvm.internal.m.f(target, "target");
        try {
            objI = new JSONArray(versionsJson);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        JSONArray jSONArray = (JSONArray) objI;
        if (jSONArray == null) {
            return null;
        }
        int i4 = 0;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(it.nextInt());
            if (jSONObjectOptJSONObject2 != null) {
                arrayList.add(jSONObjectOptJSONObject2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj5 = arrayList.get(i10);
            i10++;
            JSONObject jSONObject = (JSONObject) obj5;
            if (j(jSONObject.optJSONArray("game_versions")).contains(target.f3269a)) {
                List listJ = j(jSONObject.optJSONArray("loaders"));
                if (!listJ.isEmpty()) {
                    Iterator it2 = listJ.iterator();
                    while (it2.hasNext()) {
                        if (target.f3270b.contains((String) it2.next())) {
                            arrayList2.add(obj5);
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj6 = arrayList2.get(i11);
            i11++;
            JSONObject jSONObject2 = (JSONObject) obj6;
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("files");
            if (jSONArrayOptJSONArray == null) {
                gVar = null;
            } else {
                pg.g gVarL2 = l3.L(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList4 = new ArrayList();
                pg.f it3 = gVarL2.iterator();
                while (it3.f29952c) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(it3.nextInt());
                    if (jSONObjectOptJSONObject3 != null) {
                        arrayList4.add(jSONObjectOptJSONObject3);
                    }
                }
                int size3 = arrayList4.size();
                int i12 = 0;
                do {
                    if (i12 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = arrayList4.get(i12);
                    i12++;
                } while (!sg.r.R(((JSONObject) obj3).optString("filename"), cfFileName));
                JSONObject jSONObject3 = (JSONObject) obj3;
                if (jSONObject3 == null) {
                    int size4 = arrayList4.size();
                    int i13 = 0;
                    do {
                        if (i13 >= size4) {
                            obj4 = null;
                            break;
                        }
                        obj4 = arrayList4.get(i13);
                        i13++;
                    } while (!((JSONObject) obj4).optBoolean("primary"));
                    jSONObject3 = (JSONObject) obj4;
                    if (jSONObject3 == null && (jSONObject3 = (JSONObject) wf.m.m0(arrayList4)) == null) {
                        gVar = null;
                    } else {
                        strOptString = jSONObject3.optString("url");
                        strOptString2 = jSONObject3.optString("filename");
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject("hashes");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString3 = jSONObjectOptJSONObject.optString("sha512");
                        } else {
                            strOptString3 = null;
                        }
                        if (strOptString3 == null) {
                            strOptString3 = "";
                        }
                        long jOptLong = jSONObject3.optLong("size");
                        kotlin.jvm.internal.m.c(strOptString);
                        if (sg.r.Y(strOptString, "https://cdn.modrinth.com/data/", false)) {
                            kotlin.jvm.internal.m.c(strOptString2);
                            if (g(strOptString2) != null || !x8.b.f("[0-9a-f]{128}", "compile(...)", strOptString3) || 1 > jOptLong || jOptLong >= 67108865) {
                                gVar = null;
                            } else {
                                String strOptString4 = jSONObject2.optString("version_number");
                                kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
                                gVar = new vf.g(new a2(strOptString, strOptString2, strOptString3, sg.k.T0(40, strOptString4), jOptLong), Boolean.valueOf(kotlin.jvm.internal.m.a(jSONObject2.optString("version_type"), BuildConfig.BUILD_TYPE)));
                            }
                        } else {
                            gVar = null;
                        }
                    }
                } else {
                    strOptString = jSONObject3.optString("url");
                    strOptString2 = jSONObject3.optString("filename");
                    jSONObjectOptJSONObject = jSONObject3.optJSONObject("hashes");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString3 = jSONObjectOptJSONObject.optString("sha512");
                    } else {
                        strOptString3 = null;
                    }
                    if (strOptString3 == null) {
                        strOptString3 = "";
                    }
                    long jOptLong2 = jSONObject3.optLong("size");
                    kotlin.jvm.internal.m.c(strOptString);
                    if (sg.r.Y(strOptString, "https://cdn.modrinth.com/data/", false)) {
                        kotlin.jvm.internal.m.c(strOptString2);
                        if (g(strOptString2) != null) {
                            gVar = null;
                        } else {
                            gVar = null;
                        }
                    } else {
                        gVar = null;
                    }
                }
            }
            if (gVar != null) {
                arrayList3.add(gVar);
            }
        }
        int size5 = arrayList3.size();
        int i14 = 0;
        do {
            if (i14 >= size5) {
                obj = null;
                break;
            }
            obj = arrayList3.get(i14);
            i14++;
        } while (!((a2) ((vf.g) obj).f34445a).f3186b.equalsIgnoreCase(cfFileName));
        vf.g gVar2 = (vf.g) obj;
        if (gVar2 == null) {
            int size6 = arrayList3.size();
            do {
                if (i4 >= size6) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList3.get(i4);
                i4++;
            } while (!((Boolean) ((vf.g) obj2).f34446b).booleanValue());
            gVar2 = (vf.g) obj2;
        }
        if (gVar2 != null) {
            return (a2) gVar2.f34445a;
        }
        return null;
    }

    public static final List j(JSONArray jSONArray) {
        if (jSONArray == null) {
            return wf.t.f35060a;
        }
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        Iterator it = gVarL.iterator();
        while (it.hasNext()) {
            arrayList.add(jSONArray.optString(((wf.x) it).nextInt()));
        }
        return arrayList;
    }

    public static b2 k(byte[] bArr) {
        Object objI;
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, sg.a.f32172a)).getJSONObject("minecraft");
            String string = jSONObject.getString("version");
            kotlin.jvm.internal.m.c(string);
            Pattern patternCompile = Pattern.compile("[0-9]+(\\.[0-9]+){1,2}");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (!patternCompile.matcher(string).matches()) {
                string = null;
            }
            if (string == null) {
                throw new IllegalStateException("no target");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("modLoaders");
            if (jSONArrayOptJSONArray == null) {
                throw new IllegalStateException("no target");
            }
            int i4 = 0;
            pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
            pg.f it = gVarL.iterator();
            while (it.f29952c) {
                String strOptString = jSONArrayOptJSONArray.getJSONObject(it.nextInt()).optString("id");
                kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                String lowerCase = sg.k.P0(strOptString, '-').toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            int size = arrayList.size();
            do {
                if (i4 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i4);
                i4++;
            } while (!wf.l.W(new String[]{"forge", "neoforge", "fabric", "quilt"}).contains((String) obj));
            String str = (String) obj;
            if (str == null) {
                throw new IllegalStateException("no target");
            }
            objI = new b2(string, str.equals("quilt") ? th.F("quilt", "fabric") : th.E(str));
            return (b2) (objI instanceof vf.h ? null : objI);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }
}
