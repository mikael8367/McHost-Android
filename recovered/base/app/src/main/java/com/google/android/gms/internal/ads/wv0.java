package com.google.android.gms.internal.ads;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wv0 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xv0 f14331b;

    public /* synthetic */ wv0(xv0 xv0Var, int i4) {
        this.f14330a = i4;
        this.f14331b = xv0Var;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.f14330a) {
            case 0:
                this.f14331b.g(webView, renderProcessGoneDetail);
                break;
            default:
                this.f14331b.g(webView, renderProcessGoneDetail);
                break;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f14330a) {
            case 0:
                return yv0.m(webResourceRequest.getUrl().toString());
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        switch (this.f14330a) {
            case 0:
                return yv0.m(str);
            default:
                return super.shouldOverrideUrlLoading(webView, str);
        }
    }
}
