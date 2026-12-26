package com.unity3d.ads.core.domain;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import cf.n5;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGetWebViewContainerUseCase implements GetWebViewContainerUseCase {
    private final Context context;
    private final y defaultDispatcher;
    private final GetCachedAsset getCachedAsset;
    private final y mainDispatcher;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase$invoke$2", f = "AndroidGetWebViewContainerUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ c0 $adPlayerScope;
        final /* synthetic */ AndroidWebViewClient $newWebViewClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AndroidWebViewClient androidWebViewClient, c0 c0Var, AdObject adObject, ag.c cVar) {
            super(2, cVar);
            this.$newWebViewClient = androidWebViewClient;
            this.$adPlayerScope = c0Var;
            this.$adObject = adObject;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidGetWebViewContainerUseCase.this.new AnonymousClass2(this.$newWebViewClient, this.$adPlayerScope, this.$adObject, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            WebView webView = new WebView(AndroidGetWebViewContainerUseCase.this.context);
            AndroidWebViewClient androidWebViewClient = this.$newWebViewClient;
            WebSettings settings = webView.getSettings();
            settings.setAllowFileAccess(false);
            settings.setBlockNetworkImage(false);
            settings.setBlockNetworkLoads(false);
            settings.setBuiltInZoomControls(false);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(false);
            settings.setDisplayZoomControls(false);
            settings.setDomStorageEnabled(false);
            settings.setGeolocationEnabled(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setJavaScriptEnabled(true);
            settings.setLoadWithOverviewMode(false);
            settings.setLoadsImagesAutomatically(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setMixedContentMode(1);
            settings.setNeedInitialFocus(true);
            settings.setSupportMultipleWindows(false);
            settings.setSupportZoom(false);
            settings.setUseWideViewPort(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            webView.setWebViewClient(androidWebViewClient);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setVerticalScrollBarEnabled(false);
            webView.setInitialScale(0);
            webView.setBackgroundColor(0);
            webView.setBackgroundResource(0);
            return new AndroidWebViewContainer(webView, this.$newWebViewClient, AndroidGetWebViewContainerUseCase.this.sendWebViewClientErrorDiagnostics, AndroidGetWebViewContainerUseCase.this.mainDispatcher, AndroidGetWebViewContainerUseCase.this.defaultDispatcher, this.$adPlayerScope, AndroidGetWebViewContainerUseCase.this.context, this.$adObject, AndroidGetWebViewContainerUseCase.this.sendDiagnosticEvent, false, 512, null);
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidGetWebViewContainerUseCase(Context context, GetCachedAsset getCachedAsset, SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics, y mainDispatcher, y defaultDispatcher, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(context, "context");
        m.f(getCachedAsset, "getCachedAsset");
        m.f(sendWebViewClientErrorDiagnostics, "sendWebViewClientErrorDiagnostics");
        m.f(mainDispatcher, "mainDispatcher");
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.context = context;
        this.getCachedAsset = getCachedAsset;
        this.sendWebViewClientErrorDiagnostics = sendWebViewClientErrorDiagnostics;
        this.mainDispatcher = mainDispatcher;
        this.defaultDispatcher = defaultDispatcher;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    @Override // com.unity3d.ads.core.domain.GetWebViewContainerUseCase
    public Object invoke(c0 c0Var, AdObject adObject, ag.c cVar) {
        return e0.P(this.mainDispatcher, new AnonymousClass2(new AndroidWebViewClient(this.getCachedAsset, this.sendDiagnosticEvent), c0Var, adObject, null), cVar);
    }
}
