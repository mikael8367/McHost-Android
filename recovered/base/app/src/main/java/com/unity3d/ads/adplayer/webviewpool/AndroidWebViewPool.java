package com.unity3d.ads.adplayer.webviewpool;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import cf.n5;
import cg.c;
import cg.e;
import cg.i;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.services.UnityAdsConstants;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.s;
import ug.t;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class AndroidWebViewPool implements WebViewPool {
    private static final long ACQUIRE_TIMEOUT_MS = 2000;
    public static final Companion Companion = new Companion(null);
    private static final long HEALTH_CHECK_TIMEOUT_MS = 500;
    private final Context context;
    private final ConcurrentLinkedQueue<PoolEntry> freshViews;
    private final GetCachedAsset getCachedAsset;
    private final AtomicBoolean isInitialized;
    private final y mainDispatcher;
    private volatile int poolSize;
    private final ConcurrentLinkedQueue<PoolEntry> recycledViews;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE_VALUE}, m = "acquireForShow$suspendImpl")
    public static final class AnonymousClass1 extends c {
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
            return AndroidWebViewPool.acquireForShow$suspendImpl(AndroidWebViewPool.this, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$2", f = "AndroidWebViewPool.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass2(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidWebViewPool.this.new AnonymousClass2(cVar);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x004d A[PHI: r9
          0x004d: PHI (r9v6 java.util.Iterator) = (r9v5 java.util.Iterator), (r9v13 java.util.Iterator) binds: [B:10:0x0032, B:15:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:13:0x0053  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:14:0x0059). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0093 -> B:14:0x0059). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // cg.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r8.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L32
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1a
                java.lang.Object r1 = r8.L$1
                java.util.concurrent.ConcurrentLinkedQueue r1 = (java.util.concurrent.ConcurrentLinkedQueue) r1
                java.lang.Object r5 = r8.L$0
                java.util.Iterator r5 = (java.util.Iterator) r5
                cf.n5.y(r9)
                r9 = r5
                goto L59
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L22:
                java.lang.Object r1 = r8.L$2
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r1 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r1
                java.lang.Object r5 = r8.L$1
                java.util.concurrent.ConcurrentLinkedQueue r5 = (java.util.concurrent.ConcurrentLinkedQueue) r5
                java.lang.Object r6 = r8.L$0
                java.util.Iterator r6 = (java.util.Iterator) r6
                cf.n5.y(r9)
                goto L79
            L32:
                cf.n5.y(r9)
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r9 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                java.util.concurrent.ConcurrentLinkedQueue r9 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$getFreshViews$p(r9)
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r1 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                java.util.concurrent.ConcurrentLinkedQueue r1 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$getRecycledViews$p(r1)
                java.util.concurrent.ConcurrentLinkedQueue[] r9 = new java.util.concurrent.ConcurrentLinkedQueue[]{r9, r1}
                java.util.List r9 = cf.th.F(r9)
                java.util.Iterator r9 = r9.iterator()
            L4d:
                boolean r1 = r9.hasNext()
                if (r1 == 0) goto L96
                java.lang.Object r1 = r9.next()
                java.util.concurrent.ConcurrentLinkedQueue r1 = (java.util.concurrent.ConcurrentLinkedQueue) r1
            L59:
                java.lang.Object r5 = r1.poll()
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r5 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r5
                if (r5 != 0) goto L62
                goto L4d
            L62:
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                r8.L$0 = r9
                r8.L$1 = r1
                r8.L$2 = r5
                r8.label = r4
                java.lang.Object r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$isHealthy(r6, r5, r8)
                if (r6 != r0) goto L73
                goto L92
            L73:
                r7 = r6
                r6 = r9
                r9 = r7
                r7 = r5
                r5 = r1
                r1 = r7
            L79:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L82
                return r1
            L82:
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r9 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                r8.L$0 = r6
                r8.L$1 = r5
                r8.L$2 = r2
                r8.label = r3
                java.lang.Object r9 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$destroyEntry(r9, r1, r8)
                if (r9 != r0) goto L93
            L92:
                return r0
            L93:
                r1 = r5
                r9 = r6
                goto L59
            L96:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireFreshEntry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireFreshEntry$2", f = "AndroidWebViewPool.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE, 50}, m = "invokeSuspend")
    public static final class C00302 extends i implements kg.e {
        Object L$0;
        int label;

        public C00302(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidWebViewPool.this.new C00302(cVar);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0033  */
        /* JADX WARN: Code duplicated, block: B:15:0x0040 A[PHI: r1 r6
          0x0040: PHI (r1v2 com.unity3d.ads.adplayer.webviewpool.PoolEntry) = (r1v3 com.unity3d.ads.adplayer.webviewpool.PoolEntry), (r1v7 com.unity3d.ads.adplayer.webviewpool.PoolEntry) binds: [B:13:0x003d, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]
          0x0040: PHI (r6v5 java.lang.Object) = (r6v11 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x003d, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:17:0x0048 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0049  */
        /* JADX WARN: Code duplicated, block: B:22:0x0064 A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
        
            if (r6.destroyEntry(r1, r5) == r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0053 -> B:21:0x0056). Please report as a decompilation issue!!! */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r5.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L19
                if (r1 != r3) goto L11
                cf.n5.y(r6)
                goto L56
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L19:
                java.lang.Object r1 = r5.L$0
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r1 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r1
                cf.n5.y(r6)
                goto L40
            L21:
                cf.n5.y(r6)
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                java.util.concurrent.ConcurrentLinkedQueue r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$getFreshViews$p(r6)
                java.lang.Object r6 = r6.poll()
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r6 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r6
                r1 = r6
            L31:
                if (r1 == 0) goto L64
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                r5.L$0 = r1
                r5.label = r4
                java.lang.Object r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$isHealthy(r6, r1, r5)
                if (r6 != r0) goto L40
                goto L55
            L40:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L49
                return r1
            L49:
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                r5.L$0 = r2
                r5.label = r3
                java.lang.Object r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$destroyEntry(r6, r1, r5)
                if (r6 != r0) goto L56
            L55:
                return r0
            L56:
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                java.util.concurrent.ConcurrentLinkedQueue r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$getFreshViews$p(r6)
                java.lang.Object r6 = r6.poll()
                r1 = r6
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r1 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r1
                goto L31
            L64:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C00302.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00302) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$createWebView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$createWebView$2", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
    public static final class C00312 extends i implements kg.e {
        final /* synthetic */ AndroidWebViewClient $client;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00312(AndroidWebViewClient androidWebViewClient, ag.c cVar) {
            super(2, cVar);
            this.$client = androidWebViewClient;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidWebViewPool.this.new C00312(this.$client, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            WebView webView = new WebView(AndroidWebViewPool.this.context);
            AndroidWebViewClient androidWebViewClient = this.$client;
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
            webView.setWebViewClient(androidWebViewClient);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setVerticalScrollBarEnabled(false);
            webView.setInitialScale(0);
            webView.setBackgroundColor(0);
            webView.setBackgroundResource(0);
            return webView;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00312) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$destroyEntry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$destroyEntry$2", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
    public static final class C00322 extends i implements kg.e {
        final /* synthetic */ PoolEntry $entry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00322(PoolEntry poolEntry, ag.c cVar) {
            super(2, cVar);
            this.$entry = poolEntry;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new C00322(this.$entry, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            this.$entry.getWebView().destroy();
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00322) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {41}, m = "initialize$suspendImpl")
    public static final class C00331 extends c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00331(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.initialize$suspendImpl(AndroidWebViewPool.this, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {117}, m = "isHealthy")
    public static final class C00341 extends c {
        int label;
        /* synthetic */ Object result;

        public C00341(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.this.isHealthy(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2", f = "AndroidWebViewPool.kt", l = {119, 124}, m = "invokeSuspend")
    public static final class C00352 extends i implements kg.e {
        final /* synthetic */ PoolEntry $entry;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2$1", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements kg.e {
            final /* synthetic */ PoolEntry $entry;
            final /* synthetic */ s $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PoolEntry poolEntry, s sVar, ag.c cVar) {
                super(2, cVar);
                this.$entry = poolEntry;
                this.$result = sVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(s sVar, String str) {
                ((t) sVar).G(Boolean.valueOf(str != null));
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                return new AnonymousClass1(this.$entry, this.$result, cVar);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                bg.a aVar = bg.a.f2840a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                WebView webView = this.$entry.getWebView();
                final s sVar = this.$result;
                webView.evaluateJavascript(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION, new ValueCallback() { // from class: com.unity3d.ads.adplayer.webviewpool.a
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        AndroidWebViewPool.C00352.AnonymousClass1.invokeSuspend$lambda$0(sVar, (String) obj2);
                    }
                });
                return r.f34459a;
            }

            @Override // kg.e
            public final Object invoke(c0 c0Var, ag.c cVar) {
                return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00352(PoolEntry poolEntry, ag.c cVar) {
            super(2, cVar);
            this.$entry = poolEntry;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidWebViewPool.this.new C00352(this.$entry, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            s sVarA;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                sVarA = e0.a();
                y yVar = AndroidWebViewPool.this.mainDispatcher;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$entry, sVarA, null);
                this.L$0 = sVarA;
                this.label = 1;
                if (e0.P(yVar, anonymousClass1, this) != aVar) {
                }
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return obj;
            }
            sVarA = (s) this.L$0;
            n5.y(obj);
            this.L$0 = null;
            this.label = 2;
            Object objM = ((t) sVarA).m(this);
            return objM == aVar ? aVar : objM;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00352) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {113, 113}, m = "release$suspendImpl")
    public static final class C00361 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00361(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.release$suspendImpl(AndroidWebViewPool.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {83, 95, 97}, m = "resetEntry$suspendImpl")
    public static final class C00371 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00371(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.resetEntry$suspendImpl(AndroidWebViewPool.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$2", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
    public static final class C00382 extends i implements kg.e {
        final /* synthetic */ PoolEntry $entry;
        final /* synthetic */ AndroidWebViewPool$resetEntry$resetClient$1 $resetClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00382(PoolEntry poolEntry, AndroidWebViewPool$resetEntry$resetClient$1 androidWebViewPool$resetEntry$resetClient$1, ag.c cVar) {
            super(2, cVar);
            this.$entry = poolEntry;
            this.$resetClient = androidWebViewPool$resetEntry$resetClient$1;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new C00382(this.$entry, this.$resetClient, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            ViewParent parent = this.$entry.getWebView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.$entry.getWebView());
            }
            this.$entry.getWebView().removeJavascriptInterface("webviewbridge");
            this.$entry.getWebView().setWebViewClient(this.$resetClient);
            this.$entry.getWebView().loadUrl(AndroidWebViewClient.BLANK_PAGE);
            this.$entry.getWebView().clearHistory();
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00382) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$3", f = "AndroidWebViewPool.kt", l = {95}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends i implements kg.e {
        final /* synthetic */ s $blankLoaded;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(s sVar, ag.c cVar) {
            super(2, cVar);
            this.$blankLoaded = sVar;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass3(this.$blankLoaded, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                s sVar = this.$blankLoaded;
                this.label = 1;
                if (((t) sVar).m(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass3) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$4", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends i implements kg.e {
        final /* synthetic */ PoolEntry $entry;
        final /* synthetic */ AndroidWebViewClient $freshClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(PoolEntry poolEntry, AndroidWebViewClient androidWebViewClient, ag.c cVar) {
            super(2, cVar);
            this.$entry = poolEntry;
            this.$freshClient = androidWebViewClient;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass4(this.$entry, this.$freshClient, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            this.$entry.getWebView().setWebViewClient(this.$freshClient);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass4) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidWebViewPool(Context context, y mainDispatcher, GetCachedAsset getCachedAsset, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(context, "context");
        m.f(mainDispatcher, "mainDispatcher");
        m.f(getCachedAsset, "getCachedAsset");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.context = context;
        this.mainDispatcher = mainDispatcher;
        this.getCachedAsset = getCachedAsset;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.freshViews = new ConcurrentLinkedQueue<>();
        this.recycledViews = new ConcurrentLinkedQueue<>();
        this.isInitialized = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object acquireForShow$suspendImpl(AndroidWebViewPool androidWebViewPool, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = androidWebViewPool.new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = androidWebViewPool.new AnonymousClass1(cVar);
        }
        Object objR = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objR);
            AnonymousClass2 anonymousClass2 = androidWebViewPool.new AnonymousClass2(null);
            anonymousClass1.L$0 = androidWebViewPool;
            anonymousClass1.label = 1;
            objR = e0.R(2000L, anonymousClass2, anonymousClass1);
            if (objR != aVar) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objR);
            return objR;
        }
        androidWebViewPool = (AndroidWebViewPool) anonymousClass1.L$0;
        n5.y(objR);
        PoolEntry poolEntry = (PoolEntry) objR;
        if (poolEntry != null) {
            return poolEntry;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        Object objCreateFreshEntry$unity_ads_defaultRelease = androidWebViewPool.createFreshEntry$unity_ads_defaultRelease(anonymousClass1);
        return objCreateFreshEntry$unity_ads_defaultRelease == aVar ? aVar : objCreateFreshEntry$unity_ads_defaultRelease;
    }

    public static /* synthetic */ Object acquireFreshEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, ag.c cVar) {
        return e0.R(2000L, androidWebViewPool.new C00302(null), cVar);
    }

    private final AndroidWebViewClient createClient() {
        return new AndroidWebViewClient(this.getCachedAsset, this.sendDiagnosticEvent);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object createFreshEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, ag.c cVar) {
        AndroidWebViewPool$createFreshEntry$1 androidWebViewPool$createFreshEntry$1;
        AndroidWebViewClient androidWebViewClient;
        if (cVar instanceof AndroidWebViewPool$createFreshEntry$1) {
            androidWebViewPool$createFreshEntry$1 = (AndroidWebViewPool$createFreshEntry$1) cVar;
            int i4 = androidWebViewPool$createFreshEntry$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                androidWebViewPool$createFreshEntry$1.label = i4 - Integer.MIN_VALUE;
            } else {
                androidWebViewPool$createFreshEntry$1 = new AndroidWebViewPool$createFreshEntry$1(androidWebViewPool, cVar);
            }
        } else {
            androidWebViewPool$createFreshEntry$1 = new AndroidWebViewPool$createFreshEntry$1(androidWebViewPool, cVar);
        }
        Object obj = androidWebViewPool$createFreshEntry$1.result;
        Object obj2 = bg.a.f2840a;
        int i10 = androidWebViewPool$createFreshEntry$1.label;
        if (i10 == 0) {
            n5.y(obj);
            AndroidWebViewClient androidWebViewClientCreateClient = androidWebViewPool.createClient();
            androidWebViewPool$createFreshEntry$1.L$0 = androidWebViewClientCreateClient;
            androidWebViewPool$createFreshEntry$1.label = 1;
            Object objCreateWebView = androidWebViewPool.createWebView(androidWebViewClientCreateClient, androidWebViewPool$createFreshEntry$1);
            if (objCreateWebView == obj2) {
                return obj2;
            }
            obj = objCreateWebView;
            androidWebViewClient = androidWebViewClientCreateClient;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            androidWebViewClient = (AndroidWebViewClient) androidWebViewPool$createFreshEntry$1.L$0;
            n5.y(obj);
        }
        return new PoolEntry((WebView) obj, androidWebViewClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createWebView(AndroidWebViewClient androidWebViewClient, ag.c cVar) {
        return e0.P(this.mainDispatcher, new C00312(androidWebViewClient, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object destroyEntry(PoolEntry poolEntry, ag.c cVar) throws Throwable {
        Object objP = e0.P(this.mainDispatcher, new C00322(poolEntry, null), cVar);
        return objP == bg.a.f2840a ? objP : r.f34459a;
    }

    public static Object enqueueRecycled$suspendImpl(AndroidWebViewPool androidWebViewPool, PoolEntry poolEntry, ag.c cVar) throws Throwable {
        r rVar = r.f34459a;
        if (androidWebViewPool.recycledViews.size() < androidWebViewPool.poolSize) {
            androidWebViewPool.recycledViews.offer(poolEntry);
            return rVar;
        }
        Object objDestroyEntry = androidWebViewPool.destroyEntry(poolEntry, cVar);
        return objDestroyEntry == bg.a.f2840a ? objDestroyEntry : rVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0069 -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object initialize$suspendImpl(com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r7, int r8, ag.c r9) {
        /*
            vf.r r0 = vf.r.f34459a
            boolean r1 = r9 instanceof com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C00331
            if (r1 == 0) goto L15
            r1 = r9
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1 r1 = (com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C00331) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1 r1 = new com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.result
            bg.a r2 = bg.a.f2840a
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L42
            if (r3 != r4) goto L3a
            int r7 = r1.I$1
            int r8 = r1.I$0
            java.lang.Object r3 = r1.L$1
            java.util.concurrent.ConcurrentLinkedQueue r3 = (java.util.concurrent.ConcurrentLinkedQueue) r3
            java.lang.Object r5 = r1.L$0
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r5 = (com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool) r5
            cf.n5.y(r9)
            r6 = r1
            r1 = r8
            r8 = r5
        L37:
            r5 = r3
            r3 = r6
            goto L6d
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            cf.n5.y(r9)
            r7.poolSize = r8
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.isInitialized
            r3 = 0
            boolean r9 = r9.compareAndSet(r3, r4)
            if (r9 != 0) goto L51
            return r0
        L51:
            r9 = r8
            r8 = r7
            r7 = r3
        L54:
            if (r7 >= r9) goto L74
            java.util.concurrent.ConcurrentLinkedQueue<com.unity3d.ads.adplayer.webviewpool.PoolEntry> r3 = r8.freshViews
            r1.L$0 = r8
            r1.L$1 = r3
            r1.I$0 = r9
            r1.I$1 = r7
            r1.label = r4
            java.lang.Object r5 = r8.createFreshEntry$unity_ads_defaultRelease(r1)
            if (r5 != r2) goto L69
            return r2
        L69:
            r6 = r1
            r1 = r9
            r9 = r5
            goto L37
        L6d:
            r5.offer(r9)
            int r7 = r7 + r4
            r9 = r1
            r1 = r3
            goto L54
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.initialize$suspendImpl(com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool, int, ag.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isHealthy(PoolEntry poolEntry, ag.c cVar) {
        C00341 c00341;
        if (cVar instanceof C00341) {
            c00341 = (C00341) cVar;
            int i4 = c00341.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00341.label = i4 - Integer.MIN_VALUE;
            } else {
                c00341 = new C00341(cVar);
            }
        } else {
            c00341 = new C00341(cVar);
        }
        Object objR = c00341.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = c00341.label;
        if (i10 == 0) {
            n5.y(objR);
            C00352 c00352 = new C00352(poolEntry, null);
            c00341.label = 1;
            objR = e0.R(500L, c00352, c00341);
            if (objR == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objR);
        }
        Boolean bool = (Boolean) objR;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.enqueueRecycled((com.unity3d.ads.adplayer.webviewpool.PoolEntry) r7, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object release$suspendImpl(com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r5, com.unity3d.ads.adplayer.webviewpool.PoolEntry r6, ag.c r7) {
        /*
            boolean r0 = r7 instanceof com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C00361
            if (r0 == 0) goto L13
            r0 = r7
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1 r0 = (com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C00361) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1 r0 = new com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            bg.a r1 = bg.a.f2840a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            cf.n5.y(r7)
            goto L56
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r5 = r0.L$0
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r5 = (com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool) r5
            cf.n5.y(r7)
            goto L48
        L3a:
            cf.n5.y(r7)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r5.resetEntry(r6, r0)
            if (r7 != r1) goto L48
            goto L55
        L48:
            com.unity3d.ads.adplayer.webviewpool.PoolEntry r7 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r7
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.enqueueRecycled(r7, r0)
            if (r5 != r1) goto L56
        L55:
            return r1
        L56:
            vf.r r5 = vf.r.f34459a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.release$suspendImpl(com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool, com.unity3d.ads.adplayer.webviewpool.PoolEntry, ag.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$resetClient$1] */
    public static Object resetEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, PoolEntry poolEntry, ag.c cVar) {
        C00371 c00371;
        AndroidWebViewPool androidWebViewPool2;
        s sVar;
        PoolEntry poolEntry2;
        AndroidWebViewPool androidWebViewPool3;
        AndroidWebViewClient androidWebViewClientCreateClient;
        y yVar;
        AnonymousClass4 anonymousClass4;
        PoolEntry poolEntry3;
        AndroidWebViewClient androidWebViewClient;
        if (cVar instanceof C00371) {
            c00371 = (C00371) cVar;
            int i4 = c00371.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00371.label = i4 - Integer.MIN_VALUE;
            } else {
                c00371 = androidWebViewPool.new C00371(cVar);
            }
        } else {
            c00371 = androidWebViewPool.new C00371(cVar);
        }
        Object obj = c00371.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = c00371.label;
        if (i10 == 0) {
            n5.y(obj);
            final t tVarA = e0.a();
            ?? r7 = new WebViewClientCompat() { // from class: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$resetClient$1
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    m.f(view, "view");
                    m.f(url, "url");
                    if (url.equals(AndroidWebViewClient.BLANK_PAGE)) {
                        ((t) tVarA).G(r.f34459a);
                    }
                }
            };
            y yVar2 = androidWebViewPool.mainDispatcher;
            C00382 c00382 = new C00382(poolEntry, r7, null);
            c00371.L$0 = androidWebViewPool;
            c00371.L$1 = poolEntry;
            c00371.L$2 = tVarA;
            c00371.label = 1;
            if (e0.P(yVar2, c00382, c00371) != aVar) {
                androidWebViewPool2 = androidWebViewPool;
                sVar = tVarA;
            }
            return aVar;
        }
        if (i10 == 1) {
            sVar = (s) c00371.L$2;
            poolEntry = (PoolEntry) c00371.L$1;
            androidWebViewPool2 = (AndroidWebViewPool) c00371.L$0;
            n5.y(obj);
        } else {
            if (i10 == 2) {
                poolEntry2 = (PoolEntry) c00371.L$1;
                androidWebViewPool3 = (AndroidWebViewPool) c00371.L$0;
                n5.y(obj);
                androidWebViewClientCreateClient = androidWebViewPool3.createClient();
                yVar = androidWebViewPool3.mainDispatcher;
                anonymousClass4 = new AnonymousClass4(poolEntry2, androidWebViewClientCreateClient, null);
                c00371.L$0 = poolEntry2;
                c00371.L$1 = androidWebViewClientCreateClient;
                c00371.label = 3;
                if (e0.P(yVar, anonymousClass4, c00371) != aVar) {
                    poolEntry3 = poolEntry2;
                    androidWebViewClient = androidWebViewClientCreateClient;
                }
                return aVar;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            androidWebViewClient = (AndroidWebViewClient) c00371.L$1;
            poolEntry3 = (PoolEntry) c00371.L$0;
            n5.y(obj);
        }
        return new PoolEntry(poolEntry3.getWebView(), androidWebViewClient);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(sVar, null);
        c00371.L$0 = androidWebViewPool2;
        c00371.L$1 = poolEntry;
        c00371.L$2 = null;
        c00371.label = 2;
        if (e0.R(500L, anonymousClass3, c00371) != aVar) {
            poolEntry2 = poolEntry;
            androidWebViewPool3 = androidWebViewPool2;
            androidWebViewClientCreateClient = androidWebViewPool3.createClient();
            yVar = androidWebViewPool3.mainDispatcher;
            anonymousClass4 = new AnonymousClass4(poolEntry2, androidWebViewClientCreateClient, null);
            c00371.L$0 = poolEntry2;
            c00371.L$1 = androidWebViewClientCreateClient;
            c00371.label = 3;
            if (e0.P(yVar, anonymousClass4, c00371) != aVar) {
                poolEntry3 = poolEntry2;
                androidWebViewClient = androidWebViewClientCreateClient;
                return new PoolEntry(poolEntry3.getWebView(), androidWebViewClient);
            }
        }
        return aVar;
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object acquireForShow(ag.c cVar) {
        return acquireForShow$suspendImpl(this, cVar);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object acquireFreshEntry(ag.c cVar) {
        return acquireFreshEntry$suspendImpl(this, cVar);
    }

    public Object createFreshEntry$unity_ads_defaultRelease(ag.c cVar) {
        return createFreshEntry$suspendImpl(this, cVar);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object enqueueRecycled(PoolEntry poolEntry, ag.c cVar) {
        return enqueueRecycled$suspendImpl(this, poolEntry, cVar);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object initialize(int i4, ag.c cVar) {
        return initialize$suspendImpl(this, i4, cVar);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object release(PoolEntry poolEntry, ag.c cVar) {
        return release$suspendImpl(this, poolEntry, cVar);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object resetEntry(PoolEntry poolEntry, ag.c cVar) {
        return resetEntry$suspendImpl(this, poolEntry, cVar);
    }
}
