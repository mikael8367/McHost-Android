package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f12531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JSONObject f12533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f12534i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f12535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f12536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f12537m;

    public rv(JSONObject jSONObject) {
        Long lValueOf;
        Long lValueOf2 = -1L;
        this.f12531f = jSONObject.optString("url");
        this.f12527b = jSONObject.optString("base_uri");
        this.f12528c = jSONObject.optString("post_parameters");
        this.f12529d = a(jSONObject.optString("drt_include"));
        this.f12537m = jSONObject.optString("content_type");
        this.f12536l = a(jSONObject.optString("use_compression"));
        this.f12530e = a(jSONObject.optString("cookies_include", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE));
        jSONObject.optString("request_id");
        jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
        String strOptString = jSONObject.optString("errors");
        this.f12526a = strOptString == null ? null : Arrays.asList(strOptString.split(","));
        this.f12532g = jSONObject.optInt("valid", 0) == 1 ? -2 : 1;
        jSONObject.optString("fetched_ad");
        jSONObject.optBoolean("render_test_ad_label");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preprocessor_flags");
        this.f12533h = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        jSONObject.optString("analytics_query_ad_event_id");
        jSONObject.optBoolean("is_analytics_logging_enabled");
        this.f12534i = jSONObject.optString("pool_key");
        String strOptString2 = jSONObject.optString("start_time");
        if (TextUtils.isEmpty(strOptString2)) {
            lValueOf = lValueOf2;
        } else {
            try {
                lValueOf = Long.valueOf(strOptString2);
            } catch (NumberFormatException unused) {
                lValueOf = lValueOf2;
            }
        }
        this.j = lValueOf.longValue();
        String strOptString3 = jSONObject.optString("end_time");
        if (!TextUtils.isEmpty(strOptString3)) {
            try {
                lValueOf2 = Long.valueOf(strOptString3);
            } catch (NumberFormatException unused2) {
            }
        }
        this.f12535k = lValueOf2.longValue();
    }

    public static boolean a(String str) {
        if (str != null) {
            return str.equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION) || str.equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        }
        return false;
    }
}
