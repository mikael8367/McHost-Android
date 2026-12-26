package z7;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.ay;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.oi;
import com.google.android.gms.internal.ads.yl;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x9.f2;
import x9.h3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36946b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ListenableFuture f36948d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f36950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SharedPreferences.Editor f36951g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f36953i;
    public String j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f36945a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f36947c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public oi f36949e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f36952h = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f36954k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f36955l = "-1";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f36956m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ay f36957n = new ay("", 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f36958o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f36959p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f36960q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f36961r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Set f36962s = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public JSONObject f36963t = new JSONObject();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f36964u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f36965v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f36966w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f36967x = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f36968y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f36969z = "";
    public String A = "{}";
    public int B = -1;
    public int C = -1;
    public long D = 0;
    public boolean E = false;
    public int F = 0;
    public int G = 0;

    public final void a(String str) {
        i();
        synchronized (this.f36945a) {
            try {
                this.f36955l = str;
                if (this.f36951g != null) {
                    if (str.equals("-1")) {
                        this.f36951g.remove(AndroidTcfDataSource.TCF_TCSTRING_KEY);
                    } else {
                        this.f36951g.putString(AndroidTcfDataSource.TCF_TCSTRING_KEY, str);
                    }
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(int i4) {
        i();
        synchronized (this.f36945a) {
            try {
                this.f36956m = i4;
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    if (i4 == -1) {
                        editor.remove("gad_has_consent_for_cookies");
                    } else {
                        editor.putInt("gad_has_consent_for_cookies", i4);
                    }
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(int i4) {
        i();
        synchronized (this.f36945a) {
            try {
                if (this.C == i4) {
                    return;
                }
                this.C = i4;
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    editor.putInt("sd_app_measure_npa", i4);
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(long j) {
        i();
        synchronized (this.f36945a) {
            try {
                if (this.D == j) {
                    return;
                }
                this.D = j;
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    editor.putLong("sd_app_measure_npa_ts", j);
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(boolean z2) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ra)).booleanValue()) {
            i();
            synchronized (this.f36945a) {
                try {
                    if (this.f36968y == z2) {
                        return;
                    }
                    this.f36968y = z2;
                    SharedPreferences.Editor editor = this.f36951g;
                    if (editor != null) {
                        editor.putBoolean("linked_device", z2);
                        this.f36951g.apply();
                    }
                    j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void f(String str) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ra)).booleanValue()) {
            i();
            synchronized (this.f36945a) {
                try {
                    if (this.f36969z.equals(str)) {
                        return;
                    }
                    this.f36969z = str;
                    SharedPreferences.Editor editor = this.f36951g;
                    if (editor != null) {
                        editor.putString("linked_ad_unit", str);
                        this.f36951g.apply();
                    }
                    j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void g(String str) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14990fb)).booleanValue()) {
            i();
            synchronized (this.f36945a) {
                try {
                    if (this.A.equals(str)) {
                        return;
                    }
                    this.A = str;
                    SharedPreferences.Editor editor = this.f36951g;
                    if (editor != null) {
                        editor.putString("inspector_ui_storage", str);
                        this.f36951g.apply();
                    }
                    j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void h() {
        i();
        synchronized (this.f36945a) {
            try {
                if (this.E) {
                    return;
                }
                this.E = true;
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    editor.putBoolean("is_install_referrer_reported", true);
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i() {
        ListenableFuture listenableFuture = this.f36948d;
        if (listenableFuture == null || listenableFuture.isDone()) {
            return;
        }
        try {
            this.f36948d.get(1L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            int i4 = z.f37050b;
            a8.m.g("Interrupted while waiting for preferences loaded.", e10);
        } catch (CancellationException e11) {
            e = e11;
            int i10 = z.f37050b;
            a8.m.d("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (ExecutionException e12) {
            e = e12;
            int i11 = z.f37050b;
            a8.m.d("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (TimeoutException e13) {
            e = e13;
            int i12 = z.f37050b;
            a8.m.d("Fail to initialize AdSharedPreferenceManager.", e);
        }
    }

    public final void j() {
        ky.f9963a.execute(new h3(this, 7));
    }

    public final void k(Context context) {
        synchronized (this.f36945a) {
            try {
                if (this.f36950f != null) {
                    return;
                }
                this.f36948d = ky.f9963a.k(new f2(9, this, context, false));
                this.f36946b = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean l() {
        boolean z2;
        i();
        synchronized (this.f36945a) {
            z2 = this.f36964u;
        }
        return z2;
    }

    public final boolean m() {
        boolean z2;
        i();
        synchronized (this.f36945a) {
            z2 = this.f36965v;
        }
        return z2;
    }

    public final ay n() {
        ay ayVar;
        i();
        synchronized (this.f36945a) {
            try {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15319zd)).booleanValue() && this.f36957n.a()) {
                    ArrayList arrayList = this.f36947c;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ((Runnable) obj).run();
                    }
                }
                ayVar = this.f36957n;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ayVar;
    }

    public final void o(long j) {
        i();
        synchronized (this.f36945a) {
            try {
                if (this.f36959p == j) {
                    return;
                }
                this.f36959p = j;
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    editor.putLong("first_ad_req_time_ms", j);
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void p(String str, String str2, boolean z2) {
        i();
        synchronized (this.f36945a) {
            try {
                JSONArray jSONArrayOptJSONArray = this.f36963t.optJSONArray(str);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    if (str2.equals(jSONObjectOptJSONObject.optString("template_id"))) {
                        if (!z2 || !jSONObjectOptJSONObject.optBoolean("uses_media_view", false)) {
                            length = i4;
                            break;
                        }
                        return;
                    }
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("template_id", str2);
                    jSONObject.put("uses_media_view", z2);
                    u7.k.C.f33316k.getClass();
                    jSONObject.put("timestamp_ms", System.currentTimeMillis());
                    jSONArrayOptJSONArray.put(length, jSONObject);
                    this.f36963t.put(str, jSONArrayOptJSONArray);
                } catch (JSONException e10) {
                    int i10 = z.f37050b;
                    a8.m.g("Could not update native advanced settings", e10);
                }
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    editor.putString("native_advanced_settings", this.f36963t.toString());
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String q() {
        String str;
        i();
        synchronized (this.f36945a) {
            str = this.f36966w;
        }
        return str;
    }

    public final void r(String str) {
        i();
        synchronized (this.f36945a) {
            try {
                if (TextUtils.equals(this.f36966w, str)) {
                    return;
                }
                this.f36966w = str;
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    editor.putString("display_cutout", str);
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void s(boolean z2) {
        i();
        synchronized (this.f36945a) {
            try {
                if (z2 == this.f36954k) {
                    return;
                }
                this.f36954k = z2;
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    editor.putBoolean("gad_idless", z2);
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean t() {
        boolean z2;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15127o1)).booleanValue()) {
            return false;
        }
        i();
        synchronized (this.f36945a) {
            z2 = this.f36954k;
        }
        return z2;
    }

    public final void u(boolean z2) {
        i();
        synchronized (this.f36945a) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() + ((Long) v7.r.f34166e.f34169c.a(yl.f15053jc)).longValue();
                SharedPreferences.Editor editor = this.f36951g;
                if (editor != null) {
                    editor.putBoolean("is_topics_ad_personalization_allowed", z2);
                    this.f36951g.putLong("topics_consent_expiry_time_ms", jCurrentTimeMillis);
                    this.f36951g.apply();
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
