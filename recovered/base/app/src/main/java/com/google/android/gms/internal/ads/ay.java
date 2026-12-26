package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ay {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONObject f6377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6378h;
    public boolean j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6371a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6372b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f6373c = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f6379i = new ArrayList();

    public ay(String str, long j) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject3;
        this.f6374d = "";
        this.f6378h = false;
        this.j = false;
        this.f6375e = str;
        this.f6376f = j;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f6377g = new JSONObject(str);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15303yd)).booleanValue() && a()) {
                return;
            }
            if (this.f6377g.optInt("status", -1) != 1) {
                this.f6378h = false;
                int i4 = z7.z.f37050b;
                a8.m.f("App settings could not be fetched successfully.");
                return;
            }
            this.f6378h = true;
            this.f6374d = this.f6377g.optString("app_id");
            JSONArray jSONArrayOptJSONArray2 = this.f6377g.optJSONArray("ad_unit_id_settings");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray2.length(); i10++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i10);
                    String strOptString = jSONObject.optString("format");
                    String strOptString2 = jSONObject.optString("ad_unit_id");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        if ("interstitial".equalsIgnoreCase(strOptString)) {
                            this.f6372b.add(strOptString2);
                        } else if (("rewarded".equalsIgnoreCase(strOptString) || "rewarded_interstitial".equals(strOptString)) && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("mediation_config")) != null) {
                            this.f6373c.put(strOptString2, new hs(jSONObjectOptJSONObject3));
                        }
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray3 = this.f6377g.optJSONArray("persistable_banner_ad_unit_ids");
            if (jSONArrayOptJSONArray3 != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray3.length(); i11++) {
                    this.f6371a.add(jSONArrayOptJSONArray3.optString(i11));
                }
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14933c8)).booleanValue() && (jSONObjectOptJSONObject2 = this.f6377g.optJSONObject("common_settings")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("loeid")) != null) {
                for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                    this.f6379i.add(jSONArrayOptJSONArray.get(i12).toString());
                }
            }
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15280x7)).booleanValue() || (jSONObjectOptJSONObject = this.f6377g.optJSONObject("common_settings")) == null) {
                return;
            }
            this.j = jSONObjectOptJSONObject.optBoolean("is_prefetching_enabled", false);
        } catch (JSONException e10) {
            int i13 = z7.z.f37050b;
            a8.m.g("Exception occurred while processing app setting json", e10);
            u7.k.C.f33314h.d("AppSettings.parseAppSettingsJson", e10);
        }
    }

    public final boolean a() {
        if (b()) {
            return false;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15182r5)).booleanValue()) {
            u7.k kVar = u7.k.C;
            se0 se0Var = kVar.f33314h.f7772i;
            if (se0Var != null) {
                bc0 bc0VarA = se0Var.a();
                bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "cld_reset");
                bc0VarA.v("cld_lut_ms", String.valueOf(this.f6376f));
                kVar.f33316k.getClass();
                bc0VarA.v("event_timestamp", String.valueOf(System.currentTimeMillis()));
                bc0VarA.v("cld_ttl_sec", String.valueOf(c()));
                bc0VarA.w();
            }
        }
        this.f6371a.clear();
        this.f6372b.clear();
        this.f6373c.clear();
        this.f6374d = "";
        this.f6375e = "";
        this.f6377g = null;
        this.f6378h = false;
        this.f6379i.clear();
        this.j = false;
        return true;
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.f6375e) || this.f6377g == null) {
            return true;
        }
        long jC = c();
        u7.k.C.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jC < 0) {
            return true;
        }
        long j = this.f6376f;
        return j <= jCurrentTimeMillis && TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis - j) <= jC;
    }

    public final long c() {
        ul ulVar = yl.Bd;
        v7.r rVar = v7.r.f34166e;
        long jLongValue = ((Long) rVar.f34169c.a(ulVar)).longValue();
        ul ulVar2 = yl.Ad;
        wl wlVar = rVar.f34169c;
        return (!((Boolean) wlVar.a(ulVar2)).booleanValue() || TextUtils.isEmpty(this.f6375e)) ? jLongValue : this.f6377g.optLong("cache_ttl_sec", ((Long) wlVar.a(ulVar)).longValue());
    }
}
