package com.unity3d.ads.adplayer;

import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.model.ErrorReason;
import com.unity3d.ads.adplayer.model.WebViewClientError;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ViewExtensionsKt;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;
import ug.e0;
import ug.h0;
import ug.s;
import ug.t1;
import wf.t;
import wf.u;
import xg.f1;
import xg.h1;
import xg.k;
import xg.q0;
import xg.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidWebViewClient extends WebViewClientCompat {
    public static final String BLANK_PAGE = "about:blank";
    public static final Companion Companion = new Companion(null);
    private final q0 _isRenderProcessGone;
    private final s _onLoadFinished;
    private final GetCachedAsset getCachedAsset;
    private final f1 isRenderProcessGone;
    private final q0 loadErrors;
    private final h0 onLoadFinished;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final q0 webviewType;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidWebViewClient(GetCachedAsset getCachedAsset, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(getCachedAsset, "getCachedAsset");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getCachedAsset = getCachedAsset;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.loadErrors = k.c(t.f35060a);
        ug.t tVarA = e0.a();
        this._onLoadFinished = tVarA;
        this.onLoadFinished = tVarA;
        h1 h1VarC = k.c(Boolean.FALSE);
        this._isRenderProcessGone = h1VarC;
        this.isRenderProcessGone = new s0(h1VarC);
        this.webviewType = k.c("");
    }

    public final h0 getOnLoadFinished() {
        return this.onLoadFinished;
    }

    public final f1 isRenderProcessGone() {
        return this.isRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        String str;
        m.f(view, "view");
        m.f(url, "url");
        if (url.equals(BLANK_PAGE)) {
            q0 q0Var = this.loadErrors;
            while (true) {
                h1 h1Var = (h1) q0Var;
                Object value = h1Var.getValue();
                str = url;
                if (h1Var.i(value, wf.m.B0((List) value, new WebViewClientError(str, ErrorReason.REASON_WEB_BLANK, null, 4, null)))) {
                    break;
                } else {
                    url = str;
                }
            }
        } else {
            str = url;
        }
        super.onPageFinished(view, str);
        ((ug.t) this._onLoadFinished).G(((h1) this.loadErrors).getValue());
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        h1 h1Var;
        Object value;
        m.f(view, "view");
        m.f(detail, "detail");
        ViewExtensionsKt.removeViewFromParent(view);
        view.destroy();
        q0 q0Var = this._isRenderProcessGone;
        Boolean bool = Boolean.TRUE;
        h1 h1Var2 = (h1) q0Var;
        h1Var2.getClass();
        h1Var2.k(null, bool);
        if (((t1) this._onLoadFinished).isCompleted()) {
            return true;
        }
        q0 q0Var2 = this.loadErrors;
        do {
            h1Var = (h1) q0Var2;
            value = h1Var.getValue();
        } while (!h1Var.i(value, wf.m.B0((List) value, new WebViewClientError(String.valueOf(view.getUrl()), ErrorReason.REASON_WEBVIEW_RENDER_PROCESS_GONE, null, 4, null))));
        ((ug.t) this._onLoadFinished).G(((h1) this.loadErrors).getValue());
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        Object objI;
        m.f(view, "view");
        m.f(request, "request");
        Uri url = request.getUrl();
        if (url == null) {
            return super.shouldInterceptRequest(view, request);
        }
        try {
            try {
                objI = url.getQueryParameter("webviewType");
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str = (String) objI;
            if (str != null && !sg.k.s0(str)) {
                h1 h1Var = (h1) this.webviewType;
                h1Var.getClass();
                h1Var.k(null, str);
            }
            if (m.a(url.getLastPathSegment(), "favicon.ico")) {
                return new WebResourceResponse("image/png", null, null);
            }
            GetCachedAsset getCachedAsset = this.getCachedAsset;
            Uri url2 = request.getUrl();
            m.e(url2, "getUrl(...)");
            return getCachedAsset.invoke(url2, (String) ((h1) this.webviewType).getValue());
        } catch (Throwable th3) {
            String message = th3.getMessage();
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "webview_could_not_handle_intercepted_url", (Double) null, message != null ? a4.a.m("reason", message) : u.f35061a, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            return super.shouldInterceptRequest(view, request);
        }
    }
}
