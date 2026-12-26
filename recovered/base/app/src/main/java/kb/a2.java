package kb;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.JsonWriter;
import android.widget.EdgeEffect;
import cf.hj;
import cf.hk;
import cf.j5;
import cf.jb;
import cf.n5;
import cf.w4;
import cf.zb;
import com.google.android.gms.internal.ads.lq0;
import com.google.android.gms.internal.play_billing.z4;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f25542a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f25543b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f25544c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f25545d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f25546e = 2;

    public static JSONObject A(JSONObject jSONObject, String[] strArr) {
        for (int i4 = 0; i4 < strArr.length - 1; i4 = 1) {
            if (jSONObject == null) {
                return null;
            }
            jSONObject = jSONObject.optJSONObject(strArr[0]);
        }
        return jSONObject;
    }

    public static final long a(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i4 = c1.f.f2956d;
        return jFloatToRawIntBits;
    }

    public static long b(int i4, long j) {
        return cf.v.a(i4 == 1 ? m2.a.j(j) : m2.a.i(j), i4 == 1 ? m2.a.h(j) : m2.a.g(j), i4 == 1 ? m2.a.i(j) : m2.a.j(j), i4 == 1 ? m2.a.g(j) : m2.a.h(j));
    }

    public static long c(int i4, int i10, int i11, long j) {
        if ((i11 & 2) != 0) {
            i10 = m2.a.h(j);
        }
        return cf.v.a(i4, i10, (i11 & 4) != 0 ? m2.a.i(j) : 0, m2.a.g(j));
    }

    public static final e6.i d(Context context) {
        e6.f fVar = new e6.f(context);
        vf.k kVarZ = j5.z(new e6.d(fVar, 0));
        vf.k kVarZ2 = j5.z(new e6.d(fVar, 1));
        vf.k kVarZ3 = j5.z(e6.e.f20730a);
        wf.t tVar = wf.t.f35060a;
        return new e6.i(fVar.f20731a, fVar.f20732b, kVarZ, kVarZ2, kVarZ3, new e6.b(tVar, tVar, tVar, tVar, tVar), fVar.f20733c);
    }

    public static float e(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? h3.c.b(edgeEffect) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public static final h1.f f() {
        h1.f fVar = f25543b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Dns", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.0f, 13.0f);
        gVar.f(4.0f);
        gVar.e(-0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, 0.45f, -1.0f, 1.0f);
        gVar.o(6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        gVar.g(16.0f);
        gVar.e(0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, -0.45f, 1.0f, -1.0f);
        gVar.o(-6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        gVar.c();
        gVar.j(7.0f, 19.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, -0.9f, -2.0f, -2.0f);
        gVar.l(0.9f, -2.0f, 2.0f, -2.0f);
        gVar.l(2.0f, 0.9f, 2.0f, 2.0f);
        gVar.l(-0.9f, 2.0f, -2.0f, 2.0f);
        gVar.c();
        gVar.j(20.0f, 3.0f);
        gVar.f(4.0f);
        gVar.e(-0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f, 0.45f, -1.0f, 1.0f);
        gVar.o(6.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        gVar.g(16.0f);
        gVar.e(0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, -0.45f, 1.0f, -1.0f);
        gVar.n(4.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        gVar.c();
        gVar.j(7.0f, 9.0f);
        gVar.e(-1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -2.0f, -0.9f, -2.0f, -2.0f);
        gVar.l(0.9f, -2.0f, 2.0f, -2.0f);
        gVar.l(2.0f, 0.9f, 2.0f, 2.0f);
        gVar.l(-0.9f, 2.0f, -2.0f, 2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f25543b = fVarB;
        return fVarB;
    }

    public static final h1.f g() {
        h1.f fVar = f25545d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Remove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(19.0f, 13.0f));
        arrayList.add(new h1.m(5.0f));
        arrayList.add(new h1.a0(-2.0f));
        arrayList.add(new h1.u(14.0f));
        arrayList.add(new h1.a0(2.0f));
        h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar, arrayList, o0Var);
        f25545d = fVarF;
        return fVarF;
    }

    public static boolean h(byte b10) {
        return b10 > -65;
    }

    public static rg.k i(kg.e eVar) {
        rg.k kVar = new rg.k();
        kVar.f31618c = hj.d(kVar, kVar, eVar);
        return kVar;
    }

    public static float j(EdgeEffect edgeEffect, float f10, float f11) {
        if (Build.VERSION.SDK_INT >= 31) {
            return h3.c.c(edgeEffect, f10, f11);
        }
        h3.b.a(edgeEffect, f10, f11);
        return f10;
    }

    public static zb k(List files, LinkedHashMap artifacts) {
        Object objI;
        String str;
        String str2;
        kotlin.jvm.internal.m.f(files, "files");
        kotlin.jvm.internal.m.f(artifacts, "artifacts");
        try {
            int size = files.size();
            if (1 <= size && size < 257) {
                if (!files.isEmpty()) {
                    Iterator it = files.iterator();
                    while (it.hasNext()) {
                        long j = ((jb) it.next()).f4057b;
                        if (1 > j || j >= 134217729) {
                        }
                    }
                }
                Iterator it2 = files.iterator();
                long j10 = 0;
                long j11 = 0;
                while (it2.hasNext()) {
                    j11 += ((jb) it2.next()).f4057b;
                }
                if (1 <= j11 && j11 < 536870913) {
                    ArrayList arrayList = new ArrayList(wf.n.T(files, 10));
                    Iterator it3 = files.iterator();
                    while (it3.hasNext()) {
                        String str3 = ((jb) it3.next()).f4056a;
                        Locale ROOT = Locale.ROOT;
                        kotlin.jvm.internal.m.e(ROOT, "ROOT");
                        String lowerCase = str3.toLowerCase(ROOT);
                        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                        arrayList.add(lowerCase);
                    }
                    if (wf.m.f0(arrayList).size() != files.size()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    Set setKeySet = artifacts.keySet();
                    ArrayList arrayList2 = new ArrayList(wf.n.T(files, 10));
                    Iterator it4 = files.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(((jb) it4.next()).f4056a);
                    }
                    if (!kotlin.jvm.internal.m.a(setKeySet, wf.m.S0(arrayList2))) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it5 = files.iterator();
                    while (it5.hasNext()) {
                        jb jbVar = (jb) it5.next();
                        String str4 = jbVar.f4056a;
                        if (!sg.r.Y(str4, "mods/", false) || !sg.r.P(str4, ".jar", true)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        hk hkVar = (hk) wf.z.m0(str4, artifacts);
                        if (hkVar.f3940y && kotlin.jvm.internal.m.a(hkVar.f3937v, str4) && (str = hkVar.f3938w) != null && str.equalsIgnoreCase(jbVar.f4058c) && (str2 = hkVar.f3939x) != null && str2.equalsIgnoreCase(jbVar.f4059d)) {
                            long j12 = jbVar.f4057b;
                            long j13 = hkVar.f3917a;
                            if (j13 > j10 && (j12 == j13 || (j12 > j10 && j13 >= Math.max(1L, j12 - 65536) && j13 <= j12 + 65536))) {
                                w4 w4Var = hkVar.f3927l;
                                if (w4Var == null) {
                                    throw new IllegalStateException("Incomplete selected NeoForge descriptor");
                                }
                                linkedHashMap.put(str4, w4Var);
                                j10 = 0;
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    objI = new zb(linkedHashMap, f9.f.j(linkedHashMap));
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    return (zb) objI;
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }

    public static final u.n1 l(l0.o oVar) throws Throwable {
        oVar.W(-1464256199);
        int i4 = 0;
        Object[] objArr = new Object[0];
        u0.m mVar = u.n1.f33133i;
        oVar.W(-699453458);
        boolean zE = oVar.e(0);
        Object objM = oVar.M();
        if (zE || objM == l0.k.f26310a) {
            objM = new u.f0(i4, 3);
            oVar.i0(objM);
        }
        oVar.s(false);
        u.n1 n1Var = (u.n1) we.c.k(objArr, mVar, (kg.a) objM, oVar, 4);
        oVar.s(false);
        return n1Var;
    }

    public static int m(int i4) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i4) * (-862048943)), 15)) * 461845907);
    }

    public static final long n(int i4, long j) {
        return i4 == 1 ? cf.v.a(m2.a.j(j), m2.a.h(j), m2.a.i(j), m2.a.g(j)) : cf.v.a(m2.a.i(j), m2.a.g(j), m2.a.j(j), m2.a.h(j));
    }

    public static x0.o o(x0.o oVar, u.n1 n1Var) {
        return x0.a.b(oVar, new f0.i(n1Var, true));
    }

    public static List p(JSONArray jSONArray, ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (jSONArray != null) {
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                arrayList.add(jSONArray.getString(i4));
            }
        }
        return arrayList;
    }

    public static /* synthetic */ boolean q(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, z4 z4Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(z4Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(z4Var) != obj && atomicReferenceFieldUpdater.get(z4Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList r(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(jsonReader.nextString());
        }
        jsonReader.endArray();
        return arrayList;
    }

    public static JSONObject s(JsonReader jsonReader) {
        JSONObject jSONObject = new JSONObject();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (JsonToken.BEGIN_ARRAY.equals(jsonTokenPeek)) {
                jSONObject.put(strNextName, t(jsonReader));
            } else if (JsonToken.BEGIN_OBJECT.equals(jsonTokenPeek)) {
                jSONObject.put(strNextName, s(jsonReader));
            } else if (JsonToken.BOOLEAN.equals(jsonTokenPeek)) {
                jSONObject.put(strNextName, jsonReader.nextBoolean());
            } else if (JsonToken.NUMBER.equals(jsonTokenPeek)) {
                jSONObject.put(strNextName, jsonReader.nextDouble());
            } else {
                if (!JsonToken.STRING.equals(jsonTokenPeek)) {
                    throw new IllegalStateException("unexpected json token: ".concat(String.valueOf(jsonTokenPeek)));
                }
                jSONObject.put(strNextName, jsonReader.nextString());
            }
        }
        jsonReader.endObject();
        return jSONObject;
    }

    public static JSONArray t(JsonReader jsonReader) {
        JSONArray jSONArray = new JSONArray();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (JsonToken.BEGIN_ARRAY.equals(jsonTokenPeek)) {
                jSONArray.put(t(jsonReader));
            } else if (JsonToken.BEGIN_OBJECT.equals(jsonTokenPeek)) {
                jSONArray.put(s(jsonReader));
            } else if (JsonToken.BOOLEAN.equals(jsonTokenPeek)) {
                jSONArray.put(jsonReader.nextBoolean());
            } else if (JsonToken.NUMBER.equals(jsonTokenPeek)) {
                jSONArray.put(jsonReader.nextDouble());
            } else {
                if (!JsonToken.STRING.equals(jsonTokenPeek)) {
                    throw new IllegalStateException("unexpected json token: ".concat(String.valueOf(jsonTokenPeek)));
                }
                jSONArray.put(jsonReader.nextString());
            }
        }
        jsonReader.endArray();
        return jSONArray;
    }

    public static void u(JsonWriter jsonWriter, JSONObject jSONObject) throws IOException {
        try {
            jsonWriter.beginObject();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    jsonWriter.name(next).value((String) obj);
                } else if (obj instanceof Number) {
                    jsonWriter.name(next).value((Number) obj);
                } else if (obj instanceof Boolean) {
                    jsonWriter.name(next).value(((Boolean) obj).booleanValue());
                } else if (obj instanceof JSONObject) {
                    u(jsonWriter.name(next), (JSONObject) obj);
                } else {
                    if (!(obj instanceof JSONArray)) {
                        String strValueOf = String.valueOf(obj);
                        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 23);
                        sb2.append("unable to write field: ");
                        sb2.append(strValueOf);
                        throw new JSONException(sb2.toString());
                    }
                    v(jsonWriter.name(next), (JSONArray) obj);
                }
            }
            jsonWriter.endObject();
        } catch (JSONException e10) {
            throw new IOException(e10);
        }
    }

    public static void v(JsonWriter jsonWriter, JSONArray jSONArray) throws IOException {
        try {
            jsonWriter.beginArray();
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                Object obj = jSONArray.get(i4);
                if (obj instanceof String) {
                    jsonWriter.value((String) obj);
                } else if (obj instanceof Number) {
                    jsonWriter.value((Number) obj);
                } else if (obj instanceof Boolean) {
                    jsonWriter.value(((Boolean) obj).booleanValue());
                } else if (obj instanceof JSONObject) {
                    u(jsonWriter, (JSONObject) obj);
                } else {
                    if (!(obj instanceof JSONArray)) {
                        String strValueOf = String.valueOf(obj);
                        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 23);
                        sb2.append("unable to write field: ");
                        sb2.append(strValueOf);
                        throw new JSONException(sb2.toString());
                    }
                    v(jsonWriter, (JSONArray) obj);
                }
            }
            jsonWriter.endArray();
        } catch (JSONException e10) {
            throw new IOException(e10);
        }
    }

    public static JSONObject w(String str, JSONObject jSONObject) throws JSONException {
        try {
            return jSONObject.getJSONObject(str);
        } catch (JSONException unused) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(str, jSONObject2);
            return jSONObject2;
        }
    }

    public static Bundle x(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Bundle bundle = new Bundle();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null) {
                if (objOpt instanceof Boolean) {
                    bundle.putBoolean(next, ((Boolean) objOpt).booleanValue());
                } else if (objOpt instanceof Double) {
                    bundle.putDouble(next, ((Double) objOpt).doubleValue());
                } else if (objOpt instanceof Integer) {
                    bundle.putInt(next, ((Integer) objOpt).intValue());
                } else if (objOpt instanceof Long) {
                    bundle.putLong(next, ((Long) objOpt).longValue());
                } else if (objOpt instanceof String) {
                    bundle.putString(next, (String) objOpt);
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    if (jSONArray.length() != 0) {
                        int length = jSONArray.length();
                        int i4 = 0;
                        Object objOpt2 = null;
                        for (int i10 = 0; objOpt2 == null && i10 < length; i10++) {
                            objOpt2 = !jSONArray.isNull(i10) ? jSONArray.opt(i10) : null;
                        }
                        if (objOpt2 == null) {
                            String strValueOf = String.valueOf(next);
                            int i11 = z7.z.f37050b;
                            a8.m.f("Expected JSONArray with at least 1 non-null element for key:".concat(strValueOf));
                        } else if (objOpt2 instanceof JSONObject) {
                            Bundle[] bundleArr = new Bundle[length];
                            while (i4 < length) {
                                bundleArr[i4] = !jSONArray.isNull(i4) ? x(jSONArray.optJSONObject(i4)) : null;
                                i4++;
                            }
                            bundle.putParcelableArray(next, bundleArr);
                        } else if (objOpt2 instanceof Number) {
                            double[] dArr = new double[jSONArray.length()];
                            while (i4 < length) {
                                dArr[i4] = jSONArray.optDouble(i4);
                                i4++;
                            }
                            bundle.putDoubleArray(next, dArr);
                        } else if (objOpt2 instanceof CharSequence) {
                            String[] strArr = new String[length];
                            while (i4 < length) {
                                strArr[i4] = !jSONArray.isNull(i4) ? jSONArray.optString(i4) : null;
                                i4++;
                            }
                            bundle.putStringArray(next, strArr);
                        } else if (objOpt2 instanceof Boolean) {
                            boolean[] zArr = new boolean[length];
                            while (i4 < length) {
                                zArr[i4] = jSONArray.optBoolean(i4);
                                i4++;
                            }
                            bundle.putBooleanArray(next, zArr);
                        } else {
                            String strL = com.google.android.recaptcha.internal.a.l("JSONArray with unsupported type ", objOpt2.getClass().getCanonicalName(), " for key:", next);
                            int i12 = z7.z.f37050b;
                            a8.m.f(strL);
                        }
                    }
                } else if (objOpt instanceof JSONObject) {
                    bundle.putBundle(next, x((JSONObject) objOpt));
                } else {
                    String strValueOf2 = String.valueOf(next);
                    int i13 = z7.z.f37050b;
                    a8.m.f("Unsupported type for key:".concat(strValueOf2));
                }
            }
        }
        return bundle;
    }

    public static String y(lq0 lq0Var) {
        if (lq0Var == null) {
            return null;
        }
        StringWriter stringWriter = new StringWriter();
        try {
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            z(jsonWriter, lq0Var);
            jsonWriter.close();
            return stringWriter.toString();
        } catch (IOException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Error when writing JSON.", e10);
            return null;
        }
    }

    public static void z(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return;
        }
        if (obj instanceof Boolean) {
            jsonWriter.value(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof String) {
            jsonWriter.value((String) obj);
            return;
        }
        if (obj instanceof lq0) {
            u(jsonWriter, ((lq0) obj).f10304d);
            return;
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginArray();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                z(jsonWriter, it.next());
            }
            jsonWriter.endArray();
            return;
        }
        jsonWriter.beginObject();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            if (key instanceof String) {
                z(jsonWriter.name((String) key), entry.getValue());
            }
        }
        jsonWriter.endObject();
    }
}
