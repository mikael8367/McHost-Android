package com.unity3d.ads.core.domain;

import android.content.Context;
import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidShowOptions;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AccelerometerRepository;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.extensions.JSONObjectExtensionsKt;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import vf.r;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidShow implements Show {
    private final AccelerometerRepository accelerometerRepository;
    private final AdRepository adRepository;
    private final Context context;
    private final GameServerIdReader gameServerIdReader;
    private final HandleGatewayAdResponse handleGatewayAdResponse;
    private final PreShowWebViewStrategy preShowStrategy;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final ValidateExtrasSize validateExtrasSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1", f = "AndroidShow.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE, 107}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends cg.i implements kg.e {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ UnityAdsShowOptions $showOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AndroidShow this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$4", f = "AndroidShow.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass4 extends cg.i implements kg.e {
            final /* synthetic */ c0 $ad;
            final /* synthetic */ AdObject $adObject;
            final /* synthetic */ AdPlayer $adPlayer;
            final /* synthetic */ boolean $isFullscreenShow;
            final /* synthetic */ UnityAdsShowOptions $showOptions;
            int label;
            final /* synthetic */ AndroidShow this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(AdPlayer adPlayer, c0 c0Var, AndroidShow androidShow, AdObject adObject, boolean z2, UnityAdsShowOptions unityAdsShowOptions, ag.c cVar) {
                super(2, cVar);
                this.$adPlayer = adPlayer;
                this.$ad = c0Var;
                this.this$0 = androidShow;
                this.$adObject = adObject;
                this.$isFullscreenShow = z2;
                this.$showOptions = unityAdsShowOptions;
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                return new AnonymousClass4(this.$adPlayer, this.$ad, this.this$0, this.$adObject, this.$isFullscreenShow, this.$showOptions, cVar);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                JSONObject data;
                bg.a aVar = bg.a.f2840a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                if (!((Boolean) this.$adPlayer.getWebViewContainer().isRenderProcessGone().getValue()).booleanValue()) {
                    AdObject adObject = (AdObject) this.$ad.f26126a;
                    GameServerIdReader gameServerIdReader = this.this$0.gameServerIdReader;
                    Object playerServerId = ((AdObject) this.$ad.f26126a).getPlayerServerId();
                    Object obj2 = gameServerIdReader.getJsonStorage().get(gameServerIdReader.getKey());
                    if (obj2 != null) {
                        if (!(obj2 instanceof String)) {
                            obj2 = playerServerId;
                        }
                        if (obj2 != null) {
                            playerServerId = obj2;
                        }
                    }
                    if (gameServerIdReader.getJsonStorage().get(gameServerIdReader.getKey()) != null) {
                        gameServerIdReader.getJsonStorage().delete(gameServerIdReader.getKey());
                    }
                    adObject.setPlayerServerId((String) playerServerId);
                    ((h1) this.$adObject.getState()).j(AdObjectState.SHOWING);
                    if (this.$isFullscreenShow) {
                        this.this$0.accelerometerRepository.start();
                    }
                    AdPlayer adPlayer = this.$adPlayer;
                    UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                    adPlayer.show(new AndroidShowOptions((unityAdsShowOptions == null || (data = unityAdsShowOptions.getData()) == null) ? null : JSONObjectExtensionsKt.toBuiltInMap(data), ((AdObject) this.$ad.f26126a).getPlacementId(), ((AdObject) this.$ad.f26126a).isOfferwallAd(), ((AdObject) this.$ad.f26126a).getOfferwallPlacementName()));
                }
                return r.f34459a;
            }

            @Override // kg.e
            public final Object invoke(xg.h hVar, ag.c cVar) {
                return ((AnonymousClass4) create(hVar, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$5", f = "AndroidShow.kt", l = {101}, m = "invokeSuspend")
        public static final class AnonymousClass5 extends cg.i implements kg.f {
            final /* synthetic */ c0 $ad;
            final /* synthetic */ AdObject $adObject;
            final /* synthetic */ boolean $isFullscreenShow;
            final /* synthetic */ ByteString $opportunityId;
            int label;
            final /* synthetic */ AndroidShow this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(boolean z2, AndroidShow androidShow, AdObject adObject, ByteString byteString, c0 c0Var, ag.c cVar) {
                super(3, cVar);
                this.$isFullscreenShow = z2;
                this.this$0 = androidShow;
                this.$adObject = adObject;
                this.$opportunityId = byteString;
                this.$ad = c0Var;
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                bg.a aVar = bg.a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    if (this.$isFullscreenShow) {
                        this.this$0.accelerometerRepository.stop();
                    }
                    ((h1) this.$adObject.getState()).j(AdObjectState.COMPLETED);
                    this.this$0.adRepository.removeAd(this.$opportunityId);
                    PreShowWebViewStrategy preShowWebViewStrategy = this.this$0.preShowStrategy;
                    AdObject adObject = (AdObject) this.$ad.f26126a;
                    this.label = 1;
                    if (preShowWebViewStrategy.onShowComplete(adObject, this) == aVar) {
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

            @Override // kg.f
            public final Object invoke(xg.h hVar, Throwable th2, ag.c cVar) {
                return new AnonymousClass5(this.$isFullscreenShow, this.this$0, this.$adObject, this.$opportunityId, this.$ad, cVar).invokeSuspend(r.f34459a);
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidShow$invoke$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.core.domain.AndroidShow$invoke$1$6", f = "AndroidShow.kt", l = {104}, m = "invokeSuspend")
        public static final class AnonymousClass6 extends cg.i implements kg.f {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            public AnonymousClass6(ag.c cVar) {
                super(3, cVar);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                ShowEvent showEvent;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    xg.h hVar = (xg.h) this.L$0;
                    ShowEvent showEvent2 = (ShowEvent) this.L$1;
                    this.L$0 = showEvent2;
                    this.label = 1;
                    if (hVar.emit(showEvent2, this) == aVar) {
                        return aVar;
                    }
                    showEvent = showEvent2;
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    showEvent = (ShowEvent) this.L$0;
                    n5.y(obj);
                }
                return Boolean.valueOf(((showEvent instanceof ShowEvent.Completed) || (showEvent instanceof ShowEvent.Error)) ? false : true);
            }

            @Override // kg.f
            public final Object invoke(xg.h hVar, ShowEvent showEvent, ag.c cVar) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(cVar);
                anonymousClass6.L$0 = hVar;
                anonymousClass6.L$1 = showEvent;
                return anonymousClass6.invokeSuspend(r.f34459a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdObject adObject, AndroidShow androidShow, UnityAdsShowOptions unityAdsShowOptions, ag.c cVar) {
            super(2, cVar);
            this.$adObject = adObject;
            this.this$0 = androidShow;
            this.$showOptions = unityAdsShowOptions;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, this.$showOptions, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0138  */
        /* JADX WARN: Code duplicated, block: B:40:0x0157  */
        /* JADX WARN: Code duplicated, block: B:41:0x015a  */
        /* JADX WARN: Code duplicated, block: B:47:0x01bc  */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x01b6, code lost:
        
            if (r0.collect(r1, r27) == r10) goto L44;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instruction units count: 468
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidShow.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(xg.h hVar, ag.c cVar) {
            return ((AnonymousClass1) create(hVar, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidShow(Context context, AdRepository adRepository, GameServerIdReader gameServerIdReader, SendDiagnosticEvent sendDiagnosticEvent, ValidateExtrasSize validateExtrasSize, HandleGatewayAdResponse handleGatewayAdResponse, PreShowWebViewStrategy preShowStrategy, AccelerometerRepository accelerometerRepository) {
        m.f(context, "context");
        m.f(adRepository, "adRepository");
        m.f(gameServerIdReader, "gameServerIdReader");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(validateExtrasSize, "validateExtrasSize");
        m.f(handleGatewayAdResponse, "handleGatewayAdResponse");
        m.f(preShowStrategy, "preShowStrategy");
        m.f(accelerometerRepository, "accelerometerRepository");
        this.context = context;
        this.adRepository = adRepository;
        this.gameServerIdReader = gameServerIdReader;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.validateExtrasSize = validateExtrasSize;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.preShowStrategy = preShowStrategy;
        this.accelerometerRepository = accelerometerRepository;
    }

    @Override // com.unity3d.ads.core.domain.Show
    public xg.g invoke(AdObject adObject, UnityAdsShowOptions unityAdsShowOptions) {
        m.f(adObject, "adObject");
        return new d6.f(new AnonymousClass1(adObject, this, unityAdsShowOptions, null));
    }

    @Override // com.unity3d.ads.core.domain.Show
    public Object terminate(AdObject adObject, ag.c cVar) {
        Object objDestroy;
        AdPlayer adPlayer = adObject.getAdPlayer();
        return (adPlayer == null || (objDestroy = adPlayer.destroy(cVar)) != bg.a.f2840a) ? r.f34459a : objDestroy;
    }
}
