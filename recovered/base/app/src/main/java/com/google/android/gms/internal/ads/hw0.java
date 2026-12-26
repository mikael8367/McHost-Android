package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hw0 extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8812b;

    public /* synthetic */ hw0(Object obj, int i4) {
        this.f8811a = i4;
        this.f8812b = obj;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z2) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).doUpdateVisitedHistory(webView, str, z2);
                break;
            default:
                super.doUpdateVisitedHistory(webView, str, z2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onFormResubmission(webView, message, message2);
                break;
            default:
                super.onFormResubmission(webView, message, message2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        int i4 = this.f8811a;
        Object obj = this.f8812b;
        switch (i4) {
            case 0:
                ((WebViewClient) obj).onLoadResource(webView, str);
                break;
            case 1:
                com.google.android.gms.internal.consent_sdk.t tVar = (com.google.android.gms.internal.consent_sdk.t) obj;
                int i10 = com.google.android.gms.internal.consent_sdk.t.f16084d;
                if (str != null && str.startsWith("consent://")) {
                    tVar.f16086b.p(str);
                    break;
                }
                break;
            default:
                super.onLoadResource(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onPageCommitVisible(webView, str);
                break;
            default:
                super.onPageCommitVisible(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onPageFinished(webView, str);
                break;
            case 1:
                com.google.android.gms.internal.consent_sdk.t tVar = (com.google.android.gms.internal.consent_sdk.t) this.f8812b;
                if (!tVar.f16087c) {
                    Log.d("UserMessagingPlatform", "Wall html loaded.");
                    tVar.f16087c = true;
                }
                break;
            default:
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onPageStarted(webView, str, bitmap);
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onReceivedClientCertRequest(webView, clientCertRequest);
                break;
            default:
                super.onReceivedClientCertRequest(webView, clientCertRequest);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i4, String str, String str2) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onReceivedError(webView, i4, str, str2);
                break;
            case 1:
                c10 c10Var = ((com.google.android.gms.internal.consent_sdk.t) this.f8812b).f16086b;
                c10Var.getClass();
                Locale locale = Locale.US;
                ((com.google.android.gms.internal.consent_sdk.m) c10Var.D).c(new com.google.android.gms.internal.consent_sdk.n1(2, "WebResourceError(" + i4 + ", " + str2 + "): " + str));
                break;
            default:
                super.onReceivedError(webView, i4, str, str2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                break;
            default:
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onReceivedLoginRequest(webView, str, str2, str3);
                break;
            default:
                super.onReceivedLoginRequest(webView, str, str2, str3);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.f8811a) {
            case 0:
                return ((WebViewClient) this.f8812b).onRenderProcessGone(webView, renderProcessGoneDetail);
            case 1:
                if (webView != null) {
                    String str = true != renderProcessGoneDetail.didCrash() ? "was stopped by system" : "crashed";
                    Log.w("UserMessagingPlatform", "WebView render process " + str + ". Renderer priority at exit: " + renderProcessGoneDetail.rendererPriorityAtExit());
                    ViewGroup viewGroup = (ViewGroup) webView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(webView);
                    }
                    webView.destroy();
                }
                return true;
            case 2:
                Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
                ne.c cVar = (ne.c) this.f8812b;
                if (cVar.e() == webView) {
                    Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                    cVar.f28454b = new gw0(null);
                }
                webView.destroy();
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i4, SafeBrowsingResponse safeBrowsingResponse) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onSafeBrowsingHit(webView, webResourceRequest, i4, safeBrowsingResponse);
                break;
            default:
                super.onSafeBrowsingHit(webView, webResourceRequest, i4, safeBrowsingResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f10, float f11) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onScaleChanged(webView, f10, f11);
                break;
            default:
                super.onScaleChanged(webView, f10, f11);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        switch (this.f8811a) {
            case 0:
                ((WebViewClient) this.f8812b).onUnhandledKeyEvent(webView, keyEvent);
                break;
            default:
                super.onUnhandledKeyEvent(webView, keyEvent);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.f8811a) {
            case 0:
                return ((WebViewClient) this.f8812b).shouldInterceptRequest(webView, webResourceRequest);
            default:
                return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        switch (this.f8811a) {
            case 0:
                return ((WebViewClient) this.f8812b).shouldOverrideKeyEvent(webView, keyEvent);
            default:
                return super.shouldOverrideKeyEvent(webView, keyEvent);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        int i4 = this.f8811a;
        Object obj = this.f8812b;
        switch (i4) {
            case 0:
                if (yv0.m(webResourceRequest.getUrl().toString())) {
                    return true;
                }
                return ((WebViewClient) obj).shouldOverrideUrlLoading(webView, webResourceRequest);
            case 1:
                String string = webResourceRequest.getUrl().toString();
                com.google.android.gms.internal.consent_sdk.t tVar = (com.google.android.gms.internal.consent_sdk.t) obj;
                int i10 = com.google.android.gms.internal.consent_sdk.t.f16084d;
                if (string == null || !string.startsWith("consent://")) {
                    return false;
                }
                tVar.f16086b.p(string);
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    public hw0(WebViewClient webViewClient) {
        this.f8811a = 0;
        this.f8812b = webViewClient;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        switch (this.f8811a) {
            case 0:
                return ((WebViewClient) this.f8812b).shouldInterceptRequest(webView, str);
            default:
                return super.shouldInterceptRequest(webView, str);
        }
    }

    public /* synthetic */ hw0(com.google.android.gms.internal.consent_sdk.t tVar) {
        this.f8811a = 1;
        Objects.requireNonNull(tVar);
        this.f8812b = tVar;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i4 = this.f8811a;
        int iB = 0;
        Object obj = this.f8812b;
        switch (i4) {
            case 0:
                if (yv0.m(str)) {
                    return true;
                }
                return ((WebViewClient) obj).shouldOverrideUrlLoading(webView, str);
            case 1:
                com.google.android.gms.internal.consent_sdk.t tVar = (com.google.android.gms.internal.consent_sdk.t) obj;
                int i10 = com.google.android.gms.internal.consent_sdk.t.f16084d;
                if (str == null || !str.startsWith("consent://")) {
                    return false;
                }
                tVar.f16086b.p(str);
                return true;
            case 2:
            default:
                return super.shouldOverrideUrlLoading(webView, str);
            case 3:
                u7.j jVar = (u7.j) obj;
                String strJ4 = jVar.j4();
                Context context = jVar.f33303c;
                if (str.startsWith(strJ4)) {
                    return false;
                }
                if (str.startsWith("gmsg://noAdLoaded")) {
                    v7.x xVar = jVar.f33306f;
                    if (xVar != null) {
                        try {
                            xVar.j(s80.M(3, null, null));
                        } catch (RemoteException e10) {
                            int i11 = z7.z.f37050b;
                            a8.m.i("#007 Could not call remote method.", e10);
                        }
                    }
                    v7.x xVar2 = jVar.f33306f;
                    if (xVar2 != null) {
                        try {
                            xVar2.f(3);
                        } catch (RemoteException e11) {
                            int i12 = z7.z.f37050b;
                            a8.m.i("#007 Could not call remote method.", e11);
                        }
                    }
                    jVar.i4(0);
                    break;
                } else {
                    if (str.startsWith("gmsg://scriptLoadFailed")) {
                        v7.x xVar3 = jVar.f33306f;
                        if (xVar3 != null) {
                            try {
                                xVar3.j(s80.M(1, null, null));
                            } catch (RemoteException e12) {
                                int i13 = z7.z.f37050b;
                                a8.m.i("#007 Could not call remote method.", e12);
                            }
                        }
                        v7.x xVar4 = jVar.f33306f;
                        if (xVar4 != null) {
                            try {
                                xVar4.f(0);
                            } catch (RemoteException e13) {
                                int i14 = z7.z.f37050b;
                                a8.m.i("#007 Could not call remote method.", e13);
                            }
                        }
                        jVar.i4(0);
                    } else if (str.startsWith("gmsg://adResized")) {
                        v7.x xVar5 = jVar.f33306f;
                        if (xVar5 != null) {
                            try {
                                xVar5.zze();
                            } catch (RemoteException e14) {
                                int i15 = z7.z.f37050b;
                                a8.m.i("#007 Could not call remote method.", e14);
                            }
                        }
                        String queryParameter = Uri.parse(str).getQueryParameter("height");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            try {
                                a8.f fVar = v7.p.f34156g.f34157a;
                                iB = a8.f.b(context, Integer.parseInt(queryParameter));
                                break;
                            } catch (NumberFormatException unused) {
                            }
                        }
                        jVar.i4(iB);
                    } else if (!str.startsWith("gmsg://")) {
                        v7.x xVar6 = jVar.f33306f;
                        if (xVar6 != null) {
                            try {
                                xVar6.zzg();
                                jVar.f33306f.zzd();
                            } catch (RemoteException e15) {
                                int i16 = z7.z.f37050b;
                                a8.m.i("#007 Could not call remote method.", e15);
                            }
                        }
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse(str));
                        context.startActivity(intent);
                    }
                    break;
                }
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int i4 = this.f8811a;
        Object obj = this.f8812b;
        switch (i4) {
            case 0:
                ((WebViewClient) obj).onReceivedError(webView, webResourceRequest, webResourceError);
                break;
            case 3:
                u7.j jVar = (u7.j) obj;
                v7.x xVar = jVar.f33306f;
                if (xVar != null) {
                    try {
                        xVar.j(s80.M(1, null, null));
                    } catch (RemoteException e10) {
                        int i10 = z7.z.f37050b;
                        a8.m.i("#007 Could not call remote method.", e10);
                    }
                }
                v7.x xVar2 = jVar.f33306f;
                if (xVar2 != null) {
                    try {
                        xVar2.f(0);
                    } catch (RemoteException e11) {
                        int i11 = z7.z.f37050b;
                        a8.m.i("#007 Could not call remote method.", e11);
                        return;
                    }
                }
                break;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
        }
    }
}
