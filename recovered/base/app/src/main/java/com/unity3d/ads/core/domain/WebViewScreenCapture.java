package com.unity3d.ads.core.domain;

import af.w0;
import af.x2;
import android.graphics.Bitmap;
import android.view.View;
import android.webkit.WebView;
import cf.n5;
import cf.sj;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.sync.Mutex;
import ug.c0;
import ug.e0;
import ug.i1;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WebViewScreenCapture {
    public static final long CACHE_TTL_MS = 2000;
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_QUALITY = 50;
    public static final double DEFAULT_SAMPLING_RATE = 1.0d;
    public static final int DEFAULT_THRESHOLD = 10;
    public static final int PNG_QUALITY = 100;
    private final c0 backgroundScope;
    private long cacheTimestamp;
    private final long cacheTtlMs;
    private Bitmap cachedBitmap;
    private WeakReference<View> cachedViewRef;
    private final kg.a elapsedRealtimeMs;
    private i1 evictionJob;
    private final y ioDispatcher;
    private final y mainDispatcher;
    private final Mutex mutex;
    private final AndroidScreenshotUploader uploader;
    private final AndroidViewCapturer viewCapturer;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE}, m = "captureScreenshot")
    public static final class AnonymousClass1 extends cg.c {
        double D$0;
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.captureScreenshot(null, 0, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2", f = "WebViewScreenCapture.kt", l = {91}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $id;
        final /* synthetic */ boolean $isPng;
        final /* synthetic */ int $quality;
        final /* synthetic */ double $samplingRate;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ WebViewScreenCapture this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(double d10, Bitmap bitmap, boolean z2, int i4, WebViewScreenCapture webViewScreenCapture, String str, ag.c cVar) {
            super(2, cVar);
            this.$samplingRate = d10;
            this.$bitmap = bitmap;
            this.$isPng = z2;
            this.$quality = i4;
            this.this$0 = webViewScreenCapture;
            this.$id = str;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$samplingRate, this.$bitmap, this.$isPng, this.$quality, this.this$0, this.$id, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapCreateScaledBitmap;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    double d10 = this.$samplingRate;
                    Bitmap bitmap = this.$bitmap;
                    boolean z2 = this.$isPng;
                    int i10 = this.$quality;
                    WebViewScreenCapture webViewScreenCapture = this.this$0;
                    String str = this.$id;
                    if (d10 >= 1.0d) {
                        bitmapCreateScaledBitmap = bitmap;
                    } else {
                        int iP = x2.p(((double) bitmap.getWidth()) * d10);
                        if (iP < 1) {
                            iP = 1;
                        }
                        int iP2 = x2.p(((double) bitmap.getHeight()) * d10);
                        if (iP2 < 1) {
                            iP2 = 1;
                        }
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iP, iP2, true);
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (z2) {
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    } else {
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream);
                    }
                    if (bitmapCreateScaledBitmap != bitmap) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    AndroidScreenshotUploader androidScreenshotUploader = webViewScreenCapture.uploader;
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    m.e(byteArray, "toByteArray(...)");
                    String str2 = z2 ? "image/png" : "image/jpeg";
                    this.label = 1;
                    if (androidScreenshotUploader.invoke(str, byteArray, str2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
            } catch (Throwable th2) {
                n5.i(th2);
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE, 50}, m = "getBlackPixelPercentage")
    public static final class C00701 extends cg.c {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00701(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.getBlackPixelPercentage(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$2", f = "WebViewScreenCapture.kt", l = {}, m = "invokeSuspend")
    public static final class C00712 extends cg.i implements kg.e {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $threshold;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00712(Bitmap bitmap, int i4, ag.c cVar) {
            super(2, cVar);
            this.$bitmap = bitmap;
            this.$threshold = i4;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new C00712(this.$bitmap, this.$threshold, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            int width = this.$bitmap.getWidth();
            int height = this.$bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                return new Double(0.0d);
            }
            int[] iArr = new int[width * height];
            this.$bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            return new Double(WebViewScreenCaptureKt.countBlackPixelRatio(iArr, this.$threshold));
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00712) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getOrCapture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", l = {172, 123}, m = "getOrCapture")
    public static final class C00721 extends cg.c {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00721(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.getOrCapture(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", l = {104}, m = "resolveTargetView")
    public static final class C00731 extends cg.c {
        int label;
        /* synthetic */ Object result;

        public C00731(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.resolveTargetView(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$2", f = "WebViewScreenCapture.kt", l = {}, m = "invokeSuspend")
    public static final class C00742 extends cg.i implements kg.e {
        final /* synthetic */ AdObject $adObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00742(AdObject adObject, ag.c cVar) {
            super(2, cVar);
            this.$adObject = adObject;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new C00742(this.$adObject, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            WebView webView;
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            AdPlayer adPlayer = this.$adObject.getAdPlayer();
            WebViewContainer webViewContainer = adPlayer != null ? adPlayer.getWebViewContainer() : null;
            AndroidWebViewContainer androidWebViewContainer = webViewContainer instanceof AndroidWebViewContainer ? (AndroidWebViewContainer) webViewContainer : null;
            if (androidWebViewContainer == null || (webView = androidWebViewContainer.getWebView()) == null) {
                throw new IllegalStateException("No web view container available to capture");
            }
            if (this.$adObject.getAdType() != DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER) {
                return webView.getRootView();
            }
            Object parent = webView.getParent();
            View view = parent instanceof View ? (View) parent : null;
            return view == null ? webView : view;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00742) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$scheduleEviction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$scheduleEviction$1", f = "WebViewScreenCapture.kt", l = {137, 172}, m = "invokeSuspend")
    public static final class C00751 extends cg.i implements kg.e {
        Object L$0;
        Object L$1;
        int label;

        public C00751(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return WebViewScreenCapture.this.new C00751(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            WebViewScreenCapture webViewScreenCapture;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                long j = WebViewScreenCapture.this.cacheTtlMs;
                this.label = 1;
                if (e0.n(j, this) != aVar) {
                }
                return aVar;
            }
            if (i4 == 1) {
                n5.y(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                webViewScreenCapture = (WebViewScreenCapture) this.L$1;
                mutex = (Mutex) this.L$0;
                n5.y(obj);
            }
            try {
                webViewScreenCapture.cachedBitmap = null;
                webViewScreenCapture.cachedViewRef = null;
                return r.f34459a;
            } finally {
                mutex.Q(null);
            }
            mutex = WebViewScreenCapture.this.mutex;
            WebViewScreenCapture webViewScreenCapture2 = WebViewScreenCapture.this;
            this.L$0 = mutex;
            this.L$1 = webViewScreenCapture2;
            this.label = 2;
            if (mutex.I(this) != aVar) {
                webViewScreenCapture = webViewScreenCapture2;
                webViewScreenCapture.cachedBitmap = null;
                webViewScreenCapture.cachedViewRef = null;
                return r.f34459a;
            }
            return aVar;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00751) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public WebViewScreenCapture(y ioDispatcher, y mainDispatcher, AndroidViewCapturer viewCapturer, AndroidScreenshotUploader uploader, long j, kg.a elapsedRealtimeMs, c0 backgroundScope) {
        m.f(ioDispatcher, "ioDispatcher");
        m.f(mainDispatcher, "mainDispatcher");
        m.f(viewCapturer, "viewCapturer");
        m.f(uploader, "uploader");
        m.f(elapsedRealtimeMs, "elapsedRealtimeMs");
        m.f(backgroundScope, "backgroundScope");
        this.ioDispatcher = ioDispatcher;
        this.mainDispatcher = mainDispatcher;
        this.viewCapturer = viewCapturer;
        this.uploader = uploader;
        this.cacheTtlMs = j;
        this.elapsedRealtimeMs = elapsedRealtimeMs;
        this.backgroundScope = backgroundScope;
        this.mutex = new dh.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getOrCapture(View view, ag.c cVar) throws Throwable {
        C00721 c00721;
        Mutex mutex;
        Throwable th2;
        Mutex mutex2;
        View view2;
        long j;
        if (cVar instanceof C00721) {
            c00721 = (C00721) cVar;
            int i4 = c00721.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00721.label = i4 - Integer.MIN_VALUE;
            } else {
                c00721 = new C00721(cVar);
            }
        } else {
            c00721 = new C00721(cVar);
        }
        Object obj = c00721.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = c00721.label;
        try {
            if (i10 == 0) {
                n5.y(obj);
                mutex = this.mutex;
                c00721.L$0 = view;
                c00721.L$1 = mutex;
                c00721.label = 1;
                if (mutex.I(c00721) != aVar) {
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = c00721.J$0;
                mutex2 = (Mutex) c00721.L$1;
                view2 = (View) c00721.L$0;
                try {
                    n5.y(obj);
                    this.cachedBitmap = (Bitmap) obj;
                    this.cachedViewRef = new WeakReference<>(view2);
                    this.cacheTimestamp = j;
                    scheduleEviction();
                    Bitmap bitmap = (Bitmap) obj;
                    mutex2.Q(null);
                    return bitmap;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            Mutex mutex3 = (Mutex) c00721.L$1;
            View view3 = (View) c00721.L$0;
            n5.y(obj);
            mutex = mutex3;
            view = view3;
            long jLongValue = ((Number) this.elapsedRealtimeMs.invoke()).longValue();
            Bitmap bitmap2 = this.cachedBitmap;
            if (bitmap2 != null) {
                WeakReference<View> weakReference = this.cachedViewRef;
                if ((weakReference != null ? weakReference.get() : null) == view && jLongValue - this.cacheTimestamp < this.cacheTtlMs) {
                    mutex.Q(null);
                    return bitmap2;
                }
            }
            AndroidViewCapturer androidViewCapturer = this.viewCapturer;
            c00721.L$0 = view;
            c00721.L$1 = mutex;
            c00721.J$0 = jLongValue;
            c00721.label = 2;
            Object objInvoke = androidViewCapturer.invoke(view, c00721);
            if (objInvoke != aVar) {
                view2 = view;
                mutex2 = mutex;
                obj = objInvoke;
                j = jLongValue;
                this.cachedBitmap = (Bitmap) obj;
                this.cachedViewRef = new WeakReference<>(view2);
                this.cacheTimestamp = j;
                scheduleEviction();
                Bitmap bitmap3 = (Bitmap) obj;
                mutex2.Q(null);
                return bitmap3;
            }
            return aVar;
        } catch (Throwable th4) {
            Mutex mutex4 = mutex;
            th2 = th4;
            mutex2 = mutex4;
            mutex2.Q(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveTargetView(AdObject adObject, ag.c cVar) throws Throwable {
        C00731 c00731;
        if (cVar instanceof C00731) {
            c00731 = (C00731) cVar;
            int i4 = c00731.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00731.label = i4 - Integer.MIN_VALUE;
            } else {
                c00731 = new C00731(cVar);
            }
        } else {
            c00731 = new C00731(cVar);
        }
        Object objP = c00731.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = c00731.label;
        if (i10 == 0) {
            n5.y(objP);
            y yVar = this.mainDispatcher;
            C00742 c00742 = new C00742(adObject, null);
            c00731.label = 1;
            objP = e0.P(yVar, c00742, c00731);
            if (objP == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objP);
        }
        m.e(objP, "withContext(...)");
        return objP;
    }

    private final void scheduleEviction() {
        i1 i1Var = this.evictionJob;
        if (i1Var != null) {
            i1Var.cancel(null);
        }
        this.evictionJob = e0.D(this.backgroundScope, null, null, new C00751(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object captureScreenshot(AdObject adObject, int i4, double d10, ag.c cVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        double d11;
        Object objResolveTargetView;
        WebViewScreenCapture webViewScreenCapture;
        int i10;
        int i11;
        double d12;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i12 = anonymousClass1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i12 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i13 = anonymousClass1.label;
        if (i13 == 0) {
            n5.y(obj);
            anonymousClass1.L$0 = this;
            anonymousClass1.I$0 = i4;
            d11 = d10;
            anonymousClass1.D$0 = d11;
            anonymousClass1.label = 1;
            objResolveTargetView = resolveTargetView(adObject, anonymousClass1);
            if (objResolveTargetView != aVar) {
                webViewScreenCapture = this;
                i10 = i4;
            }
            return aVar;
        }
        if (i13 == 1) {
            d11 = anonymousClass1.D$0;
            int i14 = anonymousClass1.I$0;
            webViewScreenCapture = (WebViewScreenCapture) anonymousClass1.L$0;
            n5.y(obj);
            objResolveTargetView = obj;
            i10 = i14;
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d12 = anonymousClass1.D$0;
            i11 = anonymousClass1.I$0;
            n5.y(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        String string = UUID.randomUUID().toString();
        m.e(string, "toString(...)");
        e0.D(this.backgroundScope, null, null, new AnonymousClass2(d12, bitmap, i11 >= 100, i11, this, string, null), 3);
        return string;
        anonymousClass1.L$0 = null;
        anonymousClass1.I$0 = i10;
        anonymousClass1.D$0 = d11;
        anonymousClass1.label = 2;
        Object orCapture = webViewScreenCapture.getOrCapture((View) objResolveTargetView, anonymousClass1);
        if (orCapture != aVar) {
            i11 = i10;
            obj = orCapture;
            d12 = d11;
            Bitmap bitmap2 = (Bitmap) obj;
            String string2 = UUID.randomUUID().toString();
            m.e(string2, "toString(...)");
            e0.D(this.backgroundScope, null, null, new AnonymousClass2(d12, bitmap2, i11 >= 100, i11, this, string2, null), 3);
            return string2;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getBlackPixelPercentage(AdObject adObject, int i4, ag.c cVar) throws Throwable {
        C00701 c00701;
        WebViewScreenCapture webViewScreenCapture;
        int i10;
        Object objP;
        if (cVar instanceof C00701) {
            c00701 = (C00701) cVar;
            int i11 = c00701.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c00701.label = i11 - Integer.MIN_VALUE;
            } else {
                c00701 = new C00701(cVar);
            }
        } else {
            c00701 = new C00701(cVar);
        }
        Object objResolveTargetView = c00701.result;
        bg.a aVar = bg.a.f2840a;
        int i12 = c00701.label;
        if (i12 == 0) {
            n5.y(objResolveTargetView);
            c00701.L$0 = this;
            c00701.I$0 = i4;
            c00701.label = 1;
            objResolveTargetView = resolveTargetView(adObject, c00701);
            if (objResolveTargetView != aVar) {
                webViewScreenCapture = this;
            }
            return aVar;
        }
        if (i12 == 1) {
            i4 = c00701.I$0;
            webViewScreenCapture = (WebViewScreenCapture) c00701.L$0;
            n5.y(objResolveTargetView);
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objResolveTargetView);
                return objResolveTargetView;
            }
            i10 = c00701.I$0;
            n5.y(objResolveTargetView);
        }
        y yVar = this.ioDispatcher;
        C00712 c00712 = new C00712((Bitmap) objResolveTargetView, i10, null);
        c00701.label = 3;
        objP = e0.P(yVar, c00712, c00701);
        if (objP != aVar) {
            return aVar;
        }
        return objP;
        c00701.L$0 = null;
        c00701.I$0 = i4;
        c00701.label = 2;
        objResolveTargetView = webViewScreenCapture.getOrCapture((View) objResolveTargetView, c00701);
        if (objResolveTargetView != aVar) {
            i10 = i4;
            y yVar2 = this.ioDispatcher;
            C00712 c00713 = new C00712((Bitmap) objResolveTargetView, i10, null);
            c00701.label = 3;
            objP = e0.P(yVar2, c00713, c00701);
            if (objP != aVar) {
                return objP;
            }
        }
        return aVar;
    }

    public WebViewScreenCapture(y yVar, y yVar2, AndroidViewCapturer androidViewCapturer, AndroidScreenshotUploader androidScreenshotUploader, long j, kg.a aVar, c0 c0Var, int i4, kotlin.jvm.internal.g gVar) {
        this(yVar, yVar2, androidViewCapturer, androidScreenshotUploader, (i4 & 16) != 0 ? 2000L : j, (i4 & 32) != 0 ? new w0(25) : aVar, (i4 & 64) != 0 ? e0.b(sj.q(e0.e(), yVar)) : c0Var);
    }
}
