package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.ShowStatusExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.UnityAdsConstants;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.OperativeEventErrorDataKt;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import org.json.JSONObject;
import vf.r;
import wf.z;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyShowUseCase {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_OBJECT_ID = "objectId";
    public static final String MESSAGE_AD_OBJECT_EXPIRED = "The ad has expired";
    public static final String MESSAGE_AD_PLAYER_UNAVAILABLE = "Ad player is unavailable.";
    public static final String MESSAGE_ALREADY_SHOWING = "Can't show a new ad unit when ad unit is already open";
    public static final String MESSAGE_NO_AD_OBJECT = "No ad object found for opportunity id: ";
    public static final String MESSAGE_OPPORTUNITY_ID = "No valid opportunity id provided";
    public static final String MESSAGE_OPT_TIMEOUT = "timeout";
    public static final String MESSAGE_PLACEMENT_NOT_LOADED = "Placement %s must be Loaded before calling Show";
    public static final String MESSAGE_TIMEOUT = "[UnityAds] Timeout while trying to show ";
    public static final String MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING = "[UnityAds] Object ID and Placement ID provided does not match previously loaded ad";
    public static final int NATIVE_START_SIGNAL_COUNT = 2;
    private static volatile boolean isFullscreenAdShowing;
    private AdObject adObject;
    private final AdRepository adRepository;
    private final GetInitializationState getInitializationState;
    private final GetOperativeEventApi getOperativeEventApi;
    private final Logger logger;
    private String placement;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final Show show;
    private final q0 startedCount;
    private final q0 timeoutCancellationRequested;
    private UnityAdsShowOptions unityAdsShowOptions;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.LegacyShowUseCase", f = "LegacyShowUseCase.kt", l = {119, 124, 130, 135, 143, 148, 154, 161, 166, 182, 220}, m = "invoke")
    public static final class AnonymousClass1 extends cg.c {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacyShowUseCase.this.invoke(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2", f = "LegacyShowUseCase.kt", l = {202, 208, 209}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ NativeConfigurationOuterClass.NativeStartMode $nativeStartMode;
        final /* synthetic */ String $placement;
        final /* synthetic */ kg.i $reportShowError;
        final /* synthetic */ boolean $useTimeout;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ LegacyShowUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NativeConfigurationOuterClass.NativeStartMode nativeStartMode, LegacyShowUseCase legacyShowUseCase, AdObject adObject, boolean z2, kg.i iVar, String str, ag.c cVar) {
            super(2, cVar);
            this.$nativeStartMode = nativeStartMode;
            this.this$0 = legacyShowUseCase;
            this.$adObject = adObject;
            this.$useTimeout = z2;
            this.$reportShowError = iVar;
            this.$placement = str;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$nativeStartMode, this.this$0, this.$adObject, this.$useTimeout, this.$reportShowError, this.$placement, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            kg.a aVar;
            kg.i iVar;
            UnityAds.UnityAdsShowError unityAdsShowError;
            String str;
            kg.a aVar2;
            bg.a aVar3 = bg.a.f2840a;
            int i4 = this.label;
            r rVar = r.f34459a;
            if (i4 == 0) {
                n5.y(obj);
                aVar = (kg.a) this.L$0;
                NativeConfigurationOuterClass.NativeStartMode nativeStartMode = this.$nativeStartMode;
                if (((Number) ((h1) this.this$0.startedCount).getValue()).intValue() < ((nativeStartMode == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_SHOW || nativeStartMode == NativeConfigurationOuterClass.NativeStartMode.NATIVE_START_MODE_ON_DISPLAY) ? 2 : 1) && !((Boolean) ((h1) this.this$0.timeoutCancellationRequested).getValue()).booleanValue()) {
                    LegacyShowUseCase legacyShowUseCase = this.this$0;
                    OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType = OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT;
                    AdObject adObject = this.$adObject;
                    this.L$0 = aVar;
                    this.label = 1;
                    if (legacyShowUseCase.sendOperativeError(operativeEventErrorType, "timeout", adObject, this) != aVar3) {
                    }
                    return aVar3;
                }
                return rVar;
            }
            if (i4 == 1) {
                aVar = (kg.a) this.L$0;
                n5.y(obj);
            } else {
                if (i4 == 2) {
                    aVar = (kg.a) this.L$0;
                    n5.y(obj);
                    iVar = this.$reportShowError;
                    unityAdsShowError = UnityAds.UnityAdsShowError.TIMEOUT;
                    str = LegacyShowUseCase.MESSAGE_TIMEOUT + this.$placement;
                    this.L$0 = aVar;
                    this.label = 3;
                    if (iVar.invoke("timeout", unityAdsShowError, str, null, null, this) != aVar3) {
                        aVar2 = aVar;
                    }
                    return aVar3;
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kg.a) this.L$0;
                n5.y(obj);
            }
            aVar2.invoke();
            return rVar;
            if (this.$useTimeout) {
                Show show = this.this$0.show;
                AdObject adObject2 = this.$adObject;
                this.L$0 = aVar;
                this.label = 2;
                if (show.terminate(adObject2, this) != aVar3) {
                    iVar = this.$reportShowError;
                    unityAdsShowError = UnityAds.UnityAdsShowError.TIMEOUT;
                    str = LegacyShowUseCase.MESSAGE_TIMEOUT + this.$placement;
                    this.L$0 = aVar;
                    this.label = 3;
                    if (iVar.invoke("timeout", unityAdsShowError, str, null, null, this) != aVar3) {
                        aVar2 = aVar;
                        aVar2.invoke();
                    }
                }
                return aVar3;
            }
            return rVar;
        }

        @Override // kg.e
        public final Object invoke(kg.a aVar, ag.c cVar) {
            return ((AnonymousClass2) create(aVar, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$3", f = "LegacyShowUseCase.kt", l = {215}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends cg.i implements kg.f {
        final /* synthetic */ boolean $isBanner;
        final /* synthetic */ kg.i $reportShowError;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(kg.i iVar, boolean z2, ag.c cVar) {
            super(3, cVar);
            this.$reportShowError = iVar;
            this.$isBanner = z2;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            AnonymousClass3 anonymousClass3;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                Throwable th2 = (Throwable) this.L$0;
                kg.i iVar = this.$reportShowError;
                UnityAds.UnityAdsShowError unityAdsShowError = UnityAds.UnityAdsShowError.INTERNAL_ERROR;
                String shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(th2, 0, 1, null);
                this.label = 1;
                anonymousClass3 = this;
                if (iVar.invoke("uncaught_exception", unityAdsShowError, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, shortenedStackTrace$default, anonymousClass3) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                anonymousClass3 = this;
            }
            if (!anonymousClass3.$isBanner) {
                LegacyShowUseCase.isFullscreenAdShowing = false;
            }
            return r.f34459a;
        }

        @Override // kg.f
        public final Object invoke(xg.h hVar, Throwable th2, ag.c cVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$reportShowError, this.$isBanner, cVar);
            anonymousClass3.L$0 = th2;
            return anonymousClass3.invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class AnonymousClass4<T> implements xg.h {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ x $displayReadyEventSent;
        final /* synthetic */ boolean $isBanner;
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ NativeConfigurationOuterClass.NativeStartMode $nativeStartMode;
        final /* synthetic */ String $placement;
        final /* synthetic */ kg.i $reportShowError;
        final /* synthetic */ long $startTime;
        final /* synthetic */ UnityAdsShowOptions $unityAdsShowOptions;
        final /* synthetic */ LegacyShowUseCase this$0;

        public AnonymousClass4(x xVar, boolean z2, NativeConfigurationOuterClass.NativeStartMode nativeStartMode, LegacyShowUseCase legacyShowUseCase, AdObject adObject, long j, String str, Listeners listeners, UnityAdsShowOptions unityAdsShowOptions, kg.i iVar) {
            this.$displayReadyEventSent = xVar;
            this.$isBanner = z2;
            this.$nativeStartMode = nativeStartMode;
            this.this$0 = legacyShowUseCase;
            this.$adObject = adObject;
            this.$startTime = j;
            this.$placement = str;
            this.$listeners = listeners;
            this.$unityAdsShowOptions = unityAdsShowOptions;
            this.$reportShowError = iVar;
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00cc A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:18:0x0043, B:23:0x004f, B:68:0x01a0, B:26:0x0056, B:46:0x009a, B:48:0x00cc, B:50:0x00d2, B:29:0x005d, B:31:0x0061, B:33:0x0067, B:35:0x006b, B:37:0x0071, B:42:0x007a, B:51:0x00e4, B:53:0x00e8, B:54:0x00fa, B:56:0x00fe, B:57:0x012e, B:59:0x0132, B:60:0x0144, B:62:0x0148, B:64:0x015c, B:65:0x0187, B:71:0x01d2, B:73:0x01d6, B:74:0x01e3, B:76:0x01e7, B:77:0x01f8, B:78:0x01fe), top: B:84:0x002c }] */
        /* JADX WARN: Code duplicated, block: B:50:0x00d2 A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:18:0x0043, B:23:0x004f, B:68:0x01a0, B:26:0x0056, B:46:0x009a, B:48:0x00cc, B:50:0x00d2, B:29:0x005d, B:31:0x0061, B:33:0x0067, B:35:0x006b, B:37:0x0071, B:42:0x007a, B:51:0x00e4, B:53:0x00e8, B:54:0x00fa, B:56:0x00fe, B:57:0x012e, B:59:0x0132, B:60:0x0144, B:62:0x0148, B:64:0x015c, B:65:0x0187, B:71:0x01d2, B:73:0x01d6, B:74:0x01e3, B:76:0x01e7, B:77:0x01f8, B:78:0x01fe), top: B:84:0x002c }] */
        /* JADX WARN: Code duplicated, block: B:70:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0214, code lost:
        
            if (r4.invoke("uncaught_exception", r6, com.unity3d.services.UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, r9, r10) == r3) goto L81;
         */
        @Override // xg.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.unity3d.ads.core.data.model.ShowEvent r27, ag.c r28) {
            /*
                Method dump skipped, instruction units count: 538
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LegacyShowUseCase.AnonymousClass4.emit(com.unity3d.ads.core.data.model.ShowEvent, ag.c):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$showError$1", f = "LegacyShowUseCase.kt", l = {}, m = "invokeSuspend")
    public static final class C00681 extends cg.i implements kg.i {
        final /* synthetic */ Listeners $listeners;
        final /* synthetic */ String $opportunityId;
        final /* synthetic */ String $placement;
        final /* synthetic */ UnityAdsShowOptions $showOptions;
        final /* synthetic */ tg.e $startTime;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        /* synthetic */ Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00681(String str, tg.e eVar, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, String str2, ag.c cVar) {
            super(6, cVar);
            this.$opportunityId = str;
            this.$startTime = eVar;
            this.$showOptions = unityAdsShowOptions;
            this.$listeners = listeners;
            this.$placement = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r invokeSuspend$lambda$0(Listeners listeners, String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
            listeners.onError(str, unityAdsShowError, str2);
            return r.f34459a;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            String str = (String) this.L$0;
            UnityAds.UnityAdsShowError unityAdsShowError = (UnityAds.UnityAdsShowError) this.L$1;
            String str2 = (String) this.L$2;
            Integer num = (Integer) this.L$3;
            String str3 = (String) this.L$4;
            Logger.DefaultImpls.error$default(LegacyShowUseCase.this.logger, "Failed to show ad " + LegacyShowUseCase.this.getAdInfoString() + ", error: " + str2, null, 2, null);
            AdObject tmpAdObject = LegacyShowUseCase.this.adObject;
            if (tmpAdObject == null) {
                tmpAdObject = LegacyShowUseCase.this.getTmpAdObject(this.$opportunityId);
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(LegacyShowUseCase.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME, new Double(TimeExtensionsKt.elapsedMillis(this.$startTime)), LegacyShowUseCase.this.getTags(str, num, str3, this.$showOptions), (Map) null, tmpAdObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
            LegacyShowUseCase.this.safeCallbackInvoke.invoke(new i(this.$listeners, this.$placement, unityAdsShowError, str2));
            return r.f34459a;
        }

        @Override // kg.i
        public final Object invoke(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2, Integer num, String str3, ag.c cVar) {
            C00681 c00681 = LegacyShowUseCase.this.new C00681(this.$opportunityId, this.$startTime, this.$showOptions, this.$listeners, this.$placement, cVar);
            c00681.L$0 = str;
            c00681.L$1 = unityAdsShowError;
            c00681.L$2 = str2;
            c00681.L$3 = num;
            c00681.L$4 = str3;
            return c00681.invokeSuspend(r.f34459a);
        }
    }

    public LegacyShowUseCase(Show show, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, GetInitializationState getInitializationState, SessionRepository sessionRepository, SafeCallbackInvoke safeCallbackInvoke, Logger logger) {
        m.f(show, "show");
        m.f(adRepository, "adRepository");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(getOperativeEventApi, "getOperativeEventApi");
        m.f(getInitializationState, "getInitializationState");
        m.f(sessionRepository, "sessionRepository");
        m.f(safeCallbackInvoke, "safeCallbackInvoke");
        m.f(logger, "logger");
        this.show = show;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getInitializationState = getInitializationState;
        this.sessionRepository = sessionRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.logger = logger;
        this.startedCount = k.c(0);
        this.timeoutCancellationRequested = k.c(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bannerLeftApplication(tg.e eVar, String str, Listeners listeners) {
        this.logger.info("Left app while showing ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        this.safeCallbackInvoke.invoke(new h(listeners, str, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r bannerLeftApplication$lambda$4(Listeners listeners, String str) {
        listeners.onLeftApplication(str);
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelTimeout(tg.e eVar) {
        q0 q0Var = this.timeoutCancellationRequested;
        Boolean bool = Boolean.TRUE;
        h1 h1Var = (h1) q0Var;
        h1Var.getClass();
        h1Var.k(null, bool);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_cancel_timeout", Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdInfoString() {
        ByteString opportunityId;
        StringBuilder sb2 = new StringBuilder("for placement ");
        AdObject adObject = this.adObject;
        UUID uuid = null;
        sb2.append(adObject != null ? adObject.getPlacementId() : null);
        sb2.append(" with instance id ");
        AdObject adObject2 = this.adObject;
        if (adObject2 != null && (opportunityId = adObject2.getOpportunityId()) != null) {
            uuid = ProtobufExtensionsKt.toUUID(opportunityId);
        }
        sb2.append(uuid);
        return sb2.toString();
    }

    private final String getOpportunityId(UnityAdsShowOptions unityAdsShowOptions) {
        Object objOpt;
        String string;
        JSONObject data = unityAdsShowOptions.getData();
        if (data == null || (objOpt = data.opt("objectId")) == null || (string = objOpt.toString()) == null) {
            return null;
        }
        return UUID.fromString(string).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getTags(String str, Integer num, String str2, UnityAdsShowOptions unityAdsShowOptions) {
        LinkedHashMap linkedHashMapR0 = z.r0(new vf.g("operation", OperationType.SHOW.toString()), new vf.g("reason", str), new vf.g("new_api", String.valueOf((unityAdsShowOptions != null ? unityAdsShowOptions.showConfiguration : null) != null)));
        if (num != null) {
        }
        if (str2 != null) {
            linkedHashMapR0.put("reason_debug", str2);
        }
        return linkedHashMapR0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(String str) {
        UUID uuidFromString = UUID.fromString(str);
        m.e(uuidFromString, "fromString(...)");
        AdObject ad2 = this.adRepository.getAd(ProtobufExtensionsKt.toByteString(uuidFromString));
        if (ad2 != null) {
            return ad2;
        }
        SendDiagnosticEvent.Companion companion = SendDiagnosticEvent.Companion;
        UUID uuidFromString2 = UUID.fromString(str);
        m.e(uuidFromString2, "fromString(...)");
        ByteString byteString = ProtobufExtensionsKt.toByteString(uuidFromString2);
        String str2 = this.placement;
        if (str2 == null) {
            str2 = "";
        }
        return SendDiagnosticEvent.Companion.getTmpAdObjectForEventSending$default(companion, byteString, str2, false, null, null, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendOperativeError(OperativeEventRequestOuterClass.OperativeEventErrorType operativeEventErrorType, String str, AdObject adObject, ag.c cVar) {
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.Companion;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setErrorType(operativeEventErrorType);
        dsl_create.setMessage(str);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_SHOW_ERROR;
        ByteString byteString = operativeEventErrorData_build.toByteString();
        m.e(byteString, "toByteString(...)");
        Object objInvoke = getOperativeEventApi.invoke(operativeEventType, adObject, byteString, cVar);
        return objInvoke == bg.a.f2840a ? objInvoke : r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showClicked(tg.e eVar, String str, Listeners listeners) {
        this.logger.info("Clicked on ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_CLICKED, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        this.safeCallbackInvoke.invoke(new h(listeners, str, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r showClicked$lambda$7(Listeners listeners, String str) {
        listeners.onClick(str);
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCompleted(tg.e eVar, String str, ShowStatus showStatus, Listeners listeners, String str2, String str3, UnityAdsShowOptions unityAdsShowOptions) {
        this.logger.info("Finished showing ad " + getAdInfoString());
        xf.e eVar2 = new xf.e();
        if (str2 != null) {
        }
        if (str3 != null) {
        }
        String.valueOf((unityAdsShowOptions != null ? unityAdsShowOptions.showConfiguration : null) != null);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), eVar2.c(), (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
        this.safeCallbackInvoke.invoke(new i(listeners, str, showStatus, this));
    }

    public static /* synthetic */ void showCompleted$default(LegacyShowUseCase legacyShowUseCase, tg.e eVar, String str, ShowStatus showStatus, Listeners listeners, String str2, String str3, UnityAdsShowOptions unityAdsShowOptions, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            str2 = null;
        }
        if ((i4 & 32) != 0) {
            str3 = null;
        }
        legacyShowUseCase.showCompleted(eVar, str, showStatus, listeners, str2, str3, unityAdsShowOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r showCompleted$lambda$12(Listeners listeners, String str, ShowStatus showStatus, LegacyShowUseCase legacyShowUseCase) {
        NativeConfigurationOuterClass.ShowCompletionState defaultShowCompletionState = legacyShowUseCase.sessionRepository.getNativeConfiguration().getDefaultShowCompletionState();
        m.e(defaultShowCompletionState, "getDefaultShowCompletionState(...)");
        listeners.onComplete(str, ShowStatusExtensionsKt.toUnityAdsShowCompletionState(showStatus, defaultShowCompletionState));
        return r.f34459a;
    }

    private final kg.i showError(tg.e eVar, String str, String str2, Listeners listeners, UnityAdsShowOptions unityAdsShowOptions) {
        return new C00681(str2, eVar, unityAdsShowOptions, listeners, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r showReceivedReward$lambda$3(Listeners listeners, String str) {
        listeners.onRewarded(str);
        return r.f34459a;
    }

    private final void showStart(String str, UnityAdsShowOptions unityAdsShowOptions) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_STARTED, (Double) null, a4.a.m("new_api", String.valueOf((unityAdsShowOptions != null ? unityAdsShowOptions.showConfiguration : null) != null)), (Map) null, getTmpAdObject(str), (Integer) null, (ByteString) null, (MediationInfo) null, 234, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStarted(tg.e eVar, String str, Listeners listeners) {
        h1 h1Var = (h1) this.startedCount;
        h1Var.k(null, Integer.valueOf(((Number) h1Var.getValue()).intValue() + 1));
        if (((Number) ((h1) this.startedCount).getValue()).intValue() >= 2) {
            return;
        }
        this.logger.info("Started showing ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_WV_STARTED, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        this.safeCallbackInvoke.invoke(new h(listeners, str, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r showStarted$lambda$6(Listeners listeners, String str) {
        listeners.onStart(str);
        return r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0345  */
    /* JADX WARN: Code duplicated, block: B:146:0x0376  */
    /* JADX WARN: Code duplicated, block: B:147:0x0378  */
    /* JADX WARN: Code duplicated, block: B:150:0x0391  */
    /* JADX WARN: Code duplicated, block: B:152:0x0394  */
    /* JADX WARN: Code duplicated, block: B:155:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:157:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:161:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:163:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x024b, code lost:
    
        if (r3.invoke("ad_player_scope_not_active", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_AD_PLAYER_UNAVAILABLE, null, null, r9) == r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x026b, code lost:
    
        if (r3.invoke("already_showing", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_ALREADY_SHOWING, null, null, r9) == r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0299, code lost:
    
        if (r3.invoke("placement_validation", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING, null, null, r9) == r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:?, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016b, code lost:
    
        if (r3.invoke("not_initialized", r5, com.unity3d.ads.core.data.model.LoadResult.MSG_NOT_INITIALIZED, null, null, r9) == r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0185, code lost:
    
        if (r3.invoke("placement_null", r5, com.unity3d.ads.core.data.model.LoadResult.MSG_PLACEMENT_NULL, null, null, r9) == r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01af, code lost:
    
        if (r3.invoke("no_opportunity_id", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_OPPORTUNITY_ID, null, r8, r9) == r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d0, code lost:
    
        if (r3.invoke("placement_not_loaded", r5, r6, null, null, r9) == r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01fd, code lost:
    
        if (r3.invoke("ad_object_not_found", r5, r6, null, null, r9) == r13) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0220, code lost:
    
        if (r3.invoke("ad_object_expired", r5, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_AD_OBJECT_EXPIRED, null, null, r9) == r13) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.String r33, com.unity3d.ads.UnityAdsShowOptions r34, com.unity3d.ads.core.data.model.Listeners r35, ag.c r36) {
        /*
            Method dump skipped, instruction units count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LegacyShowUseCase.invoke(java.lang.String, com.unity3d.ads.UnityAdsShowOptions, com.unity3d.ads.core.data.model.Listeners, ag.c):java.lang.Object");
    }

    public final void showReceivedReward(tg.e startTime, String placement, Listeners listeners) {
        m.f(startTime, "startTime");
        m.f(placement, "placement");
        m.f(listeners, "listeners");
        this.logger.info("Rewarding ad " + getAdInfoString());
        h1 h1Var = (h1) this.startedCount;
        Integer numValueOf = Integer.valueOf(Math.max(((Number) h1Var.getValue()).intValue(), 2));
        h1Var.getClass();
        h1Var.k(null, numValueOf);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_REWARDED, Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 236, (Object) null);
        this.safeCallbackInvoke.invoke(new h(listeners, placement, 3));
    }
}
