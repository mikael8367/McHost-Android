package com.unity3d.ads.adplayer.model;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OnDownloadProgressEvent implements WebViewEvent {
    private final String category;
    private final String name;
    private final Object[] parameters;

    public OnDownloadProgressEvent(String downloadId, Integer num, long j, Long l10, boolean z2, String str, String source) {
        m.f(downloadId, "downloadId");
        m.f(source, "source");
        this.category = "ADVIEWER";
        this.name = "ON_DOWNLOAD_PROGRESS";
        this.parameters = new Object[]{downloadId, num, Long.valueOf(j), l10, Boolean.valueOf(z2), str, source};
    }

    @Override // com.unity3d.ads.adplayer.model.WebViewEvent
    public String getCategory() {
        return this.category;
    }

    @Override // com.unity3d.ads.adplayer.model.WebViewEvent
    public String getName() {
        return this.name;
    }

    @Override // com.unity3d.ads.adplayer.model.WebViewEvent
    public Object[] getParameters() {
        return this.parameters;
    }
}
