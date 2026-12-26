package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class PreloadedWebView {
    private final AdPlayer adPlayer;
    private final WebViewBridge bridge;
    private final LoadEvent loadEvent;

    public PreloadedWebView(AdPlayer adPlayer, WebViewBridge bridge, LoadEvent loadEvent) {
        m.f(adPlayer, "adPlayer");
        m.f(bridge, "bridge");
        m.f(loadEvent, "loadEvent");
        this.adPlayer = adPlayer;
        this.bridge = bridge;
        this.loadEvent = loadEvent;
    }

    public static /* synthetic */ PreloadedWebView copy$default(PreloadedWebView preloadedWebView, AdPlayer adPlayer, WebViewBridge webViewBridge, LoadEvent loadEvent, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            adPlayer = preloadedWebView.adPlayer;
        }
        if ((i4 & 2) != 0) {
            webViewBridge = preloadedWebView.bridge;
        }
        if ((i4 & 4) != 0) {
            loadEvent = preloadedWebView.loadEvent;
        }
        return preloadedWebView.copy(adPlayer, webViewBridge, loadEvent);
    }

    public final AdPlayer component1() {
        return this.adPlayer;
    }

    public final WebViewBridge component2() {
        return this.bridge;
    }

    public final LoadEvent component3() {
        return this.loadEvent;
    }

    public final PreloadedWebView copy(AdPlayer adPlayer, WebViewBridge bridge, LoadEvent loadEvent) {
        m.f(adPlayer, "adPlayer");
        m.f(bridge, "bridge");
        m.f(loadEvent, "loadEvent");
        return new PreloadedWebView(adPlayer, bridge, loadEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadedWebView)) {
            return false;
        }
        PreloadedWebView preloadedWebView = (PreloadedWebView) obj;
        return m.a(this.adPlayer, preloadedWebView.adPlayer) && m.a(this.bridge, preloadedWebView.bridge) && m.a(this.loadEvent, preloadedWebView.loadEvent);
    }

    public final AdPlayer getAdPlayer() {
        return this.adPlayer;
    }

    public final WebViewBridge getBridge() {
        return this.bridge;
    }

    public final LoadEvent getLoadEvent() {
        return this.loadEvent;
    }

    public int hashCode() {
        return this.loadEvent.hashCode() + ((this.bridge.hashCode() + (this.adPlayer.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "PreloadedWebView(adPlayer=" + this.adPlayer + ", bridge=" + this.bridge + ", loadEvent=" + this.loadEvent + ')';
    }
}
