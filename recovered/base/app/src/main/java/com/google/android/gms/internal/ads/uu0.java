package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y7 f13686a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public gw0 f13688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public uv0 f13689d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f13692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ju0 f13693h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ov0 f13687b = new ov0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13690e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13691f = false;

    public uu0(hx0 hx0Var, y7 y7Var, String str) {
        ju0 ju0Var = new ju0(1);
        ju0Var.f9494b = new gw0(null);
        this.f13693h = ju0Var;
        this.f13686a = y7Var;
        this.f13692g = str;
        this.f13688c = new gw0(null);
        tu0 tu0Var = (tu0) y7Var.C;
        if (tu0Var == tu0.HTML || tu0Var == tu0.JAVASCRIPT) {
            WebView webView = (WebView) y7Var.f14785b;
            vv0 vv0Var = new vv0(str);
            if (((ArrayList) dv0.a(pv0.f11752b.f11753a).b()).size() > 0) {
                webView.setWebViewClient(new hw0(webView.getWebViewClient()));
            }
            if (!webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            vv0Var.f13699b = new gw0(webView);
            this.f13689d = vv0Var;
        } else {
            this.f13689d = new xv0(str, Collections.unmodifiableMap((HashMap) y7Var.f14787d));
        }
        this.f13689d.a();
        kv0.f9925c.f9926a.add(this);
        uv0 uv0Var = this.f13689d;
        bc1 bc1Var = bc1.f6539d;
        WebView webViewC = uv0Var.c();
        String str2 = uv0Var.f13698a;
        JSONObject jSONObject = new JSONObject();
        aw0.b(jSONObject, "impressionOwner", (bv0) hx0Var.f8827b);
        aw0.b(jSONObject, "mediaEventsOwner", (bv0) hx0Var.f8828c);
        aw0.b(jSONObject, "creativeType", (xu0) hx0Var.f8829d);
        aw0.b(jSONObject, "impressionType", (zu0) hx0Var.f8830e);
        aw0.b(jSONObject, "isolateVerificationScripts", Boolean.valueOf(hx0Var.f8826a));
        bc1Var.u(webViewC, "init", jSONObject, str2);
    }

    public final void a() {
        bc1 bc1Var = bc1.f6539d;
        if (this.f13690e || this.f13689d == null) {
            return;
        }
        this.f13690e = true;
        ArrayList arrayList = kv0.f9925c.f9927b;
        int i4 = 0;
        boolean z2 = arrayList.size() > 0;
        arrayList.add(this);
        if (!z2) {
            rv0 rv0VarB = rv0.b();
            rv0VarB.getClass();
            jv0 jv0Var = jv0.f9498e;
            jv0Var.f10696d = rv0VarB;
            jv0Var.f10694b = true;
            boolean zM = jv0Var.m();
            jv0Var.f10695c = zM;
            jv0Var.o(zM);
            cw0.f7018g.getClass();
            cw0.b();
            hv0 hv0Var = rv0VarB.f12540b;
            hv0Var.getClass();
            hv0Var.f8806f.submit(new wr0(hv0Var, 2));
            hv0Var.f8802b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, hv0Var);
        }
        float f10 = rv0.b().f12539a;
        uv0 uv0Var = this.f13689d;
        bc1Var.u(uv0Var.c(), "setDeviceVolume", Float.valueOf(f10), uv0Var.f13698a);
        uv0 uv0Var2 = this.f13689d;
        Date date = (Date) iv0.f9182e.f9185c;
        uv0Var2.f(date != null ? (Date) date.clone() : null);
        uv0 uv0Var3 = this.f13689d;
        List listB = dv0.a(pv0.f11752b.f11753a).b();
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList2 = (ArrayList) listB;
            int size = arrayList2.size();
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                ((ev0) ((cv0) obj)).getClass();
                for (String str : Collections.singletonList("1.0")) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mechanism", "FireTVFOSDAT");
                    jSONObject.put("executionEnvironment", "NATIVE");
                    jSONObject.put("version", str);
                    jSONArray.put(jSONObject);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            aw0.b(jSONObject2, "supportedAttestationMechanisms", jSONArray);
            bc1Var.u(uv0Var3.c(), "setSupportedAttestations", jSONObject2);
        } catch (JSONException e10) {
            bp1.r("Error creating JSON object publishSupportedAttestationMechanisms", e10);
        }
        this.f13689d.d(this, this.f13686a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(View view) {
        if (this.f13691f || ((View) this.f13688c.get()) == view) {
            return;
        }
        ju0 ju0Var = this.f13693h;
        View view2 = (View) ((gw0) ju0Var.f9494b).get();
        if (view2 != null) {
            vu0 vu0Var = (vu0) ju0Var.f9496d;
            if (vu0Var != null) {
                view2.removeOnAttachStateChangeListener(vu0Var);
                ju0Var.f9496d = null;
            }
            if (((wu0) ju0Var.f9495c) != null) {
                if (view2.getViewTreeObserver().isAlive()) {
                    view2.getViewTreeObserver().removeOnWindowFocusChangeListener((wu0) ju0Var.f9495c);
                }
                ju0Var.f9495c = null;
            }
        }
        ((gw0) ju0Var.f9494b).clear();
        if (view != null) {
            ju0Var.f9494b = new gw0(view);
            vu0 vu0Var2 = new vu0(ju0Var);
            ju0Var.f9496d = vu0Var2;
            view.addOnAttachStateChangeListener(vu0Var2);
            if (view.isAttachedToWindow()) {
                ju0Var.s(view);
            }
        }
        this.f13688c = new gw0(view);
        uv0 uv0Var = this.f13689d;
        uv0Var.getClass();
        uv0Var.f13700c = System.nanoTime();
        uv0Var.f13701d = 1;
        Collection<uu0> collectionUnmodifiableCollection = Collections.unmodifiableCollection(kv0.f9925c.f9926a);
        if (collectionUnmodifiableCollection == null || collectionUnmodifiableCollection.isEmpty()) {
            return;
        }
        for (uu0 uu0Var : collectionUnmodifiableCollection) {
            if (uu0Var != this && ((View) uu0Var.f13688c.get()) == view) {
                uu0Var.f13688c.clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        if (this.f13691f) {
            return;
        }
        ju0 ju0Var = this.f13693h;
        View view = (View) ((gw0) ju0Var.f9494b).get();
        if (view != null) {
            vu0 vu0Var = (vu0) ju0Var.f9496d;
            if (vu0Var != null) {
                view.removeOnAttachStateChangeListener(vu0Var);
                ju0Var.f9496d = null;
            }
            if (((wu0) ju0Var.f9495c) != null) {
                if (view.getViewTreeObserver().isAlive()) {
                    view.getViewTreeObserver().removeOnWindowFocusChangeListener((wu0) ju0Var.f9495c);
                }
                ju0Var.f9495c = null;
            }
        }
        ((gw0) ju0Var.f9494b).clear();
        this.f13688c.clear();
        if (!this.f13691f) {
            this.f13687b.f11409a.clear();
        }
        this.f13691f = true;
        uv0 uv0Var = this.f13689d;
        bc1.f6539d.u(uv0Var.c(), "finishSession", uv0Var.f13698a);
        kv0 kv0Var = kv0.f9925c;
        ArrayList arrayList = kv0Var.f9926a;
        ArrayList arrayList2 = kv0Var.f9927b;
        boolean z2 = arrayList2.size() > 0;
        arrayList.remove(this);
        arrayList2.remove(this);
        if (z2 && arrayList2.size() <= 0) {
            rv0 rv0VarB = rv0.b();
            rv0VarB.getClass();
            cw0 cw0Var = cw0.f7018g;
            cw0Var.getClass();
            Handler handler = cw0.f7020i;
            if (handler != null) {
                handler.removeCallbacks(cw0.f7021k);
                cw0.f7020i = null;
            }
            cw0Var.f7022a.clear();
            cw0.f7019h.post(new wr0(cw0Var));
            jv0 jv0Var = jv0.f9498e;
            jv0Var.f10694b = false;
            jv0Var.f10696d = null;
            hv0 hv0Var = rv0VarB.f12540b;
            hv0Var.f8802b.getContentResolver().unregisterContentObserver(hv0Var);
        }
        this.f13689d.b();
        this.f13689d = null;
    }
}
