package com.unity3d.ads.core.domain.adload;

import bg.a;
import cf.n5;
import cg.c;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m;
import tg.d;
import tg.f;
import ug.c0;
import ug.e0;
import ug.s;
import ug.t;
import ug.x1;
import vf.g;
import vf.r;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class EagerPreloadOnLoadStrategy implements PreShowWebViewStrategy {
    private final ConcurrentHashMap<ByteString, s> deferreds;
    private final AndroidGetWebViewContainerUseCase getWebViewContainer;
    private final Logger logger;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", l = {107, 109, 117}, m = "acquireForShow")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EagerPreloadOnLoadStrategy.this.acquireForShow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME_VALUE, 79, 89}, m = "onLoadSuccess")
    public static final class C00761 extends c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00761(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EagerPreloadOnLoadStrategy.this.onLoadSuccess(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$4", f = "EagerPreloadOnLoadStrategy.kt", l = {89}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends i implements kg.e {
        final /* synthetic */ AndroidWebViewContainer $container;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AndroidWebViewContainer androidWebViewContainer, ag.c cVar) {
            super(2, cVar);
            this.$container = androidWebViewContainer;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass4(this.$container, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                AndroidWebViewContainer androidWebViewContainer = this.$container;
                this.label = 1;
                if (androidWebViewContainer.destroy(this) == aVar) {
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
            return ((AnonymousClass4) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onShowComplete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", l = {124, 124}, m = "onShowComplete")
    public static final class C00771 extends c {
        int label;
        /* synthetic */ Object result;

        public C00771(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EagerPreloadOnLoadStrategy.this.onShowComplete(null, this);
        }
    }

    public EagerPreloadOnLoadStrategy(AndroidGetWebViewContainerUseCase getWebViewContainer, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        m.f(getWebViewContainer, "getWebViewContainer");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(logger, "logger");
        this.getWebViewContainer = getWebViewContainer;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.deferreds = new ConcurrentHashMap<>();
    }

    private final void reportPreloadFailure(AdObject adObject, tg.e eVar, String str, String str2, Throwable th2) {
        this.logger.error(com.google.android.recaptcha.internal.a.l("Eager WebView preload failed (", str, "): ", str2), th2);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_eager_preshow_preload_failure_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), z.p0(new g("reason", str), new g("reason_debug", str2)), (Map) null, adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
    }

    public static /* synthetic */ void reportPreloadFailure$default(EagerPreloadOnLoadStrategy eagerPreloadOnLoadStrategy, AdObject adObject, tg.e eVar, String str, String str2, Throwable th2, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            th2 = null;
        }
        eagerPreloadOnLoadStrategy.reportPreloadFailure(adObject, eVar, str, str2, th2);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r11 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a0, code lost:
    
        if (r11 == r1) goto L40;
     */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object acquireForShow(ug.c0 r9, com.unity3d.ads.core.data.model.AdObject r10, ag.c r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1 r0 = (com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1 r0 = new com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            bg.a r1 = bg.a.f2840a
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            cf.n5.y(r11)
            goto La3
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            java.lang.Object r9 = r0.L$2
            ug.s r9 = (ug.s) r9
            java.lang.Object r10 = r0.L$1
            com.unity3d.ads.core.data.model.AdObject r10 = (com.unity3d.ads.core.data.model.AdObject) r10
            java.lang.Object r2 = r0.L$0
            ug.c0 r2 = (ug.c0) r2
            cf.n5.y(r11)     // Catch: java.lang.Throwable -> L47
            goto L88
        L47:
            r10 = move-exception
            goto Lb1
        L4a:
            cf.n5.y(r11)
            goto L6a
        L4e:
            cf.n5.y(r11)
            java.util.concurrent.ConcurrentHashMap<com.google.protobuf.ByteString, ug.s> r11 = r8.deferreds
            com.google.protobuf.ByteString r2 = r10.getOpportunityId()
            java.lang.Object r11 = r11.remove(r2)
            ug.s r11 = (ug.s) r11
            if (r11 != 0) goto L72
            com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase r11 = r8.getWebViewContainer
            r0.label = r5
            java.lang.Object r11 = r11.invoke(r9, r10, r0)
            if (r11 != r1) goto L6a
            goto La2
        L6a:
            com.unity3d.ads.adplayer.AndroidWebViewContainer r11 = (com.unity3d.ads.adplayer.AndroidWebViewContainer) r11
            com.unity3d.ads.core.domain.adload.WebViewContainerResult$OnDemand r9 = new com.unity3d.ads.core.domain.adload.WebViewContainerResult$OnDemand
            r9.<init>(r11)
            return r9
        L72:
            r0.L$0 = r9     // Catch: java.lang.Throwable -> Laf
            r0.L$1 = r10     // Catch: java.lang.Throwable -> Laf
            r0.L$2 = r11     // Catch: java.lang.Throwable -> Laf
            r0.label = r4     // Catch: java.lang.Throwable -> Laf
            r2 = r11
            ug.t r2 = (ug.t) r2     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r2 = r2.m(r0)     // Catch: java.lang.Throwable -> Lab
            if (r2 != r1) goto L84
            goto La2
        L84:
            r7 = r2
            r2 = r9
            r9 = r11
            r11 = r7
        L88:
            com.unity3d.ads.core.domain.adload.WebViewContainerResult$FullyPreloaded r11 = (com.unity3d.ads.core.domain.adload.WebViewContainerResult.FullyPreloaded) r11     // Catch: java.lang.Throwable -> L47
            ug.t r9 = (ug.t) r9
            r9.G(r6)
            if (r11 == 0) goto L92
            return r11
        L92:
            com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase r9 = r8.getWebViewContainer
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r11 = r9.invoke(r2, r10, r0)
            if (r11 != r1) goto La3
        La2:
            return r1
        La3:
            com.unity3d.ads.adplayer.AndroidWebViewContainer r11 = (com.unity3d.ads.adplayer.AndroidWebViewContainer) r11
            com.unity3d.ads.core.domain.adload.WebViewContainerResult$OnDemand r9 = new com.unity3d.ads.core.domain.adload.WebViewContainerResult$OnDemand
            r9.<init>(r11)
            return r9
        Lab:
            r9 = move-exception
            r10 = r9
        Lad:
            r9 = r11
            goto Lb1
        Laf:
            r10 = move-exception
            goto Lad
        Lb1:
            ug.t r9 = (ug.t) r9
            r9.G(r6)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.acquireForShow(ug.c0, com.unity3d.ads.core.data.model.AdObject, ag.c):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onAdExpired(AdObject adObject, ag.c cVar) throws Throwable {
        Object objOnShowComplete = onShowComplete(adObject, cVar);
        return objOnShowComplete == a.f2840a ? objOnShowComplete : r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x0144  */
    /* JADX WARN: Code duplicated, block: B:75:0x014b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x016c  */
    /* JADX WARN: Code duplicated, block: B:82:0x016e  */
    /* JADX WARN: Code duplicated, block: B:84:0x018c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01de  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x0208  */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, c0 c0Var, kg.e eVar, ag.c cVar) throws Throwable {
        C00761 c00761;
        s sVarA;
        long jB;
        kg.e eVar2;
        AdObject adObject2;
        s sVar;
        Object objI;
        Throwable thB;
        AndroidWebViewContainer androidWebViewContainer;
        AdObject adObject3;
        long j;
        String message;
        Object objI2;
        Throwable thB2;
        AdPlayer adPlayerComponent1;
        WebViewBridge webViewBridgeComponent2;
        LoadEvent loadEventComponent3;
        AdObject adObject4;
        x1 x1Var;
        AnonymousClass4 anonymousClass4;
        x1 x1Var2;
        EagerPreloadOnLoadStrategy$onLoadSuccess$3$1 eagerPreloadOnLoadStrategy$onLoadSuccess$3$1;
        Throwable th2;
        long j10;
        AdObject adObject5;
        String message2;
        AdObject adObject6 = adObject;
        if (cVar instanceof C00761) {
            c00761 = (C00761) cVar;
            int i4 = c00761.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00761.label = i4 - Integer.MIN_VALUE;
            } else {
                c00761 = new C00761(cVar);
            }
        } else {
            c00761 = new C00761(cVar);
        }
        Object objInvoke = c00761.result;
        a aVar = a.f2840a;
        int i10 = c00761.label;
        r rVar = r.f34459a;
        try {
            if (i10 == 0) {
                n5.y(objInvoke);
                sVarA = e0.a();
                this.deferreds.put(adObject6.getOpportunityId(), sVarA);
                jB = d.b();
                try {
                    AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = this.getWebViewContainer;
                    c00761.L$0 = adObject6;
                    eVar2 = eVar;
                    try {
                        c00761.L$1 = eVar2;
                        c00761.L$2 = sVarA;
                        c00761.J$0 = jB;
                        c00761.label = 1;
                        objInvoke = androidGetWebViewContainerUseCase.invoke(c0Var, adObject6, c00761);
                        if (objInvoke != aVar) {
                            adObject2 = adObject6;
                            sVar = sVarA;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        objI = n5.i(th);
                        adObject2 = adObject6;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    eVar2 = eVar;
                }
                return aVar;
            }
            if (i10 == 1) {
                jB = c00761.J$0;
                sVar = (s) c00761.L$2;
                kg.e eVar3 = (kg.e) c00761.L$1;
                adObject2 = (AdObject) c00761.L$0;
                try {
                    n5.y(objInvoke);
                    eVar2 = eVar3;
                } catch (Throwable th5) {
                    th = th5;
                    eVar2 = eVar3;
                    sVarA = sVar;
                    adObject6 = adObject2;
                    objI = n5.i(th);
                    adObject2 = adObject6;
                    thB = vf.i.b(objI);
                    if (thB != null) {
                        this.deferreds.remove(adObject2.getOpportunityId());
                        ((t) sVarA).G(null);
                        if (!(thB instanceof CancellationException)) {
                            throw thB;
                        }
                        f fVar = new f(jB);
                        message = thB.getMessage();
                        if (message == null) {
                            message = thB.toString();
                        }
                        reportPreloadFailure(adObject2, fVar, "create_container", message, thB);
                        return rVar;
                    }
                    n5.y(objI);
                    androidWebViewContainer = (AndroidWebViewContainer) objI;
                    try {
                        c00761.L$0 = adObject2;
                        c00761.L$1 = sVarA;
                        c00761.L$2 = androidWebViewContainer;
                        c00761.J$0 = jB;
                        c00761.label = 2;
                        objInvoke = eVar2.invoke(androidWebViewContainer, c00761);
                        if (objInvoke != aVar) {
                            long j11 = jB;
                            adObject3 = adObject2;
                            j = j11;
                            objI2 = (PreloadedWebView) objInvoke;
                            thB2 = vf.i.b(objI2);
                            if (thB2 == null) {
                                n5.y(objI2);
                                PreloadedWebView preloadedWebView = (PreloadedWebView) objI2;
                                adPlayerComponent1 = preloadedWebView.component1();
                                webViewBridgeComponent2 = preloadedWebView.component2();
                                loadEventComponent3 = preloadedWebView.component3();
                                if (!((t) sVarA).G(new WebViewContainerResult.FullyPreloaded(androidWebViewContainer, adPlayerComponent1, webViewBridgeComponent2, loadEventComponent3))) {
                                    x1Var = x1.f33620a;
                                    anonymousClass4 = new AnonymousClass4(androidWebViewContainer, null);
                                    c00761.L$0 = null;
                                    c00761.L$1 = null;
                                    c00761.L$2 = null;
                                    c00761.label = 4;
                                    if (e0.P(x1Var, anonymousClass4, c00761) != aVar) {
                                    }
                                } else if (loadEventComponent3 instanceof LoadEvent.Error) {
                                    StringBuilder sb2 = new StringBuilder();
                                    LoadEvent.Error error = (LoadEvent.Error) loadEventComponent3;
                                    sb2.append(error.getMessage());
                                    sb2.append(" (code=");
                                    sb2.append(error.getErrorCode());
                                    sb2.append(')');
                                    AdObject adObject7 = adObject3;
                                    reportPreloadFailure$default(this, adObject7, new f(j), "load_event_error", sb2.toString(), null, 16, null);
                                } else {
                                    adObject4 = adObject3;
                                    if (!m.a(loadEventComponent3, LoadEvent.Completed.INSTANCE)) {
                                        throw new bb.m(false);
                                    }
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_eager_preshow_preload_success_time", new Double(com.google.android.recaptcha.internal.a.b(j)), (Map) null, (Map) null, adObject4, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                                }
                                return rVar;
                            }
                            ((t) sVarA).G(null);
                            x1Var2 = x1.f33620a;
                            eagerPreloadOnLoadStrategy$onLoadSuccess$3$1 = new EagerPreloadOnLoadStrategy$onLoadSuccess$3$1(androidWebViewContainer, null);
                            c00761.L$0 = adObject3;
                            c00761.L$1 = thB2;
                            c00761.L$2 = null;
                            c00761.J$0 = j;
                            c00761.label = 3;
                            if (e0.P(x1Var2, eagerPreloadOnLoadStrategy$onLoadSuccess$3$1, c00761) != aVar) {
                                th2 = thB2;
                                j10 = j;
                                adObject5 = adObject3;
                                if (th2 instanceof CancellationException) {
                                    throw th2;
                                }
                                f fVar2 = new f(j10);
                                message2 = th2.getMessage();
                                if (message2 == null) {
                                    message2 = th2.toString();
                                }
                                reportPreloadFailure(adObject5, fVar2, "load_webview", message2, th2);
                                return rVar;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        long j12 = jB;
                        adObject3 = adObject2;
                        j = j12;
                        objI2 = n5.i(th);
                    }
                    return aVar;
                }
            } else {
                if (i10 == 2) {
                    j = c00761.J$0;
                    androidWebViewContainer = (AndroidWebViewContainer) c00761.L$2;
                    sVarA = (s) c00761.L$1;
                    adObject3 = (AdObject) c00761.L$0;
                    try {
                        n5.y(objInvoke);
                        objI2 = (PreloadedWebView) objInvoke;
                    } catch (Throwable th7) {
                        th = th7;
                        objI2 = n5.i(th);
                    }
                    thB2 = vf.i.b(objI2);
                    if (thB2 == null) {
                        n5.y(objI2);
                        PreloadedWebView preloadedWebView2 = (PreloadedWebView) objI2;
                        adPlayerComponent1 = preloadedWebView2.component1();
                        webViewBridgeComponent2 = preloadedWebView2.component2();
                        loadEventComponent3 = preloadedWebView2.component3();
                        if (!((t) sVarA).G(new WebViewContainerResult.FullyPreloaded(androidWebViewContainer, adPlayerComponent1, webViewBridgeComponent2, loadEventComponent3))) {
                            x1Var = x1.f33620a;
                            anonymousClass4 = new AnonymousClass4(androidWebViewContainer, null);
                            c00761.L$0 = null;
                            c00761.L$1 = null;
                            c00761.L$2 = null;
                            c00761.label = 4;
                            if (e0.P(x1Var, anonymousClass4, c00761) != aVar) {
                            }
                        } else if (loadEventComponent3 instanceof LoadEvent.Error) {
                            StringBuilder sb3 = new StringBuilder();
                            LoadEvent.Error error2 = (LoadEvent.Error) loadEventComponent3;
                            sb3.append(error2.getMessage());
                            sb3.append(" (code=");
                            sb3.append(error2.getErrorCode());
                            sb3.append(')');
                            AdObject adObject8 = adObject3;
                            reportPreloadFailure$default(this, adObject8, new f(j), "load_event_error", sb3.toString(), null, 16, null);
                        } else {
                            adObject4 = adObject3;
                            if (!m.a(loadEventComponent3, LoadEvent.Completed.INSTANCE)) {
                                throw new bb.m(false);
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_eager_preshow_preload_success_time", new Double(com.google.android.recaptcha.internal.a.b(j)), (Map) null, (Map) null, adObject4, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                        }
                        return rVar;
                    }
                    ((t) sVarA).G(null);
                    x1Var2 = x1.f33620a;
                    eagerPreloadOnLoadStrategy$onLoadSuccess$3$1 = new EagerPreloadOnLoadStrategy$onLoadSuccess$3$1(androidWebViewContainer, null);
                    c00761.L$0 = adObject3;
                    c00761.L$1 = thB2;
                    c00761.L$2 = null;
                    c00761.J$0 = j;
                    c00761.label = 3;
                    if (e0.P(x1Var2, eagerPreloadOnLoadStrategy$onLoadSuccess$3$1, c00761) != aVar) {
                        th2 = thB2;
                        j10 = j;
                        adObject5 = adObject3;
                    }
                    return aVar;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(objInvoke);
                    return rVar;
                }
                j10 = c00761.J$0;
                th2 = (Throwable) c00761.L$1;
                adObject5 = (AdObject) c00761.L$0;
                n5.y(objInvoke);
            }
            if (th2 instanceof CancellationException) {
                throw th2;
            }
            f fVar3 = new f(j10);
            message2 = th2.getMessage();
            if (message2 == null) {
                message2 = th2.toString();
            }
            reportPreloadFailure(adObject5, fVar3, "load_webview", message2, th2);
            return rVar;
            objI = (AndroidWebViewContainer) objInvoke;
            sVarA = sVar;
        } catch (Throwable th8) {
            th = th8;
            sVarA = sVar;
            adObject6 = adObject2;
            objI = n5.i(th);
            adObject2 = adObject6;
        }
        thB = vf.i.b(objI);
        if (thB != null) {
            this.deferreds.remove(adObject2.getOpportunityId());
            ((t) sVarA).G(null);
            if (!(thB instanceof CancellationException)) {
                throw thB;
            }
            f fVar4 = new f(jB);
            message = thB.getMessage();
            if (message == null) {
                message = thB.toString();
            }
            reportPreloadFailure(adObject2, fVar4, "create_container", message, thB);
            return rVar;
        }
        n5.y(objI);
        androidWebViewContainer = (AndroidWebViewContainer) objI;
        c00761.L$0 = adObject2;
        c00761.L$1 = sVarA;
        c00761.L$2 = androidWebViewContainer;
        c00761.J$0 = jB;
        c00761.label = 2;
        objInvoke = eVar2.invoke(androidWebViewContainer, c00761);
        if (objInvoke != aVar) {
            long j13 = jB;
            adObject3 = adObject2;
            j = j13;
            objI2 = (PreloadedWebView) objInvoke;
            thB2 = vf.i.b(objI2);
            if (thB2 == null) {
                n5.y(objI2);
                PreloadedWebView preloadedWebView3 = (PreloadedWebView) objI2;
                adPlayerComponent1 = preloadedWebView3.component1();
                webViewBridgeComponent2 = preloadedWebView3.component2();
                loadEventComponent3 = preloadedWebView3.component3();
                if (!((t) sVarA).G(new WebViewContainerResult.FullyPreloaded(androidWebViewContainer, adPlayerComponent1, webViewBridgeComponent2, loadEventComponent3))) {
                    x1Var = x1.f33620a;
                    anonymousClass4 = new AnonymousClass4(androidWebViewContainer, null);
                    c00761.L$0 = null;
                    c00761.L$1 = null;
                    c00761.L$2 = null;
                    c00761.label = 4;
                    if (e0.P(x1Var, anonymousClass4, c00761) != aVar) {
                    }
                } else if (loadEventComponent3 instanceof LoadEvent.Error) {
                    StringBuilder sb4 = new StringBuilder();
                    LoadEvent.Error error3 = (LoadEvent.Error) loadEventComponent3;
                    sb4.append(error3.getMessage());
                    sb4.append(" (code=");
                    sb4.append(error3.getErrorCode());
                    sb4.append(')');
                    AdObject adObject9 = adObject3;
                    reportPreloadFailure$default(this, adObject9, new f(j), "load_event_error", sb4.toString(), null, 16, null);
                } else {
                    adObject4 = adObject3;
                    if (!m.a(loadEventComponent3, LoadEvent.Completed.INSTANCE)) {
                        throw new bb.m(false);
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_eager_preshow_preload_success_time", new Double(com.google.android.recaptcha.internal.a.b(j)), (Map) null, (Map) null, adObject4, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
                }
                return rVar;
            }
            ((t) sVarA).G(null);
            x1Var2 = x1.f33620a;
            eagerPreloadOnLoadStrategy$onLoadSuccess$3$1 = new EagerPreloadOnLoadStrategy$onLoadSuccess$3$1(androidWebViewContainer, null);
            c00761.L$0 = adObject3;
            c00761.L$1 = thB2;
            c00761.L$2 = null;
            c00761.J$0 = j;
            c00761.label = 3;
            if (e0.P(x1Var2, eagerPreloadOnLoadStrategy$onLoadSuccess$3$1, c00761) != aVar) {
                th2 = thB2;
                j10 = j;
                adObject5 = adObject3;
                if (th2 instanceof CancellationException) {
                    throw th2;
                }
                f fVar5 = new f(j10);
                message2 = th2.getMessage();
                if (message2 == null) {
                    message2 = th2.toString();
                }
                reportPreloadFailure(adObject5, fVar5, "load_webview", message2, th2);
                return rVar;
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onShowComplete(AdObject adObject, ag.c cVar) throws Throwable {
        C00771 c00771;
        WebViewContainerResult.FullyPreloaded fullyPreloaded;
        AndroidWebViewContainer container;
        if (cVar instanceof C00771) {
            c00771 = (C00771) cVar;
            int i4 = c00771.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00771.label = i4 - Integer.MIN_VALUE;
            } else {
                c00771 = new C00771(cVar);
            }
        } else {
            c00771 = new C00771(cVar);
        }
        Object objM = c00771.result;
        a aVar = a.f2840a;
        int i10 = c00771.label;
        r rVar = r.f34459a;
        if (i10 != 0) {
            if (i10 == 1) {
                n5.y(objM);
                fullyPreloaded = (WebViewContainerResult.FullyPreloaded) objM;
                if (fullyPreloaded != null && (container = fullyPreloaded.getContainer()) != null) {
                    c00771.label = 2;
                    if (container.destroy(c00771) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objM);
            }
            return rVar;
        }
        n5.y(objM);
        s sVarRemove = this.deferreds.remove(adObject.getOpportunityId());
        if (sVarRemove == null) {
            return rVar;
        }
        t tVar = (t) sVarRemove;
        if (!tVar.G(null)) {
            c00771.label = 1;
            objM = tVar.m(c00771);
            if (objM != aVar) {
                fullyPreloaded = (WebViewContainerResult.FullyPreloaded) objM;
                if (fullyPreloaded != null) {
                    c00771.label = 2;
                    if (container.destroy(c00771) == aVar) {
                    }
                }
            }
            return aVar;
        }
        return rVar;
    }
}
