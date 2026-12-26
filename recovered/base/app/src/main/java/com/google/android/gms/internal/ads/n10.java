package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ry0 f10736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k10 f10737b;

    public n10(k10 k10Var, ry0 ry0Var) {
        this.f10736a = ry0Var;
        this.f10737b = k10Var;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            z7.z.k("Click string is empty, not proceeding.");
            return "";
        }
        k10 k10Var = this.f10737b;
        qf qfVar = k10Var.f9613b;
        if (qfVar == null) {
            z7.z.k("Signal utils is empty, ignoring.");
            return "";
        }
        of ofVar = qfVar.f12042b;
        if (ofVar == null) {
            z7.z.k("Signals object is empty, ignoring.");
            return "";
        }
        if (k10Var.getContext() != null) {
            return ofVar.c(k10Var.getContext(), str, k10Var, k10Var.f9611a.f13408a);
        }
        z7.z.k("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignals() {
        k10 k10Var = this.f10737b;
        qf qfVar = k10Var.f9613b;
        if (qfVar == null) {
            z7.z.k("Signal utils is empty, ignoring.");
            return "";
        }
        of ofVar = qfVar.f12042b;
        if (ofVar == null) {
            z7.z.k("Signals object is empty, ignoring.");
            return "";
        }
        if (k10Var.getContext() != null) {
            return ofVar.i(k10Var.getContext(), k10Var, k10Var.f9611a.f13408a);
        }
        z7.z.k("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignalsJson() {
        k10 k10Var = this.f10737b;
        yl.a(k10Var.getContext());
        String viewSignals = getViewSignals();
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Mf)).booleanValue()) {
            return viewSignals;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ms", viewSignals);
            o10 o10Var = k10Var.J;
            u60 u60Var = o10Var != null ? o10Var.W : null;
            if (u60Var != null) {
                long j = u60Var.f13495a.get();
                if (j > 0) {
                    jSONObject.put("plcmtid", j);
                }
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            z7.z.l("Error constructing JSON.", e10);
            return "";
        }
    }

    @JavascriptInterface
    public void notify(String str) {
        if (!TextUtils.isEmpty(str)) {
            z7.d0.f36977l.post(new ka1(15, this, str));
        } else {
            int i4 = z7.z.f37050b;
            a8.m.f("URL is empty, ignoring message");
        }
    }
}
