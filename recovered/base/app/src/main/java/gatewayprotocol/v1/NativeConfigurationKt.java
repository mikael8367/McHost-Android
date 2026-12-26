package gatewayprotocol.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class NativeConfigurationKt {
    public static final NativeConfigurationKt INSTANCE = new NativeConfigurationKt();

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final NativeConfigurationOuterClass.NativeConfiguration.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class AdditionalStorePackagesProxy extends DslProxy {
            private AdditionalStorePackagesProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(NativeConfigurationOuterClass.NativeConfiguration.Builder builder) {
                kotlin.jvm.internal.m.f(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class MonitoringIdsProxy extends DslProxy {
            private MonitoringIdsProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class ObservableAndroidActivitiesProxy extends DslProxy {
            private ObservableAndroidActivitiesProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class ObservableViewControllersProxy extends DslProxy {
            private ObservableViewControllersProxy() {
            }
        }

        public /* synthetic */ Dsl(NativeConfigurationOuterClass.NativeConfiguration.Builder builder, kotlin.jvm.internal.g gVar) {
            this(builder);
        }

        public final /* synthetic */ NativeConfigurationOuterClass.NativeConfiguration _build() {
            NativeConfigurationOuterClass.NativeConfiguration nativeConfigurationBuild = this._builder.build();
            kotlin.jvm.internal.m.e(nativeConfigurationBuild, "build(...)");
            return nativeConfigurationBuild;
        }

        public final /* synthetic */ void addAdditionalStorePackages(DslList dslList, String value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.addAdditionalStorePackages(value);
        }

        public final /* synthetic */ void addAllAdditionalStorePackages(DslList dslList, Iterable values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            this._builder.addAllAdditionalStorePackages(values);
        }

        public final /* synthetic */ void addAllMonitoringIds(DslList dslList, Iterable values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            this._builder.addAllMonitoringIds(values);
        }

        public final /* synthetic */ void addAllObservableAndroidActivities(DslList dslList, Iterable values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            this._builder.addAllObservableAndroidActivities(values);
        }

        public final /* synthetic */ void addAllObservableViewControllers(DslList dslList, Iterable values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            this._builder.addAllObservableViewControllers(values);
        }

        public final /* synthetic */ void addMonitoringIds(DslList dslList, int i4) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.addMonitoringIds(i4);
        }

        public final /* synthetic */ void addObservableAndroidActivities(DslList dslList, ByteString value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.addObservableAndroidActivities(value);
        }

        public final /* synthetic */ void addObservableViewControllers(DslList dslList, ByteString value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.addObservableViewControllers(value);
        }

        public final void clearAccelerometerCollection() {
            this._builder.clearAccelerometerCollection();
        }

        public final void clearAdOperations() {
            this._builder.clearAdOperations();
        }

        public final void clearAdPolicy() {
            this._builder.clearAdPolicy();
        }

        public final /* synthetic */ void clearAdditionalStorePackages(DslList dslList) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.clearAdditionalStorePackages();
        }

        public final void clearCachedAssetsConfiguration() {
            this._builder.clearCachedAssetsConfiguration();
        }

        public final void clearCachedWebviewFilesConfiguration() {
            this._builder.clearCachedWebviewFilesConfiguration();
        }

        public final void clearDataLibraryWasmModule() {
            this._builder.clearDataLibraryWasmModule();
        }

        public final void clearDebugSettings() {
            this._builder.clearDebugSettings();
        }

        public final void clearDefaultShowCompletionState() {
            this._builder.clearDefaultShowCompletionState();
        }

        public final void clearDiagnosticEvents() {
            this._builder.clearDiagnosticEvents();
        }

        public final void clearDownloadPolicy() {
            this._builder.clearDownloadPolicy();
        }

        public final void clearEnableIapEvent() {
            this._builder.clearEnableIapEvent();
        }

        public final void clearEnableOm() {
            this._builder.clearEnableOm();
        }

        public final void clearFeatureFlags() {
            this._builder.clearFeatureFlags();
        }

        public final void clearInitPolicy() {
            this._builder.clearInitPolicy();
        }

        public final void clearLevelPlayAppKey() {
            this._builder.clearLevelPlayAppKey();
        }

        public final void clearMaxExtrasSizeKb() {
            this._builder.clearMaxExtrasSizeKb();
        }

        public final void clearMaxReceiptSizeMb() {
            this._builder.clearMaxReceiptSizeMb();
        }

        public final /* synthetic */ void clearMonitoringIds(DslList dslList) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.clearMonitoringIds();
        }

        public final /* synthetic */ void clearObservableAndroidActivities(DslList dslList) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.clearObservableAndroidActivities();
        }

        public final /* synthetic */ void clearObservableViewControllers(DslList dslList) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.clearObservableViewControllers();
        }

        public final void clearOperativeEventPolicy() {
            this._builder.clearOperativeEventPolicy();
        }

        public final void clearOptimisticInitDelayMs() {
            this._builder.clearOptimisticInitDelayMs();
        }

        public final void clearOtherPolicy() {
            this._builder.clearOtherPolicy();
        }

        public final void clearOverwriteIntentFlagActivity() {
            this._builder.clearOverwriteIntentFlagActivity();
        }

        public final NativeConfigurationOuterClass.AccelerometerCollectionConfiguration getAccelerometerCollection() {
            NativeConfigurationOuterClass.AccelerometerCollectionConfiguration accelerometerCollection = this._builder.getAccelerometerCollection();
            kotlin.jvm.internal.m.e(accelerometerCollection, "getAccelerometerCollection(...)");
            return accelerometerCollection;
        }

        public final NativeConfigurationOuterClass.AdOperationsConfiguration getAdOperations() {
            NativeConfigurationOuterClass.AdOperationsConfiguration adOperations = this._builder.getAdOperations();
            kotlin.jvm.internal.m.e(adOperations, "getAdOperations(...)");
            return adOperations;
        }

        public final NativeConfigurationOuterClass.RequestPolicy getAdPolicy() {
            NativeConfigurationOuterClass.RequestPolicy adPolicy = this._builder.getAdPolicy();
            kotlin.jvm.internal.m.e(adPolicy, "getAdPolicy(...)");
            return adPolicy;
        }

        public final DslList<String, AdditionalStorePackagesProxy> getAdditionalStorePackages() {
            List<String> additionalStorePackagesList = this._builder.getAdditionalStorePackagesList();
            kotlin.jvm.internal.m.e(additionalStorePackagesList, "getAdditionalStorePackagesList(...)");
            return new DslList<>(additionalStorePackagesList);
        }

        public final NativeConfigurationOuterClass.CachedAssetsConfiguration getCachedAssetsConfiguration() {
            NativeConfigurationOuterClass.CachedAssetsConfiguration cachedAssetsConfiguration = this._builder.getCachedAssetsConfiguration();
            kotlin.jvm.internal.m.e(cachedAssetsConfiguration, "getCachedAssetsConfiguration(...)");
            return cachedAssetsConfiguration;
        }

        public final NativeConfigurationOuterClass.CachedAssetsConfiguration getCachedWebviewFilesConfiguration() {
            NativeConfigurationOuterClass.CachedAssetsConfiguration cachedWebviewFilesConfiguration = this._builder.getCachedWebviewFilesConfiguration();
            kotlin.jvm.internal.m.e(cachedWebviewFilesConfiguration, "getCachedWebviewFilesConfiguration(...)");
            return cachedWebviewFilesConfiguration;
        }

        public final ByteString getDataLibraryWasmModule() {
            ByteString dataLibraryWasmModule = this._builder.getDataLibraryWasmModule();
            kotlin.jvm.internal.m.e(dataLibraryWasmModule, "getDataLibraryWasmModule(...)");
            return dataLibraryWasmModule;
        }

        public final NativeConfigurationOuterClass.DebugSettings getDebugSettings() {
            NativeConfigurationOuterClass.DebugSettings debugSettings = this._builder.getDebugSettings();
            kotlin.jvm.internal.m.e(debugSettings, "getDebugSettings(...)");
            return debugSettings;
        }

        public final NativeConfigurationOuterClass.ShowCompletionState getDefaultShowCompletionState() {
            NativeConfigurationOuterClass.ShowCompletionState defaultShowCompletionState = this._builder.getDefaultShowCompletionState();
            kotlin.jvm.internal.m.e(defaultShowCompletionState, "getDefaultShowCompletionState(...)");
            return defaultShowCompletionState;
        }

        public final int getDefaultShowCompletionStateValue() {
            return this._builder.getDefaultShowCompletionStateValue();
        }

        public final NativeConfigurationOuterClass.DiagnosticEventsConfiguration getDiagnosticEvents() {
            NativeConfigurationOuterClass.DiagnosticEventsConfiguration diagnosticEvents = this._builder.getDiagnosticEvents();
            kotlin.jvm.internal.m.e(diagnosticEvents, "getDiagnosticEvents(...)");
            return diagnosticEvents;
        }

        public final NativeConfigurationOuterClass.RequestPolicy getDownloadPolicy() {
            NativeConfigurationOuterClass.RequestPolicy downloadPolicy = this._builder.getDownloadPolicy();
            kotlin.jvm.internal.m.e(downloadPolicy, "getDownloadPolicy(...)");
            return downloadPolicy;
        }

        public final boolean getEnableIapEvent() {
            return this._builder.getEnableIapEvent();
        }

        public final boolean getEnableOm() {
            return this._builder.getEnableOm();
        }

        public final NativeConfigurationOuterClass.FeatureFlags getFeatureFlags() {
            NativeConfigurationOuterClass.FeatureFlags featureFlags = this._builder.getFeatureFlags();
            kotlin.jvm.internal.m.e(featureFlags, "getFeatureFlags(...)");
            return featureFlags;
        }

        public final NativeConfigurationOuterClass.RequestPolicy getInitPolicy() {
            NativeConfigurationOuterClass.RequestPolicy initPolicy = this._builder.getInitPolicy();
            kotlin.jvm.internal.m.e(initPolicy, "getInitPolicy(...)");
            return initPolicy;
        }

        public final String getLevelPlayAppKey() {
            String levelPlayAppKey = this._builder.getLevelPlayAppKey();
            kotlin.jvm.internal.m.e(levelPlayAppKey, "getLevelPlayAppKey(...)");
            return levelPlayAppKey;
        }

        public final int getMaxExtrasSizeKb() {
            return this._builder.getMaxExtrasSizeKb();
        }

        public final int getMaxReceiptSizeMb() {
            return this._builder.getMaxReceiptSizeMb();
        }

        public final /* synthetic */ DslList getMonitoringIds() {
            List<Integer> monitoringIdsList = this._builder.getMonitoringIdsList();
            kotlin.jvm.internal.m.e(monitoringIdsList, "getMonitoringIdsList(...)");
            return new DslList(monitoringIdsList);
        }

        public final /* synthetic */ DslList getObservableAndroidActivities() {
            List<ByteString> observableAndroidActivitiesList = this._builder.getObservableAndroidActivitiesList();
            kotlin.jvm.internal.m.e(observableAndroidActivitiesList, "getObservableAndroidActivitiesList(...)");
            return new DslList(observableAndroidActivitiesList);
        }

        public final /* synthetic */ DslList getObservableViewControllers() {
            List<ByteString> observableViewControllersList = this._builder.getObservableViewControllersList();
            kotlin.jvm.internal.m.e(observableViewControllersList, "getObservableViewControllersList(...)");
            return new DslList(observableViewControllersList);
        }

        public final NativeConfigurationOuterClass.RequestPolicy getOperativeEventPolicy() {
            NativeConfigurationOuterClass.RequestPolicy operativeEventPolicy = this._builder.getOperativeEventPolicy();
            kotlin.jvm.internal.m.e(operativeEventPolicy, "getOperativeEventPolicy(...)");
            return operativeEventPolicy;
        }

        public final int getOptimisticInitDelayMs() {
            return this._builder.getOptimisticInitDelayMs();
        }

        public final NativeConfigurationOuterClass.RequestPolicy getOtherPolicy() {
            NativeConfigurationOuterClass.RequestPolicy otherPolicy = this._builder.getOtherPolicy();
            kotlin.jvm.internal.m.e(otherPolicy, "getOtherPolicy(...)");
            return otherPolicy;
        }

        public final int getOverwriteIntentFlagActivity() {
            return this._builder.getOverwriteIntentFlagActivity();
        }

        public final boolean hasAccelerometerCollection() {
            return this._builder.hasAccelerometerCollection();
        }

        public final boolean hasAdOperations() {
            return this._builder.hasAdOperations();
        }

        public final boolean hasAdPolicy() {
            return this._builder.hasAdPolicy();
        }

        public final boolean hasCachedAssetsConfiguration() {
            return this._builder.hasCachedAssetsConfiguration();
        }

        public final boolean hasCachedWebviewFilesConfiguration() {
            return this._builder.hasCachedWebviewFilesConfiguration();
        }

        public final boolean hasDataLibraryWasmModule() {
            return this._builder.hasDataLibraryWasmModule();
        }

        public final boolean hasDebugSettings() {
            return this._builder.hasDebugSettings();
        }

        public final boolean hasDiagnosticEvents() {
            return this._builder.hasDiagnosticEvents();
        }

        public final boolean hasDownloadPolicy() {
            return this._builder.hasDownloadPolicy();
        }

        public final boolean hasFeatureFlags() {
            return this._builder.hasFeatureFlags();
        }

        public final boolean hasInitPolicy() {
            return this._builder.hasInitPolicy();
        }

        public final boolean hasLevelPlayAppKey() {
            return this._builder.hasLevelPlayAppKey();
        }

        public final boolean hasOperativeEventPolicy() {
            return this._builder.hasOperativeEventPolicy();
        }

        public final boolean hasOptimisticInitDelayMs() {
            return this._builder.hasOptimisticInitDelayMs();
        }

        public final boolean hasOtherPolicy() {
            return this._builder.hasOtherPolicy();
        }

        public final /* synthetic */ void plusAssignAdditionalStorePackages(DslList<String, AdditionalStorePackagesProxy> dslList, String value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            addAdditionalStorePackages(dslList, value);
        }

        public final /* synthetic */ void plusAssignAllAdditionalStorePackages(DslList<String, AdditionalStorePackagesProxy> dslList, Iterable<String> values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            addAllAdditionalStorePackages(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllMonitoringIds(DslList<Integer, MonitoringIdsProxy> dslList, Iterable<Integer> values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            addAllMonitoringIds(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllObservableAndroidActivities(DslList<ByteString, ObservableAndroidActivitiesProxy> dslList, Iterable<? extends ByteString> values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            addAllObservableAndroidActivities(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllObservableViewControllers(DslList<ByteString, ObservableViewControllersProxy> dslList, Iterable<? extends ByteString> values) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(values, "values");
            addAllObservableViewControllers(dslList, values);
        }

        public final /* synthetic */ void plusAssignMonitoringIds(DslList<Integer, MonitoringIdsProxy> dslList, int i4) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            addMonitoringIds(dslList, i4);
        }

        public final /* synthetic */ void plusAssignObservableAndroidActivities(DslList<ByteString, ObservableAndroidActivitiesProxy> dslList, ByteString value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            addObservableAndroidActivities(dslList, value);
        }

        public final /* synthetic */ void plusAssignObservableViewControllers(DslList<ByteString, ObservableViewControllersProxy> dslList, ByteString value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            addObservableViewControllers(dslList, value);
        }

        public final void setAccelerometerCollection(NativeConfigurationOuterClass.AccelerometerCollectionConfiguration value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAccelerometerCollection(value);
        }

        public final void setAdOperations(NativeConfigurationOuterClass.AdOperationsConfiguration value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAdOperations(value);
        }

        public final void setAdPolicy(NativeConfigurationOuterClass.RequestPolicy value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAdPolicy(value);
        }

        public final /* synthetic */ void setAdditionalStorePackages(DslList dslList, int i4, String value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAdditionalStorePackages(i4, value);
        }

        public final void setCachedAssetsConfiguration(NativeConfigurationOuterClass.CachedAssetsConfiguration value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setCachedAssetsConfiguration(value);
        }

        public final void setCachedWebviewFilesConfiguration(NativeConfigurationOuterClass.CachedAssetsConfiguration value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setCachedWebviewFilesConfiguration(value);
        }

        public final void setDataLibraryWasmModule(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setDataLibraryWasmModule(value);
        }

        public final void setDebugSettings(NativeConfigurationOuterClass.DebugSettings value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setDebugSettings(value);
        }

        public final void setDefaultShowCompletionState(NativeConfigurationOuterClass.ShowCompletionState value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setDefaultShowCompletionState(value);
        }

        public final void setDefaultShowCompletionStateValue(int i4) {
            this._builder.setDefaultShowCompletionStateValue(i4);
        }

        public final void setDiagnosticEvents(NativeConfigurationOuterClass.DiagnosticEventsConfiguration value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setDiagnosticEvents(value);
        }

        public final void setDownloadPolicy(NativeConfigurationOuterClass.RequestPolicy value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setDownloadPolicy(value);
        }

        public final void setEnableIapEvent(boolean z2) {
            this._builder.setEnableIapEvent(z2);
        }

        public final void setEnableOm(boolean z2) {
            this._builder.setEnableOm(z2);
        }

        public final void setFeatureFlags(NativeConfigurationOuterClass.FeatureFlags value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setFeatureFlags(value);
        }

        public final void setInitPolicy(NativeConfigurationOuterClass.RequestPolicy value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setInitPolicy(value);
        }

        public final void setLevelPlayAppKey(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setLevelPlayAppKey(value);
        }

        public final void setMaxExtrasSizeKb(int i4) {
            this._builder.setMaxExtrasSizeKb(i4);
        }

        public final void setMaxReceiptSizeMb(int i4) {
            this._builder.setMaxReceiptSizeMb(i4);
        }

        public final /* synthetic */ void setMonitoringIds(DslList dslList, int i4, int i10) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            this._builder.setMonitoringIds(i4, i10);
        }

        public final /* synthetic */ void setObservableAndroidActivities(DslList dslList, int i4, ByteString value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setObservableAndroidActivities(i4, value);
        }

        public final /* synthetic */ void setObservableViewControllers(DslList dslList, int i4, ByteString value) {
            kotlin.jvm.internal.m.f(dslList, "<this>");
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setObservableViewControllers(i4, value);
        }

        public final void setOperativeEventPolicy(NativeConfigurationOuterClass.RequestPolicy value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setOperativeEventPolicy(value);
        }

        public final void setOptimisticInitDelayMs(int i4) {
            this._builder.setOptimisticInitDelayMs(i4);
        }

        public final void setOtherPolicy(NativeConfigurationOuterClass.RequestPolicy value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setOtherPolicy(value);
        }

        public final void setOverwriteIntentFlagActivity(int i4) {
            this._builder.setOverwriteIntentFlagActivity(i4);
        }

        private Dsl(NativeConfigurationOuterClass.NativeConfiguration.Builder builder) {
            this._builder = builder;
        }
    }

    private NativeConfigurationKt() {
    }
}
