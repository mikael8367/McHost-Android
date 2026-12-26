package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ch0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f6871p = Pattern.compile("\\?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q20 f6872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a8.a f6874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rq0 f6875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f6876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f6877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f6878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qs0 f6879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qe0 f6880i;
    public final wt0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q80 f6881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f6882l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f6883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f6884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bundle f6885o;

    public ch0(q20 q20Var, Context context, a8.a aVar, rq0 rq0Var, jy jyVar, String str, qs0 qs0Var, qe0 qe0Var, mr mrVar, ScheduledExecutorService scheduledExecutorService, wt0 wt0Var, q80 q80Var) {
        this.f6872a = q20Var;
        this.f6873b = context;
        this.f6874c = aVar;
        this.f6875d = rq0Var;
        this.f6876e = jyVar;
        this.f6878g = str;
        this.f6879h = qs0Var;
        this.f6880i = qe0Var;
        this.f6877f = scheduledExecutorService;
        this.j = wt0Var;
        this.f6881k = q80Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g91 a(String str, String str2) {
        ListenableFuture listenableFutureF;
        String str3;
        String str4 = "";
        if (TextUtils.isEmpty(str)) {
            return r41.z(new mk0(15, "Invalid ad string."));
        }
        Context context = this.f6873b;
        ms0 ms0VarC = ms0.c(context, 11);
        ms0VarC.zza();
        xr xrVarL = u7.k.C.f33323r.l(context, this.f6874c, this.f6872a.c());
        mr mrVar = bp1.f6648c;
        zr zrVarA = xrVarL.a("google.afma.response.normalize", mrVar, mrVar);
        boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15151p8)).booleanValue();
        int i4 = 6;
        int i10 = 0;
        Object[] objArr = 0;
        Executor executor = this.f6876e;
        qe0 qe0Var = this.f6880i;
        if (zBooleanValue) {
            try {
                str3 = str;
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    this.f6883m = jSONObject.optString("fetch_url", "");
                    this.f6884n = kb.a2.p(new JSONObject(jSONObject.optString("settings", "")).getJSONArray("nofill_urls"), null);
                } catch (JSONException unused) {
                    int i11 = z7.z.f37050b;
                    a8.m.f("Invalid ad response.");
                }
            } catch (JSONException unused2) {
                str3 = str;
            }
            String string = this.f6883m;
            List list = this.f6884n;
            if (TextUtils.isEmpty(string)) {
                listenableFutureF = r41.f(str3);
                qe0Var.b("sst", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            } else {
                qe0Var.b("sst", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                ul ulVar = yl.f15184r8;
                v7.r rVar = v7.r.f34166e;
                wl wlVar = rVar.f34169c;
                wl wlVar2 = rVar.f34169c;
                String str5 = (String) wlVar.a(ulVar);
                if (((Boolean) wlVar2.a(yl.f15167q8)).booleanValue()) {
                    Pattern pattern = f6871p;
                    z41 z41Var = new z41(pattern);
                    Matcher matcher = pattern.matcher("");
                    matcher.getClass();
                    iz.L(!matcher.matches(), "The pattern may not match the empty string: %s", z41Var);
                    List listO = new b1.p(new fl0(z41Var, 12)).o(string);
                    if (listO.size() < 2) {
                        listenableFutureF = r41.z(new mk0(1, "Invalid fetch URL."));
                    } else {
                        str4 = (String) listO.get(1);
                        z7.d0 d0Var = u7.k.C.f33309c;
                        string = Uri.parse(string).buildUpon().query(null).build().toString();
                        listenableFutureF = r41.Q((ga1) r41.R(ga1.s(ky.f9963a.I(new a6.u(8, this, new xh0(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5), objArr == true ? 1 : 0))), ((Integer) wlVar2.a(yl.f15200s8)).intValue(), TimeUnit.MILLISECONDS, this.f6877f), Exception.class, new bs(i4, this, list), executor);
                    }
                } else {
                    listenableFutureF = r41.Q((ga1) r41.R(ga1.s(ky.f9963a.I(new a6.u(8, this, new xh0(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5), objArr == true ? 1 : 0))), ((Integer) wlVar2.a(yl.f15200s8)).intValue(), TimeUnit.MILLISECONDS, this.f6877f), Exception.class, new bs(i4, this, list), executor);
                }
            }
        } else {
            listenableFutureF = r41.f(str);
            qe0Var.b("sst", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        }
        q91 q91VarT = r41.T(r41.T(r41.T(listenableFutureF, new mq(str2, 7), executor), new bs(5, this, zrVarA), executor), new mq(this, i4), executor);
        yv0.N(q91VarT, this.f6879h, ms0VarC, false);
        q91VarT.a(new ka1(i10, q91VarT, new dl0(this, 25)), ky.f9970h);
        return q91VarT;
    }

    public final void b(int i4) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15232u8)).booleanValue()) {
            hc.u(u7.k.C.f33316k, this.f6880i, hc.j(i4));
        }
    }

    public final String c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.f6878g));
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            String strConcat = "Failed to update the ad types for rendering. ".concat(e10.toString());
            int i4 = z7.z.f37050b;
            a8.m.f(strConcat);
            return str;
        }
    }
}
