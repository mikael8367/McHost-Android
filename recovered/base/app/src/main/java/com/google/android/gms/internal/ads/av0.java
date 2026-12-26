package com.google.android.gms.internal.ads;

import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class av0 implements tv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cm f6336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f6337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gw0 f6338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f6339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ov0 f6340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bc0 f6341f;

    /* JADX WARN: Multi-variable type inference failed */
    public av0(cm cmVar, WebView webView) {
        HashMap map = new HashMap();
        this.f6339d = map;
        this.f6340e = new ov0();
        if (!bp1.F.f11534b) {
            throw new IllegalStateException("Method called before OM SDK activation");
        }
        this.f6336a = cmVar;
        this.f6337b = webView;
        gw0 gw0Var = this.f6338c;
        if ((gw0Var == null ? null : (View) gw0Var.get()) != webView) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((uu0) it.next()).b(webView);
            }
            this.f6338c = new gw0(webView);
        }
        bc0 bc0Var = new bc0(this.f6337b, this);
        this.f6341f = bc0Var;
        bc0Var.mo32zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.tv0
    public final void b(String str, JSONObject jSONObject) {
        uu0 uu0Var;
        try {
            String string = jSONObject.getString("adSessionId");
            boolean zEquals = str.equals("startSession");
            HashMap map = this.f6339d;
            if (!zEquals) {
                if (!str.equals("finishSession") || (uu0Var = (uu0) map.get(string)) == null) {
                    return;
                }
                uu0Var.c();
                map.remove(string);
                return;
            }
            xu0 xu0Var = xu0.DEFINED_BY_JAVASCRIPT;
            zu0 zu0Var = zu0.DEFINED_BY_JAVASCRIPT;
            bv0 bv0Var = bv0.JAVASCRIPT;
            int i4 = 0;
            uu0 uu0Var2 = new uu0(hx0.a(xu0Var, zu0Var, bv0Var, bv0Var, false), new y7(this.f6336a, this.f6337b, null, null, tu0.HTML), string);
            map.put(string, uu0Var2);
            gw0 gw0Var = this.f6338c;
            uu0Var2.b(gw0Var == null ? null : (View) gw0Var.get());
            ArrayList arrayList = this.f6340e.f11409a;
            int size = arrayList.size();
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                nv0 nv0Var = (nv0) obj;
                View view = (View) nv0Var.f11007a.get();
                yu0 yu0Var = nv0Var.f11009c;
                if (!uu0Var2.f13691f) {
                    uu0Var2.f13687b.a(view, yu0Var);
                }
            }
            uu0Var2.a();
        } catch (JSONException e10) {
            bp1.r("Error parsing JS message in JavaScriptSessionService.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.tv0
    public final void zze() {
        throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
    }

    @Override // com.google.android.gms.internal.ads.tv0
    public final String zzg() {
        return "omidJsSessionService";
    }
}
