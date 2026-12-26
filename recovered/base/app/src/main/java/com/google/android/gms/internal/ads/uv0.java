package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class uv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13698a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13700c = System.nanoTime();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13701d = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public gw0 f13699b = new gw0(null);

    public uv0(String str) {
        this.f13698a = str;
    }

    public void b() {
        this.f13699b.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView c() {
        return (WebView) this.f13699b.get();
    }

    public void d(uu0 uu0Var, y7 y7Var) {
        e(uu0Var, y7Var, null);
    }

    public final void e(uu0 uu0Var, y7 y7Var, JSONObject jSONObject) {
        String str;
        String str2 = uu0Var.f13692g;
        JSONObject jSONObject2 = new JSONObject();
        aw0.b(jSONObject2, "environment", "app");
        aw0.b(jSONObject2, "adSessionType", (tu0) y7Var.C);
        JSONObject jSONObject3 = new JSONObject();
        String str3 = Build.MANUFACTURER;
        String str4 = Build.MODEL;
        aw0.b(jSONObject3, "deviceType", a4.a.j(new StringBuilder(String.valueOf(str3).length() + 2 + String.valueOf(str4).length()), str3, "; ", str4));
        aw0.b(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        aw0.b(jSONObject3, "os", "Android");
        aw0.b(jSONObject2, "deviceInfo", jSONObject3);
        int iO = yv0.o();
        if (iO == 1) {
            str = "ctv";
        } else if (iO == 2) {
            str = "mobile";
        } else {
            if (iO != 3) {
                throw null;
            }
            str = "other";
        }
        aw0.b(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        aw0.b(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        cm cmVar = (cm) y7Var.f14784a;
        aw0.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, cmVar.f6917a);
        aw0.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, cmVar.f6918b);
        aw0.b(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        aw0.b(jSONObject5, "libraryVersion", "1.6.9-google_20260729");
        aw0.b(jSONObject5, "appId", pv0.f11752b.f11753a.getApplicationContext().getPackageName());
        aw0.b(jSONObject2, "app", jSONObject5);
        String str5 = (String) y7Var.f14789f;
        if (str5 != null) {
            aw0.b(jSONObject2, "contentUrl", str5);
        }
        String str6 = (String) y7Var.f14788e;
        if (str6 != null) {
            aw0.b(jSONObject2, "customReferenceData", str6);
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = Collections.unmodifiableList((ArrayList) y7Var.f14786c).iterator();
        if (it.hasNext()) {
            throw s.f0.l(it);
        }
        bc1.f6539d.u(c(), "startSession", str2, jSONObject2, jSONObject6, jSONObject);
    }

    public final void f(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        aw0.b(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        bc1.f6539d.u(c(), "setLastActivity", jSONObject);
    }

    public void a() {
    }
}
