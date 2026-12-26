package androidx.webkit;

import android.app.PendingIntent;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.ads.gq;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import n6.a;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p5.b;
import q5.h;
import q5.k;
import q5.n;
import q5.o;
import we.c;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {
    private static final String[] sSupportedFeatures = {"VISUAL_STATE_CALLBACK", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SHOULD_OVERRIDE_WITH_REDIRECTS", "SAFE_BROWSING_HIT"};

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return sSupportedFeatures;
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        k kVar = new k();
        kVar.f30339b = (WebResourceErrorBoundaryInterface) c.g(WebResourceErrorBoundaryInterface.class, invocationHandler);
        onReceivedError(webView, webResourceRequest, kVar);
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i4, InvocationHandler invocationHandler) {
        h hVar = new h();
        hVar.f30334b = (SafeBrowsingResponseBoundaryInterface) c.g(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
        onSafeBrowsingHit(webView, webResourceRequest, i4, hVar);
    }

    public boolean onWebAuthnIntent(WebView webView, PendingIntent pendingIntent, InvocationHandler invocationHandler) {
        return false;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        k kVar = new k();
        kVar.f30338a = webResourceError;
        onReceivedError(webView, webResourceRequest, kVar);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i4, SafeBrowsingResponse safeBrowsingResponse) {
        h hVar = new h();
        hVar.f30333a = safeBrowsingResponse;
        onSafeBrowsingHit(webView, webResourceRequest, i4, hVar);
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, p5.c cVar) {
        if (e0.l("WEB_RESOURCE_ERROR_GET_CODE") && e0.l("WEB_RESOURCE_ERROR_GET_DESCRIPTION") && webResourceRequest.isForMainFrame()) {
            k kVar = (k) cVar;
            kVar.getClass();
            n.f30342b.getClass();
            if (kVar.f30338a == null) {
                a aVar = o.f30350a;
                kVar.f30338a = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) aVar.f28395b).convertWebResourceError(Proxy.getInvocationHandler(kVar.f30339b));
            }
            int errorCode = kVar.f30338a.getErrorCode();
            n.f30341a.getClass();
            if (kVar.f30338a == null) {
                a aVar2 = o.f30350a;
                kVar.f30338a = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) aVar2.f28395b).convertWebResourceError(Proxy.getInvocationHandler(kVar.f30339b));
            }
            onReceivedError(webView, errorCode, kVar.f30338a.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
    }

    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i4, b bVar) {
        if (e0.l("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            h hVar = (h) bVar;
            hVar.getClass();
            q5.b bVar2 = n.f30343c;
            if (bVar2.a()) {
                if (hVar.f30333a == null) {
                    a aVar = o.f30350a;
                    hVar.f30333a = gq.a(((WebkitToCompatConverterBoundaryInterface) aVar.f28395b).convertSafeBrowsingResponse(Proxy.getInvocationHandler(hVar.f30334b)));
                }
                hVar.f30333a.showInterstitial(true);
                return;
            }
            if (bVar2.b()) {
                if (hVar.f30334b == null) {
                    a aVar2 = o.f30350a;
                    hVar.f30334b = (SafeBrowsingResponseBoundaryInterface) c.g(SafeBrowsingResponseBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) aVar2.f28395b).convertSafeBrowsingResponse(hVar.f30333a));
                }
                hVar.f30334b.showInterstitial(true);
                return;
            }
            throw n.a();
        }
        throw n.a();
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onPageCommitVisible(WebView webView, String str) {
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }
}
