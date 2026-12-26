package cf;

import android.content.Context;
import com.fatfrog.mchost.R;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.Authenticator;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h1 f5136d = new h1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f5137e = wf.l.W(new String[]{"edge.forgecdn.net", "mediafilez.forgecdn.net"});

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f5138f = hj.r("media.forgecdn.net");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f5139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5141c;

    public w1(OkHttpClient http) {
        kotlin.jvm.internal.m.f(http, "http");
        OkHttpClient.Builder builderC = http.c();
        builderC.f28986c.clear();
        builderC.f28987d.clear();
        Authenticator authenticator = Authenticator.f28856a;
        kotlin.jvm.internal.m.f(authenticator, "authenticator");
        builderC.f28990g = authenticator;
        CookieJar cookieJar = CookieJar.f28931a;
        kotlin.jvm.internal.m.f(cookieJar, "cookieJar");
        builderC.j = cookieJar;
        builderC.f28991h = false;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builderC.b(40L, timeUnit);
        builderC.d(30L, timeUnit);
        this.f5139a = new OkHttpClient(builderC);
        Long lValueOf = Long.valueOf(WebViewScreenCapture.CACHE_TTL_MS);
        this.f5140b = th.F(lValueOf, 5000L, 10000L, 20000L);
        this.f5141c = th.E(lValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(w1 w1Var, String str, Map map, cg.c cVar) {
        o1 o1Var;
        String str2;
        Object objI;
        if (cVar instanceof o1) {
            o1Var = (o1) cVar;
            int i4 = o1Var.f4481c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o1Var.f4481c = i4 - Integer.MIN_VALUE;
            } else {
                o1Var = new o1(w1Var, cVar);
            }
        } else {
            o1Var = new o1(w1Var, cVar);
        }
        Object objD = o1Var.f4479a;
        Object obj = bg.a.f2840a;
        int i10 = o1Var.f4481c;
        if (i10 == 0) {
            n5.y(objD);
            if (!sg.r.Y("https://api.mchostapp.com/curseforge", "https://", false)) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.cf_e_not_in_build);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str2 = (String) objI;
                    if (str2 == null) {
                        str2 = "CurseForge is not available in this version of the app.";
                    }
                } else {
                    str2 = "CurseForge is not available in this version of the app.";
                }
                throw new h3(str2, "NOT_CONFIGURED");
            }
            HttpUrl.f28952k.getClass();
            HttpUrl.Builder builderF = HttpUrl.Companion.c("https://api.mchostapp.com/curseforge" + str).f();
            for (Map.Entry entry : map.entrySet()) {
                builderF.a((String) entry.getKey(), (String) entry.getValue());
            }
            HttpUrl httpUrlB = builderF.b();
            Request.Builder builder = new Request.Builder();
            builder.f29021a = httpUrlB;
            builder.d("User-Agent", "McHost/1.2.110 (contact: mchostappsupport@gmail.com)");
            Request requestA = builder.a();
            o1Var.f4481c = 1;
            objD = w1Var.d(requestA, 8388608, o1Var);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objD);
        }
        return new JSONObject(new String((byte[]) objD, sg.a.f32172a));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(w1 w1Var, String str, String str2, List list, cg.c cVar) throws Throwable {
        r1 r1Var;
        String str3;
        Object objI;
        if (cVar instanceof r1) {
            r1Var = (r1) cVar;
            int i4 = r1Var.f4731c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r1Var.f4731c = i4 - Integer.MIN_VALUE;
            } else {
                r1Var = new r1(w1Var, cVar);
            }
        } else {
            r1Var = new r1(w1Var, cVar);
        }
        Object objD = r1Var.f4729a;
        Object obj = bg.a.f2840a;
        int i10 = r1Var.f4731c;
        if (i10 == 0) {
            n5.y(objD);
            if (!sg.r.Y("https://api.mchostapp.com/curseforge", "https://", false)) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.cf_e_not_in_build);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str3 = (String) objI;
                    if (str3 == null) {
                        str3 = "CurseForge is not available in this version of the app.";
                    }
                } else {
                    str3 = "CurseForge is not available in this version of the app.";
                }
                throw new h3(str3, "NOT_CONFIGURED");
            }
            if (list.isEmpty()) {
                return new JSONArray();
            }
            RequestBody.Companion companion = RequestBody.f29026a;
            String string = new JSONObject().put(str2, new JSONArray((Collection) wf.m.f0(list))).toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            MediaType.f28972c.getClass();
            MediaType mediaTypeA = MediaType.Companion.a("application/json");
            companion.getClass();
            RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2B = RequestBody.Companion.b(string, mediaTypeA);
            Request.Builder builder = new Request.Builder();
            HttpUrl.f28952k.getClass();
            builder.f29021a = HttpUrl.Companion.c("https://api.mchostapp.com/curseforge" + str);
            builder.f(requestBody$Companion$toRequestBody$2B);
            builder.d("User-Agent", "McHost/1.2.110 (contact: mchostappsupport@gmail.com)");
            Request requestA = builder.a();
            r1Var.f4731c = 1;
            objD = w1Var.d(requestA, 8388608, r1Var);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objD);
        }
        JSONArray jSONArray = new JSONObject(new String((byte[]) objD, sg.a.f32172a)).getJSONArray("data");
        kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:105:0x03cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code duplicated, block: B:96:0x034c  */
    /* JADX WARN: Code duplicated, block: B:98:0x036d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0375  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r2v23, types: [byte[], java.io.Serializable] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:108:0x03de
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static final java.io.Serializable c(cf.w1 r44, java.lang.String r45, long r46, java.lang.String r48, int r49, cg.c r50) {
        /*
            Method dump skipped, instruction units count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.w1.c(cf.w1, java.lang.String, long, java.lang.String, int, cg.c):java.io.Serializable");
    }

    public static /* synthetic */ Serializable g(w1 w1Var, long j, String str, cg.c cVar, int i4) {
        if ((i4 & 2) != 0) {
            str = null;
        }
        return w1Var.f(j, str, 50, cVar);
    }

    public static Object i(w1 w1Var, String str, LinkedHashMap linkedHashMap, cg.c cVar, int i4) {
        Object obj = linkedHashMap;
        if ((i4 & 2) != 0) {
            obj = wf.u.f35061a;
        }
        Object obj2 = obj;
        List list = w1Var.f5140b;
        w1Var.getClass();
        return t7.f4907a.a(list, new b5.q(w1Var, str, obj2, null, 5), cVar);
    }

    public static void j(long j) {
        if (1 > j || j >= 10000000000L) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public static /* synthetic */ Object n(w1 w1Var, int i4, String str, int i10, int i11, String str2, int i12, Integer num, Integer num2, cg.c cVar, int i13) {
        if ((i13 & 64) != 0) {
            num = null;
        }
        if ((i13 & 128) != 0) {
            num2 = null;
        }
        return w1Var.m(i4, str, i10, i11, str2, i12, num, num2, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v8, types: [byte[], java.io.Serializable] */
    public static final Serializable o(w1 w1Var, String str, long j, long j10, cg.c cVar) throws Throwable {
        v1 v1Var;
        if (cVar instanceof v1) {
            v1Var = (v1) cVar;
            int i4 = v1Var.f5053d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                v1Var.f5053d = i4 - Integer.MIN_VALUE;
            } else {
                v1Var = new v1(cVar);
            }
        } else {
            v1Var = new v1(cVar);
        }
        Object objD = v1Var.f5052c;
        bg.a aVar = bg.a.f2840a;
        int i10 = v1Var.f5053d;
        if (i10 == 0) {
            n5.y(objD);
            Request.Builder builder = new Request.Builder();
            builder.g(str);
            builder.d("Range", "bytes=" + j + '-' + j10);
            builder.d("User-Agent", "McHost/1.2.110 (contact: mchostappsupport@gmail.com)");
            Request requestA = builder.a();
            int i11 = (int) ((j10 - j) + 1);
            if (i11 < 1) {
                i11 = 1;
            }
            v1Var.f5050a = j;
            v1Var.f5051b = j10;
            v1Var.f5053d = 1;
            objD = w1Var.d(requestA, i11, v1Var);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = v1Var.f5051b;
            j = v1Var.f5050a;
            n5.y(objD);
        }
        ?? r14 = (byte[]) objD;
        if (r14.length == (j10 - j) + 1) {
            return r14;
        }
        throw new h3(s5.r.i(), "DAMAGED");
    }

    public static final int p(int i4, byte[] bArr) {
        return ((bArr[i4 + 1] & 255) << 8) | (bArr[i4] & 255);
    }

    public static final long q(int i4, byte[] bArr) {
        return (((long) p(i4 + 2, bArr)) << 16) | ((long) p(i4, bArr));
    }

    public static final long r(int i4, byte[] bArr) {
        return (q(i4 + 4, bArr) << 32) | q(i4, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Request request, int i4, cg.c cVar) throws Throwable {
        j1 j1Var;
        if (cVar instanceof j1) {
            j1Var = (j1) cVar;
            int i10 = j1Var.f4016c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                j1Var.f4016c = i10 - Integer.MIN_VALUE;
            } else {
                j1Var = new j1(this, cVar);
            }
        } else {
            j1Var = new j1(this, cVar);
        }
        Object objP = j1Var.f4014a;
        bg.a aVar = bg.a.f2840a;
        int i11 = j1Var.f4016c;
        if (i11 == 0) {
            n5.y(objP);
            bh.e eVar = ug.p0.f33590a;
            bh.d dVar = bh.d.f2868b;
            k1 k1Var = new k1(this, request, i4, null, 0);
            j1Var.f4016c = 1;
            objP = ug.e0.P(dVar, k1Var, j1Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, long j10, cg.c cVar) throws JSONException {
        l1 l1Var;
        h1 h1Var;
        if (cVar instanceof l1) {
            l1Var = (l1) cVar;
            int i4 = l1Var.f4193d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                l1Var.f4193d = i4 - Integer.MIN_VALUE;
            } else {
                l1Var = new l1(this, cVar);
            }
        } else {
            l1Var = new l1(this, cVar);
        }
        Object objI = l1Var.f4191b;
        bg.a aVar = bg.a.f2840a;
        int i10 = l1Var.f4193d;
        if (i10 == 0) {
            n5.y(objI);
            StringBuilder sb2 = new StringBuilder("/v1/mods/");
            j(j);
            sb2.append(j);
            sb2.append("/files/");
            j(j10);
            sb2.append(j10);
            String string = sb2.toString();
            h1 h1Var2 = f5136d;
            l1Var.f4190a = h1Var2;
            l1Var.f4193d = 1;
            objI = i(this, string, null, l1Var, 6);
            if (objI == aVar) {
                return aVar;
            }
            h1Var = h1Var2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h1Var = l1Var.f4190a;
            n5.y(objI);
        }
        JSONObject jSONObject = ((JSONObject) objI).getJSONObject("data");
        kotlin.jvm.internal.m.e(jSONObject, "getJSONObject(...)");
        h1Var.getClass();
        return h1.b(jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable f(long j, String str, int i4, cg.c cVar) throws JSONException {
        m1 m1Var;
        Object objI;
        if (cVar instanceof m1) {
            m1Var = (m1) cVar;
            int i10 = m1Var.f4295d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                m1Var.f4295d = i10 - Integer.MIN_VALUE;
            } else {
                m1Var = new m1(this, cVar);
            }
        } else {
            m1Var = new m1(this, cVar);
        }
        Object objI2 = m1Var.f4293b;
        bg.a aVar = bg.a.f2840a;
        int i11 = m1Var.f4295d;
        if (i11 == 0) {
            n5.y(objI2);
            LinkedHashMap linkedHashMapO0 = wf.z.o0(new vf.g("pageSize", String.valueOf(i4)));
            if (str != null) {
                if (!x8.b.f("[0-9]+(\\.[0-9]+){1,2}", "compile(...)", str)) {
                    str = null;
                }
                if (str != null) {
                    linkedHashMapO0.put("gameVersion", str);
                }
            }
            StringBuilder sb2 = new StringBuilder("/v1/mods/");
            j(j);
            sb2.append(j);
            sb2.append("/files");
            String string = sb2.toString();
            m1Var.f4292a = j;
            m1Var.f4295d = 1;
            objI2 = i(this, string, linkedHashMapO0, m1Var, 4);
            if (objI2 == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = m1Var.f4292a;
            n5.y(objI2);
        }
        JSONArray jSONArray = ((JSONObject) objI2).getJSONArray("data");
        int i12 = 0;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(it.nextInt());
                kotlin.jvm.internal.m.e(jSONObject, "getJSONObject(...)");
                objI = h1.b(jSONObject);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            h0 h0Var = (h0) objI;
            if (h0Var != null) {
                arrayList.add(h0Var);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            if (((h0) obj).f3832b == j) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable h(List list, cg.c cVar) throws Exception {
        n1 n1Var;
        Object objI;
        if (cVar instanceof n1) {
            n1Var = (n1) cVar;
            int i4 = n1Var.f4373c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n1Var.f4373c = i4 - Integer.MIN_VALUE;
            } else {
                n1Var = new n1(this, cVar);
            }
        } else {
            n1Var = new n1(this, cVar);
        }
        Object objA = n1Var.f4371a;
        bg.a aVar = bg.a.f2840a;
        int i10 = n1Var.f4373c;
        if (i10 == 0) {
            n5.y(objA);
            ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                j(jLongValue);
                arrayList.add(new Long(jLongValue));
            }
            List listI0 = wf.m.I0(arrayList, 200);
            n1Var.f4373c = 1;
            objA = t7.f4907a.a(this.f5140b, new af.l3(this, "/v1/mods/files", "fileIds", listI0, null, 4), n1Var);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objA);
        }
        JSONArray jSONArray = (JSONArray) objA;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList();
        pg.f it2 = gVarL.iterator();
        while (it2.f29952c) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(it2.nextInt());
                kotlin.jvm.internal.m.e(jSONObject, "getJSONObject(...)");
                objI = h1.b(jSONObject);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            h0 h0Var = (h0) objI;
            if (h0Var != null) {
                arrayList2.add(h0Var);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(long j, cg.c cVar) throws JSONException {
        p1 p1Var;
        h1 h1Var;
        if (cVar instanceof p1) {
            p1Var = (p1) cVar;
            int i4 = p1Var.f4551d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                p1Var.f4551d = i4 - Integer.MIN_VALUE;
            } else {
                p1Var = new p1(this, cVar);
            }
        } else {
            p1Var = new p1(this, cVar);
        }
        Object objI = p1Var.f4549b;
        bg.a aVar = bg.a.f2840a;
        int i10 = p1Var.f4551d;
        if (i10 == 0) {
            n5.y(objI);
            StringBuilder sb2 = new StringBuilder("/v1/mods/");
            j(j);
            sb2.append(j);
            String string = sb2.toString();
            h1 h1Var2 = f5136d;
            p1Var.f4548a = h1Var2;
            p1Var.f4551d = 1;
            objI = i(this, string, null, p1Var, 6);
            if (objI == aVar) {
                return aVar;
            }
            h1Var = h1Var2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h1Var = p1Var.f4548a;
            n5.y(objI);
        }
        JSONObject jSONObject = ((JSONObject) objI).getJSONObject("data");
        kotlin.jvm.internal.m.e(jSONObject, "getJSONObject(...)");
        h1Var.getClass();
        return h1.c(jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable l(List list, cg.c cVar) throws Exception {
        q1 q1Var;
        Object objI;
        if (cVar instanceof q1) {
            q1Var = (q1) cVar;
            int i4 = q1Var.f4652c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                q1Var.f4652c = i4 - Integer.MIN_VALUE;
            } else {
                q1Var = new q1(this, cVar);
            }
        } else {
            q1Var = new q1(this, cVar);
        }
        Object objA = q1Var.f4650a;
        bg.a aVar = bg.a.f2840a;
        int i10 = q1Var.f4652c;
        if (i10 == 0) {
            n5.y(objA);
            ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                j(jLongValue);
                arrayList.add(new Long(jLongValue));
            }
            List listI0 = wf.m.I0(arrayList, 200);
            q1Var.f4652c = 1;
            objA = t7.f4907a.a(this.f5140b, new af.l3(this, "/v1/mods", "modIds", listI0, null, 4), q1Var);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objA);
        }
        JSONArray jSONArray = (JSONArray) objA;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList2 = new ArrayList();
        pg.f it2 = gVarL.iterator();
        while (it2.f29952c) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(it2.nextInt());
                kotlin.jvm.internal.m.e(jSONObject, "getJSONObject(...)");
                objI = h1.c(jSONObject);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            k0 k0Var = (k0) objI;
            if (k0Var != null) {
                arrayList2.add(k0Var);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object m(int i4, String text, int i10, int i11, String str, int i12, Integer num, Integer num2, cg.c cVar) throws Exception {
        s1 s1Var;
        int i13;
        int iIntValue;
        Object objI;
        String str2 = str;
        if (cVar instanceof s1) {
            s1Var = (s1) cVar;
            int i14 = s1Var.f4800d;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                s1Var.f4800d = i14 - Integer.MIN_VALUE;
            } else {
                s1Var = new s1(this, cVar);
            }
        } else {
            s1Var = new s1(this, cVar);
        }
        Object objA = s1Var.f4798b;
        bg.a aVar = bg.a.f2840a;
        int i15 = s1Var.f4800d;
        ag.c cVar2 = null;
        if (i15 == 0) {
            n5.y(objA);
            kotlin.jvm.internal.m.f(text, "text");
            if (!wf.l.W(new Integer[]{4471, 5}).contains(Integer.valueOf(i4)) || i10 < 0 || i10 >= 9951 || 1 > i11 || i11 >= 51 || text.length() > 100) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!wf.l.W(new Integer[]{2, 3, 6, 11}).contains(Integer.valueOf(i12)) || ((num != null && (1 > (iIntValue = num.intValue()) || iIntValue >= 100000)) || !(num2 == null || wf.l.W(new Integer[]{1, 4, 5, 6}).contains(num2)))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            LinkedHashMap linkedHashMapO0 = wf.z.o0(new vf.g(AndroidGetAdPlayerContext.KEY_GAME_ID, "432"), new vf.g("classId", String.valueOf(i4)), new vf.g("sortField", String.valueOf(i12)), new vf.g("sortOrder", "desc"), new vf.g("index", String.valueOf(i10)), new vf.g("pageSize", String.valueOf(i11)));
            if (!sg.k.s0(text)) {
                linkedHashMapO0.put("searchFilter", sg.k.V0(text).toString());
            }
            if (str2 != null) {
                if (!x8.b.f("[0-9]+(\\.[0-9]+){1,2}", "compile(...)", str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    linkedHashMapO0.put("gameVersion", str2);
                }
            }
            if (num != null) {
                linkedHashMapO0.put("categoryId", String.valueOf(num.intValue()));
            }
            if (num2 != null) {
                linkedHashMapO0.put("modLoaderType", String.valueOf(num2.intValue()));
            }
            i13 = i4;
            s1Var.f4797a = i13;
            s1Var.f4800d = 1;
            objA = t7.f4907a.a(this.f5141c, new b5.q(this, "/v1/mods/search", linkedHashMapO0, cVar2, 5), s1Var);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i16 = s1Var.f4797a;
            n5.y(objA);
            i13 = i16;
        }
        JSONObject jSONObject = (JSONObject) objA;
        JSONArray jSONArray = jSONObject.getJSONArray("data");
        int i17 = 0;
        pg.g gVarL = l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(it.nextInt());
                kotlin.jvm.internal.m.e(jSONObject2, "getJSONObject(...)");
                objI = h1.c(jSONObject2);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            k0 k0Var = (k0) objI;
            if (k0Var != null) {
                arrayList.add(k0Var);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i17 < size) {
            Object obj = arrayList.get(i17);
            i17++;
            if (((k0) obj).f4095b == i13) {
                arrayList2.add(obj);
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pagination");
        return new i1(Math.min(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("totalCount") : arrayList2.size(), UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS), arrayList2);
    }
}
