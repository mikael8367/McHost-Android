package cf;

import android.content.Context;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.Scope;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t3 f4887a = new t3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vf.k f4888b = j5.z(new af.w0(6));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f4889c = new sg.i("^(.*)-([0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12})_.*$");

    public static boolean a(String str, String serverId) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        sg.g gVarD = f4889c.d(sg.k.C0(str, ".zip"));
        return sg.r.R(gVarD != null ? (String) ((sg.f) gVarD.a()).get(2) : null, serverId);
    }

    public static void b(String str, q3 remote, File file) {
        kotlin.jvm.internal.m.f(remote, "remote");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File parentFile2 = file.getParentFile();
        if ((parentFile2 != null ? parentFile2.getUsableSpace() : 0L) <= remote.f4662d + 67108864) {
            throw new IllegalStateException("Not enough free storage.");
        }
        OkHttpClient okHttpClient = (OkHttpClient) f4888b.getValue();
        Request.Builder builder = new Request.Builder();
        builder.g("https://www.googleapis.com/drive/v3/files/" + remote.f4659a + "?alt=media");
        builder.d("Authorization", "Bearer ".concat(str));
        Response responseA = okHttpClient.b(builder.a()).a();
        try {
            if (!responseA.I()) {
                throw new IllegalStateException(("Drive " + responseA.f29035d).toString());
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                ResponseBody responseBody = responseA.C;
                kotlin.jvm.internal.m.c(responseBody);
                s5.r.g(responseBody.k(), fileOutputStream, 8192);
                fileOutputStream.close();
                responseA.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(responseA, th4);
                throw th5;
            }
        }
    }

    public static boolean c(Context c10) {
        kotlin.jvm.internal.m.f(c10, "c");
        return c10.getSharedPreferences("drive_backup", 0).getBoolean("enabled", false);
    }

    public static List d(String str, String serverId) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9-]{1,64}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(serverId).matches()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ArrayList arrayListF = f(str, "appProperties has { key='mchostServer' and value='" + serverId + "' } and trashed=false");
        ArrayList arrayListF2 = f(str, "mimeType='application/zip' and trashed=false");
        HashSet hashSet = new HashSet();
        int size = arrayListF.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListF.get(i10);
            i10++;
            hashSet.add(((q3) obj).f4659a);
        }
        ArrayList arrayListA0 = wf.m.A0(arrayListF2, arrayListF);
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListA0.size();
        while (i4 < size2) {
            Object obj2 = arrayListA0.get(i4);
            i4++;
            if (hashSet2.add(((q3) obj2).f4659a)) {
                arrayList.add(obj2);
            }
        }
        return wf.m.H0(arrayList, new s3(new r3(hashSet, serverId), 0));
    }

    public static ArrayList e(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("files");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        int i4 = 0;
        pg.g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.nextInt());
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(jSONObjectOptJSONObject);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String strOptString = ((JSONObject) obj).optString("id");
            kotlin.jvm.internal.m.e(strOptString, "optString(...)");
            Pattern patternCompile = Pattern.compile("[A-Za-z0-9_-]{10,100}");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (patternCompile.matcher(strOptString).matches()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(wf.n.T(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            JSONObject jSONObject2 = (JSONObject) obj2;
            String strOptString2 = jSONObject2.optString("id");
            kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
            String strOptString3 = jSONObject2.optString(MediationMetaData.KEY_NAME);
            kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
            String strOptString4 = jSONObject2.optString("createdTime");
            kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
            String strOptString5 = jSONObject2.optString("size");
            kotlin.jvm.internal.m.e(strOptString5, "optString(...)");
            Long lC0 = sg.r.c0(strOptString5);
            arrayList3.add(new q3(lC0 != null ? lC0.longValue() : 0L, strOptString2, strOptString3, strOptString4));
        }
        return arrayList3;
    }

    public static ArrayList f(String str, String str2) {
        OkHttpClient okHttpClient = (OkHttpClient) f4888b.getValue();
        Request.Builder builder = new Request.Builder();
        builder.g("https://www.googleapis.com/drive/v3/files?spaces=drive&orderBy=createdTime%20desc&pageSize=100&fields=files(id,name,createdTime,size)&q=" + URLEncoder.encode(str2, "UTF-8"));
        builder.d("Authorization", "Bearer ".concat(str));
        Response responseA = okHttpClient.b(builder.a()).a();
        try {
            if (!responseA.I()) {
                throw new IllegalStateException(("Drive " + responseA.f29035d).toString());
            }
            ResponseBody responseBody = responseA.C;
            kotlin.jvm.internal.m.c(responseBody);
            ArrayList arrayListE = e(new JSONObject(responseBody.m0()));
            responseA.close();
            return arrayListE;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(responseA, th2);
                throw th3;
            }
        }
    }

    public static AuthorizationRequest g() {
        List listE = th.E(new Scope(1, "https://www.googleapis.com/auth/drive.file"));
        w8.z.a("requestedScopes cannot be null or empty", !listE.isEmpty());
        return new AuthorizationRequest(listE, null, false, false, null, null, null, false, null);
    }

    public static void h(Context c10, boolean z2) {
        kotlin.jvm.internal.m.f(c10, "c");
        c10.getSharedPreferences("drive_backup", 0).edit().putBoolean("enabled", z2).apply();
    }

    public static String i(String str) {
        if (str == null) {
            str = "";
        }
        Pattern patternCompile = Pattern.compile("[^\\p{L}\\p{M}\\p{N} _-]");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        String strT0 = sg.k.T0(40, sg.k.V0(strReplaceAll).toString());
        if (strT0.length() > 0 && Character.isHighSurrogate(sg.k.t0(strT0))) {
            strT0 = sg.k.h0(1, strT0);
        }
        String string = sg.k.V0(strT0).toString();
        return sg.k.s0(string) ? "server" : string;
    }
}
