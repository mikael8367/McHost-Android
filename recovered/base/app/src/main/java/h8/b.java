package h8;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Base64;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.b71;
import com.google.android.gms.internal.ads.c71;
import com.google.android.gms.internal.ads.hn;
import com.google.android.gms.internal.ads.yl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ApplicationInfo f23139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f23140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.a f23141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONObject f23142e = new JSONObject();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f23143f = new AtomicBoolean(false);

    public b(Context context, ArrayList arrayList, a8.a aVar) {
        this.f23138a = context;
        this.f23139b = context.getApplicationInfo();
        this.f23140c = arrayList;
        this.f23141d = aVar;
    }

    public final void a(WebView webView) {
        if (this.f23143f.getAndSet(true)) {
            return;
        }
        PackageInfo packageInfoC = null;
        ApplicationInfo applicationInfo = this.f23139b;
        if (applicationInfo != null) {
            try {
                packageInfoC = d9.b.a(this.f23138a).c(0, applicationInfo.packageName);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        JSONObject jSONObject = this.f23142e;
        if (packageInfoC != null) {
            try {
                jSONObject.put("vc", packageInfoC.versionCode);
                jSONObject.put("vnm", packageInfoC.versionName);
            } catch (JSONException e10) {
                u7.k.C.f33314h.d("PawAppSignalGenerator.initialize", e10);
            }
        }
        if (applicationInfo != null) {
            jSONObject.put("pn", applicationInfo.packageName);
        }
        ArrayList arrayList = this.f23140c;
        ArrayList arrayList2 = new ArrayList();
        for (String str : ((String) v7.r.f34166e.f34169c.a(yl.Bb)).split(",", -1)) {
            if (arrayList.contains(str)) {
                arrayList2.add(str);
            }
        }
        jSONObject.put("eid", arrayList2);
        jSONObject.put("js", this.f23141d.f274a);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj != null) {
                jSONObject.put(next, Base64.encodeToString(obj.toString().getBytes(), 2));
            }
        }
        if (((Boolean) hn.f8700b.o()).booleanValue() && e0.l("DOCUMENT_START_SCRIPT") && webView != null) {
            String str2 = String.format(Locale.getDefault(), (String) v7.r.f34166e.f34169c.a(yl.Ab), b());
            int i4 = b71.f6498c;
            c71 c71Var = new c71("*");
            int i10 = p5.d.f29634a;
            if (!q5.n.f30347g.b()) {
                throw q5.n.a();
            }
        }
    }

    public final JSONObject b() {
        if (!this.f23143f.get()) {
            a(null);
        }
        return this.f23142e;
    }
}
