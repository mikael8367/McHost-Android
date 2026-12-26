package cf;

import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.BuildConfig;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class za {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final za f5422a = new za();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f5423b = wf.l.W(new String[]{"paper", "bukkit", "spigot"});

    public static boolean a(String mc2, JSONObject o2) throws JSONException {
        kotlin.jvm.internal.m.f(o2, "o");
        kotlin.jvm.internal.m.f(mc2, "mc");
        JSONArray jSONArray = o2.getJSONArray("game_versions");
        kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
        if (k(jSONArray).contains(mc2)) {
            JSONArray jSONArray2 = o2.getJSONArray("loaders");
            kotlin.jvm.internal.m.e(jSONArray2, "getJSONArray(...)");
            ArrayList arrayListK = k(jSONArray2);
            if (!arrayListK.isEmpty()) {
                int size = arrayListK.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayListK.get(i4);
                    i4++;
                    if (f5423b.contains((String) obj)) {
                        if (!kotlin.jvm.internal.m.a(o2.getString("version_type"), BuildConfig.BUILD_TYPE) || !wf.l.W(new String[]{"listed", "unlisted"}).contains(o2.optString("status", "listed"))) {
                            break;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String b(File file) {
        kotlin.jvm.internal.m.f(file, "file");
        vf.g gVarC = c(file);
        if (gVarC != null) {
            return (String) gVarC.f34445a;
        }
        return null;
    }

    public static vf.g c(File file) {
        kotlin.jvm.internal.m.f(file, "file");
        yh.o0 o0VarK = yh.s0.k();
        o0VarK.f21233e = new ei.a(file);
        yh.s0 s0VarX = o0VarK.x();
        try {
            yh.p0 p0VarI = s0VarX.I("paper-plugin.yml");
            vf.g gVar = null;
            if (p0VarI != null || (p0VarI = s0VarX.I("plugin.yml")) != null) {
                InputStream inputStreamQ = s0VarX.Q(p0VarI);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                    while (true) {
                        int i4 = inputStreamQ.read(bArr);
                        if (i4 < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            kotlin.jvm.internal.m.e(byteArray, "toByteArray(...)");
                            gVar = new vf.g(new String(byteArray, sg.a.f32172a), Boolean.valueOf(kotlin.jvm.internal.m.a(p0VarI.getName(), "paper-plugin.yml")));
                            inputStreamQ.close();
                            break;
                        }
                        if (byteArrayOutputStream.size() + i4 > 262144) {
                            throw new be("Plugin descriptor is too large.", null);
                        }
                        byteArrayOutputStream.write(bArr, 0, i4);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStreamQ, th2);
                        throw th3;
                    }
                }
            }
            s0VarX.close();
            return gVar;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(s0VarX, th4);
                throw th5;
            }
        }
    }

    public static String d(String mc2) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        JSONArray jSONArrayPut = new JSONArray().put(new JSONArray().put("all_project_types:plugin")).put(new JSONArray().put("versions:".concat(mc2)));
        Set set = f5423b;
        ArrayList arrayList = new ArrayList(wf.n.T(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add("categories:" + ((String) it.next()));
        }
        String string = jSONArrayPut.put(new JSONArray((Collection) arrayList)).toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public static void e(String value) {
        kotlin.jvm.internal.m.f(value, "value");
        int length = value.length();
        if (5 <= length && length < 186 && Character.isLetterOrDigit(sg.k.k0(value)) && sg.r.P(value, ".jar", false)) {
            for (int i4 = 0; i4 < value.length(); i4++) {
                char cCharAt = value.charAt(i4);
                if (!Character.isISOControl(cCharAt) && !sg.k.f0("/\\:<>\"|?*", cCharAt)) {
                }
            }
            if (!sg.k.e0(value, "..", false)) {
                Pattern patternCompile = Pattern.compile("(?i)[-_.](sources|javadoc|dev)\\.jar$");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (!patternCompile.matcher(value).find()) {
                    Set setW = wf.l.W(new String[]{"CON", "PRN", "AUX", "NUL", "COM1", "LPT1"});
                    String upperCase = sg.k.P0(value, '.').toUpperCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                    if (!setW.contains(upperCase)) {
                        return;
                    }
                }
            }
        }
        throw new be("This file is not a safe plugin JAR.", null);
    }

    public static Set f() {
        return f5423b;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:38:0x0129  */
    /* JADX WARN: Code duplicated, block: B:42:0x016b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x016b -> B:43:0x0175). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(java.util.Set r22, java.util.LinkedHashMap r23, java.util.List r24, kg.e r25, cf.ne r26, cg.c r27) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.za.h(java.util.Set, java.util.LinkedHashMap, java.util.List, kg.e, cf.ne, cg.c):java.lang.Object");
    }

    public static String i(String id2) throws be {
        kotlin.jvm.internal.m.f(id2, "id");
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{1,100}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(id2).matches()) {
            id2 = null;
        }
        if (id2 != null) {
            return id2;
        }
        throw new be("Invalid project identifier.", null);
    }

    public static ArrayList j(JSONArray a10) {
        kotlin.jvm.internal.m.f(a10, "a");
        pg.g gVarL = l3.L(0, a10.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(a10.getJSONObject(it.nextInt()));
        }
        return arrayList;
    }

    public static ArrayList k(JSONArray jSONArray) {
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            arrayList.add(jSONArray.getString(it.nextInt()));
        }
        return arrayList;
    }

    public static String l(String value) throws be {
        kotlin.jvm.internal.m.f(value, "value");
        HttpUrl.f28952k.getClass();
        HttpUrl httpUrlE = HttpUrl.Companion.e(value);
        if (httpUrlE == null) {
            throw new be("Invalid Modrinth download URL.", null);
        }
        if (httpUrlE.j && httpUrlE.f28958e == 443 && wf.l.W(new String[]{"api.modrinth.com", "cdn.modrinth.com"}).contains(httpUrlE.f28957d) && httpUrlE.f28955b.length() <= 0 && httpUrlE.f28956c.length() <= 0 && httpUrlE.f28961h == null) {
            return httpUrlE.f28962i;
        }
        throw new be("Only official HTTPS Modrinth downloads are supported.", null);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0145  */
    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    public static void m(File file, ne neVar) {
        kotlin.jvm.internal.m.f(file, "file");
        if (!file.isFile() || !file.canRead() || file.length() != neVar.f4441h) {
            throw new be("Incomplete plugin download.", null);
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
        int i4 = 65536;
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i10 = bufferedInputStream.read(bArr);
                if (i10 < 0) {
                    break;
                } else {
                    messageDigest.update(bArr, 0, i10);
                }
            }
            bufferedInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
            if (!sg.r.R(wf.l.N(bArrDigest, "", new c5(28), 30), neVar.f4442i)) {
                throw new be("Plugin checksum mismatch. Please retry.", null);
            }
            try {
                yh.o0 o0VarK = yh.s0.k();
                o0VarK.f21233e = new ei.a(file);
                yh.s0 s0VarX = o0VarK.x();
                try {
                    if (s0VarX.I("plugin.yml") == null && s0VarX.I("paper-plugin.yml") == null) {
                        throw new be("The downloaded JAR is not a Paper/Bukkit plugin.", null);
                    }
                    Enumeration enumeration = Collections.enumeration(s0VarX.f36752a);
                    kotlin.jvm.internal.m.e(enumeration, "getEntries(...)");
                    rg.g gVar = new rg.g(new rg.h(rg.l.B(new h1.g0(enumeration)), false, new c5(29)));
                    long j = 0;
                    while (gVar.hasNext()) {
                        yh.p0 p0Var = (yh.p0) gVar.next();
                        int i11 = yh.x0.f36785b;
                        if (!(!p0Var.F.f36708c && yh.x0.e(p0Var))) {
                            throw new be("Unsupported plugin archive entry.", null);
                        }
                        CRC32 crc32 = new CRC32();
                        InputStream inputStreamQ = s0VarX.Q(p0Var);
                        try {
                            byte[] bArr2 = new byte[i4];
                            long j10 = 0;
                            while (true) {
                                int i12 = inputStreamQ.read(bArr2);
                                if (i12 >= 0) {
                                    long j11 = i12;
                                    j += j11;
                                    j10 += j11;
                                    if (j > 1073741824) {
                                        throw new be("Plugin archive is too large.", null);
                                    }
                                    crc32.update(bArr2, 0, i12);
                                }
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    v6.a.e(s0VarX, th);
                                    throw th2;
                                }
                            }
                            inputStreamQ.close();
                            if (p0Var.getCrc() != crc32.getValue() || p0Var.f36741b != j10) {
                                throw new be("Corrupt plugin JAR.", null);
                            }
                            i4 = 65536;
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                v6.a.e(inputStreamQ, th3);
                                throw th4;
                            }
                        }
                        if (e instanceof be) {
                            throw new be("Plugin archive is incomplete or corrupt.", e);
                        }
                        throw e;
                    }
                    s0VarX.close();
                } catch (Throwable th5) {
                    throw th5;
                }
            } catch (IOException e10) {
                if (e10 instanceof be) {
                    throw new be("Plugin archive is incomplete or corrupt.", e10);
                }
                throw e10;
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                v6.a.e(bufferedInputStream, th6);
                throw th7;
            }
        }
    }

    public static ne n(String mc2, JSONObject o2) {
        Object objE0;
        Object objI;
        kotlin.jvm.internal.m.f(o2, "o");
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (!a(mc2, o2)) {
            throw new be(a4.a.f('.', "No stable Paper-compatible release for Minecraft ", mc2), null);
        }
        JSONArray jSONArray = o2.getJSONArray("files");
        kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
        ArrayList arrayListJ = j(jSONArray);
        ArrayList arrayList = new ArrayList();
        int size = arrayListJ.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListJ.get(i10);
            int i11 = i10 + 1;
            try {
                String string = ((JSONObject) obj).getString("filename");
                kotlin.jvm.internal.m.e(string, "getString(...)");
                e(string);
                objI = string;
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (!(objI instanceof vf.h)) {
                arrayList.add(obj);
            }
            i10 = i11;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList.get(i12);
            i12++;
            if (((JSONObject) obj2).optBoolean("primary")) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() == 1) {
            objE0 = wf.m.E0(arrayList2);
        } else {
            if (!arrayList2.isEmpty() || arrayList.size() != 1) {
                throw new vd("No unambiguous runtime plugin JAR is available.", null);
            }
            objE0 = wf.m.E0(arrayList);
        }
        JSONObject jSONObject = (JSONObject) objE0;
        String strOptString = jSONObject.getJSONObject("hashes").optString("sha512");
        kotlin.jvm.internal.m.c(strOptString);
        if (!x8.b.f("[a-fA-F0-9]{128}", "compile(...)", strOptString)) {
            throw new be("Missing or invalid SHA-512 verification metadata.", null);
        }
        long j = jSONObject.getLong("size");
        if (1 > j || j >= 268435457) {
            throw new be("Plugin file size is unsupported.", null);
        }
        String string2 = o2.getString("project_id");
        kotlin.jvm.internal.m.e(string2, "getString(...)");
        String strI = i(string2);
        String string3 = o2.getString("id");
        kotlin.jvm.internal.m.e(string3, "getString(...)");
        String strI2 = i(string3);
        String string4 = o2.getString("version_number");
        String strI3 = a4.a.i(string4, "getString(...)", o2, "date_published", "getString(...)");
        JSONArray jSONArray2 = o2.getJSONArray("loaders");
        kotlin.jvm.internal.m.e(jSONArray2, "getJSONArray(...)");
        ArrayList arrayListK = k(jSONArray2);
        String string5 = jSONObject.getString("filename");
        kotlin.jvm.internal.m.e(string5, "getString(...)");
        e(string5);
        String string6 = jSONObject.getString("url");
        kotlin.jvm.internal.m.e(string6, "getString(...)");
        String strL = l(string6);
        JSONArray jSONArrayOptJSONArray = o2.optJSONArray("dependencies");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        ArrayList arrayListJ2 = j(jSONArrayOptJSONArray);
        ArrayList arrayList3 = new ArrayList(wf.n.T(arrayListJ2, 10));
        int size3 = arrayListJ2.size();
        while (i4 < size3) {
            Object obj3 = arrayListJ2.get(i4);
            i4++;
            JSONObject jSONObject2 = (JSONObject) obj3;
            String strOptString2 = jSONObject2.optString("project_id");
            kotlin.jvm.internal.m.c(strOptString2);
            if (sg.k.s0(strOptString2) || strOptString2.equals("null")) {
                strOptString2 = null;
            }
            ArrayList arrayList4 = arrayListJ2;
            String strOptString3 = jSONObject2.optString("version_id");
            kotlin.jvm.internal.m.c(strOptString3);
            if (sg.k.s0(strOptString3) || strOptString3.equals("null")) {
                strOptString3 = null;
            }
            String string7 = jSONObject2.getString("dependency_type");
            kotlin.jvm.internal.m.e(string7, "getString(...)");
            arrayList3.add(new zd(strOptString2, strOptString3, string7));
            arrayListJ2 = arrayList4;
        }
        return new ne(strI, strI2, string4, strI3, arrayListK, string5, strL, j, strOptString, arrayList3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(ne neVar, kg.e eVar, cg.c cVar) throws be {
        xa xaVar;
        ArrayList arrayList;
        if (cVar instanceof xa) {
            xaVar = (xa) cVar;
            int i4 = xaVar.f5273d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xaVar.f5273d = i4 - Integer.MIN_VALUE;
            } else {
                xaVar = new xa(this, cVar);
            }
        } else {
            xaVar = new xa(this, cVar);
        }
        xa xaVar2 = xaVar;
        Object obj = xaVar2.f5271b;
        bg.a aVar = bg.a.f2840a;
        int i10 = xaVar2.f5273d;
        if (i10 == 0) {
            n5.y(obj);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList2 = new ArrayList();
            xaVar2.f5270a = arrayList2;
            xaVar2.f5273d = 1;
            if (h(linkedHashSet, linkedHashMap, arrayList2, eVar, neVar, xaVar2) == aVar) {
                return aVar;
            }
            arrayList = arrayList2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = xaVar2.f5270a;
            n5.y(obj);
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            ArrayList arrayList3 = ((ne) obj2).j;
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj3 = arrayList3.get(i12);
                i12++;
                if (((zd) obj3).f5434c.equals("incompatible")) {
                    arrayList4.add(obj3);
                }
            }
            int size3 = arrayList4.size();
            int i13 = 0;
            while (i13 < size3) {
                Object obj4 = arrayList4.get(i13);
                i13++;
                zd zdVar = (zd) obj4;
                if (!arrayList.isEmpty()) {
                    int size4 = arrayList.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj5 = arrayList.get(i14);
                        i14++;
                        ne neVar2 = (ne) obj5;
                        String str = zdVar.f5432a;
                        if (str == null || neVar2.f4434a.equals(str)) {
                            String str2 = zdVar.f5433b;
                            if (str2 == null || neVar2.f4435b.equals(str2)) {
                                throw new be("The selected plugins declare an incompatibility.", null);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
