package com.google.android.gms.internal.ads;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qv0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebView f12178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12179c;

    public /* synthetic */ qv0(Object obj, WebView webView, String str, int i4) {
        this.f12177a = i4;
        this.f12178b = webView;
        this.f12179c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12177a) {
            case 0:
                bc1.v(this.f12178b, this.f12179c);
                break;
            default:
                le.f.b(this.f12178b, this.f12179c);
                break;
        }
    }
}
