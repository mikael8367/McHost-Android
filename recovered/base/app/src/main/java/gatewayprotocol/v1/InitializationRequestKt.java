package gatewayprotocol.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslMap;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class InitializationRequestKt {
    public static final InitializationRequestKt INSTANCE = new InitializationRequestKt();

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final InitializationRequestOuterClass.InitializationRequest.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(InitializationRequestOuterClass.InitializationRequest.Builder builder) {
                kotlin.jvm.internal.m.f(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class ExtrasProxy extends DslProxy {
            private ExtrasProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class ModuleInitParamsProxy extends DslProxy {
            private ModuleInitParamsProxy() {
            }
        }

        public /* synthetic */ Dsl(InitializationRequestOuterClass.InitializationRequest.Builder builder, kotlin.jvm.internal.g gVar) {
            this(builder);
        }

        public final /* synthetic */ InitializationRequestOuterClass.InitializationRequest _build() {
            InitializationRequestOuterClass.InitializationRequest initializationRequestBuild = this._builder.build();
            kotlin.jvm.internal.m.e(initializationRequestBuild, "build(...)");
            return initializationRequestBuild;
        }

        public final /* synthetic */ void addAllModuleInitParams(DslList dslList, Iterable values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            this._builder.addAllModuleInitParams(values);
        }

        public final /* synthetic */ void addModuleInitParams(DslList dslList, ModuleInitParamsOuterClass.ModuleInitParams value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.addModuleInitParams(value);
        }

        public final void clearAnalyticsUserId() {
            this._builder.clearAnalyticsUserId();
        }

        public final void clearAuid() {
            this._builder.clearAuid();
        }

        public final void clearAuidString() {
            this._builder.clearAuidString();
        }

        public final void clearCache() {
            this._builder.clearCache();
        }

        public final void clearClientInfo() {
            this._builder.clearClientInfo();
        }

        public final void clearDeviceInfo() {
            this._builder.clearDeviceInfo();
        }

        public final void clearExternalUserIdentifier() {
            this._builder.clearExternalUserIdentifier();
        }

        public final /* synthetic */ void clearExtras(DslMap dslMap) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            this._builder.clearExtras();
        }

        public final void clearGoogleAppId() {
            this._builder.clearGoogleAppId();
        }

        public final void clearIdfi() {
            this._builder.clearIdfi();
        }

        public final void clearInstallReferrer() {
            this._builder.clearInstallReferrer();
        }

        public final void clearInstallSource() {
            this._builder.clearInstallSource();
        }

        public final void clearIsFirstInit() {
            this._builder.clearIsFirstInit();
        }

        public final void clearLegacyFlowUserConsent() {
            this._builder.clearLegacyFlowUserConsent();
        }

        public final /* synthetic */ void clearModuleInitParams(DslList dslList) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.clearModuleInitParams();
        }

        public final void clearPrivacy() {
            this._builder.clearPrivacy();
        }

        public final void clearQuickCapabilities() {
            this._builder.clearQuickCapabilities();
        }

        public final void clearSessionId() {
            this._builder.clearSessionId();
        }

        public final void clearTcf() {
            this._builder.clearTcf();
        }

        public final void clearUadsInitBlob() {
            this._builder.clearUadsInitBlob();
        }

        public final void clearUnityBuildGuid() {
            this._builder.clearUnityBuildGuid();
        }

        public final void clearUnityInstallationId() {
            this._builder.clearUnityInstallationId();
        }

        public final void clearUnityMegaSessionId() {
            this._builder.clearUnityMegaSessionId();
        }

        public final String getAnalyticsUserId() {
            String analyticsUserId = this._builder.getAnalyticsUserId();
            kotlin.jvm.internal.m.e(analyticsUserId, "getAnalyticsUserId(...)");
            return analyticsUserId;
        }

        public final ByteString getAuid() {
            ByteString auid = this._builder.getAuid();
            kotlin.jvm.internal.m.e(auid, "getAuid(...)");
            return auid;
        }

        public final String getAuidString() {
            String auidString = this._builder.getAuidString();
            kotlin.jvm.internal.m.e(auidString, "getAuidString(...)");
            return auidString;
        }

        public final ByteString getCache() {
            ByteString cache = this._builder.getCache();
            kotlin.jvm.internal.m.e(cache, "getCache(...)");
            return cache;
        }

        public final ClientInfoOuterClass.ClientInfo getClientInfo() {
            ClientInfoOuterClass.ClientInfo clientInfo = this._builder.getClientInfo();
            kotlin.jvm.internal.m.e(clientInfo, "getClientInfo(...)");
            return clientInfo;
        }

        public final InitializationRequestOuterClass.InitializationDeviceInfo getDeviceInfo() {
            InitializationRequestOuterClass.InitializationDeviceInfo deviceInfo = this._builder.getDeviceInfo();
            kotlin.jvm.internal.m.e(deviceInfo, "getDeviceInfo(...)");
            return deviceInfo;
        }

        public final String getExternalUserIdentifier() {
            String externalUserIdentifier = this._builder.getExternalUserIdentifier();
            kotlin.jvm.internal.m.e(externalUserIdentifier, "getExternalUserIdentifier(...)");
            return externalUserIdentifier;
        }

        public final /* synthetic */ DslMap getExtrasMap() {
            Map<String, String> extrasMap = this._builder.getExtrasMap();
            kotlin.jvm.internal.m.e(extrasMap, "getExtrasMap(...)");
            return new DslMap(extrasMap);
        }

        public final String getGoogleAppId() {
            String googleAppId = this._builder.getGoogleAppId();
            kotlin.jvm.internal.m.e(googleAppId, "getGoogleAppId(...)");
            return googleAppId;
        }

        public final String getIdfi() {
            String idfi = this._builder.getIdfi();
            kotlin.jvm.internal.m.e(idfi, "getIdfi(...)");
            return idfi;
        }

        public final InitializationRequestOuterClass.InstallReferrer getInstallReferrer() {
            InitializationRequestOuterClass.InstallReferrer installReferrer = this._builder.getInstallReferrer();
            kotlin.jvm.internal.m.e(installReferrer, "getInstallReferrer(...)");
            return installReferrer;
        }

        public final InitializationRequestOuterClass.InstallReferrer getInstallReferrerOrNull(Dsl dsl) {
            kotlin.jvm.internal.m.f(dsl, "<this>");
            return InitializationRequestKtKt.getInstallReferrerOrNull(dsl._builder);
        }

        public final String getInstallSource() {
            String installSource = this._builder.getInstallSource();
            kotlin.jvm.internal.m.e(installSource, "getInstallSource(...)");
            return installSource;
        }

        public final boolean getIsFirstInit() {
            return this._builder.getIsFirstInit();
        }

        public final String getLegacyFlowUserConsent() {
            String legacyFlowUserConsent = this._builder.getLegacyFlowUserConsent();
            kotlin.jvm.internal.m.e(legacyFlowUserConsent, "getLegacyFlowUserConsent(...)");
            return legacyFlowUserConsent;
        }

        public final /* synthetic */ DslList getModuleInitParams() {
            List<ModuleInitParamsOuterClass.ModuleInitParams> moduleInitParamsList = this._builder.getModuleInitParamsList();
            kotlin.jvm.internal.m.e(moduleInitParamsList, "getModuleInitParamsList(...)");
            return new DslList(moduleInitParamsList);
        }

        public final ByteString getPrivacy() {
            ByteString privacy = this._builder.getPrivacy();
            kotlin.jvm.internal.m.e(privacy, "getPrivacy(...)");
            return privacy;
        }

        public final InitializationRequestOuterClass.QuickCapabilities getQuickCapabilities() {
            InitializationRequestOuterClass.QuickCapabilities quickCapabilities = this._builder.getQuickCapabilities();
            kotlin.jvm.internal.m.e(quickCapabilities, "getQuickCapabilities(...)");
            return quickCapabilities;
        }

        public final InitializationRequestOuterClass.QuickCapabilities getQuickCapabilitiesOrNull(Dsl dsl) {
            kotlin.jvm.internal.m.f(dsl, "<this>");
            return InitializationRequestKtKt.getQuickCapabilitiesOrNull(dsl._builder);
        }

        public final ByteString getSessionId() {
            ByteString sessionId = this._builder.getSessionId();
            kotlin.jvm.internal.m.e(sessionId, "getSessionId(...)");
            return sessionId;
        }

        public final ByteString getTcf() {
            ByteString tcf = this._builder.getTcf();
            kotlin.jvm.internal.m.e(tcf, "getTcf(...)");
            return tcf;
        }

        public final ByteString getUadsInitBlob() {
            ByteString uadsInitBlob = this._builder.getUadsInitBlob();
            kotlin.jvm.internal.m.e(uadsInitBlob, "getUadsInitBlob(...)");
            return uadsInitBlob;
        }

        public final String getUnityBuildGuid() {
            String unityBuildGuid = this._builder.getUnityBuildGuid();
            kotlin.jvm.internal.m.e(unityBuildGuid, "getUnityBuildGuid(...)");
            return unityBuildGuid;
        }

        public final ByteString getUnityInstallationId() {
            ByteString unityInstallationId = this._builder.getUnityInstallationId();
            kotlin.jvm.internal.m.e(unityInstallationId, "getUnityInstallationId(...)");
            return unityInstallationId;
        }

        public final ByteString getUnityMegaSessionId() {
            ByteString unityMegaSessionId = this._builder.getUnityMegaSessionId();
            kotlin.jvm.internal.m.e(unityMegaSessionId, "getUnityMegaSessionId(...)");
            return unityMegaSessionId;
        }

        public final boolean hasAnalyticsUserId() {
            return this._builder.hasAnalyticsUserId();
        }

        public final boolean hasAuid() {
            return this._builder.hasAuid();
        }

        public final boolean hasAuidString() {
            return this._builder.hasAuidString();
        }

        public final boolean hasCache() {
            return this._builder.hasCache();
        }

        public final boolean hasClientInfo() {
            return this._builder.hasClientInfo();
        }

        public final boolean hasDeviceInfo() {
            return this._builder.hasDeviceInfo();
        }

        public final boolean hasExternalUserIdentifier() {
            return this._builder.hasExternalUserIdentifier();
        }

        public final boolean hasGoogleAppId() {
            return this._builder.hasGoogleAppId();
        }

        public final boolean hasInstallReferrer() {
            return this._builder.hasInstallReferrer();
        }

        public final boolean hasInstallSource() {
            return this._builder.hasInstallSource();
        }

        public final boolean hasLegacyFlowUserConsent() {
            return this._builder.hasLegacyFlowUserConsent();
        }

        public final boolean hasPrivacy() {
            return this._builder.hasPrivacy();
        }

        public final boolean hasQuickCapabilities() {
            return this._builder.hasQuickCapabilities();
        }

        public final boolean hasTcf() {
            return this._builder.hasTcf();
        }

        public final boolean hasUadsInitBlob() {
            return this._builder.hasUadsInitBlob();
        }

        public final boolean hasUnityBuildGuid() {
            return this._builder.hasUnityBuildGuid();
        }

        public final boolean hasUnityInstallationId() {
            return this._builder.hasUnityInstallationId();
        }

        public final boolean hasUnityMegaSessionId() {
            return this._builder.hasUnityMegaSessionId();
        }

        public final /* synthetic */ void plusAssignAllModuleInitParams(DslList<ModuleInitParamsOuterClass.ModuleInitParams, ModuleInitParamsProxy> dslList, Iterable<ModuleInitParamsOuterClass.ModuleInitParams> values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            addAllModuleInitParams(dslList, values);
        }

        public final /* synthetic */ void plusAssignModuleInitParams(DslList<ModuleInitParamsOuterClass.ModuleInitParams, ModuleInitParamsProxy> dslList, ModuleInitParamsOuterClass.ModuleInitParams value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            addModuleInitParams(dslList, value);
        }

        public final /* synthetic */ void putAllExtras(DslMap dslMap, Map map) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            kotlin.jvm.internal.m.f(map, "map");
            this._builder.putAllExtras(map);
        }

        public final void putExtras(DslMap<String, String, ExtrasProxy> dslMap, String key, String value) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            kotlin.jvm.internal.m.f(key, "key");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.putExtras(key, value);
        }

        public final /* synthetic */ void removeExtras(DslMap dslMap, String key) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            kotlin.jvm.internal.m.f(key, "key");
            this._builder.removeExtras(key);
        }

        public final void setAnalyticsUserId(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAnalyticsUserId(value);
        }

        public final void setAuid(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAuid(value);
        }

        public final void setAuidString(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAuidString(value);
        }

        public final void setCache(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setCache(value);
        }

        public final void setClientInfo(ClientInfoOuterClass.ClientInfo value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setClientInfo(value);
        }

        public final void setDeviceInfo(InitializationRequestOuterClass.InitializationDeviceInfo value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setDeviceInfo(value);
        }

        public final void setExternalUserIdentifier(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setExternalUserIdentifier(value);
        }

        public final /* synthetic */ void setExtras(DslMap<String, String, ExtrasProxy> dslMap, String key, String value) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            kotlin.jvm.internal.m.f(key, "key");
            kotlin.jvm.internal.m.f(value, "value");
            putExtras(dslMap, key, value);
        }

        public final void setGoogleAppId(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setGoogleAppId(value);
        }

        public final void setIdfi(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setIdfi(value);
        }

        public final void setInstallReferrer(InitializationRequestOuterClass.InstallReferrer value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setInstallReferrer(value);
        }

        public final void setInstallSource(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setInstallSource(value);
        }

        public final void setIsFirstInit(boolean z2) {
            this._builder.setIsFirstInit(z2);
        }

        public final void setLegacyFlowUserConsent(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setLegacyFlowUserConsent(value);
        }

        public final /* synthetic */ void setModuleInitParams(DslList dslList, int i4, ModuleInitParamsOuterClass.ModuleInitParams value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setModuleInitParams(i4, value);
        }

        public final void setPrivacy(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setPrivacy(value);
        }

        public final void setQuickCapabilities(InitializationRequestOuterClass.QuickCapabilities value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setQuickCapabilities(value);
        }

        public final void setSessionId(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setSessionId(value);
        }

        public final void setTcf(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setTcf(value);
        }

        public final void setUadsInitBlob(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setUadsInitBlob(value);
        }

        public final void setUnityBuildGuid(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setUnityBuildGuid(value);
        }

        public final void setUnityInstallationId(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setUnityInstallationId(value);
        }

        public final void setUnityMegaSessionId(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setUnityMegaSessionId(value);
        }

        private Dsl(InitializationRequestOuterClass.InitializationRequest.Builder builder) {
            this._builder = builder;
        }
    }

    private InitializationRequestKt() {
    }
}
