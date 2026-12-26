package gatewayprotocol.v1;

import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslMap;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class InitializationResponseKt {
    public static final InitializationResponseKt INSTANCE = new InitializationResponseKt();

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final InitializationResponseOuterClass.InitializationResponse.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(InitializationResponseOuterClass.InitializationResponse.Builder builder) {
                kotlin.jvm.internal.m.f(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class ModulesProxy extends DslProxy {
            private ModulesProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class RequestUrlOverridesProxy extends DslProxy {
            private RequestUrlOverridesProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class ScarEligibleFormatsProxy extends DslProxy {
            private ScarEligibleFormatsProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class ScarPlacementsProxy extends DslProxy {
            private ScarPlacementsProxy() {
            }
        }

        public /* synthetic */ Dsl(InitializationResponseOuterClass.InitializationResponse.Builder builder, kotlin.jvm.internal.g gVar) {
            this(builder);
        }

        public final /* synthetic */ InitializationResponseOuterClass.InitializationResponse _build() {
            InitializationResponseOuterClass.InitializationResponse initializationResponseBuild = this._builder.build();
            kotlin.jvm.internal.m.e(initializationResponseBuild, "build(...)");
            return initializationResponseBuild;
        }

        public final /* synthetic */ void addAllModules(DslList dslList, Iterable values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            this._builder.addAllModules(values);
        }

        public final /* synthetic */ void addAllRequestUrlOverrides(DslList dslList, Iterable values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            this._builder.addAllRequestUrlOverrides(values);
        }

        public final /* synthetic */ void addAllScarEligibleFormats(DslList dslList, Iterable values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            this._builder.addAllScarEligibleFormats(values);
        }

        public final /* synthetic */ void addModules(DslList dslList, ModuleOuterClass.Module value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.addModules(value);
        }

        public final /* synthetic */ void addRequestUrlOverrides(DslList dslList, InitializationResponseOuterClass.RequestUrlOverride value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.addRequestUrlOverrides(value);
        }

        public final /* synthetic */ void addScarEligibleFormats(DslList dslList, AdFormatOuterClass.AdFormat value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.addScarEligibleFormats(value);
        }

        public final void clearCountOfLastShownCampaigns() {
            this._builder.clearCountOfLastShownCampaigns();
        }

        public final void clearError() {
            this._builder.clearError();
        }

        public final /* synthetic */ void clearModules(DslList dslList) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.clearModules();
        }

        public final void clearNativeConfiguration() {
            this._builder.clearNativeConfiguration();
        }

        public final /* synthetic */ void clearRequestUrlOverrides(DslList dslList) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.clearRequestUrlOverrides();
        }

        public final /* synthetic */ void clearScarEligibleFormats(DslList dslList) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.clearScarEligibleFormats();
        }

        public final /* synthetic */ void clearScarPlacements(DslMap dslMap) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            this._builder.clearScarPlacements();
        }

        public final void clearTriggerInitializationCompletedRequest() {
            this._builder.clearTriggerInitializationCompletedRequest();
        }

        public final void clearUniversalRequestUrl() {
            this._builder.clearUniversalRequestUrl();
        }

        public final int getCountOfLastShownCampaigns() {
            return this._builder.getCountOfLastShownCampaigns();
        }

        public final ErrorOuterClass.Error getError() {
            ErrorOuterClass.Error error = this._builder.getError();
            kotlin.jvm.internal.m.e(error, "getError(...)");
            return error;
        }

        public final ErrorOuterClass.Error getErrorOrNull(Dsl dsl) {
            kotlin.jvm.internal.m.f(dsl, "<this>");
            return InitializationResponseKtKt.getErrorOrNull(dsl._builder);
        }

        public final /* synthetic */ DslList getModules() {
            List<ModuleOuterClass.Module> modulesList = this._builder.getModulesList();
            kotlin.jvm.internal.m.e(modulesList, "getModulesList(...)");
            return new DslList(modulesList);
        }

        public final NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration() {
            NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration = this._builder.getNativeConfiguration();
            kotlin.jvm.internal.m.e(nativeConfiguration, "getNativeConfiguration(...)");
            return nativeConfiguration;
        }

        public final /* synthetic */ DslList getRequestUrlOverrides() {
            List<InitializationResponseOuterClass.RequestUrlOverride> requestUrlOverridesList = this._builder.getRequestUrlOverridesList();
            kotlin.jvm.internal.m.e(requestUrlOverridesList, "getRequestUrlOverridesList(...)");
            return new DslList(requestUrlOverridesList);
        }

        public final /* synthetic */ DslList getScarEligibleFormats() {
            List<AdFormatOuterClass.AdFormat> scarEligibleFormatsList = this._builder.getScarEligibleFormatsList();
            kotlin.jvm.internal.m.e(scarEligibleFormatsList, "getScarEligibleFormatsList(...)");
            return new DslList(scarEligibleFormatsList);
        }

        public final /* synthetic */ DslMap getScarPlacementsMap() {
            Map<String, InitializationResponseOuterClass.Placement> scarPlacementsMap = this._builder.getScarPlacementsMap();
            kotlin.jvm.internal.m.e(scarPlacementsMap, "getScarPlacementsMap(...)");
            return new DslMap(scarPlacementsMap);
        }

        public final boolean getTriggerInitializationCompletedRequest() {
            return this._builder.getTriggerInitializationCompletedRequest();
        }

        public final String getUniversalRequestUrl() {
            String universalRequestUrl = this._builder.getUniversalRequestUrl();
            kotlin.jvm.internal.m.e(universalRequestUrl, "getUniversalRequestUrl(...)");
            return universalRequestUrl;
        }

        public final boolean hasError() {
            return this._builder.hasError();
        }

        public final boolean hasNativeConfiguration() {
            return this._builder.hasNativeConfiguration();
        }

        public final boolean hasUniversalRequestUrl() {
            return this._builder.hasUniversalRequestUrl();
        }

        public final /* synthetic */ void plusAssignAllModules(DslList<ModuleOuterClass.Module, ModulesProxy> dslList, Iterable<ModuleOuterClass.Module> values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            addAllModules(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllRequestUrlOverrides(DslList<InitializationResponseOuterClass.RequestUrlOverride, RequestUrlOverridesProxy> dslList, Iterable<InitializationResponseOuterClass.RequestUrlOverride> values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            addAllRequestUrlOverrides(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllScarEligibleFormats(DslList<AdFormatOuterClass.AdFormat, ScarEligibleFormatsProxy> dslList, Iterable<? extends AdFormatOuterClass.AdFormat> values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            addAllScarEligibleFormats(dslList, values);
        }

        public final /* synthetic */ void plusAssignModules(DslList<ModuleOuterClass.Module, ModulesProxy> dslList, ModuleOuterClass.Module value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            addModules(dslList, value);
        }

        public final /* synthetic */ void plusAssignRequestUrlOverrides(DslList<InitializationResponseOuterClass.RequestUrlOverride, RequestUrlOverridesProxy> dslList, InitializationResponseOuterClass.RequestUrlOverride value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            addRequestUrlOverrides(dslList, value);
        }

        public final /* synthetic */ void plusAssignScarEligibleFormats(DslList<AdFormatOuterClass.AdFormat, ScarEligibleFormatsProxy> dslList, AdFormatOuterClass.AdFormat value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            addScarEligibleFormats(dslList, value);
        }

        public final /* synthetic */ void putAllScarPlacements(DslMap dslMap, Map map) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            kotlin.jvm.internal.m.f(map, "map");
            this._builder.putAllScarPlacements(map);
        }

        public final void putScarPlacements(DslMap<String, InitializationResponseOuterClass.Placement, ScarPlacementsProxy> dslMap, String key, InitializationResponseOuterClass.Placement value) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            kotlin.jvm.internal.m.f(key, "key");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.putScarPlacements(key, value);
        }

        public final /* synthetic */ void removeScarPlacements(DslMap dslMap, String key) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            kotlin.jvm.internal.m.f(key, "key");
            this._builder.removeScarPlacements(key);
        }

        public final void setCountOfLastShownCampaigns(int i4) {
            this._builder.setCountOfLastShownCampaigns(i4);
        }

        public final void setError(ErrorOuterClass.Error value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setError(value);
        }

        public final /* synthetic */ void setModules(DslList dslList, int i4, ModuleOuterClass.Module value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setModules(i4, value);
        }

        public final void setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setNativeConfiguration(value);
        }

        public final /* synthetic */ void setRequestUrlOverrides(DslList dslList, int i4, InitializationResponseOuterClass.RequestUrlOverride value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setRequestUrlOverrides(i4, value);
        }

        public final /* synthetic */ void setScarEligibleFormats(DslList dslList, int i4, AdFormatOuterClass.AdFormat value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setScarEligibleFormats(i4, value);
        }

        public final /* synthetic */ void setScarPlacements(DslMap<String, InitializationResponseOuterClass.Placement, ScarPlacementsProxy> dslMap, String key, InitializationResponseOuterClass.Placement value) {
            kotlin.jvm.internal.m.f(dslMap, "<this>");
            kotlin.jvm.internal.m.f(key, "key");
            kotlin.jvm.internal.m.f(value, "value");
            putScarPlacements(dslMap, key, value);
        }

        public final void setTriggerInitializationCompletedRequest(boolean z2) {
            this._builder.setTriggerInitializationCompletedRequest(z2);
        }

        public final void setUniversalRequestUrl(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setUniversalRequestUrl(value);
        }

        private Dsl(InitializationResponseOuterClass.InitializationResponse.Builder builder) {
            this._builder = builder;
        }
    }

    private InitializationResponseKt() {
    }
}
