package cf;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final df f3539a = new df();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f3540b = new sg.i("[0-9]+(?:\\.[0-9]+){1,2}");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f3541c = new sg.i("/v2/purpur/([0-9]+(?:\\.[0-9]+){1,2})/([0-9]{1,7})/download");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile LinkedHashMap f3542d;

    public static xc a(String minecraft, Map map) throws ad {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        cf cfVar = (cf) map.get(minecraft);
        if (cfVar == null) {
            throw new ad(zc.PURPUR_NOT_PINNED, null);
        }
        String str = cfVar.f3420a;
        int i4 = cfVar.f3421b;
        String str2 = d("https://api.purpurmc.org/v2/purpur/" + str + '/' + i4 + "/download").f28962i;
        int i10 = cfVar.f3421b;
        String str3 = "purpur-" + str + '-' + i4 + ".jar";
        String str4 = cfVar.f3422c;
        Long lValueOf = Long.valueOf(cfVar.f3424e);
        yc ycVar = yc.f5358a;
        return new xc(str, i10, str2, str3, str4, lValueOf, yc.c(str), "purpur", cfVar.f3423d);
    }

    public static LinkedHashMap c(String str) throws ad {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt("schema") != 1 || !kotlin.jvm.internal.m.a(jSONObject.getString("project"), "purpur")) {
                throw new IllegalStateException("Wrong pin list");
            }
            JSONArray jSONArray = jSONObject.getJSONArray("builds");
            int length = jSONArray.length();
            if (1 > length || length >= 201) {
                throw new IllegalStateException("Unexpected pin count");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int length2 = jSONArray.length();
            for (int i4 = 0; i4 < length2; i4++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                String string = jSONObject2.getString("minecraft");
                kotlin.jvm.internal.m.e(string, "getString(...)");
                int i10 = jSONObject2.getInt("build");
                String string2 = jSONObject2.getString("sha256");
                kotlin.jvm.internal.m.e(string2, "getString(...)");
                String string3 = jSONObject2.getString("md5");
                kotlin.jvm.internal.m.e(string3, "getString(...)");
                long j = jSONObject2.getLong("size");
                cf cfVar = new cf(i10, j, string, string2, string3);
                if (!f3540b.e(string)) {
                    throw new IllegalStateException("Invalid version");
                }
                yc ycVar = yc.f5358a;
                yc.c(string);
                if (1 > i10 || i10 >= 10000000) {
                    throw new IllegalStateException("Invalid build");
                }
                Pattern patternCompile = Pattern.compile("[a-f0-9]{64}");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                if (!patternCompile.matcher(string2).matches()) {
                    throw new IllegalStateException("Invalid SHA-256");
                }
                Pattern patternCompile2 = Pattern.compile("[a-f0-9]{32}");
                kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                if (!patternCompile2.matcher(string3).matches()) {
                    throw new IllegalStateException("Invalid MD5");
                }
                if (1024 > j || j >= 536870913) {
                    throw new IllegalStateException("Invalid size");
                }
                if (linkedHashMap.put(string, cfVar) != null) {
                    throw new IllegalStateException("Duplicate version");
                }
            }
            return linkedHashMap;
        } catch (Exception e10) {
            throw new ad(zc.INVALID_API_RESPONSE, e10);
        }
    }

    public static HttpUrl d(String value) throws ad {
        kotlin.jvm.internal.m.f(value, "value");
        HttpUrl.f28952k.getClass();
        HttpUrl httpUrlE = HttpUrl.Companion.e(value);
        if (httpUrlE != null && httpUrlE.j && httpUrlE.f28958e == 443 && kotlin.jvm.internal.m.a(httpUrlE.f28957d, "api.purpurmc.org") && httpUrlE.f28955b.length() <= 0 && httpUrlE.f28956c.length() <= 0 && httpUrlE.f28961h == null && httpUrlE.g() == null && f3541c.e(httpUrlE.b())) {
            Pattern patternCompile = Pattern.compile("(?i)(%2e|%2f|%5c|%25|\\\\|/\\.{1,2}(?:/|$|[?#]))");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (!patternCompile.matcher(value).find()) {
                return httpUrlE;
            }
        }
        throw new ad(zc.INVALID_DOWNLOAD_URL, null);
    }

    public final Map b(Context context) {
        LinkedHashMap linkedHashMapC;
        int i4;
        kotlin.jvm.internal.m.f(context, "context");
        LinkedHashMap linkedHashMap = f3542d;
        if (linkedHashMap != null) {
            return linkedHashMap;
        }
        synchronized (this) {
            linkedHashMapC = f3542d;
            if (linkedHashMapC == null) {
                InputStream inputStreamOpen = context.getAssets().open("purpur-builds.json");
                try {
                    kotlin.jvm.internal.m.c(inputStreamOpen);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (byteArrayOutputStream.size() < 262145 && (i4 = inputStreamOpen.read(bArr, 0, Math.min(8192, 262145 - byteArrayOutputStream.size()))) >= 0) {
                        byteArrayOutputStream.write(bArr, 0, i4);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    kotlin.jvm.internal.m.e(byteArray, "toByteArray(...)");
                    if (byteArray.length > 262144) {
                        throw new ad(zc.INVALID_API_RESPONSE, null);
                    }
                    linkedHashMapC = c(new String(byteArray, sg.a.f32172a));
                    inputStreamOpen.close();
                    f3542d = linkedHashMapC;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStreamOpen, th2);
                        throw th3;
                    }
                }
            }
        }
        return linkedHashMapC;
    }
}
