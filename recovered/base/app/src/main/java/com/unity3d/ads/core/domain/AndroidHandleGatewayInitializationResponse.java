package com.unity3d.ads.core.domain;

import cf.n5;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.adquality.InitializeAdQuality;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import com.unity3d.ads.core.domain.events.MaxAdRevenueObserver;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.NativeConfigurationKt;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import java.util.List;
import kotlin.jvm.internal.m;
import sg.k;
import ug.c0;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidHandleGatewayInitializationResponse implements HandleGatewayInitializationResponse {
    private final AdRevenueObserver adRevenueObserver;
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final c0 coherenceScope;
    private final NativeConfigurationOuterClass.NativeConfiguration defaultNativeConfiguration;
    private final DeliverModuleConfigs deliverModuleConfigs;
    private final GetSafeguardedInitializationPolicy getSafeguardedInitializationPolicy;
    private final HandleDebugSettings handleDebugSettings;
    private final InitializeAdQuality initializeAdQuality;
    private final LifecycleEventObserver lifecycleEventObserver;
    private final MaxAdRevenueObserver maxAdRevenueObserver;
    private final c0 sdkScope;
    private final SessionRepository sessionRepository;
    private final TransactionEventManager transactionEventManager;
    private final TriggerInitializationCompletedRequest triggerInitializationCompletedRequest;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$4", f = "AndroidHandleGatewayInitializationResponse.kt", l = {96}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends cg.i implements kg.e {
        int label;

        public AnonymousClass4(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidHandleGatewayInitializationResponse.this.new AnonymousClass4(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                TriggerInitializationCompletedRequest triggerInitializationCompletedRequest = AndroidHandleGatewayInitializationResponse.this.triggerInitializationCompletedRequest;
                this.label = 1;
                if (triggerInitializationCompletedRequest.invoke(this) == aVar) {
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

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse$invoke$5", f = "AndroidHandleGatewayInitializationResponse.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass5 extends cg.i implements kg.e {
        final /* synthetic */ InitializationResponseOuterClass.InitializationResponse $initResponse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(InitializationResponseOuterClass.InitializationResponse initializationResponse, ag.c cVar) {
            super(2, cVar);
            this.$initResponse = initializationResponse;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidHandleGatewayInitializationResponse.this.new AnonymousClass5(this.$initResponse, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            CoherenceLibraryManager coherenceLibraryManager = AndroidHandleGatewayInitializationResponse.this.coherenceLibraryManager;
            byte[] byteArray = this.$initResponse.getNativeConfiguration().getDataLibraryWasmModule().toByteArray();
            m.e(byteArray, "toByteArray(...)");
            coherenceLibraryManager.initialize(byteArray);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass5) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidHandleGatewayInitializationResponse(TransactionEventManager transactionEventManager, AdRevenueObserver adRevenueObserver, MaxAdRevenueObserver maxAdRevenueObserver, LifecycleEventObserver lifecycleEventObserver, TriggerInitializationCompletedRequest triggerInitializationCompletedRequest, SessionRepository sessionRepository, c0 sdkScope, HandleDebugSettings handleDebugSettings, GetSafeguardedInitializationPolicy getSafeguardedInitializationPolicy, NativeConfigurationOuterClass.NativeConfiguration defaultNativeConfiguration, InitializeAdQuality initializeAdQuality, DeliverModuleConfigs deliverModuleConfigs, CoherenceLibraryManager coherenceLibraryManager, c0 coherenceScope) {
        m.f(transactionEventManager, "transactionEventManager");
        m.f(adRevenueObserver, "adRevenueObserver");
        m.f(maxAdRevenueObserver, "maxAdRevenueObserver");
        m.f(lifecycleEventObserver, "lifecycleEventObserver");
        m.f(triggerInitializationCompletedRequest, "triggerInitializationCompletedRequest");
        m.f(sessionRepository, "sessionRepository");
        m.f(sdkScope, "sdkScope");
        m.f(handleDebugSettings, "handleDebugSettings");
        m.f(getSafeguardedInitializationPolicy, "getSafeguardedInitializationPolicy");
        m.f(defaultNativeConfiguration, "defaultNativeConfiguration");
        m.f(initializeAdQuality, "initializeAdQuality");
        m.f(deliverModuleConfigs, "deliverModuleConfigs");
        m.f(coherenceLibraryManager, "coherenceLibraryManager");
        m.f(coherenceScope, "coherenceScope");
        this.transactionEventManager = transactionEventManager;
        this.adRevenueObserver = adRevenueObserver;
        this.maxAdRevenueObserver = maxAdRevenueObserver;
        this.lifecycleEventObserver = lifecycleEventObserver;
        this.triggerInitializationCompletedRequest = triggerInitializationCompletedRequest;
        this.sessionRepository = sessionRepository;
        this.sdkScope = sdkScope;
        this.handleDebugSettings = handleDebugSettings;
        this.getSafeguardedInitializationPolicy = getSafeguardedInitializationPolicy;
        this.defaultNativeConfiguration = defaultNativeConfiguration;
        this.initializeAdQuality = initializeAdQuality;
        this.deliverModuleConfigs = deliverModuleConfigs;
        this.coherenceLibraryManager = coherenceLibraryManager;
        this.coherenceScope = coherenceScope;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x022d  */
    /* JADX WARN: Code duplicated, block: B:64:0x023b  */
    @Override // com.unity3d.ads.core.domain.HandleGatewayInitializationResponse
    public Object invoke(UniversalResponseOuterClass.UniversalResponse universalResponse, ag.c cVar) throws GatewayException, InitializationException {
        String universalRequestUrl;
        if (universalResponse.hasPayload() && universalResponse.getPayload().hasInitializationResponse() && universalResponse.getPayload().getInitializationResponse().hasError()) {
            ErrorOuterClass.PublicErrorCode errorCode = universalResponse.getPayload().getInitializationResponse().getError().getErrorCode();
            m.e(errorCode, "getErrorCode(...)");
            String initErrorMsg = UnityAdsErrorKt.getInitErrorMsg(errorCode, this.sessionRepository.getGameId());
            if (initErrorMsg == null) {
                initErrorMsg = universalResponse.getPayload().getInitializationResponse().getError().getErrorText();
            }
            String str = initErrorMsg;
            m.c(str);
            IllegalStateException illegalStateException = new IllegalStateException(universalResponse.getPayload().getInitializationResponse().getError().getErrorText());
            String errorText = universalResponse.getPayload().getInitializationResponse().getError().getErrorText();
            ErrorOuterClass.PublicErrorCode errorCode2 = universalResponse.getPayload().getInitializationResponse().getError().getErrorCode();
            ErrorOuterClass.Error error = universalResponse.getPayload().getInitializationResponse().getError();
            m.e(error, "getError(...)");
            throw new GatewayException(str, illegalStateException, "gateway_initialization", errorText, errorCode2, ErrorExtensionsKt.getErrorTokenOrNull(error));
        }
        if (universalResponse.hasError()) {
            ErrorOuterClass.PublicErrorCode errorCode3 = universalResponse.getError().getErrorCode();
            m.e(errorCode3, "getErrorCode(...)");
            String initErrorMsg2 = UnityAdsErrorKt.getInitErrorMsg(errorCode3, this.sessionRepository.getGameId());
            if (initErrorMsg2 == null) {
                initErrorMsg2 = universalResponse.getError().getErrorText();
            }
            String str2 = initErrorMsg2;
            m.c(str2);
            IllegalStateException illegalStateException2 = new IllegalStateException(universalResponse.getError().getErrorText());
            String errorText2 = universalResponse.getError().getErrorText();
            ErrorOuterClass.PublicErrorCode errorCode4 = universalResponse.getError().getErrorCode();
            ErrorOuterClass.Error error2 = universalResponse.getError();
            m.e(error2, "getError(...)");
            throw new InitializationException(str2, illegalStateException2, "gateway_initialization", errorText2, errorCode4, ErrorExtensionsKt.getErrorTokenOrNull(error2));
        }
        if (!universalResponse.hasPayload() || !universalResponse.getPayload().hasInitializationResponse()) {
            throw new InitializationException(UnityAdsErrorKt.MSG_INIT_FAIL_PARSING_ERROR, null, "gateway", "No payload", ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_INIT_PROTO, null, 34, null);
        }
        InitializationResponseOuterClass.InitializationResponse initializationResponse = universalResponse.getPayload().getInitializationResponse();
        SessionRepository sessionRepository = this.sessionRepository;
        NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration = initializationResponse.getNativeConfiguration();
        m.e(nativeConfiguration, "getNativeConfiguration(...)");
        NativeConfigurationKt.Dsl.Companion companion = NativeConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.NativeConfiguration.Builder builder = nativeConfiguration.toBuilder();
        m.e(builder, "toBuilder(...)");
        NativeConfigurationKt.Dsl dsl_create = companion._create(builder);
        dsl_create.setInitPolicy(this.getSafeguardedInitializationPolicy.invoke(dsl_create.getInitPolicy()));
        dsl_create.setMaxExtrasSizeKb(dsl_create.getMaxExtrasSizeKb() == 0 ? this.defaultNativeConfiguration.getMaxExtrasSizeKb() : dsl_create.getMaxExtrasSizeKb());
        sessionRepository.setNativeConfiguration(dsl_create._build());
        if (initializationResponse.hasUniversalRequestUrl() && (universalRequestUrl = initializationResponse.getUniversalRequestUrl()) != null && universalRequestUrl.length() != 0) {
            SessionRepository sessionRepository2 = this.sessionRepository;
            String universalRequestUrl2 = initializationResponse.getUniversalRequestUrl();
            m.e(universalRequestUrl2, "getUniversalRequestUrl(...)");
            sessionRepository2.setGatewayUrl(universalRequestUrl2);
        }
        List<InitializationResponseOuterClass.RequestUrlOverride> requestUrlOverridesList = initializationResponse.getRequestUrlOverridesList();
        if (requestUrlOverridesList != null) {
            this.sessionRepository.setRequestUrlOverrides(requestUrlOverridesList);
        }
        if (initializationResponse.getTriggerInitializationCompletedRequest()) {
            e0.D(this.sdkScope, null, null, new AnonymousClass4(null), 3);
        }
        if (initializationResponse.getNativeConfiguration().getEnableIapEvent()) {
            this.transactionEventManager.invoke();
        }
        if (initializationResponse.getNativeConfiguration().getFeatureFlags().getCollectIlrData()) {
            this.adRevenueObserver.invoke();
        }
        this.maxAdRevenueObserver.invoke();
        if (initializationResponse.getNativeConfiguration().getFeatureFlags().getCollectLifecycleEvents()) {
            this.lifecycleEventObserver.invoke();
        }
        if (initializationResponse.getNativeConfiguration().getFeatureFlags().getEnableCoherenceLibrary()) {
            e0.D(this.coherenceScope, null, null, new AnonymousClass5(initializationResponse, null), 3);
        }
        if (initializationResponse.getNativeConfiguration().hasDebugSettings()) {
            HandleDebugSettings handleDebugSettings = this.handleDebugSettings;
            NativeConfigurationOuterClass.DebugSettings debugSettings = initializationResponse.getNativeConfiguration().getDebugSettings();
            m.e(debugSettings, "getDebugSettings(...)");
            handleDebugSettings.invoke(debugSettings);
        }
        String levelPlayAppKey = initializationResponse.getNativeConfiguration().getLevelPlayAppKey();
        if (initializationResponse.getNativeConfiguration().hasLevelPlayAppKey()) {
            m.c(levelPlayAppKey);
            if (!k.s0(levelPlayAppKey)) {
                this.initializeAdQuality.invoke(levelPlayAppKey, this.sessionRepository.getSessionToken());
            } else if (initializationResponse.getNativeConfiguration().getFeatureFlags().getShouldInitAdqWithGameId()) {
                this.initializeAdQuality.invokeWithGameId(this.sessionRepository.getSessionToken());
            }
        } else if (initializationResponse.getNativeConfiguration().getFeatureFlags().getShouldInitAdqWithGameId()) {
            this.initializeAdQuality.invokeWithGameId(this.sessionRepository.getSessionToken());
        }
        this.deliverModuleConfigs.invoke(initializationResponse);
        return r.f34459a;
    }
}
