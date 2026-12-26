package cf;

import com.unity3d.services.core.network.model.HttpRequest;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.Authenticator;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dj f5414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OkHttpClient f5415b;

    public z6(OkHttpClient http, dj djVar) {
        kotlin.jvm.internal.m.f(http, "http");
        this.f5414a = djVar;
        OkHttpClient.Builder builderC = http.c();
        builderC.f28986c.clear();
        builderC.f28987d.clear();
        Authenticator authenticator = Authenticator.f28856a;
        kotlin.jvm.internal.m.f(authenticator, "authenticator");
        builderC.f28990g = authenticator;
        if (!authenticator.equals(builderC.f28995m)) {
            builderC.A = null;
        }
        builderC.f28995m = authenticator;
        CookieJar cookieJar = CookieJar.f28931a;
        kotlin.jvm.internal.m.f(cookieJar, "cookieJar");
        builderC.j = cookieJar;
        builderC.f28991h = false;
        builderC.f28992i = false;
        builderC.b(40L, TimeUnit.SECONDS);
        this.f5415b = new OkHttpClient(builderC);
    }

    public static Object c(z6 z6Var, String str, long j, File file, a aVar, cg.c cVar) {
        return z6Var.a(j, aVar, cVar, file, str, new h2(3, null, 1));
    }

    public final Object a(long j, a aVar, cg.c cVar, File file, String str, kg.f fVar) throws Throwable {
        Object objB = b(str, j, file, aVar, new androidx.room.h(1, w8.f5168a, w8.class, "validate", "validate(Ljava/lang/String;)Ljava/lang/String;", 0, 4), fVar, cVar);
        return objB == bg.a.f2840a ? objB : vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(String str, long j, File file, a aVar, kg.c cVar, kg.f fVar, cg.c cVar2) throws Throwable {
        p6 p6Var;
        z6 z6Var;
        File file2;
        File file3;
        a aVar2;
        long length;
        if (cVar2 instanceof p6) {
            p6Var = (p6) cVar2;
            int i4 = p6Var.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                p6Var.C = i4 - Integer.MIN_VALUE;
                z6Var = this;
            } else {
                z6Var = this;
                p6Var = new p6(z6Var, cVar2);
            }
        } else {
            z6Var = this;
            p6Var = new p6(z6Var, cVar2);
        }
        Object obj = p6Var.f4568e;
        bg.a aVar3 = bg.a.f2840a;
        int i10 = p6Var.C;
        if (i10 == 0) {
            n5.y(obj);
            File parentFile = file.getParentFile();
            kotlin.jvm.internal.m.c(parentFile);
            parentFile.mkdirs();
            File file4 = new File(file.getParentFile(), file.getName() + ".mchost-part");
            if (file.exists() || file4.exists()) {
                throw new IllegalArgumentException("Destination already exists");
            }
            try {
                t7 t7Var = t7.f4907a;
                q6 q6Var = new q6(j, aVar, file4, z6Var, str, cVar, fVar, null);
                file3 = file;
                p6Var.f4564a = file3;
                aVar2 = aVar;
                p6Var.f4565b = aVar2;
                p6Var.f4566c = file4;
                p6Var.f4567d = j;
                p6Var.C = 1;
                if (t7.f4907a.a(t7.f4908b, q6Var, p6Var) == aVar3) {
                    return aVar3;
                }
                length = j;
                file2 = file4;
            } catch (Throwable th2) {
                th = th2;
                file2 = file4;
                file2.delete();
                throw th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = p6Var.f4567d;
            file2 = p6Var.f4566c;
            aVar2 = p6Var.f4565b;
            File file5 = p6Var.f4564a;
            try {
                n5.y(obj);
                file3 = file5;
            } catch (Throwable th3) {
                th = th3;
                file2.delete();
                throw th;
            }
        }
        a aVar4 = aVar2;
        ag.h context = p6Var.getContext();
        u8 u8Var = u8.f4992b;
        if (length < 0) {
            length = file2.length();
        }
        d.G0(file2, new n6(u8Var, "Artifact", "Pinned", length, aVar4, null, null, null, null, null, null, null, null, null, 16352), new z3(2, context));
        Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.ATOMIC_MOVE);
        file2.delete();
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(long j, a aVar, cg.c cVar, File file, String str, kg.f fVar) throws Throwable {
        r6 r6Var;
        z6 z6Var;
        File file2;
        File file3;
        a aVar2;
        if (cVar instanceof r6) {
            r6Var = (r6) cVar;
            int i4 = r6Var.f4751f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r6Var.f4751f = i4 - Integer.MIN_VALUE;
                z6Var = this;
            } else {
                z6Var = this;
                r6Var = new r6(z6Var, cVar);
            }
        } else {
            z6Var = this;
            r6Var = new r6(z6Var, cVar);
        }
        Object obj = r6Var.f4749d;
        bg.a aVar3 = bg.a.f2840a;
        int i10 = r6Var.f4751f;
        if (i10 == 0) {
            n5.y(obj);
            if (1 > j || j >= 67108865 || !s5.r.o(aVar)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            File parentFile = file.getParentFile();
            kotlin.jvm.internal.m.c(parentFile);
            if (!parentFile.mkdirs()) {
                File parentFile2 = file.getParentFile();
                kotlin.jvm.internal.m.c(parentFile2);
                if (!parentFile2.isDirectory()) {
                    throw new IllegalStateException("Check failed.");
                }
            }
            File file4 = new File(file.getParentFile(), file.getName() + ".mchost-part");
            if (file.exists() || file4.exists()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            try {
                t7 t7Var = t7.f4907a;
                bf.m3 m3Var = new bf.m3(z6Var, str, file4, j, fVar, null);
                file3 = file;
                r6Var.f4746a = file3;
                r6Var.f4747b = aVar;
                r6Var.f4748c = file4;
                r6Var.f4751f = 1;
                if (t7.f4907a.a(t7.f4908b, m3Var, r6Var) == aVar3) {
                    return aVar3;
                }
                aVar2 = aVar;
                file2 = file4;
            } catch (Throwable th2) {
                th = th2;
                file2 = file4;
                file2.delete();
                throw th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file2 = r6Var.f4748c;
            a aVar4 = r6Var.f4747b;
            File file5 = r6Var.f4746a;
            try {
                n5.y(obj);
                aVar2 = aVar4;
                file3 = file5;
            } catch (Throwable th3) {
                th = th3;
                file2.delete();
                throw th;
            }
        }
        d.G0(file2, new n6(u8.f4992b, "Loader library", "Pinned", file2.length(), aVar2, null, null, null, null, null, null, null, null, null, 16352), new z3(3, r6Var.getContext()));
        Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.ATOMIC_MOVE);
        file2.delete();
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb A[Catch: sc -> 0x0036, TRY_LEAVE, TryCatch #2 {sc -> 0x0036, blocks: (B:15:0x0031, B:41:0x00b6, B:43:0x00bb, B:48:0x00d5, B:37:0x00a0), top: B:58:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5 A[Catch: sc -> 0x0036, TRY_ENTER, TRY_LEAVE, TryCatch #2 {sc -> 0x0036, blocks: (B:15:0x0031, B:41:0x00b6, B:43:0x00bb, B:48:0x00d5, B:37:0x00a0), top: B:58:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0097, code lost:
    
        if (a(r13, r6, r7, r17, r9, r18) == r2) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cf, code lost:
    
        if (a(r4, r6, r7, r8, r9, r10) == r2) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(cf.jb r16, java.io.File r17, cf.kb r18, cg.c r19) throws cf.sc {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.z6.e(cf.jb, java.io.File, cf.kb, cg.c):java.lang.Object");
    }

    public final Object f(List list, String str, ag.c cVar) {
        sg.i iVar;
        if (str.equals("sha512")) {
            iVar = new sg.i("[0-9a-fA-F]{128}");
        } else {
            if (!str.equals("sha1")) {
                throw new IllegalArgumentException(str);
            }
            iVar = new sg.i("[0-9a-fA-F]{40}");
        }
        int size = list.size();
        if (1 <= size && size < 65) {
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (iVar.e((String) it.next())) {
                    }
                }
            }
            String string = new JSONObject().put("hashes", new JSONArray((Collection) list)).put("algorithm", str).toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            t7 t7Var = t7.f4907a;
            return t7.f4907a.a(t7.f4908b, new af.i1(this, string, null, 4), cVar);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object g(jb jbVar, sc error, cg.c cVar) {
        v6 v6Var;
        String str;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString2;
        jb file = jbVar;
        if (cVar instanceof v6) {
            v6Var = (v6) cVar;
            int i4 = v6Var.f5075d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                v6Var.f5075d = i4 - Integer.MIN_VALUE;
            } else {
                v6Var = new v6(this, cVar);
            }
        } else {
            v6Var = new v6(this, cVar);
        }
        Object objF = v6Var.f5073b;
        Object obj = bg.a.f2840a;
        int i10 = v6Var.f5075d;
        try {
            if (i10 == 0) {
                n5.y(objF);
                kotlin.jvm.internal.m.f(error, "error");
                if (!wf.l.W(new String[]{"HTTP_ERROR", "SIZE_LIMIT", "SIZE_MISMATCH", "INCOMPLETE_DOWNLOAD", "ARTIFACT_CHECKSUM", "CHECKSUM_MISMATCH"}).contains(error.f4845a)) {
                    return null;
                }
                List listE = th.E(file.f4058c);
                v6Var.f5072a = file;
                v6Var.f5075d = 1;
                objF = f(listE, "sha512", v6Var);
                if (objF == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = v6Var.f5072a;
                n5.y(objF);
            }
            String metadata = (String) objF;
            kotlin.jvm.internal.m.f(file, "file");
            long j = file.f4057b;
            String str2 = file.f4059d;
            kotlin.jvm.internal.m.f(metadata, "metadata");
            String str3 = file.f4058c;
            if (!x8.b.g("[a-fA-F0-9]{128}", "compile(...)", str3, "input", str3) || !x8.b.g("[a-fA-F0-9]{40}", "compile(...)", str2, "input", str2) || j <= 0 || (str = (String) wf.m.m0(file.f4060e)) == null) {
                return null;
            }
            HttpUrl.f28952k.getClass();
            HttpUrl httpUrlE = HttpUrl.Companion.e(str);
            if (httpUrlE == null || !kotlin.jvm.internal.m.a(httpUrlE.f28954a, HttpRequest.DEFAULT_SCHEME) || !kotlin.jvm.internal.m.a(httpUrlE.f28957d, "cdn.modrinth.com") || httpUrlE.f28958e != 443 || httpUrlE.f28955b.length() > 0 || httpUrlE.f28956c.length() > 0 || httpUrlE.f28961h != null || httpUrlE.g() != null) {
                return null;
            }
            ArrayList arrayList = httpUrlE.f28959f;
            if (arrayList.size() != 5) {
                return null;
            }
            String str4 = "data";
            if (!kotlin.jvm.internal.m.a(arrayList.get(0), "data")) {
                return null;
            }
            String str5 = "versions";
            if (!kotlin.jvm.internal.m.a(arrayList.get(2), "versions")) {
                return null;
            }
            CharSequence input = (CharSequence) arrayList.get(1);
            Pattern patternCompile = Pattern.compile("[A-Za-z0-9]{8}");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            kotlin.jvm.internal.m.f(input, "input");
            if (!patternCompile.matcher(input).matches()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(metadata);
            String lowerCase = str3.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(lowerCase);
            if (jSONObjectOptJSONObject3 == null || !kotlin.jvm.internal.m.a(jSONObjectOptJSONObject3.optString("project_id"), arrayList.get(1))) {
                return null;
            }
            String strOptString3 = jSONObjectOptJSONObject3.optString("id");
            kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
            Pattern patternCompile2 = Pattern.compile("[A-Za-z0-9]{8}");
            kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
            if (patternCompile2.matcher(strOptString3).matches() && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("files")) != null) {
                pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                pg.f it = gVarL.iterator();
                while (it.f29952c) {
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(it.nextInt());
                    if (jSONObjectOptJSONObject4 != null) {
                        arrayList2.add(jSONObjectOptJSONObject4);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    int i12 = size;
                    Object obj2 = arrayList2.get(i11);
                    int i13 = i11 + 1;
                    String str6 = str5;
                    JSONObject jSONObject2 = (JSONObject) obj2;
                    String str7 = str4;
                    ArrayList arrayList4 = arrayList2;
                    if (jSONObject2.optLong("size", -1L) == j && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("hashes")) != null && (strOptString = jSONObjectOptJSONObject.optString("sha512")) != null && strOptString.equalsIgnoreCase(str3) && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("hashes")) != null && (strOptString2 = jSONObjectOptJSONObject2.optString("sha1")) != null && strOptString2.equalsIgnoreCase(str2)) {
                        arrayList3.add(obj2);
                    }
                    size = i12;
                    str5 = str6;
                    str4 = str7;
                    arrayList2 = arrayList4;
                    i11 = i13;
                }
                String str8 = str5;
                String str9 = str4;
                if (arrayList3.size() != 1) {
                    return null;
                }
                String strOptString4 = ((JSONObject) wf.m.E0(arrayList3)).optString("url");
                HttpUrl.Companion companion = HttpUrl.f28952k;
                kotlin.jvm.internal.m.c(strOptString4);
                companion.getClass();
                HttpUrl httpUrlE2 = HttpUrl.Companion.e(strOptString4);
                if (httpUrlE2 == null) {
                    return null;
                }
                ArrayList arrayList5 = httpUrlE2.f28959f;
                if (kotlin.jvm.internal.m.a(httpUrlE2.f28954a, HttpRequest.DEFAULT_SCHEME) && kotlin.jvm.internal.m.a(httpUrlE2.f28957d, "cdn.modrinth.com") && httpUrlE2.f28958e == 443 && httpUrlE2.f28955b.length() <= 0 && httpUrlE2.f28956c.length() <= 0 && httpUrlE2.f28961h == null && httpUrlE2.g() == null && arrayList5.size() == 5 && wf.m.I0(arrayList5, 4).equals(th.F(str9, arrayList.get(1), str8, jSONObjectOptJSONObject3.getString("id"))) && !httpUrlE2.equals(httpUrlE)) {
                    w8 w8Var = w8.f5168a;
                    return w8.a(strOptString4);
                }
                return null;
            }
            return null;
        } catch (sc | JSONException unused) {
            return null;
        }
    }

    public final Object h(String str, int i4, cg.c cVar) {
        t7 t7Var = t7.f4907a;
        return t7.f4907a.a(t7.f4908b, new w6(this, str, i4, null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, int i4, String str2, cg.c cVar) throws Throwable {
        x6 x6Var;
        if (cVar instanceof x6) {
            x6Var = (x6) cVar;
            int i10 = x6Var.f5249c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                x6Var.f5249c = i10 - Integer.MIN_VALUE;
            } else {
                x6Var = new x6(this, cVar);
            }
        } else {
            x6Var = new x6(this, cVar);
        }
        Object objP = x6Var.f5247a;
        bg.a aVar = bg.a.f2840a;
        int i11 = x6Var.f5249c;
        if (i11 == 0) {
            n5.y(objP);
            bh.e eVar = ug.p0.f33590a;
            bh.d dVar = bh.d.f2868b;
            bf.a2 a2Var = new bf.a2(str, str2, this, i4, (ag.c) null);
            x6Var.f5249c = 1;
            objP = ug.e0.P(dVar, a2Var, x6Var);
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objP);
        }
        kotlin.jvm.internal.m.e(objP, "withContext(...)");
        return objP;
    }
}
