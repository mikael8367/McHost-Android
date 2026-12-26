package h8;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import z7.d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f23186b;

    public /* synthetic */ o(p pVar, int i4) {
        this.f23185a = i4;
        this.f23186b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23185a) {
            case 0:
                p pVar = this.f23186b;
                synchronized (pVar.f23189c) {
                    WebView webView = pVar.f23192f;
                    if (webView == null) {
                        return;
                    }
                    try {
                        d0 d0Var = u7.k.C.f33309c;
                        WebViewClient webViewClient = webView.getWebViewClient();
                        if (webViewClient == pVar) {
                            return;
                        }
                        if (webViewClient != null) {
                            pVar.f23191e = webViewClient;
                        }
                        webView.setWebViewClient(pVar);
                        pVar.x();
                        return;
                    } catch (IllegalStateException unused) {
                        return;
                    }
                }
            default:
                p pVar2 = this.f23186b;
                pVar2.f23188b.execute(new o(pVar2, 0));
                return;
        }
    }
}
