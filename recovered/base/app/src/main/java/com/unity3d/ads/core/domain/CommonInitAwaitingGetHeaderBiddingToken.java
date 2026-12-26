package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import kotlin.jvm.internal.m;
import vf.r;
import wf.l;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonInitAwaitingGetHeaderBiddingToken implements GetAsyncHeaderBiddingToken {
    private boolean didAwaitInit;
    private final GetHeaderBiddingToken getHeaderBiddingToken;
    private final GetInitializationState getInitializationState;
    private IUnityAdsTokenListener listener;
    private final Logger logger;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private InitializationState startState;
    private final long startTime;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken", f = "CommonInitAwaitingGetHeaderBiddingToken.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE}, m = "fetchToken")
    public static final class AnonymousClass1 extends cg.c {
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
            return CommonInitAwaitingGetHeaderBiddingToken.this.fetchToken(0, null, this);
        }
    }

    public CommonInitAwaitingGetHeaderBiddingToken(GetHeaderBiddingToken getHeaderBiddingToken, SendDiagnosticEvent sendDiagnosticEvent, GetInitializationState getInitializationState, SessionRepository sessionRepository, SafeCallbackInvoke safeCallbackInvoke, Logger logger) {
        m.f(getHeaderBiddingToken, "getHeaderBiddingToken");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(getInitializationState, "getInitializationState");
        m.f(sessionRepository, "sessionRepository");
        m.f(safeCallbackInvoke, "safeCallbackInvoke");
        m.f(logger, "logger");
        this.getHeaderBiddingToken = getHeaderBiddingToken;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getInitializationState = getInitializationState;
        this.sessionRepository = sessionRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.logger = logger;
        this.startTime = tg.d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchToken(int i4, TokenConfiguration tokenConfiguration, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        String shortenedStackTrace$default;
        String str;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objInvoke = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i11 = anonymousClass1.label;
        String str2 = null;
        try {
            if (i11 == 0) {
                n5.y(objInvoke);
                GetHeaderBiddingToken getHeaderBiddingToken = this.getHeaderBiddingToken;
                anonymousClass1.L$0 = tokenConfiguration;
                anonymousClass1.I$0 = i4;
                anonymousClass1.label = 1;
                objInvoke = getHeaderBiddingToken.invoke(i4, tokenConfiguration, anonymousClass1);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = anonymousClass1.I$0;
                tokenConfiguration = (TokenConfiguration) anonymousClass1.L$0;
                n5.y(objInvoke);
            }
            str = null;
            str2 = (String) objInvoke;
            shortenedStackTrace$default = null;
        } catch (Exception e10) {
            shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(e10, 0, 1, null);
            str = "uncaught_exception";
        }
        boolean shouldInitialize = this.sessionRepository.getShouldInitialize();
        r rVar = r.f34459a;
        if (!shouldInitialize) {
            tokenFailure(i4, "gateway", "!sessionRepository.shouldInitialize", tokenConfiguration);
            return rVar;
        }
        if (str2 == null) {
            tokenFailure(i4, str, shortenedStackTrace$default, tokenConfiguration);
        } else {
            tokenSuccess(i4, str2, tokenConfiguration);
        }
        return rVar;
    }

    private final void tokenFailure(int i4, String str, String str2, TokenConfiguration tokenConfiguration) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_FAILURE_TIME;
        Double dValueOf = Double.valueOf(TimeExtensionsKt.elapsedMillis(new tg.f(this.startTime)));
        xf.e eVar = new xf.e();
        eVar.put("sync", "false");
        eVar.put("state", String.valueOf(this.startState));
        eVar.put("complete_state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString());
        eVar.put("awaited_init", String.valueOf(this.didAwaitInit));
        eVar.put("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.isNewApi() : false));
        if (str != null) {
        }
        if (str2 != null) {
            eVar.put("reason_debug", str2);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, dValueOf, eVar.c(), (Map) null, (AdObject) null, Integer.valueOf(i4), (ByteString) null, tokenConfiguration != null ? tokenConfiguration.getMediationInfo() : null, 88, (Object) null);
        Logger.DefaultImpls.error$default(this.logger, l.c.h("Returned nil token due to: ", str), null, 2, null);
        this.safeCallbackInvoke.invoke(new a(this, 3));
    }

    public static /* synthetic */ void tokenFailure$default(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken, int i4, String str, String str2, TokenConfiguration tokenConfiguration, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        commonInitAwaitingGetHeaderBiddingToken.tokenFailure(i4, str, str2, tokenConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r tokenFailure$lambda$4(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken) {
        IUnityAdsTokenListener iUnityAdsTokenListener = commonInitAwaitingGetHeaderBiddingToken.listener;
        if (iUnityAdsTokenListener != null) {
            iUnityAdsTokenListener.onUnityAdsTokenReady(null);
        }
        return r.f34459a;
    }

    private final void tokenStart(int i4, TokenConfiguration tokenConfiguration) {
        this.logger.info("Token generation started");
        this.startState = GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null);
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_STARTED;
        xf.e eVar = new xf.e();
        eVar.put("sync", "false");
        eVar.put("state", String.valueOf(this.startState));
        eVar.put("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.isNewApi() : false));
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, (Double) null, eVar.c(), (Map) null, (AdObject) null, Integer.valueOf(i4), (ByteString) null, tokenConfiguration != null ? tokenConfiguration.getMediationInfo() : null, 90, (Object) null);
    }

    private final void tokenSuccess(int i4, String str, TokenConfiguration tokenConfiguration) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(new tg.f(this.startTime))), z.p0(new vf.g("sync", "false"), new vf.g("state", String.valueOf(this.startState)), new vf.g("complete_state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString()), new vf.g("awaited_init", String.valueOf(this.didAwaitInit)), new vf.g("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.isNewApi() : false))), (Map) null, (AdObject) null, Integer.valueOf(i4), (ByteString) null, tokenConfiguration != null ? tokenConfiguration.getMediationInfo() : null, 88, (Object) null);
        this.logger.info("Generated a valid token.");
        this.safeCallbackInvoke.invoke(new b(1, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r tokenSuccess$lambda$0(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken, String str) {
        IUnityAdsTokenListener iUnityAdsTokenListener = commonInitAwaitingGetHeaderBiddingToken.listener;
        if (iUnityAdsTokenListener != null) {
            iUnityAdsTokenListener.onUnityAdsTokenReady(str);
        }
        return r.f34459a;
    }

    public final GetHeaderBiddingToken getGetHeaderBiddingToken() {
        return this.getHeaderBiddingToken;
    }

    public final GetInitializationState getGetInitializationState() {
        return this.getInitializationState;
    }

    public final IUnityAdsTokenListener getListener() {
        return this.listener;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final SafeCallbackInvoke getSafeCallbackInvoke() {
        return this.safeCallbackInvoke;
    }

    public final SendDiagnosticEvent getSendDiagnosticEvent() {
        return this.sendDiagnosticEvent;
    }

    public final SessionRepository getSessionRepository() {
        return this.sessionRepository;
    }

    /* JADX INFO: renamed from: getStartTime-z9LOYto, reason: not valid java name */
    public final long m156getStartTimez9LOYto() {
        return this.startTime;
    }

    @Override // com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken
    public Object invoke(int i4, TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener, ag.c cVar) {
        this.listener = iUnityAdsTokenListener;
        tokenStart(i4, tokenConfiguration);
        r rVar = r.f34459a;
        if (iUnityAdsTokenListener == null) {
            tokenFailure(i4, "listener_null", "IUnityAdsTokenListener is null", tokenConfiguration);
            return rVar;
        }
        if (!this.sessionRepository.getShouldInitialize()) {
            tokenFailure(i4, "gateway", "!sessionRepository.shouldInitialize", tokenConfiguration);
            return rVar;
        }
        this.didAwaitInit = l.t(this.startState, new InitializationState[]{InitializationState.NOT_INITIALIZED, InitializationState.INITIALIZING});
        Object objFetchToken = fetchToken(i4, tokenConfiguration, cVar);
        return objFetchToken == bg.a.f2840a ? objFetchToken : rVar;
    }

    public final void setListener(IUnityAdsTokenListener iUnityAdsTokenListener) {
        this.listener = iUnityAdsTokenListener;
    }
}
