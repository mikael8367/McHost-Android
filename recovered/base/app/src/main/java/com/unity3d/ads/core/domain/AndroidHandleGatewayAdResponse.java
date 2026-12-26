package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.domain.adload.WebViewLessLoadStrategy;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.OperativeEventErrorDataKt;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.m;
import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidHandleGatewayAdResponse implements HandleGatewayAdResponse {
    private final AdPlayerScope adPlayerScope;
    private final AdRepository adRepository;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final CampaignRepository campaignRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAdPlayer getAdPlayer;
    private final HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer;
    private final GetLatestWebViewConfiguration getLatestWebViewConfiguration;
    private final GetOperativeEventApi getOperativeEventApi;
    private final GetWebViewBridgeUseCase getWebViewBridge;
    private final AndroidGetWebViewContainerUseCase getWebViewContainerUseCase;
    private final PreShowWebViewStrategy preShowStrategy;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final WebViewLessLoadStrategy webViewLessLoadStrategy;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$cleanup$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", l = {371, 377}, m = "cleanup")
    public static final class AnonymousClass1 extends cg.c {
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
            return AndroidHandleGatewayAdResponse.this.cleanup(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", l = {110, 138, 152, ModuleDescriptor.MODULE_VERSION, 229, 287, 288, 300, 331, 337}, m = "invoke")
    public static final class C00621 extends cg.c {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C00621(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.invoke(null, null, null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2", f = "AndroidHandleGatewayAdResponse.kt", l = {218}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ c0 $adScope;
        final /* synthetic */ AdObject $eagerAdObject;
        final /* synthetic */ kg.e $loadWebView;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ String $webViewUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, c0 c0Var, kg.e eVar, ag.c cVar) {
            super(2, cVar);
            this.$eagerAdObject = adObject;
            this.$webViewUrl = str;
            this.$response = adResponse;
            this.$adScope = c0Var;
            this.$loadWebView = eVar;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass2(this.$eagerAdObject, this.$webViewUrl, this.$response, this.$adScope, this.$loadWebView, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                PreShowWebViewStrategy preShowWebViewStrategy = AndroidHandleGatewayAdResponse.this.preShowStrategy;
                AdObject adObject = this.$eagerAdObject;
                String str = this.$webViewUrl;
                AdResponseOuterClass.AdResponse adResponse = this.$response;
                c0 c0Var = this.$adScope;
                kg.e eVar = this.$loadWebView;
                this.label = 1;
                if (preShowWebViewStrategy.onLoadSuccess(adObject, str, adResponse, c0Var, eVar, this) == aVar) {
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
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3", f = "AndroidHandleGatewayAdResponse.kt", l = {295}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends cg.i implements kg.e {
        final /* synthetic */ kotlin.jvm.internal.c0 $adPlayer;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(kotlin.jvm.internal.c0 c0Var, ag.c cVar) {
            super(2, cVar);
            this.$adPlayer = c0Var;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$adPlayer, cVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kg.e
        public final Object invoke(AllowedPiiOuterClass.AllowedPii allowedPii, ag.c cVar) {
            return ((AnonymousClass3) create(allowedPii, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                AllowedPiiOuterClass.AllowedPii allowedPii = (AllowedPiiOuterClass.AllowedPii) this.L$0;
                AdPlayer adPlayer = (AdPlayer) this.$adPlayer.f26126a;
                byte[] byteArray = allowedPii.toByteArray();
                m.e(byteArray, "toByteArray(...)");
                this.label = 1;
                if (adPlayer.onAllowedPiiChange(byteArray, this) == aVar) {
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
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4", f = "AndroidHandleGatewayAdResponse.kt", l = {301, 302}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends cg.i implements kg.e {
        final /* synthetic */ kotlin.jvm.internal.c0 $adPlayer;
        final /* synthetic */ LoadEvent $loadEvent;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ AdObject $tmpAdObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AdObject adObject, LoadEvent loadEvent, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, kotlin.jvm.internal.c0 c0Var, ag.c cVar) {
            super(2, cVar);
            this.$tmpAdObject = adObject;
            this.$loadEvent = loadEvent;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = c0Var;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass4(this.$tmpAdObject, this.$loadEvent, this.$opportunityId, this.$response, this.$adPlayer, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
        
            if (r3.cleanup(r4, r5, r6, r7, r9) == r0) goto L15;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                cf.n5.y(r10)
                goto L54
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L18:
                cf.n5.y(r10)
                goto L30
            L1c:
                cf.n5.y(r10)
                com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse r10 = com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.this
                com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy r10 = com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.access$getPreShowStrategy$p(r10)
                com.unity3d.ads.core.data.model.AdObject r1 = r9.$tmpAdObject
                r9.label = r3
                java.lang.Object r10 = r10.onShowComplete(r1, r9)
                if (r10 != r0) goto L30
                goto L53
            L30:
                com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse r3 = com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.this
                java.lang.Error r4 = new java.lang.Error
                com.unity3d.ads.adplayer.model.LoadEvent r10 = r9.$loadEvent
                com.unity3d.ads.adplayer.model.LoadEvent$Error r10 = (com.unity3d.ads.adplayer.model.LoadEvent.Error) r10
                java.lang.String r10 = r10.getMessage()
                r4.<init>(r10)
                com.google.protobuf.ByteString r5 = r9.$opportunityId
                gatewayprotocol.v1.AdResponseOuterClass$AdResponse r6 = r9.$response
                kotlin.jvm.internal.c0 r10 = r9.$adPlayer
                java.lang.Object r10 = r10.f26126a
                r7 = r10
                com.unity3d.ads.adplayer.AdPlayer r7 = (com.unity3d.ads.adplayer.AdPlayer) r7
                r9.label = r2
                r8 = r9
                java.lang.Object r10 = com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.access$cleanup(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L54
            L53:
                return r0
            L54:
                vf.r r10 = vf.r.f34459a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass4) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5", f = "AndroidHandleGatewayAdResponse.kt", l = {320}, m = "invokeSuspend")
    public static final class AnonymousClass5 extends cg.i implements kg.e {
        final /* synthetic */ WebViewConfiguration $webviewConfiguration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(WebViewConfiguration webViewConfiguration, ag.c cVar) {
            super(2, cVar);
            this.$webviewConfiguration = webViewConfiguration;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass5(this.$webviewConfiguration, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                CacheWebViewAssets cacheWebViewAssets = AndroidHandleGatewayAdResponse.this.cacheWebViewAssets;
                WebViewConfiguration webViewConfiguration = this.$webviewConfiguration;
                this.label = 1;
                if (cacheWebViewAssets.invoke(webViewConfiguration, true, this) == aVar) {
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
            return ((AnonymousClass5) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$6", f = "AndroidHandleGatewayAdResponse.kt", l = {332, 333}, m = "invokeSuspend")
    public static final class AnonymousClass6 extends cg.i implements kg.e {
        final /* synthetic */ kotlin.jvm.internal.c0 $adPlayer;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ kotlin.jvm.internal.c0 $preShowAdObject;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ CancellationException $t;
        int label;
        final /* synthetic */ AndroidHandleGatewayAdResponse this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(kotlin.jvm.internal.c0 c0Var, AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse, CancellationException cancellationException, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, kotlin.jvm.internal.c0 c0Var2, ag.c cVar) {
            super(2, cVar);
            this.$preShowAdObject = c0Var;
            this.this$0 = androidHandleGatewayAdResponse;
            this.$t = cancellationException;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = c0Var2;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass6(this.$preShowAdObject, this.this$0, this.$t, this.$opportunityId, this.$response, this.$adPlayer, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r3.cleanup(r4, r5, r6, r7, r9) == r0) goto L17;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                cf.n5.y(r10)
                goto L4f
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L18:
                cf.n5.y(r10)
                goto L36
            L1c:
                cf.n5.y(r10)
                kotlin.jvm.internal.c0 r10 = r9.$preShowAdObject
                java.lang.Object r10 = r10.f26126a
                com.unity3d.ads.core.data.model.AdObject r10 = (com.unity3d.ads.core.data.model.AdObject) r10
                if (r10 == 0) goto L36
                com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse r1 = r9.this$0
                com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy r1 = com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.access$getPreShowStrategy$p(r1)
                r9.label = r3
                java.lang.Object r10 = r1.onShowComplete(r10, r9)
                if (r10 != r0) goto L36
                goto L4e
            L36:
                com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse r3 = r9.this$0
                java.util.concurrent.CancellationException r4 = r9.$t
                com.google.protobuf.ByteString r5 = r9.$opportunityId
                gatewayprotocol.v1.AdResponseOuterClass$AdResponse r6 = r9.$response
                kotlin.jvm.internal.c0 r10 = r9.$adPlayer
                java.lang.Object r10 = r10.f26126a
                r7 = r10
                com.unity3d.ads.adplayer.AdPlayer r7 = (com.unity3d.ads.adplayer.AdPlayer) r7
                r9.label = r2
                r8 = r9
                java.lang.Object r10 = com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.access$cleanup(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L4f
            L4e:
                return r0
            L4f:
                vf.r r10 = vf.r.f34459a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.AnonymousClass6.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass6) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$7", f = "AndroidHandleGatewayAdResponse.kt", l = {338, 339}, m = "invokeSuspend")
    public static final class AnonymousClass7 extends cg.i implements kg.e {
        final /* synthetic */ kotlin.jvm.internal.c0 $adPlayer;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ kotlin.jvm.internal.c0 $preShowAdObject;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ Throwable $t;
        int label;
        final /* synthetic */ AndroidHandleGatewayAdResponse this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(kotlin.jvm.internal.c0 c0Var, AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse, Throwable th2, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, kotlin.jvm.internal.c0 c0Var2, ag.c cVar) {
            super(2, cVar);
            this.$preShowAdObject = c0Var;
            this.this$0 = androidHandleGatewayAdResponse;
            this.$t = th2;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = c0Var2;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass7(this.$preShowAdObject, this.this$0, this.$t, this.$opportunityId, this.$response, this.$adPlayer, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r3.cleanup(r4, r5, r6, r7, r9) == r0) goto L17;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                cf.n5.y(r10)
                goto L4f
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L18:
                cf.n5.y(r10)
                goto L36
            L1c:
                cf.n5.y(r10)
                kotlin.jvm.internal.c0 r10 = r9.$preShowAdObject
                java.lang.Object r10 = r10.f26126a
                com.unity3d.ads.core.data.model.AdObject r10 = (com.unity3d.ads.core.data.model.AdObject) r10
                if (r10 == 0) goto L36
                com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse r1 = r9.this$0
                com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy r1 = com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.access$getPreShowStrategy$p(r1)
                r9.label = r3
                java.lang.Object r10 = r1.onShowComplete(r10, r9)
                if (r10 != r0) goto L36
                goto L4e
            L36:
                com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse r3 = r9.this$0
                java.lang.Throwable r4 = r9.$t
                com.google.protobuf.ByteString r5 = r9.$opportunityId
                gatewayprotocol.v1.AdResponseOuterClass$AdResponse r6 = r9.$response
                kotlin.jvm.internal.c0 r10 = r9.$adPlayer
                java.lang.Object r10 = r10.f26126a
                r7 = r10
                com.unity3d.ads.adplayer.AdPlayer r7 = (com.unity3d.ads.adplayer.AdPlayer) r7
                r9.label = r2
                r8 = r9
                java.lang.Object r10 = com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.access$cleanup(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L4f
            L4e:
                return r0
            L4f:
                vf.r r10 = vf.r.f34459a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.AnonymousClass7.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass7) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$loadUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", l = {347}, m = "loadUrl")
    public static final class C00631 extends cg.c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00631(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.loadUrl(null, null, null, this);
        }
    }

    public AndroidHandleGatewayAdResponse(AdRepository adRepository, AndroidGetWebViewContainerUseCase getWebViewContainerUseCase, GetWebViewBridgeUseCase getWebViewBridge, DeviceInfoRepository deviceInfoRepository, HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer, CampaignRepository campaignRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, GetLatestWebViewConfiguration getLatestWebViewConfiguration, AdPlayerScope adPlayerScope, GetAdPlayer getAdPlayer, CacheWebViewAssets cacheWebViewAssets, WebViewLessLoadStrategy webViewLessLoadStrategy, SessionRepository sessionRepository, PreShowWebViewStrategy preShowStrategy) {
        m.f(adRepository, "adRepository");
        m.f(getWebViewContainerUseCase, "getWebViewContainerUseCase");
        m.f(getWebViewBridge, "getWebViewBridge");
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(getHandleInvocationsFromAdViewer, "getHandleInvocationsFromAdViewer");
        m.f(campaignRepository, "campaignRepository");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(getOperativeEventApi, "getOperativeEventApi");
        m.f(getLatestWebViewConfiguration, "getLatestWebViewConfiguration");
        m.f(adPlayerScope, "adPlayerScope");
        m.f(getAdPlayer, "getAdPlayer");
        m.f(cacheWebViewAssets, "cacheWebViewAssets");
        m.f(webViewLessLoadStrategy, "webViewLessLoadStrategy");
        m.f(sessionRepository, "sessionRepository");
        m.f(preShowStrategy, "preShowStrategy");
        this.adRepository = adRepository;
        this.getWebViewContainerUseCase = getWebViewContainerUseCase;
        this.getWebViewBridge = getWebViewBridge;
        this.deviceInfoRepository = deviceInfoRepository;
        this.getHandleInvocationsFromAdViewer = getHandleInvocationsFromAdViewer;
        this.campaignRepository = campaignRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getLatestWebViewConfiguration = getLatestWebViewConfiguration;
        this.adPlayerScope = adPlayerScope;
        this.getAdPlayer = getAdPlayer;
        this.cacheWebViewAssets = cacheWebViewAssets;
        this.webViewLessLoadStrategy = webViewLessLoadStrategy;
        this.sessionRepository = sessionRepository;
        this.preShowStrategy = preShowStrategy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object cleanup(Throwable th2, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, AdPlayer adPlayer, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        String message;
        AdPlayer adPlayer2;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass2.label;
        r rVar = r.f34459a;
        if (i10 != 0) {
            if (i10 == 1) {
                adPlayer2 = (AdPlayer) anonymousClass2.L$0;
                n5.y(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return rVar;
        }
        n5.y(obj);
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setErrorType(OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED);
        Throwable cause = th2.getCause();
        if ((cause == null || (message = cause.getMessage()) == null) && (message = th2.getMessage()) == null) {
            message = "";
        }
        dsl_create.setMessage(message);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_LOAD_ERROR;
        ByteString trackingToken = adResponse.getTrackingToken();
        m.e(trackingToken, "getTrackingToken(...)");
        ByteString byteString2 = operativeEventErrorData_build.toByteString();
        m.e(byteString2, "toByteString(...)");
        adPlayer2 = adPlayer;
        anonymousClass2.L$0 = adPlayer2;
        anonymousClass2.label = 1;
        if (GetOperativeEventApi.invoke$default(getOperativeEventApi, operativeEventType, byteString, trackingToken, byteString2, null, null, anonymousClass2, 48, null) != aVar) {
        }
        return aVar;
        if (adPlayer2 != null) {
            anonymousClass2.L$0 = null;
            anonymousClass2.label = 2;
            if (adPlayer2.destroy(anonymousClass2) == aVar) {
                return aVar;
            }
        }
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object loadUrl(AdObject adObject, String str, WebViewContainer webViewContainer, ag.c cVar) {
        C00631 c00631;
        long jB;
        AdObject adObject2;
        AdObject adObject3;
        long j;
        Object objI;
        AdObject adObject4;
        if (cVar instanceof C00631) {
            c00631 = (C00631) cVar;
            int i4 = c00631.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00631.label = i4 - Integer.MIN_VALUE;
            } else {
                c00631 = new C00631(cVar);
            }
        } else {
            c00631 = new C00631(cVar);
        }
        Object obj = c00631.result;
        Object obj2 = bg.a.f2840a;
        int i10 = c00631.label;
        r rVar = r.f34459a;
        if (i10 == 0) {
            n5.y(obj);
            jB = tg.d.b();
            adObject2 = adObject;
            try {
                c00631.L$0 = adObject2;
                c00631.J$0 = jB;
                c00631.label = 1;
                if (webViewContainer.loadUrl(str, c00631) == obj2) {
                    return obj2;
                }
                adObject3 = adObject2;
                j = jB;
                adObject4 = adObject3;
                objI = rVar;
            } catch (Throwable th2) {
                th = th2;
                objI = n5.i(th);
                adObject4 = adObject2;
                j = jB;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c00631.J$0;
            adObject3 = (AdObject) c00631.L$0;
            try {
                n5.y(obj);
                adObject4 = adObject3;
                objI = rVar;
            } catch (Throwable th3) {
                th = th3;
                jB = j;
                adObject2 = adObject3;
                objI = n5.i(th);
                adObject4 = adObject2;
                j = jB;
            }
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, !(objI instanceof vf.h) ? DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_SUCCESS_TIME : DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_FAILURE_TIME, new Double(tg.a.g(tg.f.b(j), tg.c.MILLISECONDS)), (Map) null, (Map) null, adObject4, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        n5.y(objI);
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x03b5 A[Catch: all -> 0x03cb, CancellationException -> 0x03cf, TRY_LEAVE, TryCatch #94 {CancellationException -> 0x03cf, all -> 0x03cb, blocks: (B:112:0x03ad, B:114:0x03b5), top: B:604:0x03ad }] */
    /* JADX WARN: Code duplicated, block: B:120:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:121:0x03df A[Catch: all -> 0x0c70, CancellationException -> 0x0c76, TRY_ENTER, TRY_LEAVE, TryCatch #82 {CancellationException -> 0x0c76, all -> 0x0c70, blocks: (B:110:0x039e, B:125:0x0416, B:121:0x03df), top: B:627:0x039e }] */
    /* JADX WARN: Code duplicated, block: B:135:0x047a  */
    /* JADX WARN: Code duplicated, block: B:163:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:171:0x050d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0510  */
    /* JADX WARN: Code duplicated, block: B:176:0x0516 A[Catch: all -> 0x0502, CancellationException -> 0x0508, TRY_ENTER, TRY_LEAVE, TryCatch #69 {CancellationException -> 0x0508, all -> 0x0502, blocks: (B:165:0x04f7, B:176:0x0516), top: B:653:0x04f7 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x051f A[Catch: all -> 0x055e, CancellationException -> 0x0562, TRY_ENTER, TRY_LEAVE, TryCatch #89 {CancellationException -> 0x0562, all -> 0x055e, blocks: (B:174:0x0512, B:178:0x051f), top: B:614:0x0512 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0566  */
    /* JADX WARN: Code duplicated, block: B:198:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:210:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:213:0x05fd A[Catch: all -> 0x0613, CancellationException -> 0x061b, TRY_ENTER, TRY_LEAVE, TryCatch #84 {CancellationException -> 0x061b, blocks: (B:213:0x05fd, B:228:0x0637, B:236:0x067f, B:238:0x0683, B:240:0x0689), top: B:554:0x05fb }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0622 A[Catch: all -> 0x0613, CancellationException -> 0x0c50, TRY_ENTER, TRY_LEAVE, TryCatch #76 {CancellationException -> 0x0c50, blocks: (B:211:0x05f3, B:223:0x0622, B:231:0x0642, B:234:0x065f), top: B:552:0x05f3 }] */
    /* JADX WARN: Code duplicated, block: B:226:0x0634  */
    /* JADX WARN: Code duplicated, block: B:228:0x0637 A[Catch: all -> 0x0613, CancellationException -> 0x061b, TRY_ENTER, TRY_LEAVE, TryCatch #84 {CancellationException -> 0x061b, blocks: (B:213:0x05fd, B:228:0x0637, B:236:0x067f, B:238:0x0683, B:240:0x0689), top: B:554:0x05fb }] */
    /* JADX WARN: Code duplicated, block: B:233:0x065d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0683 A[Catch: CancellationException -> 0x061b, all -> 0x0763, TryCatch #31 {all -> 0x0763, blocks: (B:236:0x067f, B:238:0x0683, B:240:0x0689), top: B:543:0x067f }] */
    /* JADX WARN: Code duplicated, block: B:253:0x06cd A[Catch: all -> 0x071c, CancellationException -> 0x0722, TRY_LEAVE, TryCatch #76 {CancellationException -> 0x0722, all -> 0x071c, blocks: (B:251:0x06c7, B:253:0x06cd, B:261:0x0718), top: B:639:0x06c7 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x073b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:290:0x0759  */
    /* JADX WARN: Code duplicated, block: B:312:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:339:0x0857 A[Catch: all -> 0x085e, CancellationException -> 0x0861, TRY_ENTER, TRY_LEAVE, TryCatch #29 {all -> 0x085e, blocks: (B:339:0x0857, B:335:0x0830, B:293:0x0765), top: B:541:0x0765 }] */
    /* JADX WARN: Code duplicated, block: B:345:0x0864 A[Catch: all -> 0x0c38, CancellationException -> 0x0c3c, TRY_ENTER, TryCatch #105 {CancellationException -> 0x0c3c, all -> 0x0c38, blocks: (B:337:0x083d, B:346:0x0867, B:345:0x0864), top: B:584:0x083d }] */
    /* JADX WARN: Code duplicated, block: B:366:0x0968  */
    /* JADX WARN: Code duplicated, block: B:369:0x09db A[Catch: all -> 0x0948, CancellationException -> 0x0951, TRY_ENTER, TryCatch #99 {CancellationException -> 0x0951, all -> 0x0948, blocks: (B:355:0x0904, B:369:0x09db, B:371:0x09eb, B:375:0x0a01), top: B:595:0x08bd }] */
    /* JADX WARN: Code duplicated, block: B:388:0x0a60  */
    /* JADX WARN: Code duplicated, block: B:392:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:401:0x0ae2 A[Catch: all -> 0x0b87, CancellationException -> 0x0b8b, TRY_LEAVE, TryCatch #77 {CancellationException -> 0x0b8b, all -> 0x0b87, blocks: (B:399:0x0abf, B:401:0x0ae2), top: B:637:0x0abf }] */
    /* JADX WARN: Code duplicated, block: B:408:0x0b4a  */
    /* JADX WARN: Code duplicated, block: B:427:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:430:0x0bbb A[Catch: all -> 0x0b6b, CancellationException -> 0x0b6e, TryCatch #85 {CancellationException -> 0x0b6e, all -> 0x0b6b, blocks: (B:405:0x0b25, B:428:0x0b90, B:430:0x0bbb, B:431:0x0bc5, B:433:0x0bd5, B:440:0x0bee, B:435:0x0bdb, B:437:0x0be1, B:439:0x0be9), top: B:622:0x0ae0 }] */
    /* JADX WARN: Code duplicated, block: B:433:0x0bd5 A[Catch: all -> 0x0b6b, CancellationException -> 0x0b6e, TryCatch #85 {CancellationException -> 0x0b6e, all -> 0x0b6b, blocks: (B:405:0x0b25, B:428:0x0b90, B:430:0x0bbb, B:431:0x0bc5, B:433:0x0bd5, B:440:0x0bee, B:435:0x0bdb, B:437:0x0be1, B:439:0x0be9), top: B:622:0x0ae0 }] */
    /* JADX WARN: Code duplicated, block: B:435:0x0bdb A[Catch: all -> 0x0b6b, CancellationException -> 0x0b6e, TryCatch #85 {CancellationException -> 0x0b6e, all -> 0x0b6b, blocks: (B:405:0x0b25, B:428:0x0b90, B:430:0x0bbb, B:431:0x0bc5, B:433:0x0bd5, B:440:0x0bee, B:435:0x0bdb, B:437:0x0be1, B:439:0x0be9), top: B:622:0x0ae0 }] */
    /* JADX WARN: Code duplicated, block: B:527:0x0d44 A[PHI: r3
      0x0d44: PHI (r3v6 bg.a) = 
      (r3v7 bg.a)
      (r3v3 bg.a)
      (r3v15 bg.a)
      (r3v28 bg.a)
      (r3v33 bg.a)
      (r3v41 bg.a)
      (r3v63 bg.a)
      (r3v66 bg.a)
      (r3v72 bg.a)
      (r3v75 bg.a)
     binds: [B:526:0x0d42, B:107:0x038d, B:133:0x0476, B:196:0x05aa, B:248:0x06c1, B:310:0x07bd, B:386:0x0a5c, B:390:0x0a91, B:406:0x0b46, B:520:0x0cf8] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:543:0x067f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x0426 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x056e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x03ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x08bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x04f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x0d42, code lost:
    
        if (ug.e0.P(r1, r2, r7) == r3) goto L527;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v127, types: [com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy] */
    /* JADX WARN: Type inference failed for: r10v101 */
    /* JADX WARN: Type inference failed for: r10v103 */
    /* JADX WARN: Type inference failed for: r10v104 */
    /* JADX WARN: Type inference failed for: r10v105 */
    /* JADX WARN: Type inference failed for: r10v106 */
    /* JADX WARN: Type inference failed for: r10v107 */
    /* JADX WARN: Type inference failed for: r10v108 */
    /* JADX WARN: Type inference failed for: r10v109 */
    /* JADX WARN: Type inference failed for: r10v110 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v64 */
    /* JADX WARN: Type inference failed for: r10v65 */
    /* JADX WARN: Type inference failed for: r10v81 */
    /* JADX WARN: Type inference failed for: r10v83 */
    /* JADX WARN: Type inference failed for: r10v85 */
    /* JADX WARN: Type inference failed for: r10v87, types: [com.unity3d.ads.adplayer.model.LoadEvent] */
    /* JADX WARN: Type inference failed for: r10v88 */
    /* JADX WARN: Type inference failed for: r10v91 */
    /* JADX WARN: Type inference failed for: r10v93 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v55 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v20 */
    /* JADX WARN: Type inference failed for: r21v25 */
    /* JADX WARN: Type inference failed for: r21v26 */
    /* JADX WARN: Type inference failed for: r21v27 */
    /* JADX WARN: Type inference failed for: r21v31 */
    /* JADX WARN: Type inference failed for: r21v32 */
    /* JADX WARN: Type inference failed for: r21v33 */
    /* JADX WARN: Type inference failed for: r21v34 */
    /* JADX WARN: Type inference failed for: r21v35 */
    /* JADX WARN: Type inference failed for: r21v36 */
    /* JADX WARN: Type inference failed for: r21v37 */
    /* JADX WARN: Type inference failed for: r21v38 */
    /* JADX WARN: Type inference failed for: r21v39 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v115 */
    /* JADX WARN: Type inference failed for: r2v116 */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.unity3d.ads.core.domain.CacheWebViewAssets] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v53, types: [ag.h, ug.d0] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v99, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r46v1, types: [com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse] */
    /* JADX WARN: Type inference failed for: r48v12, types: [com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse] */
    /* JADX WARN: Type inference failed for: r48v13 */
    /* JADX WARN: Type inference failed for: r48v14 */
    /* JADX WARN: Type inference failed for: r48v15, types: [com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse] */
    /* JADX WARN: Type inference failed for: r49v12, types: [com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse] */
    /* JADX WARN: Type inference failed for: r4v46, types: [com.unity3d.ads.core.domain.adload.WebViewLessLoadStrategy] */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.unity3d.ads.core.domain.GetLatestWebViewConfiguration] */
    /* JADX WARN: Type inference failed for: r51v3, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r51v4 */
    /* JADX WARN: Type inference failed for: r51v5 */
    /* JADX WARN: Type inference failed for: r51v6, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r52v1, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r52v6, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r52v7, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v70 */
    /* JADX WARN: Type inference failed for: r6v77 */
    /* JADX WARN: Type inference failed for: r6v78 */
    /* JADX WARN: Type inference failed for: r6v79 */
    /* JADX WARN: Type inference failed for: r6v81, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r6v86 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v100, types: [ag.c, com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1] */
    /* JADX WARN: Type inference failed for: r7v101 */
    /* JADX WARN: Type inference failed for: r7v102 */
    /* JADX WARN: Type inference failed for: r7v103 */
    /* JADX WARN: Type inference failed for: r7v106 */
    /* JADX WARN: Type inference failed for: r7v107 */
    /* JADX WARN: Type inference failed for: r7v108 */
    /* JADX WARN: Type inference failed for: r7v109 */
    /* JADX WARN: Type inference failed for: r7v110 */
    /* JADX WARN: Type inference failed for: r7v111 */
    /* JADX WARN: Type inference failed for: r7v112 */
    /* JADX WARN: Type inference failed for: r7v113 */
    /* JADX WARN: Type inference failed for: r7v114 */
    /* JADX WARN: Type inference failed for: r7v115 */
    /* JADX WARN: Type inference failed for: r7v116 */
    /* JADX WARN: Type inference failed for: r7v117 */
    /* JADX WARN: Type inference failed for: r7v118 */
    /* JADX WARN: Type inference failed for: r7v119 */
    /* JADX WARN: Type inference failed for: r7v120 */
    /* JADX WARN: Type inference failed for: r7v121 */
    /* JADX WARN: Type inference failed for: r7v122 */
    /* JADX WARN: Type inference failed for: r7v123 */
    /* JADX WARN: Type inference failed for: r7v124 */
    /* JADX WARN: Type inference failed for: r7v125 */
    /* JADX WARN: Type inference failed for: r7v126 */
    /* JADX WARN: Type inference failed for: r7v127 */
    /* JADX WARN: Type inference failed for: r7v128 */
    /* JADX WARN: Type inference failed for: r7v129 */
    /* JADX WARN: Type inference failed for: r7v130 */
    /* JADX WARN: Type inference failed for: r7v131 */
    /* JADX WARN: Type inference failed for: r7v132 */
    /* JADX WARN: Type inference failed for: r7v133 */
    /* JADX WARN: Type inference failed for: r7v134 */
    /* JADX WARN: Type inference failed for: r7v135 */
    /* JADX WARN: Type inference failed for: r7v136 */
    /* JADX WARN: Type inference failed for: r7v137 */
    /* JADX WARN: Type inference failed for: r7v138 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [ag.c, com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56, types: [ag.c, com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1] */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75, types: [ag.c, com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1] */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81, types: [cg.c, com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1] */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v85 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v88 */
    /* JADX WARN: Type inference failed for: r7v89 */
    /* JADX WARN: Type inference failed for: r7v90 */
    /* JADX WARN: Type inference failed for: r7v91 */
    /* JADX WARN: Type inference failed for: r7v92, types: [ag.c, com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1] */
    /* JADX WARN: Type inference failed for: r7v93 */
    /* JADX WARN: Type inference failed for: r7v94 */
    /* JADX WARN: Type inference failed for: r7v97 */
    /* JADX WARN: Type inference failed for: r7v98 */
    /* JADX WARN: Type inference failed for: r7v99 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ag.c, com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v100 */
    /* JADX WARN: Type inference failed for: r9v101 */
    /* JADX WARN: Type inference failed for: r9v102 */
    /* JADX WARN: Type inference failed for: r9v103 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v35, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse] */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48, types: [gatewayprotocol.v1.AdResponseOuterClass$AdResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v54, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59 */
    /* JADX WARN: Type inference failed for: r9v60 */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v64 */
    /* JADX WARN: Type inference failed for: r9v65 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Type inference failed for: r9v69 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v70 */
    /* JADX WARN: Type inference failed for: r9v71 */
    /* JADX WARN: Type inference failed for: r9v72 */
    /* JADX WARN: Type inference failed for: r9v73 */
    /* JADX WARN: Type inference failed for: r9v74 */
    /* JADX WARN: Type inference failed for: r9v75 */
    /* JADX WARN: Type inference failed for: r9v76 */
    /* JADX WARN: Type inference failed for: r9v77 */
    /* JADX WARN: Type inference failed for: r9v78 */
    /* JADX WARN: Type inference failed for: r9v79 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v81 */
    /* JADX WARN: Type inference failed for: r9v82 */
    /* JADX WARN: Type inference failed for: r9v83 */
    /* JADX WARN: Type inference failed for: r9v84 */
    /* JADX WARN: Type inference failed for: r9v85 */
    /* JADX WARN: Type inference failed for: r9v86 */
    /* JADX WARN: Type inference failed for: r9v87 */
    /* JADX WARN: Type inference failed for: r9v88 */
    /* JADX WARN: Type inference failed for: r9v89 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference failed for: r9v90 */
    /* JADX WARN: Type inference failed for: r9v91 */
    /* JADX WARN: Type inference failed for: r9v92 */
    /* JADX WARN: Type inference failed for: r9v93 */
    /* JADX WARN: Type inference failed for: r9v94 */
    /* JADX WARN: Type inference failed for: r9v95 */
    /* JADX WARN: Type inference failed for: r9v96 */
    /* JADX WARN: Type inference failed for: r9v97 */
    /* JADX WARN: Type inference failed for: r9v98 */
    /* JADX WARN: Type inference failed for: r9v99 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unexpected iteration count in SwitchBreakVisitor. Please report as an issue */
    @Override // com.unity3d.ads.core.domain.HandleGatewayAdResponse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(com.unity3d.ads.UnityAdsLoadOptions r47, com.google.protobuf.ByteString r48, gatewayprotocol.v1.AdResponseOuterClass.AdResponse r49, android.content.Context r50, java.lang.String r51, gatewayprotocol.v1.DiagnosticEventRequestOuterClass.DiagnosticAdType r52, boolean r53, boolean r54, ag.c r55) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse.invoke(com.unity3d.ads.UnityAdsLoadOptions, com.google.protobuf.ByteString, gatewayprotocol.v1.AdResponseOuterClass$AdResponse, android.content.Context, java.lang.String, gatewayprotocol.v1.DiagnosticEventRequestOuterClass$DiagnosticAdType, boolean, boolean, ag.c):java.lang.Object");
    }
}
