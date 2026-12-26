package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oe0 implements r80, b80, n70, z90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qe0 f11296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xe0 f11297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11298c;

    public oe0(qe0 qe0Var, xe0 xe0Var, Context context) {
        this.f11296a = qe0Var;
        this.f11297b = xe0Var;
        this.f11298c = context;
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void a(h8.m mVar) {
        String str;
        ul ulVar = yl.f15002g8;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            xe0 xe0Var = this.f11297b;
            qe0 qe0Var = this.f11296a;
            if (mVar == null) {
                ConcurrentHashMap concurrentHashMap = qe0Var.f12031a;
                concurrentHashMap.put(HandleInvocationsFromAdViewer.KEY_ACTION, "sgs");
                concurrentHashMap.put("request_id", "-1");
                xe0Var.b(concurrentHashMap);
                return;
            }
            qv qvVar = mVar.f23179c;
            if (qvVar != null) {
                b(qvVar.I, pe0.f11630d);
            }
            try {
                JSONObject jSONObject = new JSONObject(mVar.f23178b);
                ConcurrentHashMap concurrentHashMap2 = qe0Var.f12031a;
                ConcurrentHashMap concurrentHashMap3 = qe0Var.f12031a;
                concurrentHashMap2.put(HandleInvocationsFromAdViewer.KEY_ACTION, "sgs");
                if (((Boolean) rVar.f34169c.a(yl.f15235ub)).booleanValue()) {
                    try {
                        str = jSONObject.getJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS).getBoolean("accept_3p_cookie") ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0";
                    } catch (JSONException e10) {
                        int i4 = z7.z.f37050b;
                        a8.m.d("Error retrieving JSONObject from the requestJson, ", e10);
                        str = "na";
                    }
                } else {
                    str = "na";
                }
                concurrentHashMap3.put("tpc", str);
                if (qvVar != null) {
                    qe0Var.a(qvVar.f12171a);
                }
                qe0Var.d();
                xe0Var.b(concurrentHashMap3);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.mb)).booleanValue()) {
                    d();
                }
            } catch (JSONException unused) {
                ConcurrentHashMap concurrentHashMap4 = qe0Var.f12031a;
                concurrentHashMap4.put(HandleInvocationsFromAdViewer.KEY_ACTION, "sgf");
                concurrentHashMap4.put("sgf_reason", "request_invalid");
                xe0Var.b(concurrentHashMap4);
            }
        }
    }

    public final void b(Bundle bundle, v61 v61Var) {
        ul ulVar = yl.V2;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || bundle == null) {
            return;
        }
        u7.k.C.f33316k.getClass();
        bundle.putLong("public-api-callback", System.currentTimeMillis());
        qe0 qe0Var = this.f11296a;
        qe0Var.getClass();
        boolean zBooleanValue = ((Boolean) rVar.f34169c.a(yl.pf)).booleanValue();
        String str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        if (zBooleanValue) {
            qe0Var.b("brr", true != qe0Var.f12033c.f12502q ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        }
        if (bundle.containsKey("ls")) {
            if (true != bundle.getBoolean("ls")) {
                str = "0";
            }
            qe0Var.b("ls", str);
        }
        int size = v61Var.size();
        for (int i4 = 0; i4 < size; i4++) {
            pe0 pe0Var = (pe0) v61Var.get(i4);
            long j = bundle.getLong(hc.j(pe0Var.f11633b), -1L);
            long j10 = bundle.getLong(hc.j(pe0Var.f11634c), -1L);
            if (j > 0 && j10 > 0) {
                qe0Var.b(pe0Var.f11632a, String.valueOf(j10 - j));
            }
        }
        c(bundle.getBundle("client_sig_latency_key"));
        c(bundle.getBundle("gms_sig_latency_key"));
    }

    public final void c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            long j = bundle.getLong(str);
            if (j >= 0) {
                this.f11296a.b(str, String.valueOf(j));
            }
        }
    }

    public final void d() {
        List historicalProcessExitReasons;
        if (((Boolean) in.f9099d.o()).booleanValue() || u7.k.C.f33314h.f7779q.getAndSet(true) || !b9.b.i()) {
            return;
        }
        String str = (String) v7.r.f34166e.f34169c.a(yl.f15120nb);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Context context = this.f11298c;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null || (historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 1)) == null || historicalProcessExitReasons.isEmpty()) {
                return;
            }
            int reason = b2.u.e(historicalProcessExitReasons.get(0)).getReason();
            b1.p pVarL = b1.p.d(new u41(',')).l(x41.f14439c);
            b1.p pVar = new b1.p((i51) pVarL.f1848c, true, (t41) pVarL.f1847b);
            str.getClass();
            Iterator itD = ((i51) pVar.f1848c).d(pVar, str);
            while (true) {
                h51 h51Var = (h51) itD;
                if (!h51Var.hasNext()) {
                    return;
                }
                String str2 = (String) h51Var.next();
                try {
                    if (Integer.parseInt(str2) == reason) {
                        xe0 xe0Var = this.f11297b;
                        xe0Var.getClass();
                        HashMap map = new HashMap(xe0Var.f14548a);
                        map.put(HandleInvocationsFromAdViewer.KEY_ACTION, "aei");
                        map.put("aeir", String.valueOf(reason));
                        xe0Var.c(map);
                        return;
                    }
                } catch (NumberFormatException unused) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 53);
                    sb2.append("Invalid number format in appExitInfoReasonAllowlist: ");
                    sb2.append(str2);
                    z7.z.k(sb2.toString());
                }
            }
        } catch (NoClassDefFoundError e10) {
            e = e10;
            u7.k.C.f33314h.d("CsiAdLoadListener.maybeLogAppExitInfo", e);
        } catch (NoSuchMethodError e11) {
            e = e11;
            u7.k.C.f33314h.d("CsiAdLoadListener.maybeLogAppExitInfo", e);
        } catch (RuntimeException e12) {
            e = e12;
            u7.k.C.f33314h.d("CsiAdLoadListener.maybeLogAppExitInfo", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
        this.f11296a.a(qvVar.f12171a);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15087lb)).booleanValue()) {
            d();
        }
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
        qe0 qe0Var = this.f11296a;
        qe0Var.getClass();
        hx hxVar = nq0Var.f10971b;
        List list = (List) hxVar.f8821b;
        if (!list.isEmpty()) {
            int i4 = ((hq0) list.get(0)).f8731b;
            qe0Var.b("ad_format", hq0.a(i4));
            if (i4 == 6) {
                qe0Var.f12031a.put("as", true != qe0Var.f12032b.C ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            }
        }
        ul ulVar = yl.X2;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            qe0Var.b("mwl", Integer.toString(list.size()));
        }
        qe0Var.b("gqi", ((jq0) hxVar.f8822c).f9467b);
        if (((Boolean) rVar.f34169c.a(yl.f15069kb)).booleanValue()) {
            d();
        }
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        qe0 qe0Var = this.f11296a;
        qe0Var.f12031a.put(HandleInvocationsFromAdViewer.KEY_ACTION, "ftl");
        qe0Var.b("ftl", String.valueOf(z1Var.f34185a));
        qe0Var.b("ed", z1Var.f34187c);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15248v8)).booleanValue()) {
            qe0Var.b("emsg", z1Var.f34186b);
        }
        qe0Var.d();
        this.f11297b.b(qe0Var.f12031a);
    }

    @Override // com.google.android.gms.internal.ads.z90
    public final void n(String str) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15002g8)).booleanValue()) {
            qe0 qe0Var = this.f11296a;
            qe0Var.f12031a.put(HandleInvocationsFromAdViewer.KEY_ACTION, "sgf");
            qe0Var.b("sgf_reason", str);
            qe0Var.d();
            this.f11297b.b(qe0Var.f12031a);
        }
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        Bundle bundle;
        qe0 qe0Var = this.f11296a;
        qe0Var.f12031a.put(HandleInvocationsFromAdViewer.KEY_ACTION, "loaded");
        synchronized (qe0Var) {
            bundle = qe0Var.f12035e;
        }
        b(bundle, pe0.f11631e);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15287xe)).booleanValue()) {
            qe0Var.f12031a.put("mafe", true != z7.e0.l("MUTE_AUDIO") ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        }
        qe0Var.d();
        this.f11297b.b(qe0Var.f12031a);
    }
}
