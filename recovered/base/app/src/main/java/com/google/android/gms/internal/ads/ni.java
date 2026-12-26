package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ni implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f10898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ki f10899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f10900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f10901d;

    public /* synthetic */ ni(s1 s1Var, ki kiVar, WebView webView, boolean z2) {
        this.f10898a = s1Var;
        this.f10899b = kiVar;
        this.f10900c = webView;
        this.f10901d = z2;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        oi oiVar = (oi) this.f10898a.f12590d;
        ki kiVar = this.f10899b;
        WebView webView = this.f10900c;
        String str = (String) obj;
        boolean z2 = this.f10901d;
        oiVar.getClass();
        synchronized (kiVar.f9836g) {
            kiVar.f9841m--;
        }
        try {
            boolean z8 = true;
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("text");
                if (oiVar.J || TextUtils.isEmpty(webView.getTitle())) {
                    kiVar.a(strOptString, z2, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String title = webView.getTitle();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(strOptString).length());
                    sb2.append(title);
                    sb2.append("\n");
                    sb2.append(strOptString);
                    kiVar.a(sb2.toString(), z2, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            synchronized (kiVar.f9836g) {
                if (kiVar.f9841m != 0) {
                    z8 = false;
                }
            }
            if (z8) {
                oiVar.f11329d.j(kiVar);
            }
        } catch (JSONException unused) {
            int i4 = z7.z.f37050b;
            a8.m.a("Json string may be malformed.");
        } catch (Throwable th2) {
            int i10 = z7.z.f37050b;
            a8.m.b("Failed to get webview content.", th2);
            u7.k.C.f33314h.d("ContentFetchTask.processWebViewContent", th2);
        }
    }
}
