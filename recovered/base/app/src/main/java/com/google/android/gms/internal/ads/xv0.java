package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xv0 extends uv0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WebView f14649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f14650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f14651g;

    public xv0(String str, Map map) {
        super(str);
        this.f14650f = null;
        this.f14651g = map;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    @Override // com.google.android.gms.internal.ads.uv0
    public final void a() {
        wv0 wv0Var;
        pv0 pv0Var = pv0.f11752b;
        Context context = pv0Var.f11753a;
        WebView webView = new WebView(context);
        this.f14649e = webView;
        boolean z2 = true;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f14649e.getSettings().setAllowContentAccess(false);
        this.f14649e.getSettings().setAllowFileAccess(false);
        WebView webView2 = this.f14649e;
        try {
            if (z7.e0.l("WEB_MESSAGE_LISTENER")) {
                if (((ArrayList) dv0.a(pv0Var.f11753a).b()).size() <= 0) {
                    z2 = false;
                }
                if (z2) {
                    new bc0(webView2, new ap0(9, (byte) 0)).mo32zza();
                } else if (((ArrayList) dv0.a(context).b()).size() > 0) {
                    wv0Var = new wv0(this, 0);
                }
                wv0Var = new wv0(this, 1);
            } else if (((ArrayList) dv0.a(context).b()).size() > 0) {
                wv0Var = new wv0(this, 0);
            } else {
                wv0Var = new wv0(this, 1);
            }
        } catch (Exception e10) {
            bp1.r("Error during initialization of AttestationMessageListener", e10);
        } catch (NoClassDefFoundError unused) {
        }
        this.f14649e.setWebViewClient(wv0Var);
        this.f13699b = new gw0(this.f14649e);
        bc1.v(this.f14649e, null);
        Map map = this.f14651g;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            map.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        this.f14650f = Long.valueOf(System.nanoTime());
    }

    @Override // com.google.android.gms.internal.ads.uv0
    public final void b() {
        super.b();
        new Handler().postDelayed(new wr0(this), Math.max(4000 - (this.f14650f == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f14650f.longValue(), TimeUnit.NANOSECONDS)), WebViewScreenCapture.CACHE_TTL_MS));
        this.f14649e = null;
    }

    @Override // com.google.android.gms.internal.ads.uv0
    public final void d(uu0 uu0Var, y7 y7Var) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap((HashMap) y7Var.f14787d);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (it.hasNext()) {
            mapUnmodifiableMap.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        e(uu0Var, y7Var, jSONObject);
    }

    public final void g(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String string = renderProcessGoneDetail.toString();
        String strValueOf = String.valueOf(webView);
        Log.w("NativeBridge", s.f0.q(new StringBuilder(String.valueOf(string).length() + 37 + strValueOf.length()), "WebView renderer gone: ", string, " for WebView: ", strValueOf));
        if (c() == webView) {
            Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            this.f13699b = new gw0(null);
        }
        if (webView != null) {
            webView.destroy();
        }
    }
}
