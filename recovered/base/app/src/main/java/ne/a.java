package ne;

import android.app.UiModeManager;
import android.os.Build;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.gw0;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import je.d;
import je.j;
import le.e;
import le.f;
import org.json.JSONArray;
import org.json.JSONObject;
import s.f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28453a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public je.a f28455c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f28457e = System.nanoTime();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28456d = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public gw0 f28454b = new gw0(null);

    public a(String str) {
        this.f28453a = str;
    }

    public final void a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        oe.b.b(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        f.f26641a.a(e(), "setLastActivity", jSONObject);
    }

    public void b(j jVar, d dVar) {
        c(jVar, dVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005f  */
    public final void c(j jVar, d dVar, JSONObject jSONObject) {
        char c10;
        String str;
        String str2 = jVar.f25010h;
        JSONObject jSONObject2 = new JSONObject();
        oe.b.b(jSONObject2, "environment", "app");
        oe.b.b(jSONObject2, "adSessionType", dVar.f24981g);
        JSONObject jSONObject3 = new JSONObject();
        oe.b.b(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        oe.b.b(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        oe.b.b(jSONObject3, "os", "Android");
        oe.b.b(jSONObject2, "deviceInfo", jSONObject3);
        UiModeManager uiModeManager = f9.f.D;
        if (uiModeManager != null) {
            int currentModeType = uiModeManager.getCurrentModeType();
            c10 = 1;
            if (currentModeType == 1) {
                c10 = 2;
            } else if (currentModeType != 4) {
                c10 = 3;
            }
        } else {
            c10 = 3;
        }
        if (c10 == 1) {
            str = "ctv";
        } else if (c10 == 2) {
            str = "mobile";
        } else {
            if (c10 != 3) {
                throw null;
            }
            str = "other";
        }
        oe.b.b(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        oe.b.b(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        dVar.f24975a.getClass();
        oe.b.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, UnityAdsConstants.OpenMeasurement.OM_PARTNER_NAME);
        oe.b.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, "4.21.0");
        oe.b.b(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        oe.b.b(jSONObject5, "libraryVersion", "1.4.9-Unity3d");
        oe.b.b(jSONObject5, "appId", e.f26639b.f26640a.getApplicationContext().getPackageName());
        oe.b.b(jSONObject2, "app", jSONObject5);
        String str3 = dVar.f24980f;
        if (str3 != null) {
            oe.b.b(jSONObject2, "contentUrl", str3);
        }
        String str4 = dVar.f24979e;
        if (str4 != null) {
            oe.b.b(jSONObject2, "customReferenceData", str4);
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = Collections.unmodifiableList(dVar.f24977c).iterator();
        if (it.hasNext()) {
            throw f0.l(it);
        }
        f.f26641a.a(e(), "startSession", str2, jSONObject2, jSONObject6, jSONObject);
    }

    public void d() {
        this.f28454b.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView e() {
        return (WebView) this.f28454b.get();
    }

    public void f() {
    }
}
