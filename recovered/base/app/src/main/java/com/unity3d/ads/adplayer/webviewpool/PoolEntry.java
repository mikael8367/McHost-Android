package com.unity3d.ads.adplayer.webviewpool;

import android.webkit.WebView;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class PoolEntry {
    private final AndroidWebViewClient client;
    private final WebView webView;

    public PoolEntry(WebView webView, AndroidWebViewClient client) {
        m.f(webView, "webView");
        m.f(client, "client");
        this.webView = webView;
        this.client = client;
    }

    public static /* synthetic */ PoolEntry copy$default(PoolEntry poolEntry, WebView webView, AndroidWebViewClient androidWebViewClient, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            webView = poolEntry.webView;
        }
        if ((i4 & 2) != 0) {
            androidWebViewClient = poolEntry.client;
        }
        return poolEntry.copy(webView, androidWebViewClient);
    }

    public final WebView component1() {
        return this.webView;
    }

    public final AndroidWebViewClient component2() {
        return this.client;
    }

    public final PoolEntry copy(WebView webView, AndroidWebViewClient client) {
        m.f(webView, "webView");
        m.f(client, "client");
        return new PoolEntry(webView, client);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoolEntry)) {
            return false;
        }
        PoolEntry poolEntry = (PoolEntry) obj;
        return m.a(this.webView, poolEntry.webView) && m.a(this.client, poolEntry.client);
    }

    public final AndroidWebViewClient getClient() {
        return this.client;
    }

    public final WebView getWebView() {
        return this.webView;
    }

    public int hashCode() {
        return this.client.hashCode() + (this.webView.hashCode() * 31);
    }

    public String toString() {
        return "PoolEntry(webView=" + this.webView + ", client=" + this.client + ')';
    }
}
