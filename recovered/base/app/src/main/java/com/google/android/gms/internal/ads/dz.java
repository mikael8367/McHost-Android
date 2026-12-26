package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7473i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f7474k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f7475l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f7476m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f7477n;

    public dz(String str) {
        long jLongValue;
        long jLongValue2;
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        this.f7465a = a(jSONObject, "aggressive_media_codec_release", yl.C0);
        this.f7466b = b(jSONObject, "byte_buffer_precache_limit", yl.f15108n);
        this.f7467c = b(jSONObject, "exo_cache_buffer_size", yl.A);
        this.f7468d = b(jSONObject, "exo_connect_timeout_millis", yl.j);
        ul ulVar = yl.f15026i;
        if (jSONObject != null) {
            try {
                jSONObject.getString("exo_player_version");
            } catch (JSONException unused2) {
            }
        }
        this.f7469e = b(jSONObject, "exo_read_timeout_millis", yl.f15057k);
        this.f7470f = b(jSONObject, "load_check_interval_bytes", yl.f15075l);
        this.f7471g = b(jSONObject, "player_precache_limit", yl.f15093m);
        this.f7472h = b(jSONObject, "socket_receive_buffer_size", yl.f15125o);
        this.f7473i = a(jSONObject, "use_cache_data_source", yl.f15295y5);
        b(jSONObject, "min_retry_count", yl.f15142p);
        this.j = a(jSONObject, "treat_load_exception_as_non_fatal", yl.f15176r);
        this.f7474k = a(jSONObject, "enable_multiple_video_playback", yl.K2);
        this.f7475l = a(jSONObject, "use_range_http_data_source", yl.M2);
        ul ulVar2 = yl.N2;
        if (jSONObject != null) {
            try {
                jLongValue = jSONObject.getLong("range_http_data_source_high_water_mark");
            } catch (JSONException unused3) {
                jLongValue = ((Long) v7.r.f34166e.f34169c.a(ulVar2)).longValue();
            }
        } else {
            jLongValue = ((Long) v7.r.f34166e.f34169c.a(ulVar2)).longValue();
        }
        this.f7476m = jLongValue;
        ul ulVar3 = yl.O2;
        if (jSONObject != null) {
            try {
                jLongValue2 = jSONObject.getLong("range_http_data_source_low_water_mark");
            } catch (JSONException unused4) {
                jLongValue2 = ((Long) v7.r.f34166e.f34169c.a(ulVar3)).longValue();
            }
        } else {
            jLongValue2 = ((Long) v7.r.f34166e.f34169c.a(ulVar3)).longValue();
        }
        this.f7477n = jLongValue2;
    }

    public static final boolean a(JSONObject jSONObject, String str, ul ulVar) {
        boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(ulVar)).booleanValue();
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(str);
            } catch (JSONException unused) {
            }
        }
        return zBooleanValue;
    }

    public static final int b(JSONObject jSONObject, String str, ul ulVar) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) v7.r.f34166e.f34169c.a(ulVar)).intValue();
    }
}
