package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.core.data.datasource.AndroidAppSetIdDataSource;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.adquality.UpdateAdQualitySessionToken;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.MutableDataOuterClass;
import gatewayprotocol.v1.SessionCountersOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import kotlin.jvm.internal.m;
import vf.r;
import xg.h1;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidHandleGatewayUniversalResponse implements HandleGatewayUniversalResponse {
    private final AndroidAppSetIdDataSource appSetIdDataSource;
    private final DeviceInfoRepository deviceInfoRepository;
    private final SessionRepository sessionRepository;
    private final UpdateAdQualitySessionToken updateAdQualitySessionToken;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse", f = "AndroidHandleGatewayUniversalResponse.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE}, m = "invoke")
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
            return AndroidHandleGatewayUniversalResponse.this.invoke(null, this);
        }
    }

    public AndroidHandleGatewayUniversalResponse(SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, AndroidAppSetIdDataSource appSetIdDataSource, UpdateAdQualitySessionToken updateAdQualitySessionToken) {
        m.f(sessionRepository, "sessionRepository");
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(appSetIdDataSource, "appSetIdDataSource");
        m.f(updateAdQualitySessionToken, "updateAdQualitySessionToken");
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.appSetIdDataSource = appSetIdDataSource;
        this.updateAdQualitySessionToken = updateAdQualitySessionToken;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0130 A[PHI: r4
      0x0130: PHI (r4v2 gatewayprotocol.v1.MutableDataOuterClass$MutableData) = 
      (r4v1 gatewayprotocol.v1.MutableDataOuterClass$MutableData)
      (r4v1 gatewayprotocol.v1.MutableDataOuterClass$MutableData)
      (r4v6 gatewayprotocol.v1.MutableDataOuterClass$MutableData)
     binds: [B:37:0x0118, B:39:0x012d, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0136  */
    /* JADX WARN: Code duplicated, block: B:46:0x014a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0166  */
    /* JADX WARN: Code duplicated, block: B:53:0x017c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.HandleGatewayUniversalResponse
    public Object invoke(UniversalResponseOuterClass.UniversalResponse universalResponse, ag.c cVar) throws GatewayException {
        AnonymousClass1 anonymousClass1;
        MutableDataOuterClass.MutableData mutableData;
        h1 h1Var;
        Object value;
        AllowedPiiOuterClass.AllowedPii allowedPii;
        SessionRepository sessionRepository;
        ByteString cache;
        SessionRepository sessionRepository2;
        ByteString privacyFsm;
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
        Object obj = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        r rVar = r.f34459a;
        if (i10 != 0) {
            if (i10 == 1) {
                mutableData = (MutableDataOuterClass.MutableData) anonymousClass1.L$0;
                n5.y(obj);
                if (mutableData.hasSessionCounters()) {
                    SessionRepository sessionRepository3 = this.sessionRepository;
                    SessionCountersOuterClass.SessionCounters sessionCounters = mutableData.getSessionCounters();
                    m.e(sessionCounters, "getSessionCounters(...)");
                    sessionRepository3.setSessionCounters(sessionCounters);
                }
                if (mutableData.hasCache()) {
                    sessionRepository = this.sessionRepository;
                    cache = mutableData.getCache();
                    m.e(cache, "getCache(...)");
                    anonymousClass1.L$0 = mutableData;
                    anonymousClass1.label = 2;
                    if (sessionRepository.setGatewayCache(cache, anonymousClass1) != aVar) {
                    }
                    return aVar;
                }
                if (mutableData.hasPrivacyFsm()) {
                    sessionRepository2 = this.sessionRepository;
                    privacyFsm = mutableData.getPrivacyFsm();
                    m.e(privacyFsm, "getPrivacyFsm(...)");
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 3;
                    if (sessionRepository2.setPrivacyFsm(privacyFsm, anonymousClass1) == aVar) {
                        return aVar;
                    }
                }
            } else if (i10 == 2) {
                mutableData = (MutableDataOuterClass.MutableData) anonymousClass1.L$0;
                n5.y(obj);
                if (mutableData.hasPrivacyFsm()) {
                    sessionRepository2 = this.sessionRepository;
                    privacyFsm = mutableData.getPrivacyFsm();
                    m.e(privacyFsm, "getPrivacyFsm(...)");
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 3;
                    if (sessionRepository2.setPrivacyFsm(privacyFsm, anonymousClass1) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return rVar;
        }
        n5.y(obj);
        if (universalResponse.hasError()) {
            ErrorOuterClass.PublicErrorCode errorCode = universalResponse.getError().getErrorCode();
            m.e(errorCode, "getErrorCode(...)");
            String initErrorMsg = UnityAdsErrorKt.getInitErrorMsg(errorCode, this.sessionRepository.getGameId());
            if (initErrorMsg == null) {
                initErrorMsg = universalResponse.getError().getErrorText();
            }
            String str = initErrorMsg;
            m.c(str);
            IllegalStateException illegalStateException = new IllegalStateException(universalResponse.getError().getErrorText());
            String errorText = universalResponse.getError().getErrorText();
            ErrorOuterClass.PublicErrorCode errorCode2 = universalResponse.getError().getErrorCode();
            ErrorOuterClass.Error error = universalResponse.getError();
            m.e(error, "getError(...)");
            throw new GatewayException(str, illegalStateException, "gateway_universal", errorText, errorCode2, ErrorExtensionsKt.getErrorTokenOrNull(error));
        }
        if (universalResponse.hasMutableData()) {
            mutableData = universalResponse.getMutableData();
            q0 allowedPii2 = this.deviceInfoRepository.getAllowedPii();
            do {
                h1Var = (h1) allowedPii2;
                value = h1Var.getValue();
                allowedPii = mutableData.getAllowedPii();
                m.e(allowedPii, "getAllowedPii(...)");
            } while (!h1Var.i(value, allowedPii));
            if (mutableData.getAllowedPii().getAppsetId()) {
                this.appSetIdDataSource.invoke();
            }
            SessionRepository sessionRepository4 = this.sessionRepository;
            ByteString currentState = mutableData.getCurrentState();
            m.e(currentState, "getCurrentState(...)");
            sessionRepository4.setGatewayState(currentState);
            if (mutableData.hasSessionToken()) {
                SessionRepository sessionRepository5 = this.sessionRepository;
                ByteString sessionToken = mutableData.getSessionToken();
                m.e(sessionToken, "getSessionToken(...)");
                sessionRepository5.setSessionToken(sessionToken);
                UpdateAdQualitySessionToken updateAdQualitySessionToken = this.updateAdQualitySessionToken;
                ByteString sessionToken2 = mutableData.getSessionToken();
                m.e(sessionToken2, "getSessionToken(...)");
                updateAdQualitySessionToken.invoke(sessionToken2);
            }
            if (mutableData.hasPrivacy()) {
                SessionRepository sessionRepository6 = this.sessionRepository;
                ByteString privacy = mutableData.getPrivacy();
                m.e(privacy, "getPrivacy(...)");
                anonymousClass1.L$0 = mutableData;
                anonymousClass1.label = 1;
                if (sessionRepository6.setPrivacy(privacy, anonymousClass1) != aVar) {
                    if (mutableData.hasSessionCounters()) {
                        SessionRepository sessionRepository7 = this.sessionRepository;
                        SessionCountersOuterClass.SessionCounters sessionCounters2 = mutableData.getSessionCounters();
                        m.e(sessionCounters2, "getSessionCounters(...)");
                        sessionRepository7.setSessionCounters(sessionCounters2);
                    }
                    if (mutableData.hasCache()) {
                        sessionRepository = this.sessionRepository;
                        cache = mutableData.getCache();
                        m.e(cache, "getCache(...)");
                        anonymousClass1.L$0 = mutableData;
                        anonymousClass1.label = 2;
                        if (sessionRepository.setGatewayCache(cache, anonymousClass1) != aVar) {
                        }
                    }
                    if (mutableData.hasPrivacyFsm()) {
                        sessionRepository2 = this.sessionRepository;
                        privacyFsm = mutableData.getPrivacyFsm();
                        m.e(privacyFsm, "getPrivacyFsm(...)");
                        anonymousClass1.L$0 = null;
                        anonymousClass1.label = 3;
                        if (sessionRepository2.setPrivacyFsm(privacyFsm, anonymousClass1) == aVar) {
                        }
                    }
                }
            } else {
                if (mutableData.hasSessionCounters()) {
                    SessionRepository sessionRepository8 = this.sessionRepository;
                    SessionCountersOuterClass.SessionCounters sessionCounters3 = mutableData.getSessionCounters();
                    m.e(sessionCounters3, "getSessionCounters(...)");
                    sessionRepository8.setSessionCounters(sessionCounters3);
                }
                if (mutableData.hasCache()) {
                    sessionRepository = this.sessionRepository;
                    cache = mutableData.getCache();
                    m.e(cache, "getCache(...)");
                    anonymousClass1.L$0 = mutableData;
                    anonymousClass1.label = 2;
                    if (sessionRepository.setGatewayCache(cache, anonymousClass1) != aVar) {
                    }
                }
                if (mutableData.hasPrivacyFsm()) {
                    sessionRepository2 = this.sessionRepository;
                    privacyFsm = mutableData.getPrivacyFsm();
                    m.e(privacyFsm, "getPrivacyFsm(...)");
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 3;
                    if (sessionRepository2.setPrivacyFsm(privacyFsm, anonymousClass1) == aVar) {
                    }
                }
            }
            return aVar;
        }
        return rVar;
    }
}
