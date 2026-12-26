package b4;

import android.text.TextUtils;
import android.util.Log;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static s f1982b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1983a;

    public /* synthetic */ s(String str) {
        this.f1983a = str;
    }

    public static void a(ze.f fVar, pb.c cVar) {
        String str = cVar.f29902a;
        if (str != null) {
            fVar.o("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        fVar.o("X-CRASHLYTICS-API-CLIENT-TYPE", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID);
        fVar.o("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        fVar.o("Accept", "application/json");
        String str2 = cVar.f29903b;
        if (str2 != null) {
            fVar.o("X-CRASHLYTICS-DEVICE-MODEL", str2);
        }
        String str3 = cVar.f29904c;
        if (str3 != null) {
            fVar.o("X-CRASHLYTICS-OS-BUILD-VERSION", str3);
        }
        String str4 = cVar.f29905d;
        if (str4 != null) {
            fVar.o("X-CRASHLYTICS-OS-DISPLAY-VERSION", str4);
        }
        String str5 = cVar.f29906e.c().f23252a;
        if (str5 != null) {
            fVar.o("X-CRASHLYTICS-INSTALLATION-ID", str5);
        }
    }

    public static HashMap d(pb.c cVar) {
        HashMap map = new HashMap();
        map.put("build_version", cVar.f29909h);
        map.put("display_version", cVar.f29908g);
        map.put("source", Integer.toString(cVar.f29910i));
        String str = cVar.f29907f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // b4.q
    public boolean c(CharSequence charSequence, int i4, int i10, z zVar) {
        if (!TextUtils.equals(charSequence.subSequence(i4, i10), this.f1983a)) {
            return true;
        }
        zVar.f2012c = (zVar.f2012c & 3) | 4;
        return false;
    }

    public JSONObject e(ja.c cVar) {
        String str = this.f1983a;
        int i4 = cVar.f24908a;
        eb.d dVar = eb.d.f20844a;
        dVar.e("Settings response code was: " + i4);
        if (i4 != 200 && i4 != 201 && i4 != 202 && i4 != 203) {
            String str2 = "Settings request failed; (status: " + i4 + ") from " + str;
            if (dVar.a(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = cVar.f24909b;
        try {
            return new JSONObject(str3);
        } catch (Exception e10) {
            dVar.f("Failed to parse settings JSON from " + str, e10);
            dVar.f("Settings response " + str3, null);
            return null;
        }
    }

    @Override // b4.q
    public Object b() {
        return this;
    }
}
