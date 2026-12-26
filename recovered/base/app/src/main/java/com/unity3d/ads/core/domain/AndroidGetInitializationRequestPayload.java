package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.google.protobuf.kotlin.DslList;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.configuration.MediationInitBlobMetadataReader;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.datasource.GoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.InstallReferrerDataSource;
import com.unity3d.ads.core.data.datasource.ModuleInitParamsDataSource;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.domain.capability.GatherQuickCapabilities;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.InitializationDeviceInfoKt;
import gatewayprotocol.v1.InitializationRequestKt;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.QuickCapabilitiesKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.p;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGetInitializationRequestPayload implements GetInitializationRequestPayload {
    private static final String BLOB_EXTRA_KEY = "uads_init_blob";
    public static final Companion Companion = new Companion(null);
    private final DeviceInfoRepository deviceInfoRepository;
    private final GatherQuickCapabilities gatherQuickCapabilities;
    private final GetClientInfo getClientInfo;
    private final GoogleAppIdDataSource googleAppIdDataSource;
    private final InstallReferrerDataSource installReferrerDataSource;
    private final LegacyUserConsentRepository legacyUserConsentRepository;
    private final MediationInitBlobMetadataReader mediationInitBlobMetadataReader;
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;
    private final ModuleInitParamsDataSource moduleInitParamsDataSource;
    private final SessionRepository sessionRepository;
    private final TcfRepository tcfRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload", f = "AndroidGetInitializationRequestPayload.kt", l = {39, 40, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_COMPLETED_TIME_VALUE, 76, 91, 107, 117}, m = "invoke")
    public static final class AnonymousClass1 extends cg.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetInitializationRequestPayload.this.invoke(this);
        }
    }

    public AndroidGetInitializationRequestPayload(GetClientInfo getClientInfo, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, LegacyUserConsentRepository legacyUserConsentRepository, MediationInitBlobMetadataReader mediationInitBlobMetadataReader, InstallReferrerDataSource installReferrerDataSource, GoogleAppIdDataSource googleAppIdDataSource, ModuleInitParamsDataSource moduleInitParamsDataSource, MediationTraitsMetadataReader mediationTraitsMetadataReader, GatherQuickCapabilities gatherQuickCapabilities, TcfRepository tcfRepository) {
        m.f(getClientInfo, "getClientInfo");
        m.f(sessionRepository, "sessionRepository");
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(legacyUserConsentRepository, "legacyUserConsentRepository");
        m.f(mediationInitBlobMetadataReader, "mediationInitBlobMetadataReader");
        m.f(installReferrerDataSource, "installReferrerDataSource");
        m.f(googleAppIdDataSource, "googleAppIdDataSource");
        m.f(moduleInitParamsDataSource, "moduleInitParamsDataSource");
        m.f(mediationTraitsMetadataReader, "mediationTraitsMetadataReader");
        m.f(gatherQuickCapabilities, "gatherQuickCapabilities");
        m.f(tcfRepository, "tcfRepository");
        this.getClientInfo = getClientInfo;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.legacyUserConsentRepository = legacyUserConsentRepository;
        this.mediationInitBlobMetadataReader = mediationInitBlobMetadataReader;
        this.installReferrerDataSource = installReferrerDataSource;
        this.googleAppIdDataSource = googleAppIdDataSource;
        this.moduleInitParamsDataSource = moduleInitParamsDataSource;
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
        this.gatherQuickCapabilities = gatherQuickCapabilities;
        this.tcfRepository = tcfRepository;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:103:0x02be  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:114:0x0300  */
    /* JADX WARN: Code duplicated, block: B:117:0x030f  */
    /* JADX WARN: Code duplicated, block: B:119:0x031f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0324  */
    /* JADX WARN: Code duplicated, block: B:124:0x0327  */
    /* JADX WARN: Code duplicated, block: B:127:0x032c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0340  */
    /* JADX WARN: Code duplicated, block: B:135:0x0355  */
    /* JADX WARN: Code duplicated, block: B:138:0x035b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0366  */
    /* JADX WARN: Code duplicated, block: B:145:0x0379  */
    /* JADX WARN: Code duplicated, block: B:150:0x0394  */
    /* JADX WARN: Code duplicated, block: B:153:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:155:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:15:0x0066 A[PHI: r1 r4 r9
      0x0066: PHI (r1v57 java.lang.Object) = (r1v54 java.lang.Object), (r1v1 java.lang.Object) binds: [B:86:0x0298, B:14:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r4v52 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v49 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v55 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:86:0x0298, B:14:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r9v23 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r9v20 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r9v26 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:86:0x0298, B:14:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:160:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:41:0x0129  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:48:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0203  */
    /* JADX WARN: Code duplicated, block: B:55:0x0217 A[PHI: r1 r4 r9
      0x0217: PHI (r1v37 java.lang.Object) = (r1v36 java.lang.Object), (r1v1 java.lang.Object) binds: [B:53:0x0213, B:18:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x0217: PHI (r4v43 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v40 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v45 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:53:0x0213, B:18:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x0217: PHI (r9v14 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r9v11 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r9v16 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:53:0x0213, B:18:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x021b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0224  */
    /* JADX WARN: Code duplicated, block: B:63:0x0227  */
    /* JADX WARN: Code duplicated, block: B:67:0x023b A[PHI: r1 r4 r9
      0x023b: PHI (r1v41 java.lang.Object) = (r1v40 java.lang.Object), (r1v1 java.lang.Object) binds: [B:65:0x0237, B:17:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x023b: PHI (r4v46 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v43 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v48 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:65:0x0237, B:17:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x023b: PHI (r9v17 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r9v14 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r9v19 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:65:0x0237, B:17:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0243  */
    /* JADX WARN: Code duplicated, block: B:73:0x0257 A[PHI: r1 r4 r9
      0x0257: PHI (r1v45 java.lang.Object) = (r1v44 java.lang.Object), (r1v1 java.lang.Object) binds: [B:71:0x0253, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0257: PHI (r4v49 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v46 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v51 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:71:0x0253, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0257: PHI (r9v20 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r9v17 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r9v22 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:71:0x0253, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x025f  */
    /* JADX WARN: Code duplicated, block: B:78:0x026a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0275  */
    /* JADX WARN: Code duplicated, block: B:84:0x0284  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:94:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ae  */
    @Override // com.unity3d.ads.core.domain.GetInitializationRequestPayload
    public Object invoke(ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        InitializationRequestKt.Dsl dsl_create;
        boolean z2;
        InitializationRequestKt.Dsl dsl;
        InitializationRequestKt.Dsl dsl2;
        InitializationRequestKt.Dsl dsl3;
        String analyticsUserId;
        InitializationRequestKt.Dsl dsl4;
        InitializationRequestKt.Dsl dsl5;
        ByteString byteString;
        String str;
        boolean z8;
        ByteString byteString2;
        ByteString byteString3;
        String legacyFlowUserConsent;
        String unityInstallationId;
        String unityMegaSessionId;
        final InitializationRequestKt.Dsl dsl6;
        InitializationRequestKt.Dsl dsl7;
        String str2;
        boolean z10;
        String str3;
        InitializationConfigurationInternal initializationConfiguration;
        DslList moduleInitParams;
        Object objInvoke;
        DslList dslList;
        InitializationRequestKt.Dsl dsl8;
        Map<String, String> extras;
        String str4;
        ByteString byteStringUtf8;
        InitializationRequestKt.Dsl dsl9;
        InitializationRequestKt.Dsl dsl10;
        Object obj;
        String str5;
        ByteString byteStringUtf9;
        String userIdentifier;
        String str6;
        String tcfString;
        String googleAppId;
        InitializationRequestOuterClass.InstallReferrer installReferrer;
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
        Object objInvoke2 = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        switch (anonymousClass1.label) {
            case 0:
                n5.y(objInvoke2);
                InitializationRequestKt.Dsl.Companion companion = InitializationRequestKt.Dsl.Companion;
                InitializationRequestOuterClass.InitializationRequest.Builder builderNewBuilder = InitializationRequestOuterClass.InitializationRequest.newBuilder();
                m.e(builderNewBuilder, "newBuilder(...)");
                dsl_create = companion._create(builderNewBuilder);
                Storage storage = StorageManager.getStorage(StorageManager.StorageType.PRIVATE);
                if (storage.readStorage()) {
                    Object obj2 = storage.get("configuration.hasInitialized");
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    if (bool != null ? bool.booleanValue() : false) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                dsl_create.setIsFirstInit(!z2);
                GetClientInfo getClientInfo = this.getClientInfo;
                anonymousClass1.L$0 = dsl_create;
                anonymousClass1.L$1 = dsl_create;
                anonymousClass1.L$2 = dsl_create;
                anonymousClass1.label = 1;
                objInvoke2 = getClientInfo.invoke(anonymousClass1);
                if (objInvoke2 != aVar) {
                    dsl = dsl_create;
                    dsl2 = dsl;
                    dsl_create.setClientInfo((ClientInfoOuterClass.ClientInfo) objInvoke2);
                    DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
                    anonymousClass1.L$0 = dsl2;
                    anonymousClass1.L$1 = dsl;
                    anonymousClass1.L$2 = dsl;
                    anonymousClass1.label = 2;
                    objInvoke2 = deviceInfoRepository.getIdfi(anonymousClass1);
                    if (objInvoke2 != aVar) {
                        dsl3 = dsl;
                        dsl3.setIdfi((String) objInvoke2);
                        analyticsUserId = this.deviceInfoRepository.getAnalyticsUserId();
                        if (analyticsUserId != null) {
                            dsl.setAnalyticsUserId(analyticsUserId);
                        }
                        dsl.setSessionId(this.sessionRepository.getSessionId());
                        InitializationDeviceInfoKt.Dsl.Companion companion2 = InitializationDeviceInfoKt.Dsl.Companion;
                        InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder2 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                        m.e(builderNewBuilder2, "newBuilder(...)");
                        InitializationDeviceInfoKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
                        dsl_create2.setBundleId(this.deviceInfoRepository.getAppName());
                        dsl_create2.setDeviceModel(this.deviceInfoRepository.getModel());
                        dsl_create2.setDeviceMake(this.deviceInfoRepository.getManufacturer());
                        dsl_create2.setOsVersion(this.deviceInfoRepository.getOsVersion());
                        dsl_create2.setTotalDiskSpace(this.deviceInfoRepository.getTotalDiskSpace());
                        dsl_create2.setTotalRamMemory(this.deviceInfoRepository.getTotalRamMemory());
                        dsl_create2.setCurrentUiTheme(this.deviceInfoRepository.getCurrentUiTheme());
                        dsl_create2.setNetworkOperator(this.deviceInfoRepository.getNetworkOperator());
                        dsl_create2.setBatteryLevel(this.deviceInfoRepository.getBatteryLevel());
                        dsl_create2.setBatteryStatus(this.deviceInfoRepository.getBatteryStatus());
                        dsl_create2.setSystemBootTime(this.deviceInfoRepository.getSystemBootTime());
                        dsl_create2.setLanguage(this.deviceInfoRepository.getLanguage());
                        dsl_create2.setLocalList(wf.m.s0(this.deviceInfoRepository.getLocaleList(), ",", null, null, null, 62));
                        dsl_create2.setConnectionType(this.deviceInfoRepository.getConnectionTypeStr());
                        dsl_create2.setBundleVersion(this.deviceInfoRepository.getBundleVersion());
                        dsl.setDeviceInfo(dsl_create2._build());
                        DeviceInfoRepository deviceInfoRepository2 = this.deviceInfoRepository;
                        anonymousClass1.L$0 = dsl2;
                        anonymousClass1.L$1 = dsl;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        objInvoke2 = deviceInfoRepository2.getAuidByteString(anonymousClass1);
                        if (objInvoke2 != aVar) {
                            dsl4 = dsl;
                            dsl5 = dsl2;
                            byteString = (ByteString) objInvoke2;
                            if (byteString != null) {
                                dsl4.setAuid(byteString);
                            }
                            DeviceInfoRepository deviceInfoRepository3 = this.deviceInfoRepository;
                            anonymousClass1.L$0 = dsl5;
                            anonymousClass1.L$1 = dsl4;
                            anonymousClass1.label = 4;
                            objInvoke2 = deviceInfoRepository3.getAuidString(anonymousClass1);
                            if (objInvoke2 != aVar) {
                                str = (String) objInvoke2;
                                if (str != null || str.length() == 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (!z8) {
                                    dsl4.setAuidString(str);
                                }
                                SessionRepository sessionRepository = this.sessionRepository;
                                anonymousClass1.L$0 = dsl5;
                                anonymousClass1.L$1 = dsl4;
                                anonymousClass1.label = 5;
                                objInvoke2 = sessionRepository.getPrivacy(anonymousClass1);
                                if (objInvoke2 != aVar) {
                                    byteString2 = (ByteString) objInvoke2;
                                    if (!byteString2.isEmpty()) {
                                        dsl4.setPrivacy(byteString2);
                                    }
                                    SessionRepository sessionRepository2 = this.sessionRepository;
                                    anonymousClass1.L$0 = dsl5;
                                    anonymousClass1.L$1 = dsl4;
                                    anonymousClass1.label = 6;
                                    objInvoke2 = sessionRepository2.getGatewayCache(anonymousClass1);
                                    if (objInvoke2 != aVar) {
                                        byteString3 = (ByteString) objInvoke2;
                                        if (!byteString3.isEmpty()) {
                                            dsl4.setCache(byteString3);
                                        }
                                        legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                                        if (legacyFlowUserConsent != null) {
                                            dsl4.setLegacyFlowUserConsent(legacyFlowUserConsent);
                                        }
                                        unityInstallationId = this.sessionRepository.getUnityInstallationId();
                                        if (unityInstallationId != null) {
                                            dsl4.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                                        }
                                        unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                                        if (unityMegaSessionId != null) {
                                            dsl4.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                                        }
                                        DeviceInfoRepository deviceInfoRepository4 = this.deviceInfoRepository;
                                        anonymousClass1.L$0 = dsl5;
                                        anonymousClass1.L$1 = dsl4;
                                        anonymousClass1.label = 7;
                                        objInvoke2 = deviceInfoRepository4.getUnityBuildGuid(anonymousClass1);
                                        if (objInvoke2 != aVar) {
                                            InitializationRequestKt.Dsl dsl11 = dsl5;
                                            dsl6 = dsl4;
                                            dsl7 = dsl11;
                                            str2 = (String) objInvoke2;
                                            if (str2 != null || str2.length() == 0) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                objInvoke2 = null;
                                            }
                                            str3 = (String) objInvoke2;
                                            if (str3 != null) {
                                                dsl6.setUnityBuildGuid(str3);
                                            }
                                            initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                                            if (initializationConfiguration != null && (extras = initializationConfiguration.getExtras()) != null) {
                                                LinkedHashMap linkedHashMapZ0 = z.z0(extras);
                                                str4 = (String) linkedHashMapZ0.remove(BLOB_EXTRA_KEY);
                                                if (str4 != null && (byteStringUtf8 = ByteStringsKt.toByteStringUtf8(str4)) != null) {
                                                    new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                                        @Override // qg.l
                                                        public Object get() {
                                                            return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                        }

                                                        @Override // qg.h
                                                        public void set(Object obj3) {
                                                            ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                        }
                                                    }.set(byteStringUtf8);
                                                }
                                                dsl6.putAllExtras(dsl6.getExtrasMap(), linkedHashMapZ0);
                                            }
                                            moduleInitParams = dsl6.getModuleInitParams();
                                            ModuleInitParamsDataSource moduleInitParamsDataSource = this.moduleInitParamsDataSource;
                                            anonymousClass1.L$0 = dsl7;
                                            anonymousClass1.L$1 = dsl6;
                                            anonymousClass1.L$2 = dsl6;
                                            anonymousClass1.L$3 = moduleInitParams;
                                            anonymousClass1.label = 8;
                                            objInvoke = moduleInitParamsDataSource.invoke(anonymousClass1);
                                            if (objInvoke != aVar) {
                                                dslList = moduleInitParams;
                                                objInvoke2 = objInvoke;
                                                dsl8 = dsl6;
                                                dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                                                if (!dsl6.hasUadsInitBlob()) {
                                                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader = this.mediationInitBlobMetadataReader;
                                                    obj = mediationInitBlobMetadataReader.getJsonStorage().get(mediationInitBlobMetadataReader.getKey());
                                                    if (obj == null) {
                                                        obj = null;
                                                    } else {
                                                        if (!(obj instanceof String)) {
                                                            obj = null;
                                                        }
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                    }
                                                    str5 = (String) obj;
                                                    if (str5 != null && (byteStringUtf9 = ByteStringsKt.toByteStringUtf8(str5)) != null) {
                                                        new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                                            @Override // qg.l
                                                            public Object get() {
                                                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                            }

                                                            @Override // qg.h
                                                            public void set(Object obj3) {
                                                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                            }
                                                        }.set(byteStringUtf9);
                                                    }
                                                }
                                                if (dsl6.getIsFirstInit()) {
                                                    InstallReferrerDataSource installReferrerDataSource = this.installReferrerDataSource;
                                                    anonymousClass1.L$0 = dsl7;
                                                    anonymousClass1.L$1 = dsl6;
                                                    anonymousClass1.L$2 = null;
                                                    anonymousClass1.L$3 = null;
                                                    anonymousClass1.label = 9;
                                                    objInvoke2 = installReferrerDataSource.invoke(anonymousClass1);
                                                    if (objInvoke2 != aVar) {
                                                        dsl9 = dsl7;
                                                        dsl10 = dsl6;
                                                        installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                                                        if (installReferrer != null) {
                                                            dsl10.setInstallReferrer(installReferrer);
                                                        }
                                                        dsl7 = dsl9;
                                                        dsl6 = dsl10;
                                                    }
                                                }
                                                userIdentifier = UnityAds.getUserIdentifier();
                                                if (userIdentifier != null) {
                                                    dsl6.setExternalUserIdentifier(userIdentifier);
                                                }
                                                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId() && (googleAppId = this.googleAppIdDataSource.getGoogleAppId()) != null) {
                                                    dsl6.setGoogleAppId(googleAppId);
                                                }
                                                if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                                                    QuickCapabilitiesKt.Dsl.Companion companion3 = QuickCapabilitiesKt.Dsl.Companion;
                                                    InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder3 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                                                    m.e(builderNewBuilder3, "newBuilder(...)");
                                                    QuickCapabilitiesKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
                                                    dsl_create3.setAndroid(this.gatherQuickCapabilities.invoke());
                                                    dsl6.setQuickCapabilities(dsl_create3._build());
                                                }
                                                String installSource = this.deviceInfoRepository.getInstallSource();
                                                str6 = installSource.length() > 0 ? installSource : null;
                                                if (str6 != null) {
                                                    dsl6.setInstallSource(str6);
                                                }
                                                tcfString = this.tcfRepository.getTcfString();
                                                if (tcfString != null) {
                                                    dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                                                }
                                                return dsl7._build();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return aVar;
            case 1:
                dsl_create = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl2 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                dsl_create.setClientInfo((ClientInfoOuterClass.ClientInfo) objInvoke2);
                DeviceInfoRepository deviceInfoRepository5 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl2;
                anonymousClass1.L$1 = dsl;
                anonymousClass1.L$2 = dsl;
                anonymousClass1.label = 2;
                objInvoke2 = deviceInfoRepository5.getIdfi(anonymousClass1);
                if (objInvoke2 != aVar) {
                    dsl3 = dsl;
                    dsl3.setIdfi((String) objInvoke2);
                    analyticsUserId = this.deviceInfoRepository.getAnalyticsUserId();
                    if (analyticsUserId != null) {
                        dsl.setAnalyticsUserId(analyticsUserId);
                    }
                    dsl.setSessionId(this.sessionRepository.getSessionId());
                    InitializationDeviceInfoKt.Dsl.Companion companion4 = InitializationDeviceInfoKt.Dsl.Companion;
                    InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder4 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                    m.e(builderNewBuilder4, "newBuilder(...)");
                    InitializationDeviceInfoKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
                    dsl_create4.setBundleId(this.deviceInfoRepository.getAppName());
                    dsl_create4.setDeviceModel(this.deviceInfoRepository.getModel());
                    dsl_create4.setDeviceMake(this.deviceInfoRepository.getManufacturer());
                    dsl_create4.setOsVersion(this.deviceInfoRepository.getOsVersion());
                    dsl_create4.setTotalDiskSpace(this.deviceInfoRepository.getTotalDiskSpace());
                    dsl_create4.setTotalRamMemory(this.deviceInfoRepository.getTotalRamMemory());
                    dsl_create4.setCurrentUiTheme(this.deviceInfoRepository.getCurrentUiTheme());
                    dsl_create4.setNetworkOperator(this.deviceInfoRepository.getNetworkOperator());
                    dsl_create4.setBatteryLevel(this.deviceInfoRepository.getBatteryLevel());
                    dsl_create4.setBatteryStatus(this.deviceInfoRepository.getBatteryStatus());
                    dsl_create4.setSystemBootTime(this.deviceInfoRepository.getSystemBootTime());
                    dsl_create4.setLanguage(this.deviceInfoRepository.getLanguage());
                    dsl_create4.setLocalList(wf.m.s0(this.deviceInfoRepository.getLocaleList(), ",", null, null, null, 62));
                    dsl_create4.setConnectionType(this.deviceInfoRepository.getConnectionTypeStr());
                    dsl_create4.setBundleVersion(this.deviceInfoRepository.getBundleVersion());
                    dsl.setDeviceInfo(dsl_create4._build());
                    DeviceInfoRepository deviceInfoRepository6 = this.deviceInfoRepository;
                    anonymousClass1.L$0 = dsl2;
                    anonymousClass1.L$1 = dsl;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 3;
                    objInvoke2 = deviceInfoRepository6.getAuidByteString(anonymousClass1);
                    if (objInvoke2 != aVar) {
                        dsl4 = dsl;
                        dsl5 = dsl2;
                        byteString = (ByteString) objInvoke2;
                        if (byteString != null) {
                            dsl4.setAuid(byteString);
                        }
                        DeviceInfoRepository deviceInfoRepository7 = this.deviceInfoRepository;
                        anonymousClass1.L$0 = dsl5;
                        anonymousClass1.L$1 = dsl4;
                        anonymousClass1.label = 4;
                        objInvoke2 = deviceInfoRepository7.getAuidString(anonymousClass1);
                        if (objInvoke2 != aVar) {
                            str = (String) objInvoke2;
                            if (str != null) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (!z8) {
                                dsl4.setAuidString(str);
                            }
                            SessionRepository sessionRepository3 = this.sessionRepository;
                            anonymousClass1.L$0 = dsl5;
                            anonymousClass1.L$1 = dsl4;
                            anonymousClass1.label = 5;
                            objInvoke2 = sessionRepository3.getPrivacy(anonymousClass1);
                            if (objInvoke2 != aVar) {
                                byteString2 = (ByteString) objInvoke2;
                                if (!byteString2.isEmpty()) {
                                    dsl4.setPrivacy(byteString2);
                                }
                                SessionRepository sessionRepository4 = this.sessionRepository;
                                anonymousClass1.L$0 = dsl5;
                                anonymousClass1.L$1 = dsl4;
                                anonymousClass1.label = 6;
                                objInvoke2 = sessionRepository4.getGatewayCache(anonymousClass1);
                                if (objInvoke2 != aVar) {
                                    byteString3 = (ByteString) objInvoke2;
                                    if (!byteString3.isEmpty()) {
                                        dsl4.setCache(byteString3);
                                    }
                                    legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                                    if (legacyFlowUserConsent != null) {
                                        dsl4.setLegacyFlowUserConsent(legacyFlowUserConsent);
                                    }
                                    unityInstallationId = this.sessionRepository.getUnityInstallationId();
                                    if (unityInstallationId != null) {
                                        dsl4.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                                    }
                                    unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                                    if (unityMegaSessionId != null) {
                                        dsl4.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                                    }
                                    DeviceInfoRepository deviceInfoRepository8 = this.deviceInfoRepository;
                                    anonymousClass1.L$0 = dsl5;
                                    anonymousClass1.L$1 = dsl4;
                                    anonymousClass1.label = 7;
                                    objInvoke2 = deviceInfoRepository8.getUnityBuildGuid(anonymousClass1);
                                    if (objInvoke2 != aVar) {
                                        InitializationRequestKt.Dsl dsl12 = dsl5;
                                        dsl6 = dsl4;
                                        dsl7 = dsl12;
                                        str2 = (String) objInvoke2;
                                        if (str2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = true;
                                        }
                                        if (z10) {
                                            objInvoke2 = null;
                                        }
                                        str3 = (String) objInvoke2;
                                        if (str3 != null) {
                                            dsl6.setUnityBuildGuid(str3);
                                        }
                                        initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                                        if (initializationConfiguration != null) {
                                            LinkedHashMap linkedHashMapZ1 = z.z0(extras);
                                            str4 = (String) linkedHashMapZ1.remove(BLOB_EXTRA_KEY);
                                            if (str4 != null) {
                                                new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                                    @Override // qg.l
                                                    public Object get() {
                                                        return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                    }

                                                    @Override // qg.h
                                                    public void set(Object obj3) {
                                                        ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                    }
                                                }.set(byteStringUtf8);
                                            }
                                            dsl6.putAllExtras(dsl6.getExtrasMap(), linkedHashMapZ1);
                                        }
                                        moduleInitParams = dsl6.getModuleInitParams();
                                        ModuleInitParamsDataSource moduleInitParamsDataSource2 = this.moduleInitParamsDataSource;
                                        anonymousClass1.L$0 = dsl7;
                                        anonymousClass1.L$1 = dsl6;
                                        anonymousClass1.L$2 = dsl6;
                                        anonymousClass1.L$3 = moduleInitParams;
                                        anonymousClass1.label = 8;
                                        objInvoke = moduleInitParamsDataSource2.invoke(anonymousClass1);
                                        if (objInvoke != aVar) {
                                            dslList = moduleInitParams;
                                            objInvoke2 = objInvoke;
                                            dsl8 = dsl6;
                                            dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                                            if (!dsl6.hasUadsInitBlob()) {
                                                MediationInitBlobMetadataReader mediationInitBlobMetadataReader2 = this.mediationInitBlobMetadataReader;
                                                obj = mediationInitBlobMetadataReader2.getJsonStorage().get(mediationInitBlobMetadataReader2.getKey());
                                                if (obj == null) {
                                                    obj = null;
                                                } else {
                                                    if (!(obj instanceof String)) {
                                                        obj = null;
                                                    }
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                }
                                                str5 = (String) obj;
                                                if (str5 != null) {
                                                    new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                                        @Override // qg.l
                                                        public Object get() {
                                                            return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                        }

                                                        @Override // qg.h
                                                        public void set(Object obj3) {
                                                            ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                        }
                                                    }.set(byteStringUtf9);
                                                }
                                            }
                                            if (dsl6.getIsFirstInit()) {
                                                InstallReferrerDataSource installReferrerDataSource2 = this.installReferrerDataSource;
                                                anonymousClass1.L$0 = dsl7;
                                                anonymousClass1.L$1 = dsl6;
                                                anonymousClass1.L$2 = null;
                                                anonymousClass1.L$3 = null;
                                                anonymousClass1.label = 9;
                                                objInvoke2 = installReferrerDataSource2.invoke(anonymousClass1);
                                                if (objInvoke2 != aVar) {
                                                    dsl9 = dsl7;
                                                    dsl10 = dsl6;
                                                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                                                    if (installReferrer != null) {
                                                        dsl10.setInstallReferrer(installReferrer);
                                                    }
                                                    dsl7 = dsl9;
                                                    dsl6 = dsl10;
                                                }
                                            }
                                            userIdentifier = UnityAds.getUserIdentifier();
                                            if (userIdentifier != null) {
                                                dsl6.setExternalUserIdentifier(userIdentifier);
                                            }
                                            if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                                                dsl6.setGoogleAppId(googleAppId);
                                            }
                                            if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                                                QuickCapabilitiesKt.Dsl.Companion companion5 = QuickCapabilitiesKt.Dsl.Companion;
                                                InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder5 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                                                m.e(builderNewBuilder5, "newBuilder(...)");
                                                QuickCapabilitiesKt.Dsl dsl_create5 = companion5._create(builderNewBuilder5);
                                                dsl_create5.setAndroid(this.gatherQuickCapabilities.invoke());
                                                dsl6.setQuickCapabilities(dsl_create5._build());
                                            }
                                            String installSource2 = this.deviceInfoRepository.getInstallSource();
                                            if (installSource2.length() > 0) {
                                            }
                                            if (str6 != null) {
                                                dsl6.setInstallSource(str6);
                                            }
                                            tcfString = this.tcfRepository.getTcfString();
                                            if (tcfString != null) {
                                                dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                                            }
                                            return dsl7._build();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return aVar;
            case 2:
                dsl3 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl2 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                dsl3.setIdfi((String) objInvoke2);
                analyticsUserId = this.deviceInfoRepository.getAnalyticsUserId();
                if (analyticsUserId != null) {
                    dsl.setAnalyticsUserId(analyticsUserId);
                }
                dsl.setSessionId(this.sessionRepository.getSessionId());
                InitializationDeviceInfoKt.Dsl.Companion companion6 = InitializationDeviceInfoKt.Dsl.Companion;
                InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder6 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                m.e(builderNewBuilder6, "newBuilder(...)");
                InitializationDeviceInfoKt.Dsl dsl_create6 = companion6._create(builderNewBuilder6);
                dsl_create6.setBundleId(this.deviceInfoRepository.getAppName());
                dsl_create6.setDeviceModel(this.deviceInfoRepository.getModel());
                dsl_create6.setDeviceMake(this.deviceInfoRepository.getManufacturer());
                dsl_create6.setOsVersion(this.deviceInfoRepository.getOsVersion());
                dsl_create6.setTotalDiskSpace(this.deviceInfoRepository.getTotalDiskSpace());
                dsl_create6.setTotalRamMemory(this.deviceInfoRepository.getTotalRamMemory());
                dsl_create6.setCurrentUiTheme(this.deviceInfoRepository.getCurrentUiTheme());
                dsl_create6.setNetworkOperator(this.deviceInfoRepository.getNetworkOperator());
                dsl_create6.setBatteryLevel(this.deviceInfoRepository.getBatteryLevel());
                dsl_create6.setBatteryStatus(this.deviceInfoRepository.getBatteryStatus());
                dsl_create6.setSystemBootTime(this.deviceInfoRepository.getSystemBootTime());
                dsl_create6.setLanguage(this.deviceInfoRepository.getLanguage());
                dsl_create6.setLocalList(wf.m.s0(this.deviceInfoRepository.getLocaleList(), ",", null, null, null, 62));
                dsl_create6.setConnectionType(this.deviceInfoRepository.getConnectionTypeStr());
                dsl_create6.setBundleVersion(this.deviceInfoRepository.getBundleVersion());
                dsl.setDeviceInfo(dsl_create6._build());
                DeviceInfoRepository deviceInfoRepository9 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl2;
                anonymousClass1.L$1 = dsl;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                objInvoke2 = deviceInfoRepository9.getAuidByteString(anonymousClass1);
                if (objInvoke2 != aVar) {
                    dsl4 = dsl;
                    dsl5 = dsl2;
                    byteString = (ByteString) objInvoke2;
                    if (byteString != null) {
                        dsl4.setAuid(byteString);
                    }
                    DeviceInfoRepository deviceInfoRepository10 = this.deviceInfoRepository;
                    anonymousClass1.L$0 = dsl5;
                    anonymousClass1.L$1 = dsl4;
                    anonymousClass1.label = 4;
                    objInvoke2 = deviceInfoRepository10.getAuidString(anonymousClass1);
                    if (objInvoke2 != aVar) {
                        str = (String) objInvoke2;
                        if (str != null) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (!z8) {
                            dsl4.setAuidString(str);
                        }
                        SessionRepository sessionRepository5 = this.sessionRepository;
                        anonymousClass1.L$0 = dsl5;
                        anonymousClass1.L$1 = dsl4;
                        anonymousClass1.label = 5;
                        objInvoke2 = sessionRepository5.getPrivacy(anonymousClass1);
                        if (objInvoke2 != aVar) {
                            byteString2 = (ByteString) objInvoke2;
                            if (!byteString2.isEmpty()) {
                                dsl4.setPrivacy(byteString2);
                            }
                            SessionRepository sessionRepository6 = this.sessionRepository;
                            anonymousClass1.L$0 = dsl5;
                            anonymousClass1.L$1 = dsl4;
                            anonymousClass1.label = 6;
                            objInvoke2 = sessionRepository6.getGatewayCache(anonymousClass1);
                            if (objInvoke2 != aVar) {
                                byteString3 = (ByteString) objInvoke2;
                                if (!byteString3.isEmpty()) {
                                    dsl4.setCache(byteString3);
                                }
                                legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                                if (legacyFlowUserConsent != null) {
                                    dsl4.setLegacyFlowUserConsent(legacyFlowUserConsent);
                                }
                                unityInstallationId = this.sessionRepository.getUnityInstallationId();
                                if (unityInstallationId != null) {
                                    dsl4.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                                }
                                unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                                if (unityMegaSessionId != null) {
                                    dsl4.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                                }
                                DeviceInfoRepository deviceInfoRepository11 = this.deviceInfoRepository;
                                anonymousClass1.L$0 = dsl5;
                                anonymousClass1.L$1 = dsl4;
                                anonymousClass1.label = 7;
                                objInvoke2 = deviceInfoRepository11.getUnityBuildGuid(anonymousClass1);
                                if (objInvoke2 != aVar) {
                                    InitializationRequestKt.Dsl dsl13 = dsl5;
                                    dsl6 = dsl4;
                                    dsl7 = dsl13;
                                    str2 = (String) objInvoke2;
                                    if (str2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    if (z10) {
                                        objInvoke2 = null;
                                    }
                                    str3 = (String) objInvoke2;
                                    if (str3 != null) {
                                        dsl6.setUnityBuildGuid(str3);
                                    }
                                    initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                                    if (initializationConfiguration != null) {
                                        LinkedHashMap linkedHashMapZ2 = z.z0(extras);
                                        str4 = (String) linkedHashMapZ2.remove(BLOB_EXTRA_KEY);
                                        if (str4 != null) {
                                            new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                                @Override // qg.l
                                                public Object get() {
                                                    return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                }

                                                @Override // qg.h
                                                public void set(Object obj3) {
                                                    ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                }
                                            }.set(byteStringUtf8);
                                        }
                                        dsl6.putAllExtras(dsl6.getExtrasMap(), linkedHashMapZ2);
                                    }
                                    moduleInitParams = dsl6.getModuleInitParams();
                                    ModuleInitParamsDataSource moduleInitParamsDataSource3 = this.moduleInitParamsDataSource;
                                    anonymousClass1.L$0 = dsl7;
                                    anonymousClass1.L$1 = dsl6;
                                    anonymousClass1.L$2 = dsl6;
                                    anonymousClass1.L$3 = moduleInitParams;
                                    anonymousClass1.label = 8;
                                    objInvoke = moduleInitParamsDataSource3.invoke(anonymousClass1);
                                    if (objInvoke != aVar) {
                                        dslList = moduleInitParams;
                                        objInvoke2 = objInvoke;
                                        dsl8 = dsl6;
                                        dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                                        if (!dsl6.hasUadsInitBlob()) {
                                            MediationInitBlobMetadataReader mediationInitBlobMetadataReader3 = this.mediationInitBlobMetadataReader;
                                            obj = mediationInitBlobMetadataReader3.getJsonStorage().get(mediationInitBlobMetadataReader3.getKey());
                                            if (obj == null) {
                                                obj = null;
                                            } else {
                                                if (!(obj instanceof String)) {
                                                    obj = null;
                                                }
                                                if (obj == null) {
                                                    obj = null;
                                                }
                                            }
                                            str5 = (String) obj;
                                            if (str5 != null) {
                                                new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                                    @Override // qg.l
                                                    public Object get() {
                                                        return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                    }

                                                    @Override // qg.h
                                                    public void set(Object obj3) {
                                                        ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                    }
                                                }.set(byteStringUtf9);
                                            }
                                        }
                                        if (dsl6.getIsFirstInit()) {
                                            InstallReferrerDataSource installReferrerDataSource3 = this.installReferrerDataSource;
                                            anonymousClass1.L$0 = dsl7;
                                            anonymousClass1.L$1 = dsl6;
                                            anonymousClass1.L$2 = null;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.label = 9;
                                            objInvoke2 = installReferrerDataSource3.invoke(anonymousClass1);
                                            if (objInvoke2 != aVar) {
                                                dsl9 = dsl7;
                                                dsl10 = dsl6;
                                                installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                                                if (installReferrer != null) {
                                                    dsl10.setInstallReferrer(installReferrer);
                                                }
                                                dsl7 = dsl9;
                                                dsl6 = dsl10;
                                            }
                                        }
                                        userIdentifier = UnityAds.getUserIdentifier();
                                        if (userIdentifier != null) {
                                            dsl6.setExternalUserIdentifier(userIdentifier);
                                        }
                                        if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                                            dsl6.setGoogleAppId(googleAppId);
                                        }
                                        if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                                            QuickCapabilitiesKt.Dsl.Companion companion7 = QuickCapabilitiesKt.Dsl.Companion;
                                            InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder7 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                                            m.e(builderNewBuilder7, "newBuilder(...)");
                                            QuickCapabilitiesKt.Dsl dsl_create7 = companion7._create(builderNewBuilder7);
                                            dsl_create7.setAndroid(this.gatherQuickCapabilities.invoke());
                                            dsl6.setQuickCapabilities(dsl_create7._build());
                                        }
                                        String installSource3 = this.deviceInfoRepository.getInstallSource();
                                        if (installSource3.length() > 0) {
                                        }
                                        if (str6 != null) {
                                            dsl6.setInstallSource(str6);
                                        }
                                        tcfString = this.tcfRepository.getTcfString();
                                        if (tcfString != null) {
                                            dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                                        }
                                        return dsl7._build();
                                    }
                                }
                            }
                        }
                    }
                }
                return aVar;
            case 3:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                byteString = (ByteString) objInvoke2;
                if (byteString != null) {
                    dsl4.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository12 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl5;
                anonymousClass1.L$1 = dsl4;
                anonymousClass1.label = 4;
                objInvoke2 = deviceInfoRepository12.getAuidString(anonymousClass1);
                if (objInvoke2 != aVar) {
                    str = (String) objInvoke2;
                    if (str != null) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (!z8) {
                        dsl4.setAuidString(str);
                    }
                    SessionRepository sessionRepository7 = this.sessionRepository;
                    anonymousClass1.L$0 = dsl5;
                    anonymousClass1.L$1 = dsl4;
                    anonymousClass1.label = 5;
                    objInvoke2 = sessionRepository7.getPrivacy(anonymousClass1);
                    if (objInvoke2 != aVar) {
                        byteString2 = (ByteString) objInvoke2;
                        if (!byteString2.isEmpty()) {
                            dsl4.setPrivacy(byteString2);
                        }
                        SessionRepository sessionRepository8 = this.sessionRepository;
                        anonymousClass1.L$0 = dsl5;
                        anonymousClass1.L$1 = dsl4;
                        anonymousClass1.label = 6;
                        objInvoke2 = sessionRepository8.getGatewayCache(anonymousClass1);
                        if (objInvoke2 != aVar) {
                            byteString3 = (ByteString) objInvoke2;
                            if (!byteString3.isEmpty()) {
                                dsl4.setCache(byteString3);
                            }
                            legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                            if (legacyFlowUserConsent != null) {
                                dsl4.setLegacyFlowUserConsent(legacyFlowUserConsent);
                            }
                            unityInstallationId = this.sessionRepository.getUnityInstallationId();
                            if (unityInstallationId != null) {
                                dsl4.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                            }
                            unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                            if (unityMegaSessionId != null) {
                                dsl4.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                            }
                            DeviceInfoRepository deviceInfoRepository13 = this.deviceInfoRepository;
                            anonymousClass1.L$0 = dsl5;
                            anonymousClass1.L$1 = dsl4;
                            anonymousClass1.label = 7;
                            objInvoke2 = deviceInfoRepository13.getUnityBuildGuid(anonymousClass1);
                            if (objInvoke2 != aVar) {
                                InitializationRequestKt.Dsl dsl14 = dsl5;
                                dsl6 = dsl4;
                                dsl7 = dsl14;
                                str2 = (String) objInvoke2;
                                if (str2 != null) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                if (z10) {
                                    objInvoke2 = null;
                                }
                                str3 = (String) objInvoke2;
                                if (str3 != null) {
                                    dsl6.setUnityBuildGuid(str3);
                                }
                                initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                                if (initializationConfiguration != null) {
                                    LinkedHashMap linkedHashMapZ3 = z.z0(extras);
                                    str4 = (String) linkedHashMapZ3.remove(BLOB_EXTRA_KEY);
                                    if (str4 != null) {
                                        new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                            @Override // qg.l
                                            public Object get() {
                                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                            }

                                            @Override // qg.h
                                            public void set(Object obj3) {
                                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                            }
                                        }.set(byteStringUtf8);
                                    }
                                    dsl6.putAllExtras(dsl6.getExtrasMap(), linkedHashMapZ3);
                                }
                                moduleInitParams = dsl6.getModuleInitParams();
                                ModuleInitParamsDataSource moduleInitParamsDataSource4 = this.moduleInitParamsDataSource;
                                anonymousClass1.L$0 = dsl7;
                                anonymousClass1.L$1 = dsl6;
                                anonymousClass1.L$2 = dsl6;
                                anonymousClass1.L$3 = moduleInitParams;
                                anonymousClass1.label = 8;
                                objInvoke = moduleInitParamsDataSource4.invoke(anonymousClass1);
                                if (objInvoke != aVar) {
                                    dslList = moduleInitParams;
                                    objInvoke2 = objInvoke;
                                    dsl8 = dsl6;
                                    dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                                    if (!dsl6.hasUadsInitBlob()) {
                                        MediationInitBlobMetadataReader mediationInitBlobMetadataReader4 = this.mediationInitBlobMetadataReader;
                                        obj = mediationInitBlobMetadataReader4.getJsonStorage().get(mediationInitBlobMetadataReader4.getKey());
                                        if (obj == null) {
                                            obj = null;
                                        } else {
                                            if (!(obj instanceof String)) {
                                                obj = null;
                                            }
                                            if (obj == null) {
                                                obj = null;
                                            }
                                        }
                                        str5 = (String) obj;
                                        if (str5 != null) {
                                            new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                                @Override // qg.l
                                                public Object get() {
                                                    return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                }

                                                @Override // qg.h
                                                public void set(Object obj3) {
                                                    ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                }
                                            }.set(byteStringUtf9);
                                        }
                                    }
                                    if (dsl6.getIsFirstInit()) {
                                        InstallReferrerDataSource installReferrerDataSource4 = this.installReferrerDataSource;
                                        anonymousClass1.L$0 = dsl7;
                                        anonymousClass1.L$1 = dsl6;
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.label = 9;
                                        objInvoke2 = installReferrerDataSource4.invoke(anonymousClass1);
                                        if (objInvoke2 != aVar) {
                                            dsl9 = dsl7;
                                            dsl10 = dsl6;
                                            installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                                            if (installReferrer != null) {
                                                dsl10.setInstallReferrer(installReferrer);
                                            }
                                            dsl7 = dsl9;
                                            dsl6 = dsl10;
                                        }
                                    }
                                    userIdentifier = UnityAds.getUserIdentifier();
                                    if (userIdentifier != null) {
                                        dsl6.setExternalUserIdentifier(userIdentifier);
                                    }
                                    if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                                        dsl6.setGoogleAppId(googleAppId);
                                    }
                                    if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                                        QuickCapabilitiesKt.Dsl.Companion companion8 = QuickCapabilitiesKt.Dsl.Companion;
                                        InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder8 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                                        m.e(builderNewBuilder8, "newBuilder(...)");
                                        QuickCapabilitiesKt.Dsl dsl_create8 = companion8._create(builderNewBuilder8);
                                        dsl_create8.setAndroid(this.gatherQuickCapabilities.invoke());
                                        dsl6.setQuickCapabilities(dsl_create8._build());
                                    }
                                    String installSource4 = this.deviceInfoRepository.getInstallSource();
                                    if (installSource4.length() > 0) {
                                    }
                                    if (str6 != null) {
                                        dsl6.setInstallSource(str6);
                                    }
                                    tcfString = this.tcfRepository.getTcfString();
                                    if (tcfString != null) {
                                        dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                                    }
                                    return dsl7._build();
                                }
                            }
                        }
                    }
                }
                return aVar;
            case 4:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                str = (String) objInvoke2;
                if (str != null) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (!z8) {
                    dsl4.setAuidString(str);
                }
                SessionRepository sessionRepository9 = this.sessionRepository;
                anonymousClass1.L$0 = dsl5;
                anonymousClass1.L$1 = dsl4;
                anonymousClass1.label = 5;
                objInvoke2 = sessionRepository9.getPrivacy(anonymousClass1);
                if (objInvoke2 != aVar) {
                    byteString2 = (ByteString) objInvoke2;
                    if (!byteString2.isEmpty()) {
                        dsl4.setPrivacy(byteString2);
                    }
                    SessionRepository sessionRepository10 = this.sessionRepository;
                    anonymousClass1.L$0 = dsl5;
                    anonymousClass1.L$1 = dsl4;
                    anonymousClass1.label = 6;
                    objInvoke2 = sessionRepository10.getGatewayCache(anonymousClass1);
                    if (objInvoke2 != aVar) {
                        byteString3 = (ByteString) objInvoke2;
                        if (!byteString3.isEmpty()) {
                            dsl4.setCache(byteString3);
                        }
                        legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                        if (legacyFlowUserConsent != null) {
                            dsl4.setLegacyFlowUserConsent(legacyFlowUserConsent);
                        }
                        unityInstallationId = this.sessionRepository.getUnityInstallationId();
                        if (unityInstallationId != null) {
                            dsl4.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                        }
                        unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                        if (unityMegaSessionId != null) {
                            dsl4.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                        }
                        DeviceInfoRepository deviceInfoRepository14 = this.deviceInfoRepository;
                        anonymousClass1.L$0 = dsl5;
                        anonymousClass1.L$1 = dsl4;
                        anonymousClass1.label = 7;
                        objInvoke2 = deviceInfoRepository14.getUnityBuildGuid(anonymousClass1);
                        if (objInvoke2 != aVar) {
                            InitializationRequestKt.Dsl dsl15 = dsl5;
                            dsl6 = dsl4;
                            dsl7 = dsl15;
                            str2 = (String) objInvoke2;
                            if (str2 != null) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                objInvoke2 = null;
                            }
                            str3 = (String) objInvoke2;
                            if (str3 != null) {
                                dsl6.setUnityBuildGuid(str3);
                            }
                            initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                            if (initializationConfiguration != null) {
                                LinkedHashMap linkedHashMapZ4 = z.z0(extras);
                                str4 = (String) linkedHashMapZ4.remove(BLOB_EXTRA_KEY);
                                if (str4 != null) {
                                    new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                        @Override // qg.l
                                        public Object get() {
                                            return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                        }

                                        @Override // qg.h
                                        public void set(Object obj3) {
                                            ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                        }
                                    }.set(byteStringUtf8);
                                }
                                dsl6.putAllExtras(dsl6.getExtrasMap(), linkedHashMapZ4);
                            }
                            moduleInitParams = dsl6.getModuleInitParams();
                            ModuleInitParamsDataSource moduleInitParamsDataSource5 = this.moduleInitParamsDataSource;
                            anonymousClass1.L$0 = dsl7;
                            anonymousClass1.L$1 = dsl6;
                            anonymousClass1.L$2 = dsl6;
                            anonymousClass1.L$3 = moduleInitParams;
                            anonymousClass1.label = 8;
                            objInvoke = moduleInitParamsDataSource5.invoke(anonymousClass1);
                            if (objInvoke != aVar) {
                                dslList = moduleInitParams;
                                objInvoke2 = objInvoke;
                                dsl8 = dsl6;
                                dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                                if (!dsl6.hasUadsInitBlob()) {
                                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader5 = this.mediationInitBlobMetadataReader;
                                    obj = mediationInitBlobMetadataReader5.getJsonStorage().get(mediationInitBlobMetadataReader5.getKey());
                                    if (obj == null) {
                                        obj = null;
                                    } else {
                                        if (!(obj instanceof String)) {
                                            obj = null;
                                        }
                                        if (obj == null) {
                                            obj = null;
                                        }
                                    }
                                    str5 = (String) obj;
                                    if (str5 != null) {
                                        new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                            @Override // qg.l
                                            public Object get() {
                                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                            }

                                            @Override // qg.h
                                            public void set(Object obj3) {
                                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                            }
                                        }.set(byteStringUtf9);
                                    }
                                }
                                if (dsl6.getIsFirstInit()) {
                                    InstallReferrerDataSource installReferrerDataSource5 = this.installReferrerDataSource;
                                    anonymousClass1.L$0 = dsl7;
                                    anonymousClass1.L$1 = dsl6;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.label = 9;
                                    objInvoke2 = installReferrerDataSource5.invoke(anonymousClass1);
                                    if (objInvoke2 != aVar) {
                                        dsl9 = dsl7;
                                        dsl10 = dsl6;
                                        installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                                        if (installReferrer != null) {
                                            dsl10.setInstallReferrer(installReferrer);
                                        }
                                        dsl7 = dsl9;
                                        dsl6 = dsl10;
                                    }
                                }
                                userIdentifier = UnityAds.getUserIdentifier();
                                if (userIdentifier != null) {
                                    dsl6.setExternalUserIdentifier(userIdentifier);
                                }
                                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                                    dsl6.setGoogleAppId(googleAppId);
                                }
                                if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                                    QuickCapabilitiesKt.Dsl.Companion companion9 = QuickCapabilitiesKt.Dsl.Companion;
                                    InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder9 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                                    m.e(builderNewBuilder9, "newBuilder(...)");
                                    QuickCapabilitiesKt.Dsl dsl_create9 = companion9._create(builderNewBuilder9);
                                    dsl_create9.setAndroid(this.gatherQuickCapabilities.invoke());
                                    dsl6.setQuickCapabilities(dsl_create9._build());
                                }
                                String installSource5 = this.deviceInfoRepository.getInstallSource();
                                if (installSource5.length() > 0) {
                                }
                                if (str6 != null) {
                                    dsl6.setInstallSource(str6);
                                }
                                tcfString = this.tcfRepository.getTcfString();
                                if (tcfString != null) {
                                    dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                                }
                                return dsl7._build();
                            }
                        }
                    }
                }
                return aVar;
            case 5:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                byteString2 = (ByteString) objInvoke2;
                if (!byteString2.isEmpty()) {
                    dsl4.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository11 = this.sessionRepository;
                anonymousClass1.L$0 = dsl5;
                anonymousClass1.L$1 = dsl4;
                anonymousClass1.label = 6;
                objInvoke2 = sessionRepository11.getGatewayCache(anonymousClass1);
                if (objInvoke2 != aVar) {
                    byteString3 = (ByteString) objInvoke2;
                    if (!byteString3.isEmpty()) {
                        dsl4.setCache(byteString3);
                    }
                    legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                    if (legacyFlowUserConsent != null) {
                        dsl4.setLegacyFlowUserConsent(legacyFlowUserConsent);
                    }
                    unityInstallationId = this.sessionRepository.getUnityInstallationId();
                    if (unityInstallationId != null) {
                        dsl4.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                    }
                    unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                    if (unityMegaSessionId != null) {
                        dsl4.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                    }
                    DeviceInfoRepository deviceInfoRepository15 = this.deviceInfoRepository;
                    anonymousClass1.L$0 = dsl5;
                    anonymousClass1.L$1 = dsl4;
                    anonymousClass1.label = 7;
                    objInvoke2 = deviceInfoRepository15.getUnityBuildGuid(anonymousClass1);
                    if (objInvoke2 != aVar) {
                        InitializationRequestKt.Dsl dsl16 = dsl5;
                        dsl6 = dsl4;
                        dsl7 = dsl16;
                        str2 = (String) objInvoke2;
                        if (str2 != null) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            objInvoke2 = null;
                        }
                        str3 = (String) objInvoke2;
                        if (str3 != null) {
                            dsl6.setUnityBuildGuid(str3);
                        }
                        initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                        if (initializationConfiguration != null) {
                            LinkedHashMap linkedHashMapZ5 = z.z0(extras);
                            str4 = (String) linkedHashMapZ5.remove(BLOB_EXTRA_KEY);
                            if (str4 != null) {
                                new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                    @Override // qg.l
                                    public Object get() {
                                        return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                    }

                                    @Override // qg.h
                                    public void set(Object obj3) {
                                        ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                    }
                                }.set(byteStringUtf8);
                            }
                            dsl6.putAllExtras(dsl6.getExtrasMap(), linkedHashMapZ5);
                        }
                        moduleInitParams = dsl6.getModuleInitParams();
                        ModuleInitParamsDataSource moduleInitParamsDataSource6 = this.moduleInitParamsDataSource;
                        anonymousClass1.L$0 = dsl7;
                        anonymousClass1.L$1 = dsl6;
                        anonymousClass1.L$2 = dsl6;
                        anonymousClass1.L$3 = moduleInitParams;
                        anonymousClass1.label = 8;
                        objInvoke = moduleInitParamsDataSource6.invoke(anonymousClass1);
                        if (objInvoke != aVar) {
                            dslList = moduleInitParams;
                            objInvoke2 = objInvoke;
                            dsl8 = dsl6;
                            dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                            if (!dsl6.hasUadsInitBlob()) {
                                MediationInitBlobMetadataReader mediationInitBlobMetadataReader6 = this.mediationInitBlobMetadataReader;
                                obj = mediationInitBlobMetadataReader6.getJsonStorage().get(mediationInitBlobMetadataReader6.getKey());
                                if (obj == null) {
                                    obj = null;
                                } else {
                                    if (!(obj instanceof String)) {
                                        obj = null;
                                    }
                                    if (obj == null) {
                                        obj = null;
                                    }
                                }
                                str5 = (String) obj;
                                if (str5 != null) {
                                    new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                        @Override // qg.l
                                        public Object get() {
                                            return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                        }

                                        @Override // qg.h
                                        public void set(Object obj3) {
                                            ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                        }
                                    }.set(byteStringUtf9);
                                }
                            }
                            if (dsl6.getIsFirstInit()) {
                                InstallReferrerDataSource installReferrerDataSource6 = this.installReferrerDataSource;
                                anonymousClass1.L$0 = dsl7;
                                anonymousClass1.L$1 = dsl6;
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 9;
                                objInvoke2 = installReferrerDataSource6.invoke(anonymousClass1);
                                if (objInvoke2 != aVar) {
                                    dsl9 = dsl7;
                                    dsl10 = dsl6;
                                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                                    if (installReferrer != null) {
                                        dsl10.setInstallReferrer(installReferrer);
                                    }
                                    dsl7 = dsl9;
                                    dsl6 = dsl10;
                                }
                            }
                            userIdentifier = UnityAds.getUserIdentifier();
                            if (userIdentifier != null) {
                                dsl6.setExternalUserIdentifier(userIdentifier);
                            }
                            if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                                dsl6.setGoogleAppId(googleAppId);
                            }
                            if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                                QuickCapabilitiesKt.Dsl.Companion companion10 = QuickCapabilitiesKt.Dsl.Companion;
                                InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder10 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                                m.e(builderNewBuilder10, "newBuilder(...)");
                                QuickCapabilitiesKt.Dsl dsl_create10 = companion10._create(builderNewBuilder10);
                                dsl_create10.setAndroid(this.gatherQuickCapabilities.invoke());
                                dsl6.setQuickCapabilities(dsl_create10._build());
                            }
                            String installSource6 = this.deviceInfoRepository.getInstallSource();
                            if (installSource6.length() > 0) {
                            }
                            if (str6 != null) {
                                dsl6.setInstallSource(str6);
                            }
                            tcfString = this.tcfRepository.getTcfString();
                            if (tcfString != null) {
                                dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                            }
                            return dsl7._build();
                        }
                    }
                }
                return aVar;
            case 6:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                byteString3 = (ByteString) objInvoke2;
                if (!byteString3.isEmpty()) {
                    dsl4.setCache(byteString3);
                }
                legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl4.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = this.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl4.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl4.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository16 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl5;
                anonymousClass1.L$1 = dsl4;
                anonymousClass1.label = 7;
                objInvoke2 = deviceInfoRepository16.getUnityBuildGuid(anonymousClass1);
                if (objInvoke2 != aVar) {
                    InitializationRequestKt.Dsl dsl17 = dsl5;
                    dsl6 = dsl4;
                    dsl7 = dsl17;
                    str2 = (String) objInvoke2;
                    if (str2 != null) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        objInvoke2 = null;
                    }
                    str3 = (String) objInvoke2;
                    if (str3 != null) {
                        dsl6.setUnityBuildGuid(str3);
                    }
                    initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                    if (initializationConfiguration != null) {
                        LinkedHashMap linkedHashMapZ6 = z.z0(extras);
                        str4 = (String) linkedHashMapZ6.remove(BLOB_EXTRA_KEY);
                        if (str4 != null) {
                            new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                @Override // qg.l
                                public Object get() {
                                    return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                }

                                @Override // qg.h
                                public void set(Object obj3) {
                                    ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                }
                            }.set(byteStringUtf8);
                        }
                        dsl6.putAllExtras(dsl6.getExtrasMap(), linkedHashMapZ6);
                    }
                    moduleInitParams = dsl6.getModuleInitParams();
                    ModuleInitParamsDataSource moduleInitParamsDataSource7 = this.moduleInitParamsDataSource;
                    anonymousClass1.L$0 = dsl7;
                    anonymousClass1.L$1 = dsl6;
                    anonymousClass1.L$2 = dsl6;
                    anonymousClass1.L$3 = moduleInitParams;
                    anonymousClass1.label = 8;
                    objInvoke = moduleInitParamsDataSource7.invoke(anonymousClass1);
                    if (objInvoke != aVar) {
                        dslList = moduleInitParams;
                        objInvoke2 = objInvoke;
                        dsl8 = dsl6;
                        dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                        if (!dsl6.hasUadsInitBlob()) {
                            MediationInitBlobMetadataReader mediationInitBlobMetadataReader7 = this.mediationInitBlobMetadataReader;
                            obj = mediationInitBlobMetadataReader7.getJsonStorage().get(mediationInitBlobMetadataReader7.getKey());
                            if (obj == null) {
                                obj = null;
                            } else {
                                if (!(obj instanceof String)) {
                                    obj = null;
                                }
                                if (obj == null) {
                                    obj = null;
                                }
                            }
                            str5 = (String) obj;
                            if (str5 != null) {
                                new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                    @Override // qg.l
                                    public Object get() {
                                        return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                    }

                                    @Override // qg.h
                                    public void set(Object obj3) {
                                        ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                    }
                                }.set(byteStringUtf9);
                            }
                        }
                        if (dsl6.getIsFirstInit()) {
                            InstallReferrerDataSource installReferrerDataSource7 = this.installReferrerDataSource;
                            anonymousClass1.L$0 = dsl7;
                            anonymousClass1.L$1 = dsl6;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 9;
                            objInvoke2 = installReferrerDataSource7.invoke(anonymousClass1);
                            if (objInvoke2 != aVar) {
                                dsl9 = dsl7;
                                dsl10 = dsl6;
                                installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                                if (installReferrer != null) {
                                    dsl10.setInstallReferrer(installReferrer);
                                }
                                dsl7 = dsl9;
                                dsl6 = dsl10;
                            }
                        }
                        userIdentifier = UnityAds.getUserIdentifier();
                        if (userIdentifier != null) {
                            dsl6.setExternalUserIdentifier(userIdentifier);
                        }
                        if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                            dsl6.setGoogleAppId(googleAppId);
                        }
                        if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                            QuickCapabilitiesKt.Dsl.Companion companion11 = QuickCapabilitiesKt.Dsl.Companion;
                            InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder11 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                            m.e(builderNewBuilder11, "newBuilder(...)");
                            QuickCapabilitiesKt.Dsl dsl_create11 = companion11._create(builderNewBuilder11);
                            dsl_create11.setAndroid(this.gatherQuickCapabilities.invoke());
                            dsl6.setQuickCapabilities(dsl_create11._build());
                        }
                        String installSource7 = this.deviceInfoRepository.getInstallSource();
                        if (installSource7.length() > 0) {
                        }
                        if (str6 != null) {
                            dsl6.setInstallSource(str6);
                        }
                        tcfString = this.tcfRepository.getTcfString();
                        if (tcfString != null) {
                            dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                        }
                        return dsl7._build();
                    }
                }
                return aVar;
            case 7:
                dsl4 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                InitializationRequestKt.Dsl dsl18 = dsl5;
                dsl6 = dsl4;
                dsl7 = dsl18;
                str2 = (String) objInvoke2;
                if (str2 != null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (z10) {
                    objInvoke2 = null;
                }
                str3 = (String) objInvoke2;
                if (str3 != null) {
                    dsl6.setUnityBuildGuid(str3);
                }
                initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    LinkedHashMap linkedHashMapZ7 = z.z0(extras);
                    str4 = (String) linkedHashMapZ7.remove(BLOB_EXTRA_KEY);
                    if (str4 != null) {
                        new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // qg.l
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // qg.h
                            public void set(Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                    dsl6.putAllExtras(dsl6.getExtrasMap(), linkedHashMapZ7);
                }
                moduleInitParams = dsl6.getModuleInitParams();
                ModuleInitParamsDataSource moduleInitParamsDataSource8 = this.moduleInitParamsDataSource;
                anonymousClass1.L$0 = dsl7;
                anonymousClass1.L$1 = dsl6;
                anonymousClass1.L$2 = dsl6;
                anonymousClass1.L$3 = moduleInitParams;
                anonymousClass1.label = 8;
                objInvoke = moduleInitParamsDataSource8.invoke(anonymousClass1);
                if (objInvoke != aVar) {
                    dslList = moduleInitParams;
                    objInvoke2 = objInvoke;
                    dsl8 = dsl6;
                    dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                    if (!dsl6.hasUadsInitBlob()) {
                        MediationInitBlobMetadataReader mediationInitBlobMetadataReader8 = this.mediationInitBlobMetadataReader;
                        obj = mediationInitBlobMetadataReader8.getJsonStorage().get(mediationInitBlobMetadataReader8.getKey());
                        if (obj == null) {
                            obj = null;
                        } else {
                            if (!(obj instanceof String)) {
                                obj = null;
                            }
                            if (obj == null) {
                                obj = null;
                            }
                        }
                        str5 = (String) obj;
                        if (str5 != null) {
                            new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                @Override // qg.l
                                public Object get() {
                                    return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                }

                                @Override // qg.h
                                public void set(Object obj3) {
                                    ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                }
                            }.set(byteStringUtf9);
                        }
                    }
                    if (dsl6.getIsFirstInit()) {
                        InstallReferrerDataSource installReferrerDataSource8 = this.installReferrerDataSource;
                        anonymousClass1.L$0 = dsl7;
                        anonymousClass1.L$1 = dsl6;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 9;
                        objInvoke2 = installReferrerDataSource8.invoke(anonymousClass1);
                        if (objInvoke2 != aVar) {
                            dsl9 = dsl7;
                            dsl10 = dsl6;
                            installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                            if (installReferrer != null) {
                                dsl10.setInstallReferrer(installReferrer);
                            }
                            dsl7 = dsl9;
                            dsl6 = dsl10;
                        }
                    }
                    userIdentifier = UnityAds.getUserIdentifier();
                    if (userIdentifier != null) {
                        dsl6.setExternalUserIdentifier(userIdentifier);
                    }
                    if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                        dsl6.setGoogleAppId(googleAppId);
                    }
                    if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                        QuickCapabilitiesKt.Dsl.Companion companion12 = QuickCapabilitiesKt.Dsl.Companion;
                        InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder12 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                        m.e(builderNewBuilder12, "newBuilder(...)");
                        QuickCapabilitiesKt.Dsl dsl_create12 = companion12._create(builderNewBuilder12);
                        dsl_create12.setAndroid(this.gatherQuickCapabilities.invoke());
                        dsl6.setQuickCapabilities(dsl_create12._build());
                    }
                    String installSource8 = this.deviceInfoRepository.getInstallSource();
                    if (installSource8.length() > 0) {
                    }
                    if (str6 != null) {
                        dsl6.setInstallSource(str6);
                    }
                    tcfString = this.tcfRepository.getTcfString();
                    if (tcfString != null) {
                        dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                    }
                    return dsl7._build();
                }
                return aVar;
            case 8:
                DslList dslList2 = (DslList) anonymousClass1.L$3;
                InitializationRequestKt.Dsl dsl19 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                InitializationRequestKt.Dsl dsl20 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                InitializationRequestKt.Dsl dsl21 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                dslList = dslList2;
                dsl7 = dsl21;
                dsl8 = dsl19;
                dsl6 = dsl20;
                dsl8.addAllModuleInitParams(dslList, (Iterable) objInvoke2);
                if (!dsl6.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader9 = this.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader9.getJsonStorage().get(mediationInitBlobMetadataReader9.getKey());
                    if (obj == null) {
                        obj = null;
                    } else {
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    }
                    str5 = (String) obj;
                    if (str5 != null) {
                        new p(dsl6) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // qg.l
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // qg.h
                            public void set(Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                }
                if (dsl6.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource9 = this.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl7;
                    anonymousClass1.L$1 = dsl6;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 9;
                    objInvoke2 = installReferrerDataSource9.invoke(anonymousClass1);
                    if (objInvoke2 != aVar) {
                        dsl9 = dsl7;
                        dsl10 = dsl6;
                        installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                        if (installReferrer != null) {
                            dsl10.setInstallReferrer(installReferrer);
                        }
                        dsl7 = dsl9;
                        dsl6 = dsl10;
                    }
                    return aVar;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl6.setExternalUserIdentifier(userIdentifier);
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                    dsl6.setGoogleAppId(googleAppId);
                }
                if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                    QuickCapabilitiesKt.Dsl.Companion companion13 = QuickCapabilitiesKt.Dsl.Companion;
                    InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder13 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                    m.e(builderNewBuilder13, "newBuilder(...)");
                    QuickCapabilitiesKt.Dsl dsl_create13 = companion13._create(builderNewBuilder13);
                    dsl_create13.setAndroid(this.gatherQuickCapabilities.invoke());
                    dsl6.setQuickCapabilities(dsl_create13._build());
                }
                String installSource9 = this.deviceInfoRepository.getInstallSource();
                if (installSource9.length() > 0) {
                }
                if (str6 != null) {
                    dsl6.setInstallSource(str6);
                }
                tcfString = this.tcfRepository.getTcfString();
                if (tcfString != null) {
                    dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                }
                return dsl7._build();
            case 9:
                dsl10 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl9 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                n5.y(objInvoke2);
                installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke2;
                if (installReferrer != null) {
                    dsl10.setInstallReferrer(installReferrer);
                }
                dsl7 = dsl9;
                dsl6 = dsl10;
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl6.setExternalUserIdentifier(userIdentifier);
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                    dsl6.setGoogleAppId(googleAppId);
                }
                if (m.a(this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.REPORT_CAPABILITIES), Boolean.TRUE)) {
                    QuickCapabilitiesKt.Dsl.Companion companion14 = QuickCapabilitiesKt.Dsl.Companion;
                    InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder14 = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
                    m.e(builderNewBuilder14, "newBuilder(...)");
                    QuickCapabilitiesKt.Dsl dsl_create14 = companion14._create(builderNewBuilder14);
                    dsl_create14.setAndroid(this.gatherQuickCapabilities.invoke());
                    dsl6.setQuickCapabilities(dsl_create14._build());
                }
                String installSource10 = this.deviceInfoRepository.getInstallSource();
                if (installSource10.length() > 0) {
                }
                if (str6 != null) {
                    dsl6.setInstallSource(str6);
                }
                tcfString = this.tcfRepository.getTcfString();
                if (tcfString != null) {
                    dsl6.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
                }
                return dsl7._build();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
