package com.unity3d.ads.core.domain.adquality;

import af.y;
import android.content.Context;
import com.google.protobuf.ByteString;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.log.LogLevelInternal;
import com.unity3d.ads.core.log.Logger;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import kotlin.jvm.internal.m;
import sg.k;
import tg.a;
import tg.d;
import tg.f;
import vf.g;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidInitializeAdQuality implements InitializeAdQuality {
    private final Context context;
    private final GetGameId getGameId;
    private final Logger logger;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevelInternal.values().length];
            try {
                iArr[LogLevelInternal.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevelInternal.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevelInternal.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevelInternal.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevelInternal.TRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AndroidInitializeAdQuality(Context context, SendDiagnosticEvent sendDiagnosticEvent, Logger logger, GetGameId getGameId) {
        m.f(context, "context");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(logger, "logger");
        m.f(getGameId, "getGameId");
        this.context = context;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.getGameId = getGameId;
    }

    /* JADX INFO: renamed from: buildConfig-LaDbsBc, reason: not valid java name */
    private final ISAdQualityConfig m157buildConfigLaDbsBc(final long j, ByteString byteString) {
        ISAdQualityConfig.Builder builderAddAdQualityInitListener = new ISAdQualityConfig.Builder().setInitializationSource("UnityAds").setLogLevel(mapLogLevel(this.logger.getLogLevel())).setMetaData("uads_session_token", ProtobufExtensionsKt.toBase64$default(byteString, false, 1, null)).addAdQualityInitListener(new ISAdQualityInitListener() { // from class: com.unity3d.ads.core.domain.adquality.AndroidInitializeAdQuality$buildConfig$configBuilder$1
            public void adQualitySdkInitFailed(ISAdQualityInitError isAdQualityInitError, String message) {
                m.f(isAdQualityInitError, "isAdQualityInitError");
                m.f(message, "message");
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME, Double.valueOf(a.d(f.b(j))), z.p0(new g("reason", isAdQualityInitError.name()), new g("reason_debug", message)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                Logger.DefaultImpls.error$default(this.logger, "Ad Quality failed to initialize: ".concat(message), null, 2, null);
            }

            public void adQualitySdkInitSuccess() {
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME, Double.valueOf(a.d(f.b(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            }
        });
        String userIdentifier = UnityAds.getUserIdentifier();
        if (userIdentifier != null) {
            builderAddAdQualityInitListener.setUserId(userIdentifier);
        }
        ISAdQualityConfig iSAdQualityConfigBuild = builderAddAdQualityInitListener.build();
        m.e(iSAdQualityConfigBuild, "build(...)");
        return iSAdQualityConfigBuild;
    }

    private final ISAdQualityLogLevel mapLogLevel(LogLevelInternal logLevelInternal) {
        int i4 = WhenMappings.$EnumSwitchMapping$0[logLevelInternal.ordinal()];
        if (i4 == 1) {
            return ISAdQualityLogLevel.NONE;
        }
        if (i4 == 2) {
            return ISAdQualityLogLevel.ERROR;
        }
        if (i4 == 3) {
            return ISAdQualityLogLevel.INFO;
        }
        if (i4 == 4) {
            return ISAdQualityLogLevel.DEBUG;
        }
        if (i4 == 5) {
            return ISAdQualityLogLevel.VERBOSE;
        }
        throw new bb.m(false);
    }

    private final void reportLoadFailure(Throwable th2, String str) {
        this.logger.debug(new y(th2, 18));
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME;
        Double dValueOf = Double.valueOf(0.0d);
        String message = th2.getMessage();
        if (message == null) {
            message = str;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, dValueOf, a4.a.m("reason_debug", message), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String reportLoadFailure$lambda$3(Throwable th2) {
        return "Ad Quality SDK not available: " + th2.getMessage();
    }

    private final void safeRun(kg.a aVar) {
        try {
            aVar.invoke();
        } catch (ClassNotFoundException e10) {
            reportLoadFailure(e10, "ClassNotFoundException");
        } catch (NoClassDefFoundError e11) {
            reportLoadFailure(e11, "NoClassDefFoundError");
        } catch (NoSuchMethodError e12) {
            reportLoadFailure(e12, "NoSuchMethodError");
        } catch (Throwable th2) {
            this.logger.error("Ad Quality SDK initialization failed", th2);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME;
            Double dValueOf = Double.valueOf(0.0d);
            String message = th2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, dValueOf, a4.a.m("reason_debug", message), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        }
    }

    private final ISAdQualityConfig startInitialization(ByteString byteString) {
        long jB = d.b();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
        return m157buildConfigLaDbsBc(jB, byteString);
    }

    @Override // com.unity3d.ads.core.domain.adquality.InitializeAdQuality
    public void invoke(String appKey, ByteString sessionToken) {
        m.f(appKey, "appKey");
        m.f(sessionToken, "sessionToken");
        try {
            IronSourceAdQuality.getInstance().initialize(this.context, appKey, startInitialization(sessionToken));
        } catch (ClassNotFoundException e10) {
            reportLoadFailure(e10, "ClassNotFoundException");
        } catch (NoClassDefFoundError e11) {
            reportLoadFailure(e11, "NoClassDefFoundError");
        } catch (NoSuchMethodError e12) {
            reportLoadFailure(e12, "NoSuchMethodError");
        } catch (Throwable th2) {
            this.logger.error("Ad Quality SDK initialization failed", th2);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME;
            Double dValueOf = Double.valueOf(0.0d);
            String message = th2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, dValueOf, a4.a.m("reason_debug", message), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        }
    }

    @Override // com.unity3d.ads.core.domain.adquality.InitializeAdQuality
    public void invokeWithGameId(ByteString sessionToken) {
        m.f(sessionToken, "sessionToken");
        String strInvoke = this.getGameId.invoke();
        if (strInvoke == null || k.s0(strInvoke)) {
            return;
        }
        try {
            IronSourceAdQuality.getInstance().initializeWithGameId(this.context, strInvoke, startInitialization(sessionToken));
        } catch (ClassNotFoundException e10) {
            reportLoadFailure(e10, "ClassNotFoundException");
        } catch (NoClassDefFoundError e11) {
            reportLoadFailure(e11, "NoClassDefFoundError");
        } catch (NoSuchMethodError e12) {
            reportLoadFailure(e12, "NoSuchMethodError");
        } catch (Throwable th2) {
            this.logger.error("Ad Quality SDK initialization failed", th2);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_FAILURE_TIME;
            Double dValueOf = Double.valueOf(0.0d);
            String message = th2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, dValueOf, a4.a.m("reason_debug", message), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        }
    }
}
