package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class FeatureFlagsKt {
    public static final FeatureFlagsKt INSTANCE = new FeatureFlagsKt();

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final NativeConfigurationOuterClass.FeatureFlags.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(NativeConfigurationOuterClass.FeatureFlags.Builder builder) {
                kotlin.jvm.internal.m.f(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(NativeConfigurationOuterClass.FeatureFlags.Builder builder, kotlin.jvm.internal.g gVar) {
            this(builder);
        }

        public final /* synthetic */ NativeConfigurationOuterClass.FeatureFlags _build() {
            NativeConfigurationOuterClass.FeatureFlags featureFlagsBuild = this._builder.build();
            kotlin.jvm.internal.m.e(featureFlagsBuild, "build(...)");
            return featureFlagsBuild;
        }

        public final void clearAppSheetBugCheckEnabled() {
            this._builder.clearAppSheetBugCheckEnabled();
        }

        public final void clearBoldSdkNextSessionEnabled() {
            this._builder.clearBoldSdkNextSessionEnabled();
        }

        public final void clearCollectAccelerometer() {
            this._builder.clearCollectAccelerometer();
        }

        public final void clearCollectGoogleAppId() {
            this._builder.clearCollectGoogleAppId();
        }

        public final void clearCollectIlrData() {
            this._builder.clearCollectIlrData();
        }

        public final void clearCollectLifecycleEvents() {
            this._builder.clearCollectLifecycleEvents();
        }

        public final void clearDisableCustomScheme() {
            this._builder.clearDisableCustomScheme();
        }

        public final void clearDisableGridCollection() {
            this._builder.clearDisableGridCollection();
        }

        public final void clearEnableCoherenceLibrary() {
            this._builder.clearEnableCoherenceLibrary();
        }

        public final void clearEnableDataLibraryRequestAttributes() {
            this._builder.clearEnableDataLibraryRequestAttributes();
        }

        public final void clearEnableDataLibraryTokenAttributes() {
            this._builder.clearEnableDataLibraryTokenAttributes();
        }

        public final void clearEnableDataLibraryWasmData() {
            this._builder.clearEnableDataLibraryWasmData();
        }

        public final void clearEnableWebViewProbe() {
            this._builder.clearEnableWebViewProbe();
        }

        public final void clearEnsureCacheFolderExistences() {
            this._builder.clearEnsureCacheFolderExistences();
        }

        public final void clearFullscreenNavBarMode() {
            this._builder.clearFullscreenNavBarMode();
        }

        public final void clearMeasureBridgePerformance() {
            this._builder.clearMeasureBridgePerformance();
        }

        public final void clearNativeStartMode() {
            this._builder.clearNativeStartMode();
        }

        public final void clearOpenglGpuEnabled() {
            this._builder.clearOpenglGpuEnabled();
        }

        public final void clearOpportunityIdPlacementValidation() {
            this._builder.clearOpportunityIdPlacementValidation();
        }

        public final void clearPreShowWebviewStrategy() {
            this._builder.clearPreShowWebviewStrategy();
        }

        public final void clearRecoverFullscreenDisplayEnabled() {
            this._builder.clearRecoverFullscreenDisplayEnabled();
        }

        public final void clearRecoverFullscreenDisplayMaxBackgroundAgeMs() {
            this._builder.clearRecoverFullscreenDisplayMaxBackgroundAgeMs();
        }

        public final void clearRecoverTerminatedWebviews() {
            this._builder.clearRecoverTerminatedWebviews();
        }

        public final void clearRetryShowWithCurrentActivity() {
            this._builder.clearRetryShowWithCurrentActivity();
        }

        public final void clearShouldAllowFetchToAccessCache() {
            this._builder.clearShouldAllowFetchToAccessCache();
        }

        public final void clearShouldHandleWebviewCaching() {
            this._builder.clearShouldHandleWebviewCaching();
        }

        public final void clearShouldInitAdqWithGameId() {
            this._builder.clearShouldInitAdqWithGameId();
        }

        public final void clearShouldSendIapHistory() {
            this._builder.clearShouldSendIapHistory();
        }

        public final void clearUseCurrentActivityForShow() {
            this._builder.clearUseCurrentActivityForShow();
        }

        public final void clearUseFilesDir() {
            this._builder.clearUseFilesDir();
        }

        public final void clearUseOptimisticWebviewCache() {
            this._builder.clearUseOptimisticWebviewCache();
        }

        public final void clearUseTryCatchInDownloadQueue() {
            this._builder.clearUseTryCatchInDownloadQueue();
        }

        public final void clearWebviewLessLoadParallelActivityLaunch() {
            this._builder.clearWebviewLessLoadParallelActivityLaunch();
        }

        public final void clearWebviewPoolSize() {
            this._builder.clearWebviewPoolSize();
        }

        public final boolean getAppSheetBugCheckEnabled() {
            return this._builder.getAppSheetBugCheckEnabled();
        }

        public final boolean getBoldSdkNextSessionEnabled() {
            return this._builder.getBoldSdkNextSessionEnabled();
        }

        public final boolean getCollectAccelerometer() {
            return this._builder.getCollectAccelerometer();
        }

        public final boolean getCollectGoogleAppId() {
            return this._builder.getCollectGoogleAppId();
        }

        public final boolean getCollectIlrData() {
            return this._builder.getCollectIlrData();
        }

        public final boolean getCollectLifecycleEvents() {
            return this._builder.getCollectLifecycleEvents();
        }

        public final boolean getDisableCustomScheme() {
            return this._builder.getDisableCustomScheme();
        }

        public final boolean getDisableGridCollection() {
            return this._builder.getDisableGridCollection();
        }

        public final boolean getEnableCoherenceLibrary() {
            return this._builder.getEnableCoherenceLibrary();
        }

        public final boolean getEnableDataLibraryRequestAttributes() {
            return this._builder.getEnableDataLibraryRequestAttributes();
        }

        public final boolean getEnableDataLibraryTokenAttributes() {
            return this._builder.getEnableDataLibraryTokenAttributes();
        }

        public final boolean getEnableDataLibraryWasmData() {
            return this._builder.getEnableDataLibraryWasmData();
        }

        public final boolean getEnableWebViewProbe() {
            return this._builder.getEnableWebViewProbe();
        }

        public final boolean getEnsureCacheFolderExistences() {
            return this._builder.getEnsureCacheFolderExistences();
        }

        public final NativeConfigurationOuterClass.FullscreenNavBarMode getFullscreenNavBarMode() {
            NativeConfigurationOuterClass.FullscreenNavBarMode fullscreenNavBarMode = this._builder.getFullscreenNavBarMode();
            kotlin.jvm.internal.m.e(fullscreenNavBarMode, "getFullscreenNavBarMode(...)");
            return fullscreenNavBarMode;
        }

        public final int getFullscreenNavBarModeValue() {
            return this._builder.getFullscreenNavBarModeValue();
        }

        public final boolean getMeasureBridgePerformance() {
            return this._builder.getMeasureBridgePerformance();
        }

        public final NativeConfigurationOuterClass.NativeStartMode getNativeStartMode() {
            NativeConfigurationOuterClass.NativeStartMode nativeStartMode = this._builder.getNativeStartMode();
            kotlin.jvm.internal.m.e(nativeStartMode, "getNativeStartMode(...)");
            return nativeStartMode;
        }

        public final int getNativeStartModeValue() {
            return this._builder.getNativeStartModeValue();
        }

        public final boolean getOpenglGpuEnabled() {
            return this._builder.getOpenglGpuEnabled();
        }

        public final boolean getOpportunityIdPlacementValidation() {
            return this._builder.getOpportunityIdPlacementValidation();
        }

        public final NativeConfigurationOuterClass.PreShowWebViewStrategy getPreShowWebviewStrategy() {
            NativeConfigurationOuterClass.PreShowWebViewStrategy preShowWebviewStrategy = this._builder.getPreShowWebviewStrategy();
            kotlin.jvm.internal.m.e(preShowWebviewStrategy, "getPreShowWebviewStrategy(...)");
            return preShowWebviewStrategy;
        }

        public final int getPreShowWebviewStrategyValue() {
            return this._builder.getPreShowWebviewStrategyValue();
        }

        public final boolean getRecoverFullscreenDisplayEnabled() {
            return this._builder.getRecoverFullscreenDisplayEnabled();
        }

        public final int getRecoverFullscreenDisplayMaxBackgroundAgeMs() {
            return this._builder.getRecoverFullscreenDisplayMaxBackgroundAgeMs();
        }

        public final boolean getRecoverTerminatedWebviews() {
            return this._builder.getRecoverTerminatedWebviews();
        }

        public final boolean getRetryShowWithCurrentActivity() {
            return this._builder.getRetryShowWithCurrentActivity();
        }

        public final boolean getShouldAllowFetchToAccessCache() {
            return this._builder.getShouldAllowFetchToAccessCache();
        }

        public final boolean getShouldHandleWebviewCaching() {
            return this._builder.getShouldHandleWebviewCaching();
        }

        public final boolean getShouldInitAdqWithGameId() {
            return this._builder.getShouldInitAdqWithGameId();
        }

        public final boolean getShouldSendIapHistory() {
            return this._builder.getShouldSendIapHistory();
        }

        public final boolean getUseCurrentActivityForShow() {
            return this._builder.getUseCurrentActivityForShow();
        }

        public final boolean getUseFilesDir() {
            return this._builder.getUseFilesDir();
        }

        public final boolean getUseOptimisticWebviewCache() {
            return this._builder.getUseOptimisticWebviewCache();
        }

        public final boolean getUseTryCatchInDownloadQueue() {
            return this._builder.getUseTryCatchInDownloadQueue();
        }

        public final boolean getWebviewLessLoadParallelActivityLaunch() {
            return this._builder.getWebviewLessLoadParallelActivityLaunch();
        }

        public final int getWebviewPoolSize() {
            return this._builder.getWebviewPoolSize();
        }

        public final void setAppSheetBugCheckEnabled(boolean z2) {
            this._builder.setAppSheetBugCheckEnabled(z2);
        }

        public final void setBoldSdkNextSessionEnabled(boolean z2) {
            this._builder.setBoldSdkNextSessionEnabled(z2);
        }

        public final void setCollectAccelerometer(boolean z2) {
            this._builder.setCollectAccelerometer(z2);
        }

        public final void setCollectGoogleAppId(boolean z2) {
            this._builder.setCollectGoogleAppId(z2);
        }

        public final void setCollectIlrData(boolean z2) {
            this._builder.setCollectIlrData(z2);
        }

        public final void setCollectLifecycleEvents(boolean z2) {
            this._builder.setCollectLifecycleEvents(z2);
        }

        public final void setDisableCustomScheme(boolean z2) {
            this._builder.setDisableCustomScheme(z2);
        }

        public final void setDisableGridCollection(boolean z2) {
            this._builder.setDisableGridCollection(z2);
        }

        public final void setEnableCoherenceLibrary(boolean z2) {
            this._builder.setEnableCoherenceLibrary(z2);
        }

        public final void setEnableDataLibraryRequestAttributes(boolean z2) {
            this._builder.setEnableDataLibraryRequestAttributes(z2);
        }

        public final void setEnableDataLibraryTokenAttributes(boolean z2) {
            this._builder.setEnableDataLibraryTokenAttributes(z2);
        }

        public final void setEnableDataLibraryWasmData(boolean z2) {
            this._builder.setEnableDataLibraryWasmData(z2);
        }

        public final void setEnableWebViewProbe(boolean z2) {
            this._builder.setEnableWebViewProbe(z2);
        }

        public final void setEnsureCacheFolderExistences(boolean z2) {
            this._builder.setEnsureCacheFolderExistences(z2);
        }

        public final void setFullscreenNavBarMode(NativeConfigurationOuterClass.FullscreenNavBarMode value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setFullscreenNavBarMode(value);
        }

        public final void setFullscreenNavBarModeValue(int i4) {
            this._builder.setFullscreenNavBarModeValue(i4);
        }

        public final void setMeasureBridgePerformance(boolean z2) {
            this._builder.setMeasureBridgePerformance(z2);
        }

        public final void setNativeStartMode(NativeConfigurationOuterClass.NativeStartMode value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setNativeStartMode(value);
        }

        public final void setNativeStartModeValue(int i4) {
            this._builder.setNativeStartModeValue(i4);
        }

        public final void setOpenglGpuEnabled(boolean z2) {
            this._builder.setOpenglGpuEnabled(z2);
        }

        public final void setOpportunityIdPlacementValidation(boolean z2) {
            this._builder.setOpportunityIdPlacementValidation(z2);
        }

        public final void setPreShowWebviewStrategy(NativeConfigurationOuterClass.PreShowWebViewStrategy value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setPreShowWebviewStrategy(value);
        }

        public final void setPreShowWebviewStrategyValue(int i4) {
            this._builder.setPreShowWebviewStrategyValue(i4);
        }

        public final void setRecoverFullscreenDisplayEnabled(boolean z2) {
            this._builder.setRecoverFullscreenDisplayEnabled(z2);
        }

        public final void setRecoverFullscreenDisplayMaxBackgroundAgeMs(int i4) {
            this._builder.setRecoverFullscreenDisplayMaxBackgroundAgeMs(i4);
        }

        public final void setRecoverTerminatedWebviews(boolean z2) {
            this._builder.setRecoverTerminatedWebviews(z2);
        }

        public final void setRetryShowWithCurrentActivity(boolean z2) {
            this._builder.setRetryShowWithCurrentActivity(z2);
        }

        public final void setShouldAllowFetchToAccessCache(boolean z2) {
            this._builder.setShouldAllowFetchToAccessCache(z2);
        }

        public final void setShouldHandleWebviewCaching(boolean z2) {
            this._builder.setShouldHandleWebviewCaching(z2);
        }

        public final void setShouldInitAdqWithGameId(boolean z2) {
            this._builder.setShouldInitAdqWithGameId(z2);
        }

        public final void setShouldSendIapHistory(boolean z2) {
            this._builder.setShouldSendIapHistory(z2);
        }

        public final void setUseCurrentActivityForShow(boolean z2) {
            this._builder.setUseCurrentActivityForShow(z2);
        }

        public final void setUseFilesDir(boolean z2) {
            this._builder.setUseFilesDir(z2);
        }

        public final void setUseOptimisticWebviewCache(boolean z2) {
            this._builder.setUseOptimisticWebviewCache(z2);
        }

        public final void setUseTryCatchInDownloadQueue(boolean z2) {
            this._builder.setUseTryCatchInDownloadQueue(z2);
        }

        public final void setWebviewLessLoadParallelActivityLaunch(boolean z2) {
            this._builder.setWebviewLessLoadParallelActivityLaunch(z2);
        }

        public final void setWebviewPoolSize(int i4) {
            this._builder.setWebviewPoolSize(i4);
        }

        private Dsl(NativeConfigurationOuterClass.FeatureFlags.Builder builder) {
            this._builder = builder;
        }
    }

    private FeatureFlagsKt() {
    }
}
