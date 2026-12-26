package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t00 extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f10 f13020a;

    public t00(f10 f10Var) {
        this.f13020a = f10Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Context b(WebView webView) {
        if (!(webView instanceof u00)) {
            return webView.getContext();
        }
        u00 u00Var = (u00) webView;
        Activity activityZzj = u00Var.zzj();
        return activityZzj != null ? activityZzj : u00Var.getContext();
    }

    public final boolean a(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z2) {
        o10 o10Var;
        u7.a aVar;
        try {
            f10 f10Var = this.f13020a;
            if (f10Var != null && (o10Var = f10Var.f7826a.J) != null && (aVar = o10Var.S) != null && aVar != null && !aVar.a()) {
                StringBuilder sb2 = new StringBuilder(str.length() + 9 + String.valueOf(str3).length() + 2);
                sb2.append("window.");
                sb2.append(str);
                sb2.append("('");
                sb2.append(str3);
                sb2.append("')");
                aVar.b(sb2.toString());
                return false;
            }
            z7.d0 d0Var = u7.k.C.f33309c;
            AlertDialog.Builder builderK = z7.d0.k(context);
            builderK.setTitle(str2);
            if (!z2) {
                builderK.setMessage(str3).setPositiveButton(R.string.ok, new q00(jsResult, 1)).setNegativeButton(R.string.cancel, new q00(jsResult, 0)).setOnCancelListener(new p00(jsResult, 0)).create().show();
                return true;
            }
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(context);
            textView.setText(str3);
            EditText editText = new EditText(context);
            editText.setText(str4);
            linearLayout.addView(textView);
            linearLayout.addView(editText);
            builderK.setView(linearLayout).setPositiveButton(R.string.ok, new r00(0, jsPromptResult, editText)).setNegativeButton(R.string.cancel, new du(jsPromptResult, 1)).setOnCancelListener(new p00(jsPromptResult, 1)).create().show();
            return true;
        } catch (WindowManager.BadTokenException e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Fail to display Dialog.", e10);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        if (!(webView instanceof u00)) {
            int i4 = z7.z.f37050b;
            a8.m.f("Tried to close a WebView that wasn't an AdWebView.");
            return;
        }
        y7.d dVarL0 = ((u00) webView).l0();
        if (dVarL0 != null) {
            dVarL0.c();
        } else {
            int i10 = z7.z.f37050b;
            a8.m.f("Tried to close an AdWebView not associated with an overlay.");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String strMessage = consoleMessage.message();
        String strSourceId = consoleMessage.sourceId();
        int iLineNumber = consoleMessage.lineNumber();
        int length = String.valueOf(strMessage).length();
        StringBuilder sb2 = new StringBuilder(l.c.b(length + 6 + String.valueOf(strSourceId).length(), 1, String.valueOf(iLineNumber).length(), 1));
        a4.a.u(sb2, "JS: ", strMessage, " (", strSourceId);
        String strA = x8.b.a(sb2, ":", iLineNumber, ")");
        if (strA.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i4 = s00.f12584a[consoleMessage.messageLevel().ordinal()];
        if (i4 == 1) {
            int i10 = z7.z.f37050b;
            a8.m.c(strA);
        } else if (i4 == 2) {
            int i11 = z7.z.f37050b;
            a8.m.f(strA);
        } else if (i4 == 3 || i4 == 4 || i4 != 5) {
            int i12 = z7.z.f37050b;
            a8.m.e(strA);
        } else {
            int i13 = z7.z.f37050b;
            a8.m.a(strA);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z2, boolean z8, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        o10 o10Var = this.f13020a.f7826a.J;
        if (o10Var != null) {
            webView2.setWebViewClient(o10Var);
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j, long j10, long j11, WebStorage.QuotaUpdater quotaUpdater) {
        long j12 = 5242880 - j11;
        if (j12 <= 0) {
            quotaUpdater.updateQuota(j);
            return;
        }
        if (j == 0) {
            if (j10 > j12 || j10 > 1048576) {
                j10 = 0;
            }
        } else if (j10 == 0) {
            j10 = Math.min(Math.min(131072L, j12) + j, 1048576L);
        } else {
            if (j10 <= Math.min(1048576 - j, j12)) {
                j += j10;
            }
            j10 = j;
        }
        quotaUpdater.updateQuota(j10);
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (callback != null) {
            callback.invoke(str, false, true);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15107mf)).booleanValue()) {
                int i4 = z7.z.f37050b;
                a8.m.a("AdWebChromeClient.onGeolocationPermissionsShowPrompt()");
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        y7.d dVarL0 = this.f13020a.f7826a.l0();
        if (dVarL0 != null) {
            dVarL0.h();
        } else {
            int i4 = z7.z.f37050b;
            a8.m.f("Could not get ad overlay when hiding custom view.");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "alert", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "confirm", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return a(b(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i4, WebChromeClient.CustomViewCallback customViewCallback) {
        y7.d dVarL0 = this.f13020a.f7826a.l0();
        if (dVarL0 == null) {
            int i10 = z7.z.f37050b;
            a8.m.f("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
            return;
        }
        Activity activity = dVarL0.f36527b;
        FrameLayout frameLayout = new FrameLayout(activity);
        dVarL0.D = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        dVarL0.D.addView(view, -1, -1);
        activity.setContentView(dVarL0.D);
        dVarL0.O = true;
        dVarL0.E = customViewCallback;
        dVarL0.C = true;
        dVarL0.v(i4);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }
}
