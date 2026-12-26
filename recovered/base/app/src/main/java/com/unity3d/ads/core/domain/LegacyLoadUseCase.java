package com.unity3d.ads.core.domain;

import android.content.Context;
import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.banners.UnityBannerSize;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.BannerSizeKt;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import sg.k;
import ug.e0;
import vf.r;
import wf.z;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyLoadUseCase {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_AD_MARKUP = "adMarkup";
    public static final String KEY_OBJECT_ID = "objectId";
    private String adMarkup;
    private final AdRepository adRepository;
    private final AwaitInitialization awaitInitialization;
    private final CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires;
    private final GetInitializationState getInitializationState;
    private boolean isBanner;
    private boolean isHeaderBidding;
    private InternalLoadListener listener;
    private final Load load;
    private UnityAdsLoadOptions loadOptions;
    private final Logger logger;
    private ByteString opportunity;
    private String placement;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private tg.e startTime;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyLoadUseCase$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.LegacyLoadUseCase", f = "LegacyLoadUseCase.kt", l = {103}, m = "invoke")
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
            return LegacyLoadUseCase.this.invoke(null, null, null, null, null, this);
        }
    }

    public LegacyLoadUseCase(Load load, SendDiagnosticEvent sendDiagnosticEvent, GetInitializationState getInitializationState, AwaitInitialization awaitInitialization, SessionRepository sessionRepository, AdRepository adRepository, SafeCallbackInvoke safeCallbackInvoke, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, Logger logger) {
        m.f(load, "load");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(getInitializationState, "getInitializationState");
        m.f(awaitInitialization, "awaitInitialization");
        m.f(sessionRepository, "sessionRepository");
        m.f(adRepository, "adRepository");
        m.f(safeCallbackInvoke, "safeCallbackInvoke");
        m.f(cleanUpWhenOpportunityExpires, "cleanUpWhenOpportunityExpires");
        m.f(logger, "logger");
        this.load = load;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getInitializationState = getInitializationState;
        this.awaitInitialization = awaitInitialization;
        this.sessionRepository = sessionRepository;
        this.adRepository = adRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.cleanUpWhenOpportunityExpires = cleanUpWhenOpportunityExpires;
        this.logger = logger;
    }

    private final String getAdInfoString(String str) {
        return a4.a.j(new StringBuilder("for placement "), this.placement, " with instance id ", str);
    }

    private final String getAdMarkup(UnityAdsLoadOptions unityAdsLoadOptions) {
        Object objOpt;
        JSONObject data = unityAdsLoadOptions.getData();
        if (data == null || (objOpt = data.opt(KEY_AD_MARKUP)) == null) {
            return null;
        }
        return objOpt.toString();
    }

    private final DiagnosticEventRequestOuterClass.DiagnosticAdType getAdType() {
        return this.isBanner ? DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER : DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
    }

    private final AdRequestOuterClass.BannerSize getBannerSize(UnityBannerSize unityBannerSize) {
        if (unityBannerSize == null) {
            return null;
        }
        BannerSizeKt.Dsl.Companion companion = BannerSizeKt.Dsl.Companion;
        AdRequestOuterClass.BannerSize.Builder builderNewBuilder = AdRequestOuterClass.BannerSize.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        BannerSizeKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setWidth(unityBannerSize.getWidth());
        dsl_create.setHeight(unityBannerSize.getHeight());
        return dsl_create._build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup getHeaderBiddingAdMarkup(String str) {
        if (str == null || k.s0(str)) {
            return HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup.getDefaultInstance();
        }
        try {
            return HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup.parseFrom(ProtobufExtensionsKt.fromBase64$default(str, false, 1, null).toByteArray());
        } catch (Exception unused) {
            return null;
        }
    }

    private final String getOpportunityId(UnityAdsLoadOptions unityAdsLoadOptions) {
        Object objOpt;
        JSONObject data = unityAdsLoadOptions.getData();
        if (data == null || (objOpt = data.opt("objectId")) == null) {
            return null;
        }
        return objOpt.toString();
    }

    private final Map<String, String> getTags(String str, String str2) {
        vf.g gVar = new vf.g("state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString());
        vf.g gVar2 = new vf.g("operation", OperationType.LOAD.toString());
        UnityAdsLoadOptions unityAdsLoadOptions = this.loadOptions;
        if (unityAdsLoadOptions == null) {
            m.l(HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
            throw null;
        }
        LinkedHashMap linkedHashMapR0 = z.r0(gVar, gVar2, new vf.g("new_api", String.valueOf(unityAdsLoadOptions.loadConfiguration != null)));
        if (str != null && str.length() != 0) {
            linkedHashMapR0.put("reason", str);
        }
        if (str2 != null && str2.length() != 0) {
            linkedHashMapR0.put("reason_debug", str2);
        }
        return linkedHashMapR0;
    }

    public static /* synthetic */ Map getTags$default(LegacyLoadUseCase legacyLoadUseCase, String str, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = null;
        }
        if ((i4 & 2) != 0) {
            str2 = null;
        }
        return legacyLoadUseCase.getTags(str, str2);
    }

    private final AdObject getTmpAdObject(String str) {
        SendDiagnosticEvent.Companion companion = SendDiagnosticEvent.Companion;
        UUID uuidFromString = UUID.fromString(str);
        m.e(uuidFromString, "fromString(...)");
        ByteString byteString = ProtobufExtensionsKt.toByteString(uuidFromString);
        String str2 = this.placement;
        UnityAdsLoadOptions unityAdsLoadOptions = this.loadOptions;
        if (unityAdsLoadOptions != null) {
            return companion.getTmpAdObjectForEventSending(byteString, str2, this.isHeaderBidding, unityAdsLoadOptions, getAdType());
        }
        m.l(HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
        throw null;
    }

    public static /* synthetic */ Object invoke$default(LegacyLoadUseCase legacyLoadUseCase, Context context, String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, ag.c cVar, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            unityBannerSize = null;
        }
        return legacyLoadUseCase.invoke(context, str, unityAdsLoadOptions, internalLoadListener, unityBannerSize, cVar);
    }

    private final void loadFailure(String str, LoadResult.Failure failure) {
        Logger.DefaultImpls.error$default(this.logger, "Failed to load ad " + getAdInfoString(str) + ", error: " + failure.getError() + " :: " + failure.getMessage(), null, 2, null);
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FAILURE_TIME;
        tg.e eVar = this.startTime;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, eVar != null ? Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)) : null, getTags(failure.getReason(), failure.getReasonDebug()), (Map) null, getTmpAdObject(str), (Integer) null, failure.getErrorToken(), (MediationInfo) null, 168, (Object) null);
        this.safeCallbackInvoke.invoke(new b(3, this, failure));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r loadFailure$lambda$3(LegacyLoadUseCase legacyLoadUseCase, LoadResult.Failure failure) {
        InternalLoadListener internalLoadListener = legacyLoadUseCase.listener;
        if (internalLoadListener != null) {
            int number = failure.getError().getNumber();
            String message = failure.getMessage();
            if (message == null) {
                message = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
            }
            internalLoadListener.onAdLoadFail(new UnityAdsError(number, message));
        }
        return r.f34459a;
    }

    private final tg.e loadStart(String str) {
        long jB = tg.d.b();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_STARTED, (Double) null, getTags$default(this, null, null, 3, null), (Map) null, getTmpAdObject(str), (Integer) null, (ByteString) null, (MediationInfo) null, 234, (Object) null);
        return new tg.f(jB);
    }

    private final void loadSuccess(AdObject adObject) {
        this.logger.info("Successfully loaded ad " + getAdInfoString(ProtobufExtensionsKt.toUUID(adObject.getOpportunityId()).toString()));
        ((h1) adObject.getState()).j(AdObjectState.LOADED);
        this.cleanUpWhenOpportunityExpires.invoke(adObject);
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_SUCCESS_TIME;
        tg.e eVar = this.startTime;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, eVar != null ? Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)) : null, getTags$default(this, null, null, 3, null), (Map) null, adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
        this.safeCallbackInvoke.invoke(new b(2, this, adObject));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r loadSuccess$lambda$2(LegacyLoadUseCase legacyLoadUseCase, AdObject adObject) {
        InternalLoadListener internalLoadListener = legacyLoadUseCase.listener;
        if (internalLoadListener != null) {
            internalLoadListener.onAdLoaded(adObject);
        }
        return r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cd A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:38:0x00c9, B:40:0x00cd, B:41:0x00e2, B:43:0x00e6, B:44:0x00f0, B:46:0x00f4, B:47:0x00fa, B:48:0x0100), top: B:56:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:38:0x00c9, B:40:0x00cd, B:41:0x00e2, B:43:0x00e6, B:44:0x00f0, B:46:0x00f4, B:47:0x00fa, B:48:0x0100), top: B:56:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:38:0x00c9, B:40:0x00cd, B:41:0x00e2, B:43:0x00e6, B:44:0x00f0, B:46:0x00f4, B:47:0x00fa, B:48:0x0100), top: B:56:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:38:0x00c9, B:40:0x00cd, B:41:0x00e2, B:43:0x00e6, B:44:0x00f0, B:46:0x00f4, B:47:0x00fa, B:48:0x0100), top: B:56:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:38:0x00c9, B:40:0x00cd, B:41:0x00e2, B:43:0x00e6, B:44:0x00f0, B:46:0x00f4, B:47:0x00fa, B:48:0x0100), top: B:56:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object invoke(Context context, String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        Throwable th2;
        String str2;
        LoadResult failure;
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
        if (i10 == 0) {
            n5.y(obj);
            String opportunityId = getOpportunityId(unityAdsLoadOptions);
            if (opportunityId == null) {
                opportunityId = UUID.randomUUID().toString();
                m.e(opportunityId, "toString(...)");
            }
            this.logger.info("Load invoked for placement: " + str + " with instance id: " + opportunityId);
            long loadTimeoutMs = (long) this.sessionRepository.getNativeConfiguration().getAdOperations().getLoadTimeoutMs();
            AdRequestOuterClass.BannerSize bannerSize = getBannerSize(unityBannerSize);
            this.loadOptions = unityAdsLoadOptions;
            String adMarkup = getAdMarkup(unityAdsLoadOptions);
            this.adMarkup = adMarkup;
            this.isHeaderBidding = !(adMarkup == null || k.s0(adMarkup));
            this.isBanner = unityBannerSize != null;
            this.listener = internalLoadListener;
            this.placement = str;
            this.startTime = loadStart(opportunityId);
            try {
                LegacyLoadUseCase$invoke$loadResult$1 legacyLoadUseCase$invoke$loadResult$1 = new LegacyLoadUseCase$invoke$loadResult$1(opportunityId, this, context, str, bannerSize, unityAdsLoadOptions, null);
                anonymousClass2.L$0 = opportunityId;
                anonymousClass2.label = 1;
                Object objR = e0.R(loadTimeoutMs, legacyLoadUseCase$invoke$loadResult$1, anonymousClass2);
                if (objR == aVar) {
                    return aVar;
                }
                str2 = opportunityId;
                obj = objR;
                failure = (LoadResult) obj;
                if (failure == null) {
                    failure = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT, null, "timeout", null, null, 52, null);
                }
                if (failure instanceof LoadResult.Success) {
                    loadSuccess(((LoadResult.Success) failure).getAdObject());
                } else {
                    if (failure instanceof LoadResult.Failure) {
                        throw new bb.m(false);
                    }
                    loadFailure(str2, (LoadResult.Failure) failure);
                }
            } catch (Throwable th3) {
                th2 = th3;
                str2 = opportunityId;
                loadFailure(str2, new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, th2, "uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th2, 0, 1, null), null, 32, null));
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass2.L$0;
            try {
                n5.y(obj);
                failure = (LoadResult) obj;
                if (failure == null) {
                    failure = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT, null, "timeout", null, null, 52, null);
                }
                if (failure instanceof LoadResult.Success) {
                    loadSuccess(((LoadResult.Success) failure).getAdObject());
                } else {
                    if (failure instanceof LoadResult.Failure) {
                        throw new bb.m(false);
                    }
                    loadFailure(str2, (LoadResult.Failure) failure);
                }
            } catch (Throwable th4) {
                th2 = th4;
                loadFailure(str2, new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, th2, "uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th2, 0, 1, null), null, 32, null));
            }
        }
        return r.f34459a;
    }
}
